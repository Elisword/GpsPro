package aikfk.gpsPro.common.transform;

import aikfk.flink.data.TaxiRangePOJO;
import aikfk.gpsPro.common.util.DimUtil;
import com.alibaba.fastjson.JSONObject;
import org.apache.flink.api.java.tuple.Tuple2;
import org.apache.flink.configuration.Configuration;
import org.apache.flink.shaded.curator4.com.google.common.base.Supplier;
import org.apache.flink.streaming.api.functions.async.RichAsyncFunction;
import org.apache.flink.streaming.api.functions.async.ResultFuture;

import java.util.Collections;
import java.util.concurrent.CompletableFuture;

public abstract class DimAsyncFunction<T> extends RichAsyncFunction<T,T> implements DimJoinFunction<T> {

    private String tableName;

    public DimAsyncFunction(String tableName) {
        this.tableName = tableName;
    }

    @Override
    public void timeout(T input, ResultFuture<T> resultFuture) throws Exception {
        super.timeout(input, resultFuture);
    }

    @Override
    public void open(Configuration parameters) throws Exception {
        super.open(parameters);
    }

    @Override
    public void asyncInvoke(T obj, ResultFuture<T> resultFuture) throws Exception {
        CompletableFuture.supplyAsync(new Supplier<String>() {

            @Override
            public String get() {
                try {
                    Tuple2<String,String> keyAndValue = getKey(obj);
                    JSONObject dimInfojson = DimUtil.getDimInfo(tableName,keyAndValue);
                    join(obj , dimInfojson);

                    return null;
                } catch (Exception e) {
                    return null;
                }

            }
        }).thenAccept( (String taxi_name) ->{
            resultFuture.complete(null);
        });
    }
}
