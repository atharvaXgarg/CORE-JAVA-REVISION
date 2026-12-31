package live.atharvagarg.lambda;

import java.util.ArrayList;

///
/// there are 3 types of interfaces:
/// 1. Normal (more than one abstract method)
/// 2. Functional interfaces(SAM single abstract method) (exactly one abstract method) can be used with lambda expressions
/// 3. Marker interface (No methods used for markings)

@FunctionalInterface
interface  A{
    void show();
}

public class TestingLambda {
    static void main() {
      A obj=()->{
          System.out.println("hello");
          System.out.println("hello ji");// for single line we can omit curly braaces
      };
      obj.show();
    }
}
