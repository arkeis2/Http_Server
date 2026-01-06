
public class DefaultHandler implements Handler {
      // path unkown
      public HttpResponse handle(HttpRequest request) {
        return HttpResponse.NotFound();
    }
}
