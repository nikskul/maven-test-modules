package ru.nikskul.sandbox.testmodule.module.b;

import org.junit.jupiter.api.Test;
import ru.nikskul.sandbox.testmodules.module.a.BaseFromATest;

public class FromBTest extends BaseFromATest {

  @Test
  public void test() {
    System.out.println("Test from B");
  }

}
