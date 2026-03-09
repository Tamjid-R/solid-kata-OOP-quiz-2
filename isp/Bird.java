package com.codurance.isp;

/**
 * ISP – Bird implements only Flyable and Runnable.
 * No empty bark() stub needed.
 */
public class Bird implements Flyable, Runnable {

    @Override
    public void fly() {
        System.out.print("Bird is flying");
    }

    @Override
    public void run() {
        System.out.print("Bird is running");
    }
}
