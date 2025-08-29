package aikfk.gpsPro.common.util;

import aikfk.gpsPro.common.constant.Conf;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ReadSQLFile {
    public static List<String> getSql(String sqlFile) throws Exception {
        sqlFile = Conf.sql_flie_path + sqlFile;
        List<String> sqlList = new ArrayList<String>();
        try{
            InputStream sqlFileIn = new FileInputStream(sqlFile);
            StringBuffer sqlSb = new StringBuffer();
            byte[] buff = new byte[1024];
            int bytesRead = 0;
            while ((bytesRead = sqlFileIn.read(buff)) != -1) {
                sqlSb.append(new String(buff, 0, bytesRead));
            }
            String[] sqlArr = sqlSb.toString()
                    .split("(;\\s*\\r\\n)|(;\\s*\\n)");
            for (int i = 0; i < sqlArr.length; i++) {
                String sql = sqlArr[i].replaceAll("--.*","").trim();
                if (!sql.equals("")) {
                    sqlList.add(sql);
                }
            }
            return sqlList;
        }catch (Exception ex){
            throw new Exception(ex.getMessage());
        }
    }
}
