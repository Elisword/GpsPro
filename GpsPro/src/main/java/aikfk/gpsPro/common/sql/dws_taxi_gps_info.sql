
DROP TABLE IF EXISTS dws_taxi_gps_info_i_rt;
CREATE TABLE dws_taxi_gps_info_i_rt (
    taxi_id string,
    taxi_range string,
    gps_date_key string,
    ts string,
    partition_day string
)
    PARTITIONED by(partition_day)
WITH (
    'connector' = 'hudi',
    'path' = 'hdfs://bigdata-stu01-01.aikfk.com:9000/hudi/dws/dws_taxi_gps_info_i_rt',
    'hoodie.datasource.write.recordkey.field' = 'taxi_id,gps_date_key',
    'write.tasks' = '1',
    'table.type' = 'MERGE_ON_READ',
    'changelog.enabled' = 'true'
);
insert into dws_taxi_gps_info_i_rt
select
    taxi_id,
    taxi_range,
    gps_date_key,
    ts,
    partition_day
from dws_taxi_gps_info_i_rt_view;
