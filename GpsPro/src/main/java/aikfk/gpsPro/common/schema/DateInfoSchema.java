package aikfk.gpsPro.common.schema;

import java.util.ArrayList;
import java.util.List;

public class DateInfoSchema {
    public static List<String> dateSchema_columnList = new ArrayList<String>();
    static{
        dateSchema_columnList.add("gps_date_key");
        dateSchema_columnList.add("gps_year");
        dateSchema_columnList.add("gps_month");
        dateSchema_columnList.add("gps_day");
    }
}
