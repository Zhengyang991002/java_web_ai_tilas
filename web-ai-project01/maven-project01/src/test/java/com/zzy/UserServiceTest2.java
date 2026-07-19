package com.zzy;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("UserService Test Class")
public class UserServiceTest2 {
  private UserService userService;
  /**
   * Define a new UserService object before every test
   */
  @BeforeEach
  @DisplayName("Define a new UserService object")
  public void setup() {
    userService = new UserService();
  }

  /**
   * test getAge Method
   */

  @Test
  @DisplayName("Normal ID age test")
  public void normalID() {
    int age = userService.getAge("777777197707121000");
    Assertions.assertEquals(48, age);
  }

  @Test
  @DisplayName("short ID age test")
  public void shortID() {
    Assertions.assertThrows(IllegalArgumentException.class, () -> {
      userService.getAge("777");
    });
  }

  @Test
  @DisplayName("long ID age test")
  public void longID() {
    Assertions.assertThrows(IllegalArgumentException.class, () -> {
      userService.getAge("777777197707121000777777197707121000");
    });
  }

  @Test
  @DisplayName("null ID age test")
  public void nullID() {
    Assertions.assertThrows(IllegalArgumentException.class, () -> {
      userService.getAge(null);
    });
  }

  @Test
  @DisplayName("empty ID age test")
  public void emptyID() {
    Assertions.assertThrows(IllegalArgumentException.class, () -> {
      userService.getAge("");
    });
  }

  /**
   * test getGender method
   */

  @Test
  @DisplayName("normal female ID Gender Test")
  public void testGetGender1() {
    String gender = userService.getGender("717777197707121000");
    Assertions.assertEquals("女", gender);
  }

  @Test
  @DisplayName("normal male ID Gender Test")
  public void testGetGender2() {
    String gender = userService.getGender("717777197707121010");
    Assertions.assertEquals("男", gender);
  }

  @Test
  @DisplayName("short ID gender Test")
  public void testGetGender3() {
    Assertions.assertThrows(IllegalArgumentException.class, () -> {
      userService.getGender("7777");
    });
  }

  @Test
  @DisplayName("long ID gender test")
  public void testGetGender4() {
    Assertions.assertThrows(IllegalArgumentException.class, () -> {
      userService.getGender("717777197707121010717777197707121010");
    });
  }

  @Test
  @DisplayName("null ID gender test")
  public void testGetGender5() {
    Assertions.assertThrows(IllegalArgumentException.class, () -> {
      userService.getGender(null);
    });
  }

  @Test
  @DisplayName("empty ID gender test")
  public void testGetGender6() {
    Assertions.assertThrows(IllegalArgumentException.class, () -> {
      userService.getGender("");
    });
  }




}
