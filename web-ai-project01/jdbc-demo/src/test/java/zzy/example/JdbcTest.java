package zzy.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class JdbcTest {
  /**
   * Jdbc beginner program
   */
  @Test
  public void testJdbcUpdate() throws Exception {
    // 1. register JDBC driver
    Class.forName("com.mysql.cj.jdbc.Driver");
    // 2. connect to the database
    String url = "jdbc:mysql://localhost:3306/web01";
    String username = "root";
    String password = "zzy991002";
    Connection connection = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;
    try {
      connection = DriverManager.getConnection(url, username, password);
      // 3. prepare statement (use precompiled SQL)
      String sql = "select id,username,password,name,age from user where username = ? and password = ?";
      pstmt = connection.prepareStatement(sql);
      pstmt.setString(1, "daqiao");
      pstmt.setString(2, "123456");
      // 4. execute query
      rs = pstmt.executeQuery();
      List<User> users = new ArrayList<>();
      while (rs.next()) {
        Integer id = rs.getInt("id");
        if (rs.wasNull()) id = null;
        String uname = rs.getString("username");
        String pwd = rs.getString("password");
        String name = rs.getString("name");
        Integer age = rs.getInt("age");
        if (rs.wasNull()) age = null;
        User user = new User(id, uname, pwd, name, age);
        users.add(user);
      }
      // print results to console
      for (User u : users) {
        System.out.println(u);
      }
    } finally {
      // 5. release resources in reverse order of creation
      if (rs != null) {
        try {
          rs.close();
        } catch (Exception ignore) {
        }
      }
      if (pstmt != null) {
        try {
          pstmt.close();
        } catch (Exception ignore) {
        }
      }
      if (connection != null) {
        try {
          connection.close();
        } catch (Exception ignore) {
        }
      }
    }
  }





}

// simple User entity (stand-in for the Lombok-annotated class)
class User {
  private Integer id; // ID
  private String username; // 用户名
  private String password; // 密码
  private String name; // 姓名
  private Integer age; // 年龄

  public User() {}

  public User(Integer id, String username, String password, String name, Integer age) {
    this.id = id;
    this.username = username;
    this.password = password;
    this.name = name;
    this.age = age;
  }

  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }
  public String getUsername() { return username; }
  public void setUsername(String username) { this.username = username; }
  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public Integer getAge() { return age; }
  public void setAge(Integer age) { this.age = age; }

  @Override
  public String toString() {
    return "User{" +
        "id=" + id +
        ", username='" + username + '\'' +
        ", password='" + password + '\'' +
        ", name='" + name + '\'' +
        ", age=" + age +
        '}';
  }
}

