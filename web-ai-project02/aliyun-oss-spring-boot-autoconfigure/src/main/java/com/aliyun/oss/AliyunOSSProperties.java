package com.aliyun.oss;

import java.util.Objects;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "alibabacloud.oss")
public class AliyunOSSProperties {
  private String endpoint;
  private String bucketName;
  private String region;

  public AliyunOSSProperties(String bucketName, String endpoint, String region) {
    this.bucketName = bucketName;
    this.endpoint = endpoint;
    this.region = region;
  }

  public AliyunOSSProperties() {}

  public String getEndpoint() {
    return endpoint;
  }

  public String getRegion() {
    return region;
  }

  public String getBucketName() {
    return bucketName;
  }

  public void setEndpoint(String endpoint) {
    this.endpoint = endpoint;
  }

  public void setBucketName(String bucketName) {
    this.bucketName = bucketName;
  }

  public void setRegion(String region) {
    this.region = region;
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AliyunOSSProperties that = (AliyunOSSProperties) o;
    return Objects.equals(endpoint, that.endpoint) &&
        Objects.equals(bucketName, that.bucketName) &&
        Objects.equals(region, that.region);
  }

  @Override
  public int hashCode() {
    return Objects.hash(endpoint, bucketName, region);
  }

  @Override
  public String toString() {
    return "AliyunOSSProperties{" +
        "endpoint='" + endpoint + '\'' +
        ", bucketName='" + bucketName + '\'' +
        ", region='" + region + '\'' +
        '}';
  }
}
