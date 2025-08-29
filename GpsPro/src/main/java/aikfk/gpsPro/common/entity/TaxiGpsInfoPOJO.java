package aikfk.gpsPro.common.entity;

public class TaxiGpsInfoPOJO {

    private String taxi_id;
    private String gps_dataTime;
    private String gps_longtitude;
    private String gps_latitude;
    private String taxi_speed;
    private String taxi_direction;
    private String taxi_status;
    private String ts;
    private String partition_day;

    public String getTaxi_id() {
        return taxi_id;
    }

    public void setTaxi_id(String taxi_id) {
        this.taxi_id = taxi_id;
    }

    public String getGps_dataTime() {
        return gps_dataTime;
    }

    public void setGps_dataTime(String gps_dataTime) {
        this.gps_dataTime = gps_dataTime;
    }

    public String getGps_longtitude() {
        return gps_longtitude;
    }

    public void setGps_longtitude(String gps_longtitude) {
        this.gps_longtitude = gps_longtitude;
    }

    public String getGps_latitude() {
        return gps_latitude;
    }

    public void setGps_latitude(String gps_latitude) {
        this.gps_latitude = gps_latitude;
    }

    public String getTaxi_speed() {
        return taxi_speed;
    }

    public void setTaxi_speed(String taxi_speed) {
        this.taxi_speed = taxi_speed;
    }

    public String getTaxi_direction() {
        return taxi_direction;
    }

    public void setTaxi_direction(String taxi_direction) {
        this.taxi_direction = taxi_direction;
    }

    public String getTaxi_status() {
        return taxi_status;
    }

    public void setTaxi_status(String taxi_status) {
        this.taxi_status = taxi_status;
    }

    public String getTs() {
        return ts;
    }

    public void setTs(String ts) {
        this.ts = ts;
    }

    public String getPartition_day() {
        return partition_day;
    }

    public void setPartition_day(String partition_day) {
        this.partition_day = partition_day;
    }

    public TaxiGpsInfoPOJO(String taxi_id, String gps_dataTime, String gps_longtitude, String gps_latitude, String taxi_speed, String taxi_direction, String taxi_status, String ts, String partition_day) {
        this.taxi_id = taxi_id;
        this.gps_dataTime = gps_dataTime;
        this.gps_longtitude = gps_longtitude;
        this.gps_latitude = gps_latitude;
        this.taxi_speed = taxi_speed;
        this.taxi_direction = taxi_direction;
        this.taxi_status = taxi_status;
        this.ts = ts;
        this.partition_day = partition_day;
    }

    public TaxiGpsInfoPOJO() {
    }
}
