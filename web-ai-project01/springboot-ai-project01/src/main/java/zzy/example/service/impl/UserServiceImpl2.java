package zzy.example.service.impl;

import java.util.ArrayList;
import java.util.List;
import jdk.jfr.Percentage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import zzy.example.dao.UserDao;
import zzy.example.pojo.User;
import zzy.example.service.UserService;


//@Component
//@Primary
@Service
public class UserServiceImpl2 implements UserService {
  @Autowired
  private UserDao userDao;
  @Override
  public List<User> findAll() {
    List<String> lines = userDao.findAll();
    List<User> users = new ArrayList<>();
    for (String line : lines) {
      String[] fields = line.split(",");
      User user = new User();
      user.setId(Integer.parseInt(fields[0]) + 200);
      user.setUsername(fields[1]);
      user.setPassword(fields[2]);
      user.setName(fields[3]);
      user.setAge(Integer.parseInt(fields[4]));
      user.setUpdateTime(java.time.LocalDateTime.parse(fields[5], java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
      users.add(user);
    }
    return users;}
  }
