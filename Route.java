import java.util.*;

public class Route {
    static Map<String, Handler> routesMap = new HashMap<String, Handler>();
    static final Handler handlerHello = new HandlerHello();
    static final Handler handlerHealth = new HandlerHealth();
    static final Handler defaultHandler = new DefaultHandler();
    static {
      routesMap.put("/", handlerHello);
      routesMap.put("/health", handlerHealth);
    }

    static HttpResponse handle(HttpRequest request) {
        String path = request.getPath();
        Handler handler = routesMap.get(path);
        if (handler != null) {
            return handler.handle(request);
        }

        return defaultHandler.handle(request);
    }
}
