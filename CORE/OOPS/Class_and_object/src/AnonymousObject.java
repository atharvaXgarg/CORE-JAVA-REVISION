public class AnonymousObject {
    static int count;
    static {
        count = 0;
    }
    AnonymousObject() {
        count++;
        System.out.println("Object created");
    }
    void method1(){
        System.out.println("method1");
    }
    void method2(AnonymousObject anonymousObject){
        System.out.println("method2");
    }
}
class AnonymousClass1 {
    public static void main(String[] args) {
         new AnonymousObject();
         new AnonymousObject().method1();
         new AnonymousObject().method2(new AnonymousObject());
         System.out.println(AnonymousObject.count);


    }
}
