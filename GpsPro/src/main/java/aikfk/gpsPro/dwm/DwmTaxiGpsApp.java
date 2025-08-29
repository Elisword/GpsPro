package aikfk.gpsPro.dwm;

import aikfk.gpsPro.common.catalog.FlinkCatalog;
import aikfk.gpsPro.common.entity.DimDateInfoPOJO;
import aikfk.gpsPro.common.entity.TaxiGpsInfoPOJO;
import aikfk.gpsPro.common.entity.TaxiGpsInfoWidePOJO;
import aikfk.gpsPro.common.server.ServerApp;
import aikfk.gpsPro.common.transform.DimAsyncFunction;
import aikfk.gpsPro.common.transform.DwmTaxiGpsTransform;
import aikfk.gpsPro.common.util.ReadSQLFile;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.apache.flink.api.common.functions.MapFunction;
import org.apache.flink.api.java.tuple.Tuple2;
import org.apache.flink.streaming.api.datastream.AsyncDataStream;
import org.apache.flink.streaming.api.datastream.DataStream;
import org.apache.flink.streaming.api.datastream.SingleOutputStreamOperator;
import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;
import org.apache.flink.table.api.Table;
import org.apache.flink.table.api.bridge.java.StreamTableEnvironment;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class DwmTaxiGpsApp {
    public static void main(String[] args) {
        StreamExecutionEnvironment env = StreamExecutionEnvironment.getExecutionEnvironment();

        StreamTableEnvironment tableEnvironment = StreamTableEnvironment.create(env);

        env.enableCheckpointing(5000L);

        FlinkCatalog.setHiveCatalog(tableEnvironment);

        try {
            Table ods_table = tableEnvironment.from("dwd_taxi_gps_info_i_rt");

            DataStream<TaxiGpsInfoPOJO> dataStream =
                    tableEnvironment.toAppendStream(ods_table, TaxiGpsInfoPOJO.class);

            DataStream<TaxiGpsInfoWidePOJO> taxiGpsInfoWidePOJODataStream
                    = dataStream.map(new MapFunction<TaxiGpsInfoPOJO, TaxiGpsInfoWidePOJO>() {
                @Override
                public TaxiGpsInfoWidePOJO map(TaxiGpsInfoPOJO taxiGpsInfoPOJO) throws Exception {
                    TaxiGpsInfoWidePOJO taxiGpsInfoWidePOJO = new TaxiGpsInfoWidePOJO();
                    DwmTaxiGpsTransform.taxiGpsPojo2Wide(taxiGpsInfoWidePOJO, taxiGpsInfoPOJO);
                    return taxiGpsInfoWidePOJO;
                }
            });
            SingleOutputStreamOperator<TaxiGpsInfoWidePOJO> singleOutputStreamOperator =
                    AsyncDataStream.unorderedWait(taxiGpsInfoWidePOJODataStream,
                            new DimAsyncFunction<TaxiGpsInfoWidePOJO>("dim_pub_date_info") {
                                @Override
                                public Tuple2<String, String> getKey(TaxiGpsInfoWidePOJO obj) {
                                    String query_key = obj.getGps_dataTime().substring(0, 10);
                                    return new Tuple2<>("gps_date_key", query_key);
                                }

                                @Override
                                public TaxiGpsInfoWidePOJO join(TaxiGpsInfoWidePOJO taxiGpsInfoWidePOJO, JSONObject dimJsonObject) {
                                    DimDateInfoPOJO dimDateInfoPOJO = JSON.toJavaObject(dimJsonObject, DimDateInfoPOJO.class);

                                    DwmTaxiGpsTransform.setTaxiGpsPojoWide(taxiGpsInfoWidePOJO, dimDateInfoPOJO);

                                    return taxiGpsInfoWidePOJO;
                                }
                            }, 1000, TimeUnit.MILLISECONDS, 100);

            tableEnvironment.createTemporaryView("dwm_taxi_gps_info_i_rt_view",
                    singleOutputStreamOperator);

            List<String> dwmSqlList = ReadSQLFile.getSql("dwm_taxi_gps_info.sql");

            ServerApp.executAll(tableEnvironment, dwmSqlList,new Integer[]{2,3});
        }catch (Exception e){
            e.printStackTrace();
        }

    }

}
