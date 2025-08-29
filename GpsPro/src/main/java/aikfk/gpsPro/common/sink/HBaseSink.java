package aikfk.gpsPro.common.sink;

import aikfk.gpsPro.common.constant.Conf;
import org.apache.flink.configuration.Configuration;
import org.apache.flink.streaming.api.functions.sink.RichSinkFunction;
import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.HConstants;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;
import org.apache.hadoop.hbase.client.Put;
import org.apache.hadoop.hbase.client.Table;
import org.apache.hadoop.hbase.util.Bytes;

import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class HBaseSink extends RichSinkFunction<Map<String, Object>> {

    Connection connection;
    PreparedStatement ps ;
    @Override
    public void open(Configuration parameters) throws Exception {
        super.open(parameters);
        org.apache.hadoop.conf.Configuration  conf = HBaseConfiguration.create();
        conf.set(HConstants.ZOOKEEPER_QUORUM, Conf.zookeeper_quorum);
        conf.set(HConstants.ZOOKEEPER_CLIENT_PORT, Conf.zookeeper_client_port);
        connection = ConnectionFactory.createConnection(conf);
    }

    @Override
    public void invoke(Map<String,Object> value, Context context) throws Exception {
        String tableName =value.get(Conf.hbase_table_name).toString();
        String columnfamily = value.get(Conf.hbase_column_famliy).toString();
        List<String> columnNameList = (List<String>)value.get(Conf.hbase_column_list);
        String rowkey = value.get(Conf.hbase_rowkey).toString();

        Table table = connection.getTable(TableName.valueOf(tableName));
        Put put = new Put(Bytes.toBytes(rowkey));
        for (String columnName : columnNameList) {
            put.addColumn(Bytes.toBytes(columnfamily),
                    Bytes.toBytes(columnName),
                    Bytes.toBytes(value.get(columnName).toString()));
        }
        table.put(put);
    }

    @Override
    public void close() throws Exception {
        super.close();
        if(connection != null) {
            connection.close();
        }

    }
}
