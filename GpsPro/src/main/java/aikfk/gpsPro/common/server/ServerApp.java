package aikfk.gpsPro.common.server;

import org.apache.flink.table.api.bridge.java.StreamTableEnvironment;

import java.util.List;

public class ServerApp {
    public static void executAll(StreamTableEnvironment tableEnvironment, List<String> list , Integer[] index){
        for(Integer _index :index){
            tableEnvironment.executeSql(list.get(_index));
        }
    }
}
