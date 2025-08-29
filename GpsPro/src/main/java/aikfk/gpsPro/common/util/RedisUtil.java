package aikfk.gpsPro.common.util;

import redis.clients.jedis.Jedis;

public class RedisUtil {

    public static Jedis getRedisConnection() {
        Jedis jedis = new Jedis("bigdata-stu01-01.aikfk.com", 6379);
        return jedis;
    }
}
