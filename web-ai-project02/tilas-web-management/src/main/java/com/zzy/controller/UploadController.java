package com.zzy.controller;

import com.zzy.pojo.Result;
import com.zzy.utils.AliyunOSSOperator;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@Slf4j
public class UploadController {
  @Autowired
  private AliyunOSSOperator aliyunOSSOperator;
  //  /**
  //   * save uploaded file in local server
  //   * @param name
  //   * @param age
  //   * @param file
  //   * @return
  //   * @throws IOException
  //   */
  //  @PostMapping("/upload")
  //  public Result uploadFile(String name, Integer age, MultipartFile file) throws IOException {
  //    log.info("Parameter received: {}, {}, {}", name, age, file);
  //    String originalName = file.getOriginalFilename();
  //    String suffix = originalName.substring(originalName.lastIndexOf("."));
  //    String newFile = UUID.randomUUID().toString() + suffix;
  //    file.transferTo(new File("/Users/zhangzhengyang/Downloads/Image_Test/"+ newFile));
  //    return Result.success();
  //  }
  @PostMapping("/upload")
  public Result upload(MultipartFile file) throws Exception {
    String originalName = file.getOriginalFilename();
    log.info("Uplaoding file: {}", originalName);
    String url = aliyunOSSOperator.upload(file.getBytes(), originalName);
    log.info("upload url: {}",  url);
    return Result.success(url);
  }
}
