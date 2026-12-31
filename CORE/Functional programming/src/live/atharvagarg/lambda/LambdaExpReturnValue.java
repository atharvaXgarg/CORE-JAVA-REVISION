package live.atharvagarg.lambda;
interface B{
    int add(int a,int b);
}
interface  c{
    String greet(String name);
}

public class LambdaExpReturnValue {
    public static void main(String[] args) {
        B b=(i,j)-> i+j;
        System.out.println(b.add(3,4));
        c c=(name)->"Hello "+name;// for single value don't write return
        System.out.println(c.greet("World"));


    }

}
