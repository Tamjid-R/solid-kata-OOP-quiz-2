package com.codurance.isp;

/**
 * ISP – Interface Segregation Principle
 *
 * VIOLATION: The original Animal interface forced all implementors to
 *            declare fly(), run(), AND bark().
 *            Dog had to provide an empty fly() body.
 *            Bird had to provide an empty bark() body.
 *            Classes were coupled to methods they did not need.
 *
 * AFTER: Animal is a minimal marker interface.  Capabilities that only
 *        some animals share are segregated into Flyable, Runnable, and
 *        Barkable so each class implements only what it actually does.
 */
public interface Animal {
    // Common animal identity – extended by capability interfaces below
}
