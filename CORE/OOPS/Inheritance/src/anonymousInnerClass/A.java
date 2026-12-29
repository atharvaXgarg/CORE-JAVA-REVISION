package anonymousInnerClass;

public class A
{
    void  f()
    {
        System.out.println("f()");
    }
}
class B
{
    static void main() {
        A a = new A(){
            void f()
            {
                System.out.println("this is anonymous inner class 😂");
            }
        };
        a.f();
        // already seen in lambda expressions with interfaces
    }
}
