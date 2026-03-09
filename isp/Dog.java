package com.codurance.isp;

/**
 * ISP – Dog implements only Runnable and Barkable.
 * No empty fly() stub needed.
 */
public class Dog implements Runnable, Barkable {

    @Override
    public void run() {
        System.out.print("Dog is running");
    }

    @Override
    public void bark() {
        System.out.print("Dog is barking");
    }
}
