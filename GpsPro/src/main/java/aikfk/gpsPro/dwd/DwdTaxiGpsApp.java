package aikfk.gpsPro.dwd;

import aikfk.gpsPro.common.catalog.FlinkCatalog;
import aikfk.gpsPro.common.entity.TaxiGpsInfoPOJO;
import aikfk.gpsPro.common.transform.DwdTaxiGpsFilter;
import aikfk.gpsPro.common.util.ReadSQLFile;
import org.apache.flink.streaming.api.datastream.DataStream;
import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;
import org.apache.flink.table.api.Table;
import org.apache.flink.table.api.bridge.java.StreamTableEnvironment;

import java.util.List;

public class DwdTaxiGpsApp {
    public static void main(String[] args) throws Exception {
        StreamExecutionEnvironment env = StreamExecutionEnvironment.getExecutionEnvironment();

        StreamTableEnvironment tableEnvironment = StreamTableEnvironment.create(env);

        env.enableCheckpointing(5000L);

        FlinkCatalog.setHiveCatalog(tableEnvironment);

        Table ods_table = tableEnvironment.from("ods_db_binlog_taxi_gps_info_i_rt");

        DataStream<TaxiGpsInfoPOJO> dataStream =
                tableEnvironment.toAppendStream(ods_table, TaxiGpsInfoPOJO.class);

        DataStream<TaxiGpsInfoPOJO> filterDatastream =
                dataStream.filter(new DwdTaxiGpsFilter());
        tableEnvironment.createTemporaryView("ods_db_binlog_taxi_gps_info_i_rt_view",filterDatastream);


        List<String> sqlList = ReadSQLFile.getSql("dwd_taxi_gps_info.sql");

        tableEnvironment.executeSql(sqlList.get(0));
        tableEnvironment.executeSql(sqlList.get(1));
        tableEnvironment.executeSql(sqlList.get(2));

    }
}
