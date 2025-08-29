package aikfk.gpsPro.service;

import javax.websocket.*;
import javax.websocket.server.ServerEndpoint;
import java.util.List;

//http://host:8888/project//websocket/clickhouse
@ServerEndpoint("/websocket/clickhouse")
public class WebSocketServer {

    ClickhouseService clickhouseService = new ClickhouseService();

    public WebSocketServer() {
    }

    @OnOpen
    public void onOpen(Session session, EndpointConfig config) {
        System.out.println("onOpen: " + session.getId());
        System.out.println("连接到服务器");
    }

    @OnMessage
    public void onMessage(String message, Session session) {

        try {
            System.out.println("onMessage: " + message);
            List<String> list = clickhouseService.getClickhouseData();
            for (String s : list) {
                System.out.println(s);
            }

//            System.out.println(list.size());
//            session.getBasicRemote().sendObject(list);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @OnClose
    public void onClose(Session session, CloseReason reason) {
        System.out.println("onClose: " + reason);
    }

    @OnError
    public void onError(Session session, Throwable t) {
        System.out.println("onError: " + t);
    }
}
