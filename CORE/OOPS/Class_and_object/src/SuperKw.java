public class SuperKw {
    int num=1;
}
class c1 extends SuperKw{
    int num=3;
    void  method1()
    {
        int num=5;
        System.out.println(num);// local
        System.out.println(super.num);// parents
        System.out.println(this.num);// instance

    }
}
class TestX{
    public static void main(String[] args) {
        c1 obj=new c1();
        obj.method1();
    }
}
