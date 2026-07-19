package com.zzy;

import java.security.MessageDigest;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Value;

/**
 * test class
 */
@DisplayName("UserServiceTest")
public class UserServiceTest {
  //  @BeforeAll
  //  public static void  setup() {
  //    System.out.println("Setup UserServiceTest");
  //  }
  //  @BeforeEach
  //  public void beforeEach() {
  //    System.out.println("BeforeEach UserServiceTest");
  //  }
  //  @AfterEach
  //  public void afterEach() {
  //    System.out.println("AfterEach UserServiceTest");
  //  }
  //  @AfterAll
  //  public static void tearDown() {
  //    System.out.println("TearDown UserServiceTest");
  //  }
  @DisplayName("Age Test")
  @Test
  public void testGetAge() {
    UserService userService = new UserService();
    int age = userService.getAge("777777197707121000");
    System.out.println(age);
  }
  @DisplayName("Gender Test")
  @Test
  public void testGetGender() {
    UserService userService = new UserService();
    String gender = userService.getGender("777777197707121000");
    System.out.println(gender);
  }
  @DisplayName("Gender Test Assertion")
  @Test
  public void testGetGenderAssertion() {
    UserService userService = new UserService();
    String gender = userService.getGender("777777197707121000");
    Assertions.assertEquals("女", gender, "incorrect logic!");
  }
  @DisplayName("Gender Test Exception Assertion")
  @Test
  public void testGetGenderAssertion2() {
    UserService userService = new UserService();
    Assertions.assertThrows(IllegalArgumentException.class,  () -> {
      userService.getGender(null);
    }, "incorrect exception!");
  }

  @DisplayName("parametrized gender test")
  @ParameterizedTest
  @ValueSource(strings = {"777777197707121000", "777777197707121020", "777777197707121040"})
  public void testGetGenderAssertionParametrized(String param) {
    UserService userService = new UserService();
    String gender = userService.getGender(param);
    Assertions.assertEquals("女", gender,  "incorrect logic!");
  }



}
