import java.nio.charset.StandardCharsets;

public class HandlerHello implements Handler {

    public HttpResponse handle(HttpRequest request) {
      return HttpResponse.OkText("Hello World!\n");
    }
}
