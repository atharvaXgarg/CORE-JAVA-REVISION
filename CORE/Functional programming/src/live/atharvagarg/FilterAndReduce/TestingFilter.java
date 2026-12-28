package live.atharvagarg.FilterAndReduce;

import java.util.List;
import java.util.function.Consumer;

public class TestingFilter {
    static void main() {
        List<String> fruits=List.of("apple","mango","banana","cherry","date","orange");
        System.out.println(fruits.size());
        // normal method
        System.out.println("printing fruits normally");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        System.out.println("printing fruits using Streams");
        fruits.stream().forEach(new  Consumer<String>() {// functional interface
            @Override
            public void accept(String fruit) {
                System.out.println(fruit);
            }// anonymous class object
            // apan ne ye kiya ki interface Consumer ka object bana kr uski method ko wahi implement kr diya
        });
        // this is same as
        System.out.println("this is same as above method");
        // use of Lambda
        fruits.stream().forEach(fruit->System.out.println(fruit));
        // using filter
        System.out.println("use of filter");
        fruits.stream().filter(fruit-> fruit.endsWith("e")).forEach(fruit->System.out.println(fruit));

    }
}
