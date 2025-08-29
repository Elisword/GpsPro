DROP TABLE IF EXISTS db_taxi_gps_info_binlog;
CREATE TABLE db_taxi_gps_info_binlog (
                              taxi_id string,
                              gps_dataTime string,
                              gps_longtitude string,
                              gps_latitude string,
                              taxi_speed string,
                              taxi_direction string,
                              taxi_status string,
                              PRIMARY KEY(taxi_id) NOT ENFORCED
) WITH (
 'connector' = 'mysql-cdc',
 'hostname' = 'bigdata-stu01-01.aikfk.com',
 'port' = '3306',
 'username' = 'root',
 'password' = '123456',
 'database-name' = 'pro',
 'table-name' = 'taxi_gps_mini'
);
DROP TABLE IF EXISTS ods_db_binlog_taxi_gps_info_i_rt;
CREATE TABLE ods_db_binlog_taxi_gps_info_i_rt (
                               taxi_id string,
                               gps_dataTime string,
                               gps_longtitude string,
                               gps_latitude string,
                               taxi_speed string,
                               taxi_direction string,
                               taxi_status string,
                               ts string,
                               partition_day string
)
    PARTITIONED by(partition_day)
WITH (
    'connector' = 'hudi',
    'path' = 'hdfs://bigdata-stu01-01.aikfk.com:9000/hudi/ods/ods_db_binlog_taxi_gps_info_i_rt',
    'hoodie.datasource.write.recordkey.field' = 'taxi_id,gps_dataTime',
    'write.precombine.field' = 'ts',
    'write.tasks' = '1',
    'write.rate.limit' = '100',
    'table.type' = 'MERGE_ON_READ',
    'changelog.enabled' = 'true',
);
insert into ods_db_binlog_taxi_gps_info_i_rt
select taxi_id,gps_dataTime,gps_longtitude,gps_latitude,taxi_speed,taxi_direction,taxi_status,ts,partition_day
from db_taxi_gps_info_binlog_view;
