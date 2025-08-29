package aikfk.gpsPro.ods;

import aikfk.gpsPro.common.catalog.FlinkCatalog;
import aikfk.gpsPro.common.transform.OdsTaxiGpsTransform;
import aikfk.gpsPro.common.util.ReadSQLFile;
import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;
import org.apache.flink.table.api.Table;
import org.apache.flink.table.api.bridge.java.StreamTableEnvironment;

import java.util.List;

import static org.apache.flink.table.api.Expressions.$;
/*
ODS层读取Mysql的Binlog数据
 */
public class OdsTaxiGpsApp {
    public static void main(String[] args) throws Exception {
        StreamExecutionEnvironment env = StreamExecutionEnvironment.getExecutionEnvironment();

        StreamTableEnvironment tableEnvironment = StreamTableEnvironment.create(env);

        env.enableCheckpointing(5000L);

        FlinkCatalog.setHiveCatalog(tableEnvironment);

        List<String> sqlList = ReadSQLFile.getSql("ods_taxi_gps_info.sql");

//cdc数据采集
        tableEnvironment.executeSql(sqlList.get(0));
        tableEnvironment.executeSql(sqlList.get(1));
/*
增加ts和partition两个列
 */

        Table tableTrans = OdsTaxiGpsTransform.addColumns_ods_taxi_gps_info(tableEnvironment);
        //cdc数据注册视图
        tableEnvironment.createTemporaryView("db_taxi_gps_info_binlog_view", tableTrans);
        //写数据到hudi
        tableEnvironment.executeSql(sqlList.get(2));
        tableEnvironment.executeSql(sqlList.get(3));
        tableEnvironment.executeSql(sqlList.get(4));

}
}
