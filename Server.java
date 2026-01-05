/* First iteration of a simple Java server that listens on a specified port and responds with "Hello, World!" to any incoming HTTP GET request. */

import java.io.*;
import java.net.*;
import java.nio.charset.*;
import java.util.*;

public class Server {
  private ServerSocket socket;
  private int port;
  private HttpRequest request;

  // private Set<String> methodSet = {"GET"};

  public int getPort() {
    return this.port;
  }

  private ServerSocket openSocket(int portNumber) throws IOException, IllegalArgumentException {
    return new ServerSocket(portNumber);
  }

  public void listen() throws IOException, ProtocolException {
    Socket socketCo = this.socket.accept();
    // fill in request fields
    BufferedReader in = new BufferedReader(new InputStreamReader(socketCo.getInputStream()));
    HttpRequest request = new HttpRequest();
    parseRequest(in, request);

    HttpResponse response = createResponse(socketCo);
    writeResponse(socketCo, response);
    socketCo.close();
    in.close();
  }

  void writeResponse(Socket client, HttpResponse response) throws IOException {
    // write response to client from HttpResponse object
    //
    // setup
    OutputStream out = client.getOutputStream();
    // write status line
    int statusCode = response.getStatusCode();
    String statusLine = "HTTP/1.1 " + statusCode + " " + HttpResponse.statusString.get(statusCode) + "\r\n";
    out.write(statusLine.getBytes(StandardCharsets.UTF_8)); 
    
    for (var entry: response.getHeaders().entrySet()) {
      String header = entry.getKey() + ": " + entry.getValue() + "\r\n";
      out.write(header.getBytes(StandardCharsets.UTF_8));
    }
    out.write("\r\n".getBytes(StandardCharsets.UTF_8)); // End of headers

   out.write(response.body);
   out.flush();
   out.close();
  } 


  private HttpResponse createResponse(Socket socketCo) throws IOException {
    // create response to be sent
    HttpResponse response = new HttpResponse();
    // headers += "HTTP/1.1 200 OK\n";
    response.setStatusCode(200);
    response.setHeader("Content-Type", "text/plain");

    response.setReason("OK\n");
    
    // setting body
    String body = "Hello, World!\n";
    byte[] bodyBytes = body.getBytes(StandardCharsets.UTF_8);
    // setting content-lenght header
    response.setHeader("Content-Length", Integer.toString(bodyBytes.length));
    // headers += "\r\n"; // End of headers
    response.setBody(bodyBytes);
    return response;

  }

  public void  parseRequest(BufferedReader in, HttpRequest request) throws IOException, ProtocolException {
    String inputLine;
    while ((inputLine = in.readLine()) != null) {
      if (inputLine.isEmpty()) {
        break;
      }
      if(!request.firstLineRead){
        parseFirstLine(inputLine, request);
      }
      else {
        parseLine(inputLine, request);
      }
    }
  }

  private void parseFirstLine(String inputLine, HttpRequest request) throws ProtocolException{
    // this line contains method, path and version
    // method is the first word
    String[] lineSplit = inputLine.split(" ");
    if (lineSplit.length != 3) {
      // request not well formed
      throw new ProtocolException();
    }
    String method = lineSplit[0];
    request.setMethod(method);

    String[] pathAndOptions = lineSplit[1].split("\\?");
    request.setPath(pathAndOptions[0]);
    if (pathAndOptions.length > 1) {
      String[] options = pathAndOptions[1].split("\\&");
    
      for (int i = 0; i < options.length; i ++) {
        String[] option = options[i].split("=");
        if (option.length == 1) {
      System.err.println("'=' expected");
          throw new ProtocolException();
        }
        request.setParam(option[0], option[1]);
      }
    }

    String template = "HTTP";
    int httpIndex = inputLine.indexOf(template);
    if (httpIndex == -1) {
      System.err.println("HTTP not found in first line");
      throw new ProtocolException();
    }
    request.setVersion(inputLine.substring(httpIndex + template.length()));
    request.firstLineRead = true;
  }

  private void parseLine(String inputLine, HttpRequest request) throws ProtocolException {
      
    // index of first ':'
    int splitIndex = inputLine.indexOf(":");

    if (splitIndex == -1) {
      System.err.println(" ':' expected");
      throw new ProtocolException();
    }
    request.setHeader(inputLine.substring(0, splitIndex).trim().toLowerCase(), inputLine.substring(splitIndex + 2).trim().toLowerCase());
  }


  public void close() throws IOException{
    this.socket.close();
  }

  public Server(int portNumber) throws IOException, IllegalArgumentException {
    this.port = portNumber;
    this.socket = openSocket(portNumber);
  }

}

