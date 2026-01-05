import java.util.*;
import java.io.*;
import java.net.*;

public class HttpResponse {
  private int statusCode; // GET...
  private String reason;
  private Map<String, String> headers;
  public byte[] body;

  public static final HashMap<Integer, String> statusString;
  static {
    statusString = new HashMap<Integer, String>();
    statusString.put(404, "Not Found");
    statusString.put(200, "OK");
    statusString.put(405, "Method Not Allowed");
  }


  public void setHeader(String key, String val) {
    this.headers.put(key, val);
  }

  public void setReason(String reason) {
    this.reason = reason;
  }

  public void setBody(byte[] body) {
    this.body = body;
  }

  public String getReason() {
    return this.reason;
  }

  public void setStatusCode(int statusCode) {
    this.statusCode = statusCode;
  }

  public int getStatusCode() {
    return statusCode;
  }

  public Map<String, String> getHeaders() {
    return headers;
  }

  public HttpResponse() {
    // As the request is read line by line, it will be easier to use getters
    headers = new HashMap<String, String>();
  }
}
