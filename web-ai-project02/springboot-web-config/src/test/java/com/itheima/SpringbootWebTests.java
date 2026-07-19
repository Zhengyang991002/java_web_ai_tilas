package com.itheima;

import cn.hutool.core.io.FileUtil;
import com.itheima.utils.AliyunOSSOperator;
import java.io.File;
import org.apache.tomcat.util.http.fileupload.FileUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringbootWebTests {
  @Autowired
  private AliyunOSSOperator aliyunOSSOperator;

  @Test
  public void upLoadTest() throws Exception {
    File file = new File("/Users/zhangzhengyang/Downloads/Image_Test/1.png");
    String url = aliyunOSSOperator.upload(FileUtil.readBytes(file), file.getName());
    System.out.println("File uploaded to: " + url);
  }

}
