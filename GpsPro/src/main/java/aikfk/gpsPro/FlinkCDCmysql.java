package aikfk.gpsPro;

import aikfk.gpsPro.common.catalog.FlinkCatalog;
import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;
import org.apache.flink.table.api.Table;
import org.apache.flink.table.api.bridge.java.StreamTableEnvironment;

import static org.apache.flink.table.api.Expressions.$;

public class FlinkCDCmysql {
    public static void main(String[] args) {
//        StreamExecutionEnvironment env = StreamExecutionEnvironment.getExecutionEnvironment();
//        StreamTableEnvironment tableEnvironment = StreamTableEnvironment.create(env);
//
//        env.enableCheckpointing(5000L);
//        FlinkCatalog.setHiveCatalog(tableEnvironment);

//        tableEnvironment.executeSql(SQL.taxi_gps_cdc_drop);
//        tableEnvironment.executeSql(SQL.taxi_gps_cdc);

//        Table table = tableEnvironment.from("taxi_gps_cdc")
//                .addColumns($("gps_dataTime").as("ts"))
//                .addColumns($("gps_dataTime").substring(0,10).as("partition_day"));
//        tableEnvironment.createTemporaryView("cdc_gps_data", table);


//        tableEnvironment.executeSql(SQL.taxi_gps_hudi_drop);
//        tableEnvironment.executeSql(SQL.taxi_gps_hudi);
//        tableEnvironment.executeSql(SQL.insert_to_taxi_gps_hudi);
        System.out.println(SQL.taxi_gps_cdc_drop);
        System.out.println(SQL.taxi_gps_cdc);
        System.out.println(SQL.taxi_gps_hudi_drop);
        System.out.println(SQL.taxi_gps_hudi);
        System.out.println(SQL.insert_to_taxi_gps_hudi);

    }
}
