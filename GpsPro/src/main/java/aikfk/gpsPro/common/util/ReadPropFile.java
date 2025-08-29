package aikfk.gpsPro.common.util;

import aikfk.gpsPro.common.constant.Conf;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ReadPropFile {
    public static String getProp(String key){
        File file = new File(Conf.pro_flie_path.concat("app.properties"));
        Properties properties = new Properties();
        try {
            properties.load(new FileInputStream(file));
        }catch (Exception e){
            e.printStackTrace();
        }
        return properties.getProperty(key);
    }
    
}
