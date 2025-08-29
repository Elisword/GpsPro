package aikfk.gpsPro.common.util;

import aikfk.gpsPro.common.constant.Conf;
import com.alibaba.fastjson.JSONObject;
import org.apache.commons.beanutils.BeanUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PhoenixUtil {
    static Connection connection = null;
    private static void init() {

        try{
            Class.forName(Conf.phoenix_driver);
            connection = DriverManager.getConnection(Conf.phoenix_url);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static <T>List<T> queryList(String sql,Class<T> clazz) {
        if(connection == null){
            init();
        }

        PreparedStatement ps = null;
        ResultSet rs = null;
        ResultSetMetaData metaData = null;

        List<T> resultList = new ArrayList<T>();
        try {
            ps = connection.prepareStatement(sql);
            rs = ps.executeQuery();
            metaData = rs.getMetaData();
            while (rs.next()) {
                T rowData = clazz.newInstance();
                for(int i = 1;i <= metaData.getColumnCount();i++) {
                    BeanUtils.setProperty(rowData, metaData.getColumnName(i),rs.getObject(i));
                }
                resultList.add(rowData);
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
       System.out.println(PhoenixUtil.queryList("select * from US_POPULATION where state = 'AZ'", JSONObject.class).get(0));
    }
}
