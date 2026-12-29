public class ForNameMethod {
    static {
        System.out.println("ForNameMethod is used for loading class ");
    }
    {
        System.out.println("this block is called before constructor at the time of object creation");
    }
}
class test1 {
    public static void main(String[] args) throws ClassNotFoundException {
        Class.forName("ForNameMethod");
    }
}
