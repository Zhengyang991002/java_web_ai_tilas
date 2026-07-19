package com.zzy;


import org.junit.jupiter.api.Test;

public class ThreadLocalTest {

  @Test
  public void test() {
    ThreadLocal<String> threadLocal = new ThreadLocal<>();
    threadLocal.set("This is the main line");
    new Thread( new Runnable() {
      @Override
      public void run() {
        System.out.println(Thread.currentThread().getName() + ": " + threadLocal.get());
      }
    }).start();
    System.out.println(Thread.currentThread().getName() + ": " + threadLocal.get());
    threadLocal.remove();
    System.out.println(Thread.currentThread().getName() + ": " + threadLocal.get());
  }
}
