package zzy.example;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RequestController {
  @RequestMapping("/request") //请求映射，指定 URL 路径
  public String request(HttpServletRequest request) {
    //Request method
    String method = request.getMethod();
    System.out.println("Request Method: " + method);
    //Request URL
    String path = request.getRequestURL().toString();
    System.out.println("Request Path: " + path);
    //Request URI
    String uri = request.getRequestURI();
    System.out.println("Request URI: " + uri);
    //Request protocol
    String protocol = request.getProtocol();
    System.out.println("Request Protocol: " + protocol);
    //Request parameter
    String name = request.getParameter("name");
    String major = request.getParameter("major");
    String minor = request.getParameter("minor");
    System.out.println("Request Parameter: " + name + "/" + major + "/" + minor);
    //Request header - Accept
    String accept = request.getHeader("accept");
    System.out.println("Request Accept: " + accept);
    //Request QueryString
    String queryString = request.getQueryString();
    System.out.println("Request QueryString: " + queryString);
    return "Request processed";
  }
}
