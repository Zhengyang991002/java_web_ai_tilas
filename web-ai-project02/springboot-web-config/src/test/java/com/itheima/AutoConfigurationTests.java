package com.itheima;

import com.example.HeaderConfig;
import com.example.HeaderGenerator;
import com.example.HeaderParser;
import com.example.TokenParser;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootTest
public class AutoConfigurationTests {
  @Autowired
  private ApplicationContext applicationContext;
  @Autowired
  private HeaderGenerator headerGenerator;
  @Autowired
  private HeaderParser headerParser;

  //  @Test
  //  public void TokenParserTest() throws Exception{
  //    System.out.println(applicationContext.getBean(TokenParser.class));
  //  }

  @Test
  public void HeaderParserTest() throws Exception{
    System.out.println(applicationContext.getBean(HeaderParser.class));
    headerParser.parse();
  }

  @Test
  public void HeaderGeneratorTest() throws Exception{
    System.out.println(applicationContext.getBean(HeaderGenerator.class));
  }




}
