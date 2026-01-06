import java.nio.charset.StandardCharsets;

public class HandlerHealth implements Handler {

    public HttpResponse handle(HttpRequest request) {
       return HttpResponse.OkText("OK"); 
    }
}
