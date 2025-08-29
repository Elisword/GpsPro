
DROP TABLE IF EXISTS dwd_taxi_gps_info_i_rt;
CREATE TABLE dwd_taxi_gps_info_i_rt (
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
    'path' = 'hdfs://bigdata-stu01-01.aikfk.com:9000/hudi/dwd/dwd_taxi_gps_info_i_rt',
    'hoodie.datasource.write.recordkey.field' = 'taxi_id,gps_dataTime',
    'write.tasks' = '1',
    'table.type' = 'MERGE_ON_READ',
    'changelog.enabled' = 'true'
);
insert into dwd_taxi_gps_info_i_rt
select taxi_id,gps_dataTime,gps_longtitude,gps_latitude,taxi_speed,taxi_direction,taxi_status,ts,partition_day
from ods_db_binlog_taxi_gps_info_i_rt_view;
