
DROP TABLE IF EXISTS dwm_taxi_gps_info_i_rt;
CREATE TABLE dwm_taxi_gps_info_i_rt (
    taxi_id string,
    gps_dataTime string,
    gps_longtitude string,
    gps_latitude string,
    taxi_speed string,
    taxi_direction string,
    taxi_status string,
    ts string,
    partition_day string,
    gps_date_key string,
    gps_year string,
    gps_month string,
    gps_day string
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
insert into dwm_taxi_gps_info_i_rt
select
    taxi_id,
    gps_dataTime,
    gps_longtitude,
    gps_latitude,
    taxi_speed,
    taxi_direction,
    taxi_status,ts,
    partition_day,
    gps_date_key,
    gps_year,
    gps_month,
    gps_day
from dwm_taxi_gps_info_i_rt_view;
