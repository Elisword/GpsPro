package aikfk.gpsPro;

public class SQL {
    final static String taxi_gps_cdc_drop = "DROP TABLE IF EXISTS taxi_gps_cdc";
    final static String taxi_gps_cdc
            = "CREATE TABLE taxi_gps_cdc (\n" +
            " taxi_id string,\n" +
            " gps_dataTime string,\n" +
            " gps_longtitude string,\n" +
            " gps_latitude string,\n" +
            " taxi_speed string,\n" +
            " taxi_direction string,\n" +
            " taxi_status string,\n" +
            " PRIMARY KEY(taxi_id) NOT ENFORCED\n" +
            ") WITH (\n" +
            " 'connector' = 'mysql-cdc',\n" +
            " 'hostname' = 'bigdata-stu01-01.aikfk.com',\n" +
            " 'port' = '3306',\n" +
            " 'username' = 'root',\n" +
            " 'password' = '123456',\n" +
            " 'database-name' = 'pro',\n" +
            " 'table-name' = 'taxi_gps_mini'\n" +
            ")";
    final static String taxi_gps_hudi_drop = "DROP TABLE IF EXISTS taxi_gps_hudi";

    final static String taxi_gps_hudi
            = "CREATE TABLE taxi_gps_hudi (\n" +
            "taxi_id string,\n" +
            "gps_dataTime string,\n" +
            "gps_longtitude string,\n" +
            "gps_latitude string,\n" +
            "taxi_speed string,\n" +
            "taxi_direction string,\n" +
            "taxi_status string,\n" +
            "ts string,\n" +
            "partition_day string\n" +
            ")\n" +
            "PARTITIONED by(partition_day)\n" +
            "WITH (\n" +
            "'connector' = 'hudi',\n" +
            "'write.operation' = 'upsert',\n" +
            "'table.type' = 'COPY_ON_WRITE',\n" +
            "'hoodie.datasource.write.recordkey.field' = 'taxi_id,gps_dataTime',\n" +
            "'write.precombine.field' = 'ts',\n" +
            "'write.tasks' = '1',\n" +
            "'compaction.tasks'= '1',\n" +
            "'compation.async.enabled' = 'true',\n" +
            "'compaction.trigger.strategy'= 'num_commits',\n" +
            "'compaction.delta_commits'= '1',\n" +
            "'changelog.enabled'= 'true',\n" +
            "'read.streaming.enabled'= 'true',\n" +
            "'read.streaming.check-interval'= '3',\n" +
            "'write.rate.limit' = '100',\n" +
            "'path' = 'hdfs://bigdata-stu01-01.aikfk.com:9000/hudi/hudi_taxi_gps'\n" +
            "'hive_sync.enable' = 'true',\n" +
            "'hive_sync.mode' = 'hms',\n" +
            "'hive_sync.metastore.uris' = 'thrift://bigdata-stu01-01.aikfk.com:9083',\n" +
            "'hive_sync.db' = 'aikfk',\n" +
            "'hive_sync.table' = 'taxi_gps_hudi',\n" +
            "'hive_sync.support_timestamp' = 'true'\n" +
            ")";

    final static String insert_to_taxi_gps_hudi =
            "insert into taxi_gps_hudi " +
                    "select " +
                    "taxi_id," +
                    "gps_dataTime," +
                    "gps_longtitude," +
                    "gps_latitude," +
                    "taxi_speed," +
                    "taxi_direction," +
                    "taxi_status," +
                    "ts," +
                    "partition_day " +
                    "from cdc_gps_data";

}
