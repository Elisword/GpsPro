package aikfk.gpsPro.common.sink;

import aikfk.gpsPro.common.entity.AdsTaxiGpsInfoRangePOJO;
import aikfk.gpsPro.common.util.ClickhouseUtil;
import org.apache.flink.configuration.Configuration;
import org.apache.flink.streaming.api.functions.sink.RichSinkFunction;
import java.sql.Connection;

import java.sql.PreparedStatement;
import java.util.Map;

public class ClickHouseSink extends RichSinkFunction<AdsTaxiGpsInfoRangePOJO> {

    Connection connection = null;
    PreparedStatement ps = null;
    String sql = null;

    public ClickHouseSink(String sql) {
        this.sql = sql;
    }
    @Override
    public void open(Configuration parameters) throws Exception {

        super.open(parameters);
        connection = ClickhouseUtil.getConnection();
        ps = connection.prepareStatement(sql);
    }

    @Override
    public void invoke(AdsTaxiGpsInfoRangePOJO value, Context context) throws Exception {
        ps.setString(1,value.getGps_date_key());
        ps.setString(2,value.getTaxi_id());
        ps.setString(3,value.getTaxi_name());
        ps.setString(4,value.getTaxi_range());
        ps.setString(5,value.getPartition());
        ps.addBatch();
        ps.executeBatch();
        connection.commit();
    }

    @Override
    public void close() throws Exception {
        super.close();
        if(connection != null) {
            connection.close();
        }

    }
}
