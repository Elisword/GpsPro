package aikfk.gpsPro.common.init;

import aikfk.flink.WordCount_pojo;
import aikfk.gpsPro.common.constant.Conf;
import aikfk.gpsPro.common.entity.DimDateInfoPOJO;
import aikfk.gpsPro.common.schema.DateInfoSchema;
import aikfk.gpsPro.common.sink.HBaseSink;
import aikfk.gpsPro.common.source.MySQLSource;
import org.apache.flink.api.common.RuntimeExecutionMode;
import org.apache.flink.api.common.functions.MapFunction;
import org.apache.flink.streaming.api.datastream.DataStream;
import org.apache.flink.streaming.api.datastream.SingleOutputStreamOperator;
import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DimDateInfoInit {

    public static void main(String[] args) {
        StreamExecutionEnvironment environment = StreamExecutionEnvironment.getExecutionEnvironment();
        environment.setRuntimeMode(RuntimeExecutionMode.STREAMING);
        //读取mysql业务表的维度属性数据
        DataStream<DimDateInfoPOJO> dataStream = environment.addSource(new MySQLSource()).returns(DimDateInfoPOJO.class);
        //生成hbase维度表写入数据模型
        SingleOutputStreamOperator<Map<String,Object>>hbaseResult =
                dataStream.map(new MapFunction<DimDateInfoPOJO, Map<String,Object>>() {
            @Override
            public Map<String,Object> map(DimDateInfoPOJO value) throws Exception {
                Map<String,Object> hbase_sink_map = new HashMap<String, Object>();
                hbase_sink_map.put(Conf.hbase_table_name, "dim_pub_date_info");
                hbase_sink_map.put(Conf.hbase_column_famliy, "info");
                hbase_sink_map.put(Conf.hbase_column_list, DateInfoSchema.dateSchema_columnList);
                hbase_sink_map.put(Conf.hbase_rowkey, value.getGps_date_key());
                hbase_sink_map.put(DateInfoSchema.dateSchema_columnList.get(0), value.getGps_date_key());
                hbase_sink_map.put(DateInfoSchema.dateSchema_columnList.get(1), value.getGps_year());
                hbase_sink_map.put(DateInfoSchema.dateSchema_columnList.get(2), value.getGps_month());
                hbase_sink_map.put(DateInfoSchema.dateSchema_columnList.get(3), value.getGps_day());
                return hbase_sink_map;
            }
        });
        //写数仓的维度表
        hbaseResult.addSink(new HBaseSink());

    }
}
