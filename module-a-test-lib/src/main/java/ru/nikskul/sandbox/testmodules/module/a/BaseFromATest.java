package ru.nikskul.sandbox.testmodules.module.a;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BaseFromATest {

  @BeforeEach
  public void setUp() {
    System.out.println("Some base logic here");
  }

  @Test
  public void baseTest() {
    System.out.println("Test from A!");
  }
}
