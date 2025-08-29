package aikfk.gpsPro.common.constant;

public interface Conf {
    public final static String sql_flie_path =
            "D:\\bigdata-stu\\src\\main\\java\\aikfk\\gpsPro\\common\\sql\\";
    public final static String pro_flie_path =
            "D:\\bigdata-stu\\src\\main\\java\\aikfk\\gpsPro\\common\\prop\\";

    public final static String mysql_driver = "mysql_driver";
    public final static String mysql_url = "mysql_url";
    public final static String mysql_user = "mysql_user";
    public final static String mysql_password = "mysql_password";

    public final static String zookeeper_quorum = "zookeeper_quorum";
    public final static String zookeeper_client_port = "2181";

    public final static String hbase_table_name = "hbase_table_name";
    public final static String hbase_column_famliy = "hbase_column_family";
    public final static String hbase_column_list = "hbase_column_list";
    public final static String hbase_rowkey = "hbase_rowkey";

    public final static String phoenix_driver = "phoenix_driver";
    public final static String phoenix_url = "phoenix_url";

    public final static String redis_url = "redis_url";
    public final static String redis_port = "redis_port";

    public final static String clickhouse_driver = "clickhouse_driver";
    public final static String clickhouse_url = "clickhouse_url";
    public final static String clickhouse_user = "clickhouse_user";
    public final static String clickhouse_password = "clickhouse_password";

}
