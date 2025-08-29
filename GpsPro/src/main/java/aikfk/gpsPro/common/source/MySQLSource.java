package aikfk.gpsPro.common.source;

import aikfk.gpsPro.common.constant.Conf;
import aikfk.gpsPro.common.entity.DimDateInfoPOJO;
import aikfk.gpsPro.common.util.ReadPropFile;
import org.apache.flink.api.common.functions.RuntimeContext;
import org.apache.flink.configuration.Configuration;
import org.apache.flink.streaming.api.functions.source.RichSourceFunction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MySQLSource extends RichSourceFunction {

    Connection connection = null;
    PreparedStatement ps;
    @Override
    public void open(Configuration parameters) throws Exception {
        super.open(parameters);

        connection = getConnection();
        ps = connection.prepareStatement("select * from pro.date_info");
    }

    @Override
    public void close() throws Exception {
        super.close();
        if (ps != null) {
            ps.close();
        }
        if (connection != null) {
            connection.close();
        }
    }

    @Override
    public void run(SourceContext sourceContext) throws Exception {
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            DimDateInfoPOJO date_info = new DimDateInfoPOJO();
            date_info.setGps_date_key(rs.getString("gps_date_key"));
            date_info.setGps_year(rs.getString("gps_year"));
            date_info.setGps_year_ch(rs.getString("gps_year_ch"));
            date_info.setGps_month(rs.getString("gps_month"));
            date_info.setGps_month_ch(rs.getString("gps_month_ch"));
            date_info.setGps_day(rs.getString("gps_day"));
            date_info.setGps_day_ch(rs.getString("gps_day_ch"));

            sourceContext.collect(date_info);
        }
    }

    @Override
    public void cancel() {

    }

    private static Connection getConnection() {
        Connection connection = null;
        try{
            Class.forName(ReadPropFile.getProp(Conf.mysql_driver));
            connection = DriverManager.getConnection(ReadPropFile.getProp(Conf.mysql_url),
                    ReadPropFile.getProp(Conf.mysql_user),ReadPropFile.getProp(Conf.mysql_password));
        }catch(Exception e){
            e.printStackTrace();
        }
        return connection;
    }


}
