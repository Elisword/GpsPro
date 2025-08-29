package aikfk.gpsPro.ads;

import aikfk.gpsPro.common.catalog.FlinkCatalog;
import aikfk.gpsPro.common.entity.AdsTaxiGpsInfoRangePOJO;
import aikfk.gpsPro.common.entity.DwsTaxiGpsInfoRangePOJO;
import aikfk.gpsPro.common.sink.ClickHouseSink;
import aikfk.gpsPro.common.transform.AdsTaxiGpsTransform;
import aikfk.gpsPro.common.util.ReadSQLFile;
import org.apache.flink.api.common.functions.MapFunction;
import org.apache.flink.streaming.api.datastream.DataStream;
import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;
import org.apache.flink.table.api.Table;
import org.apache.flink.table.api.bridge.java.StreamTableEnvironment;

import java.util.List;

public class AdsTaxiGpsApp {
    public static void main(String[] args) throws Exception {
        StreamExecutionEnvironment env = StreamExecutionEnvironment.getExecutionEnvironment();

        StreamTableEnvironment tableEnvironment = StreamTableEnvironment.create(env);

        env.enableCheckpointing(5000L);

        FlinkCatalog.setHiveCatalog(tableEnvironment);

        Table ods_table = tableEnvironment.from("dws_taxi_gps_info_i_rt");

        DataStream<DwsTaxiGpsInfoRangePOJO> dataStream =
                tableEnvironment.toAppendStream(ods_table, DwsTaxiGpsInfoRangePOJO.class);

        DataStream<AdsTaxiGpsInfoRangePOJO> taxiGpsInfoWidePOJODataStream
                = dataStream.map(new MapFunction<DwsTaxiGpsInfoRangePOJO, AdsTaxiGpsInfoRangePOJO>() {
            @Override
            public AdsTaxiGpsInfoRangePOJO map(DwsTaxiGpsInfoRangePOJO dwsTaxiGpsInfoRangePOJO) throws Exception {
                AdsTaxiGpsInfoRangePOJO adsTaxiGpsInfoRangePOJO = new  AdsTaxiGpsInfoRangePOJO();
                AdsTaxiGpsTransform.taxiGpsPojo2Wide(adsTaxiGpsInfoRangePOJO, dwsTaxiGpsInfoRangePOJO);
                return adsTaxiGpsInfoRangePOJO;
            }
        });

        List<String> adsSqlList = ReadSQLFile.getSql("ads_taxi_gps_info.sql");

        taxiGpsInfoWidePOJODataStream.addSink(new ClickHouseSink(adsSqlList.get(0)));

    }
}
