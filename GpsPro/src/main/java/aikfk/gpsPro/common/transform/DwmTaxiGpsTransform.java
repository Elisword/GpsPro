package aikfk.gpsPro.common.transform;

import aikfk.gpsPro.common.entity.DimDateInfoPOJO;
import aikfk.gpsPro.common.entity.TaxiGpsInfoPOJO;
import aikfk.gpsPro.common.entity.TaxiGpsInfoWidePOJO;

public class DwmTaxiGpsTransform {
    public static void taxiGpsPojo2Wide(TaxiGpsInfoWidePOJO taxiGpsInfoWidePOJO, TaxiGpsInfoPOJO value) {
        taxiGpsInfoWidePOJO.setTaxi_id(value.getTaxi_id());
        taxiGpsInfoWidePOJO.setTaxi_id(value.getGps_dataTime());
        taxiGpsInfoWidePOJO.setTaxi_id(value.getGps_latitude());
        taxiGpsInfoWidePOJO.setTaxi_id(value.getGps_longtitude());
        taxiGpsInfoWidePOJO.setTaxi_id(value.getTaxi_speed());
        taxiGpsInfoWidePOJO.setTaxi_id(value.getTaxi_direction());
        taxiGpsInfoWidePOJO.setTaxi_id(value.getTaxi_status());
        taxiGpsInfoWidePOJO.setTaxi_id(value.getPartition_day());
        taxiGpsInfoWidePOJO.setTaxi_id(value.getTs());
    }

    public static void setTaxiGpsPojoWide(TaxiGpsInfoWidePOJO taxiGpsInfoWidePOJO, DimDateInfoPOJO dimDateInfoPOJO){
        taxiGpsInfoWidePOJO.setGps_date_key(dimDateInfoPOJO.getGps_date_key());
        taxiGpsInfoWidePOJO.setGps_day(dimDateInfoPOJO.getGps_day());
        taxiGpsInfoWidePOJO.setGps_month(dimDateInfoPOJO.getGps_month());
        taxiGpsInfoWidePOJO.setGps_year(dimDateInfoPOJO.getGps_year());

    }
}
