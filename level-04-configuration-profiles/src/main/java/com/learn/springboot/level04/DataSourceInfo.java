package com.learn.springboot.level04;

/**
 * A capability whose IMPLEMENTATION depends on the active profile.
 * (Pretend this describes which database the app talks to.)
 */
public interface DataSourceInfo {
    String describe();
}
