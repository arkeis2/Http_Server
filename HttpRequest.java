import java.util.*;
import java.io.*;
import java.net.*;

public class HttpRequest {
  private String method; // GET...
  private String path;
  private String version;
  private Map<String, String> headers;
  private Map<String, String> parameters;
  public boolean firstLineRead;

  public void setMethod(String method) {
    this.method = method;
  }
  public void setPath(String path) {
    this.path = path;
  }

  public String getPath() {
    return this.path;
  }


  public void setVersion(String version) {
    this.version = version;
  }
  public void setHeader(String key, String val) {
    this.headers.put(key, val);
  }

  public void setParam(String key, String val) {
    this.parameters.put(key, val);
  }

  public void print() {
    System.out.println("method : " + this.method);
    System.out.println("version : " + this.version);
    System.out.println("path : " + this.path);
    System.out.println(this.parameters);
    System.out.println(this.headers);
  }

  public HttpRequest() {
    // As the request is read line by line, it will be easier to use getters
    headers = new HashMap<String, String>();
    parameters = new HashMap<String, String>();
    firstLineRead = false;
  }
}
