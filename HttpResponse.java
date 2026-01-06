import java.util.*;
import java.nio.charset.*;
import java.io.*;
import java.net.*;

public class HttpResponse {
  private int statusCode; // GET...
  private String reason;
  private Map<String, String> headers;
  private byte[] body;

  public static final HashMap<Integer, String> statusString;
  static {
    statusString = new HashMap<Integer, String>();
    statusString.put(404, "Not Found");
    statusString.put(200, "OK");
    statusString.put(405, "Method Not Allowed");
  }

  public String getReason() {
    return statusString.get(statusCode);
  }

  public int getStatusCode() {
    return statusCode;
  }

  public byte[] getBody() {
    return body;
  }

  public Map<String, String> getHeaders() {
    return headers;
  }

  static HttpResponse NotFound() {
    HttpResponse response = new HttpResponse();
    response.statusCode = 404;
    response.reason = statusString.get(404);
    String body = "Not Found";
    response.body = body.getBytes(StandardCharsets.UTF_8);
    response.headers.put("Content-Length", Integer.toString(response.body.length));
    return response;
  }

  static HttpResponse OkText(String text) {
    HttpResponse response = new HttpResponse();
    response.statusCode = 200;
    response.reason = statusString.get(200);
    response.body = text.getBytes(StandardCharsets.UTF_8);
    response.headers.put("Content-Length", Integer.toString(response.body.length));
    return response;
  }

  static HttpResponse MethodNotAllowed() {
    HttpResponse response = new HttpResponse();
    response.statusCode = 405;
    response.reason = statusString.get(405);
    String body = "Method Not Allowed";
    response.body = body.getBytes(StandardCharsets.UTF_8);
    response.headers.put("Content-Length", Integer.toString(response.body.length));
    return response;
  }

  public HttpResponse() {
    // As the request is read line by line, it will be easier to use getters
    headers = new HashMap<String, String>();
    headers.put("Content-Type",  "text/plain; charset=UTF-8");
    String body = "";
    this.body = body.getBytes(StandardCharsets.UTF_8);
    headers.put("Content-Length", Integer.toString(this.body.length));
  }
}
