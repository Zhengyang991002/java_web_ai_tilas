package zzy.example.dao.impl;

import cn.hutool.core.io.IoUtil;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import zzy.example.dao.UserDao;

//@Component
@Repository
public class UserDaoImpl implements UserDao {
    @Override
    public List<String> findAll() {
      InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream("user.txt");
      // define a ArrayList of lines of data
      ArrayList<String> lines = new ArrayList<>();
      // read lines of data into the ArrayList
      IoUtil.readLines(inputStream, StandardCharsets.UTF_8, lines);
      return lines;
    }

}
