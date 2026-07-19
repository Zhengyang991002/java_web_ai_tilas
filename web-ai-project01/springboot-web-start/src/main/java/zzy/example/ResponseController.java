package zzy.example;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ResponseController {
  /**
   *
   * @param response HttpServletResponse 对象用于构建 HTTP 响应
   * @throws IOException 可能抛出 IOException 异常，通常是因为在写入响应体时发生了 I/O 错误
   */
  @RequestMapping("/response") //请求映射，指定 URL 路径
  public void response(HttpServletResponse response) throws IOException {
    //Response status code
    response.setStatus(200); //设置 HTTP 状态码为 200，表示请求成功
    //Response header
    response.setHeader("name", "zzy");
    //Response body
    response.getWriter().write("<h1>Hello, response</h1>");
  }

  /**
   * ResponseEntity by Spring
   */
  @RequestMapping("/responsezzy") //请求映射，指定 URL 路径
  public ResponseEntity<String> responsezzy(){
    return ResponseEntity
        .ok()
        .header("name", "zzy Response")
        .body("<h1>Hello, responseEntity</h1>");
  }

}
