package aikfk.gpsPro.common.catalog;

import org.apache.flink.table.api.bridge.java.StreamTableEnvironment;
import org.apache.flink.table.catalog.hive.HiveCatalog;

public class FlinkCatalog {
    static String catalogName = "myhive";
    static String hiveDataBase = "aikfk";

    public static void setHiveCatalog(StreamTableEnvironment tableEnvironment){

        String hiveConfDir = "C:\\Users\\chp13\\Desktop\\hive-conf";

        HiveCatalog hiveCatalog =
                new HiveCatalog(catalogName, hiveDataBase, hiveConfDir);

        tableEnvironment.registerCatalog(catalogName, hiveCatalog);
        tableEnvironment.useCatalog(catalogName);
    }
}
