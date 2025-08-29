package aikfk.gpsPro.common.entity;

public class DwsTaxiGpsInfoRangePOJO {
    private String taxi_id;
    private String taxi_range;
    private String taxi_name;
    private long processTime;
    private String gps_date_key;
    private String ts;
    private String partition;

    public DwsTaxiGpsInfoRangePOJO(String taxi_id, String taxi_range,String gps_date_key, String ts) {
        this.taxi_id = taxi_id;
        this.taxi_range = taxi_range;
        this.gps_date_key = gps_date_key;
        this.ts = ts;
    }

    public String getGps_date_key() {
        return gps_date_key;
    }

    public void setGps_date_key(String gps_date_key) {
        this.gps_date_key = gps_date_key;
    }

    public String getTs() {
        return ts;
    }

    public void setTs(String ts) {
        this.ts = ts;
    }

    public String getPartition() {
        return partition;
    }

    public void setPartition(String partition) {
        this.partition = partition;
    }

    public String getTaxi_id() {
        return taxi_id;
    }

    public void setTaxi_id(String taxi_id) {
        this.taxi_id = taxi_id;
    }

    public String getTaxi_range() {
        return taxi_range;
    }

    public void setTaxi_range(String taxi_range) {
        this.taxi_range = taxi_range;
    }

    public String getTaxi_name() {
        return taxi_name;
    }

    public void setTaxi_name(String taxi_name) {
        this.taxi_name = taxi_name;
    }

    public long getProcessTime() {
        return processTime;
    }

    public void setProcessTime(long processTime) {
        this.processTime = processTime;
    }

    public DwsTaxiGpsInfoRangePOJO(String taxi_id, String taxi_range, long processTime) {
        this.taxi_id = taxi_id;
        this.taxi_range = taxi_range;
        this.processTime = processTime;
    }

    public DwsTaxiGpsInfoRangePOJO(String taxi_id , String taxi_range) {
        this.taxi_id = taxi_id;
        this.taxi_range = taxi_range;
    }
}
