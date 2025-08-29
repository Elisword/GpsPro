package aikfk.gpsPro.common.transform;

import aikfk.gpsPro.common.entity.TaxiGpsInfoPOJO;
import org.apache.flink.api.common.functions.FilterFunction;

public class DwdTaxiGpsFilter implements FilterFunction<TaxiGpsInfoPOJO> {
    @Override
    public boolean filter(TaxiGpsInfoPOJO value) throws Exception {
        return !"2".equals(value.getTaxi_status());
    }
}
