package aikfk.gpsPro.common.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.apache.flink.api.java.tuple.Tuple2;
import redis.clients.jedis.Jedis;

import java.util.List;

public class DimUtil {
    public static JSONObject getDimInfo(String table , Tuple2<String,String> keyAndValue) throws Exception {

        Jedis jedis = null;
        JSONObject resultJsonObject = null;
        String dimJsonStr = null;
        try{
            jedis = RedisUtil.getRedisConnection();

            dimJsonStr = jedis.get(keyAndValue.f0);

            if(dimJsonStr != null && dimJsonStr.length() > 0){
                resultJsonObject = JSON.parseObject(dimJsonStr);
            }else{
                String sql = "select * from "+ table + " where " + keyAndValue.f0 + " = '"+keyAndValue.f1+"'";

                List<JSONObject> dimList = PhoenixUtil.queryList(sql,JSONObject.class);
                if(dimList.size()>0){
                    resultJsonObject = dimList.get(0);
                    jedis.setex(keyAndValue.f0,24*3600,resultJsonObject.toJSONString());
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        return resultJsonObject;
    }
}
