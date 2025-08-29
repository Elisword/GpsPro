package aikfk.gpsPro.common.transform;

import com.alibaba.fastjson.JSONObject;
import org.apache.flink.api.java.tuple.Tuple2;

public interface DimJoinFunction<T> {

     Tuple2<String,String> getKey(T obj);

     T join(T obj, JSONObject dimJsonObject);
}
