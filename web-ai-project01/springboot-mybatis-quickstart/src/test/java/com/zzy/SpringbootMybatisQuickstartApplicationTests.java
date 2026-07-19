package com.zzy;

import com.zzy.mapper.UserMapper;
import com.zzy.pojo.User;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringbootMybatisQuickstartApplicationTests {
  @Autowired
  private UserMapper userMapper;

  @Test
  public void testFindAll() {
    List<User> users = userMapper.findAll();
    // print line by line
    for (User user : users) {
      System.out.println(user);
    }
  }

  @Test
  public void testDeleteById() {
    Integer result = userMapper.deleteById(5);
    System.out.println("Deleted row: " + result);
  }

  @Test
  public void testInsert() {
    User user = new User(null, "zhouyuan", "1199", "周元", 22);
    Integer result = userMapper.insert(user);
    System.out.println("Inserted row: " + result);
  }

  @Test
  public void testUpdate() {
    User user = new User(1, "xiaoyan", "123456", "萧炎", 36);
    Integer result = userMapper.update(user);
    System.out.println("Updated row: " + result);
  }

  @Test
  public void testSelectByNamePassword() {
    User user = userMapper.selectByUsernamePassword("xiaoyan", "123456");
    System.out.println("Selected user: " + user);
  }
}
