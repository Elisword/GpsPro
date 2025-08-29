package aikfk.gpsPro.common.util;

import aikfk.gpsPro.common.constant.Conf;
import com.alibaba.fastjson.JSONObject;
import org.apache.commons.beanutils.BeanUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClickhouseUtil {
    static Connection connection = null;
    public static Connection getConnection() {
        Connection connection = null;
        try{
            Class.forName(ReadPropFile.getProp(Conf.clickhouse_driver));
            connection = DriverManager.getConnection(
                    ReadPropFile.getProp(Conf.clickhouse_url),
                    ReadPropFile.getProp(Conf.clickhouse_user),
                    ReadPropFile.getProp(Conf.clickhouse_password));
            if (connection != null) {
                System.out.println("链接成功");
            }else{
                System.out.println("链接失败");
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return connection;
    }

    public static <T>List<T> queryList(String sql,Class<T> clazz) {
        if (connection == null) {
            connection = getConnection();
        }
        PreparedStatement ps = null;
        ResultSet rs = null;
        ResultSetMetaData metaData = null;

        List<T> resultList = new ArrayList<T>();
        try {
            getConnection();
            ps = connection.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("Hour", rs.getString("Hour"));
                jsonObject.put("VisitDate", rs.getString("VisitDate"));
                resultList.add((T) jsonObject);
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally {
            if(ps != null) {
                try {
                    ps.close();
                }catch(SQLException e){
                    e.printStackTrace();
                }
            }
            if(rs != null) {
                try {
                    rs.close();
                }catch(SQLException e){
                    e.printStackTrace();
                }
            }
        }
        return resultList;
    }

    public static void main(String[] args) {
       ClickhouseUtil.queryList("select * from visits", null);
    }
}
