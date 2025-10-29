package com.example.deploment_demo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadDemo {

  private AtomicInteger count = new AtomicInteger(1);

  public static void main(String args[]) {

    ThreadDemo td = new ThreadDemo();
    List<Thread> threadList = new ArrayList<>();

    for (int i = 1; i <= 10; i++) {
      int threadCount = i;
      Thread t = new Thread() {
        public void run() {
          for (int j = 1; j <= 100; j++) {
            td.count.getAndIncrement();
            if (td.count.get() == 100) {
              System.out.println("Thread T" + threadCount + " Count = " + td.count);
              break;
            }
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
