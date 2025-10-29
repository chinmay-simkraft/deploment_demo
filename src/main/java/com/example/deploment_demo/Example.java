package com.example.deploment_demo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Example {

  private AtomicInteger count = new AtomicInteger(0);

  public static void main(String args[]) {

    Example td = new Example();
    List<Thread> threadList = new ArrayList<>();

    for (int i = 1; i <= 10; i++) {
      Thread t = new Thread() {
        public void run() {
          int sharedCount;
          for (int j = 0; j < 100; j++) {
            sharedCount = td.count.get();
            if (sharedCount == 100) {
              System.out
                  .println("\n\nThread:" + Thread.currentThread().getName() + "\nShare Count: " + sharedCount
                      + "\nRes: " + j
                      + "\n\n");
              break;
            }
            td.count.getAndIncrement();
          }
        }
      };

      threadList.add(t);
    }

    for (Thread thread : threadList) {
      thread.start();
    }

  }
}
