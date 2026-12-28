package live.atharvagarg.FilterAndReduce;
import java.util.List;
import java.util.function.BinaryOperator;
public class TestingReduce {
    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> list2 = List.of();
        int res=list.stream().reduce(0, new BinaryOperator<Integer>() {
            @Override
            public Integer apply(Integer integer, Integer integer2) {
                return integer + integer2;
            }
        });
        Integer v=list.stream().reduce(0, (a, b) -> a + b);
        Integer c=list2.stream().reduce(0, (a, b) -> a + b);

        System.out.println(v);
        System.out.println(c);
        System.out.println(res);
    }
}
