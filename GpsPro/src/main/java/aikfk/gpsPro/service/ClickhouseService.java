package aikfk.gpsPro.service;

import aikfk.gpsPro.common.util.ClickhouseUtil;
import com.alibaba.fastjson.JSONObject;

import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.xml.ws.Endpoint;
import java.util.ArrayList;
import java.util.List;

@WebService
public class ClickhouseService {
    @WebMethod
    public List<String> getClickhouseData() {
        String sql = "select Hour,VisitDate from visits";
        List<String> resultList = new ArrayList<String>();
        try{
            List<JSONObject> ckList = ClickhouseUtil.queryList(sql, JSONObject.class);
            for (JSONObject jsonObject : ckList) {
                String jsonstr = jsonObject.toJSONString();
                resultList.add(jsonstr);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return resultList;
    }

    public static void main(String[] args) throws Exception {
        String address = "http://localhost:9999/ws/WebService?wsdl";
        Endpoint.publish(address, new ClickhouseService());
    }
}
