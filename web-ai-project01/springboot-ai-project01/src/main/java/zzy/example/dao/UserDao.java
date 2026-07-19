package zzy.example.dao;

import java.util.List;
import org.springframework.stereotype.Component;

public interface UserDao {
  public List<String> findAll();
}
