package aikfk.gpsPro.common.transform;

import aikfk.gpsPro.common.entity.*;

public class AdsTaxiGpsTransform {
    public static void taxiGpsPojo2Wide(AdsTaxiGpsInfoRangePOJO adsTaxiGpsInfoRangePOJO, DwsTaxiGpsInfoRangePOJO value) {

        adsTaxiGpsInfoRangePOJO.setTaxi_id(value.getTaxi_id());
        adsTaxiGpsInfoRangePOJO.setGps_date_key(value.getGps_date_key());
        adsTaxiGpsInfoRangePOJO.setTaxi_name(value.getTaxi_name());
        adsTaxiGpsInfoRangePOJO.setPartition(value.getPartition());
        adsTaxiGpsInfoRangePOJO.setTaxi_range(value.getTaxi_range());
    }

}
