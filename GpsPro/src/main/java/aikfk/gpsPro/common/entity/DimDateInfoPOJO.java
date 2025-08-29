package aikfk.gpsPro.common.entity;

public class DimDateInfoPOJO {
    private String gps_date_key;
    private String gps_year;
    private String gps_year_ch;
    private String gps_month;
    private String gps_month_ch;
    private String gps_day;
    private String gps_day_ch;

    public String getGps_date_key() {
        return gps_date_key;
    }

    public void setGps_date_key(String gps_date_key) {
        this.gps_date_key = gps_date_key;
    }

    public String getGps_year() {
        return gps_year;
    }

    public void setGps_year(String gps_year) {
        this.gps_year = gps_year;
    }

    public String getGps_year_ch() {
        return gps_year_ch;
    }

    public void setGps_year_ch(String gps_year_ch) {
        this.gps_year_ch = gps_year_ch;
    }

    public String getGps_month() {
        return gps_month;
    }

    public void setGps_month(String gps_month) {
        this.gps_month = gps_month;
    }

    public String getGps_month_ch() {
        return gps_month_ch;
    }

    public void setGps_month_ch(String gps_month_ch) {
        this.gps_month_ch = gps_month_ch;
    }

    public String getGps_day() {
        return gps_day;
    }

    public void setGps_day(String gps_day) {
        this.gps_day = gps_day;
    }

    public String getGps_day_ch() {
        return gps_day_ch;
    }

    public void setGps_day_ch(String gps_day_ch) {
        this.gps_day_ch = gps_day_ch;
    }

    public DimDateInfoPOJO(String gps_date_key, String gps_year, String gps_year_ch, String gps_month, String gps_month_ch, String gps_day, String gps_day_ch) {
        this.gps_date_key = gps_date_key;
        this.gps_year = gps_year;
        this.gps_year_ch = gps_year_ch;
        this.gps_month = gps_month;
        this.gps_month_ch = gps_month_ch;
        this.gps_day = gps_day;
        this.gps_day_ch = gps_day_ch;
    }

    public DimDateInfoPOJO() {
    }

    @Override
    public String toString() {
        return "DimDateInfoPOJO{" +
                "gps_date_key='" + gps_date_key + '\'' +
                ", gps_year='" + gps_year + '\'' +
                ", gps_year_ch='" + gps_year_ch + '\'' +
                ", gps_month='" + gps_month + '\'' +
                ", gps_month_ch='" + gps_month_ch + '\'' +
                ", gps_day='" + gps_day + '\'' +
                ", gps_day_ch='" + gps_day_ch + '\'' +
                '}';
    }
}
