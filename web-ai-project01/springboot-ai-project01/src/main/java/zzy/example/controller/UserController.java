package zzy.example.controller;

import cn.hutool.core.io.IoUtil;
import cn.hutool.core.io.LineHandler;
import com.fasterxml.jackson.annotation.JacksonAnnotationsInside;
import jakarta.annotation.Resource;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import zzy.example.pojo.User;
import zzy.example.service.UserService;
import zzy.example.service.impl.UserServiceImpl;

///**
// * @RestController 告诉 Spring Boot：这个类是一个控制层，专门用来接收前端发来的 HTTP 请求。
// * 并且它带有“自动将返回值转成 JSON 数据”的功能，不需要我们再手动去打包格式。
// */
//@RestController
//public class UserController {
//
//  /**
//   * @RequestMapping("/list") 定义了一个路由网关。
//   * 当浏览器或前端 Vue 访问 <a href="http://localhost:8080/list">...</a> 时，请求就会被直接分发到下面的 list() 方法中。
//   */
//  @RequestMapping("/list")
//  public List<User> list() {
//
//    // ==================== 第一阶段：去硬盘里读取原始文本数据 ====================
//
//    /**
//     * 1. 找到文件的输入流：
//     * 这里借助了 Java 的类加载器（ClassLoader），去项目的 resources 根目录下寻找名为 "user.txt" 的文件。
//     * 把文件以二进制字节流（InputStream）的形式加载到内存里，准备开始读取。
//     */
//    InputStream is = this.getClass().getClassLoader().getResourceAsStream("user.txt");
//
//    /**
//     * 2. 一行一行读出文件内容：
//     * 使用了第三方工具 Hutool 提供的 IoUtil.readLines() 方法。
//     * 它把刚才的字节流，按照指定的【UTF-8 字符集】解码，并一行行读出来，依次塞进我们给它的空 `new ArrayList<>()` 集合里。
//     * 运行完这一行后，lines 变量里装的就像是这样：["1,daqiao,...", "2,xiaoqiao,...", "3,diachan,..."]
//     */
//    ArrayList<String> lines = IoUtil.readLines(is, StandardCharsets.UTF_8, new ArrayList<>());
//
//
//    // ==================== 第二阶段：将文本流切碎并“组装”成 Java 对象集合 ====================
//
//    /**
//     * lines.stream() 开启数据流水线传送带。
//     * .map(...) 工厂加工：传送带上的每一行普通的 String 文本，都要进到这里进行一次华丽的蜕变。
//     */
//    List<User> userList = lines.stream().map(line -> {
//
//      /**
//       * a. 字符串切割：
//       * 比如 line 是 "5,zhaoyun,123,赵云,27,2024-07-16 11:03:28"
//       * 用逗号切开后，parts 数组就变成了：
//       * parts[0]="5", parts[1]="zhaoyun", parts[2]="123", parts[3]="赵云", parts[4]="27", parts[5]="2024-07-16 11:03:28"
//       */
//      String[] parts = line.split(",");
//
//      // b. 纯文本转成对应的 Java 数据类型（把字符串转成数字）
//      Integer id = Integer.parseInt(parts[0]);      // 文本 "5" -> 变成整数 5
//      String username = parts[1];                    // 账号 "zhaoyun"
//      String password = parts[2];                    // 密码 "123"
//      String name = parts[3];                        // 姓名 "赵云"
//      Integer age = Integer.parseInt(parts[4]);     // 文本 "27" -> 变成整数 27
//
//      /**
//       * c. 文本转时间对象：
//       * 先定制一个时间解析模板（必须和文本里 yyyy-MM-dd HH:mm:ss 的格式严丝合缝）。
//       * 然后把 parts[5] 那个时间字符串，完美解析转换成 Java 8 的 LocalDateTime 时间对象。
//       */
//      LocalDateTime updateTime = LocalDateTime.parse(parts[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
//
//      /**
//       * d. 对象实例化：
//       * 调动你在 User 类里通过 Lombok 的 @AllArgsConstructor 生成的全参构造方法。
//       * 把刚刚切碎并转好类型的属性一股脑塞进去，包装成一个真正的 User 实体对象并返回。
//       */
//      return new User(id, username, password, name, age, updateTime);
//
//    }).toList(); // e. 传送带到头了，toList() 把刚才加工好的所有单个 User 对象打包，凝聚成一个漂亮的 List<User> 集合。
//
//
//    // ==================== 第三阶段：打道回府，返回给前端 ====================
//
//    /**
//     * 将组装完毕的 userList 集合直接返回。
//     * 此时，Spring Boot 的 @RestController 会在后台自动把这个 List 转换成前端 Axios 和 Vue
//     * 最喜欢的标准 JSON 数组格式（`[{"id":1,"username":"daqiao"}, ...]`）发送给浏览器。
//     */
//    return userList;
//  }
//}

@RestController
public class UserController {
  // 1. field injection
  //  @Autowired
  //  private UserService userService;

  // 2. constructor injection
  //  private final UserService userService;
  //  //@Autowired //can be omitted if only one constructor exists
  //  public UserController(UserService userService) {
  //    this.userService = userService;
  //  }

  // 3. setter injection
  //  private UserService userService;
  //  @Autowired
  //  public void setUserService(@Qualifier("userServiceImpl") UserService userService) {
  //    this.userService = userService;
  //  }
  @Resource(name = "userServiceImpl2")
  private UserService userService;
  @RequestMapping("/list")
  public List<User> list() {
//    // load and read data from resource
//    InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream("user.txt");
//    // define a ArrayList of lines of data
//    ArrayList<String> lines = new ArrayList<>();
//    // read lines of data into the ArrayList
//    IoUtil.readLines(inputStream, StandardCharsets.UTF_8, lines);
//    List<User> users = new ArrayList<>();
//    for (String line : lines) {
//      String[] split = line.split(",");
//      User user = new User();
//      user.setId(Integer.parseInt(split[0]));
//      user.setUsername(split[1]);
//      user.setPassword(split[2]);
//      user.setName(split[3]);
//      user.setAge(Integer.parseInt(split[4]));
//      user.setUpdateTime(LocalDateTime.parse(split[5], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
//      users.add(user);
//    }
//    return users;
    return userService.findAll();
  }
}