package aikfk.gpsPro.common.transform;

import org.apache.flink.table.api.Table;
import org.apache.flink.table.api.TableEnvironment;
import org.apache.flink.table.api.bridge.java.StreamTableEnvironment;

import static org.apache.flink.table.api.Expressions.$;

public class OdsTaxiGpsTransform {
    public static Table addColumns_ods_taxi_gps_info(StreamTableEnvironment tableEnvironment) {
        Table table = tableEnvironment.from("taxi_gps_cdc")
                .addColumns($("gps_dataTime").as("ts"))
                .addColumns($("gps_dataTime").substring(0,10).as("partition_day"));
        return table;
    }
}
