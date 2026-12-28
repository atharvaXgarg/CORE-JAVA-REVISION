public class AnonymousObject {
    AnonymousObject() {
        System.out.println("Object created");
    }
}
class AnonymousClass1 {
    public static void main(String[] args) {
         new AnonymousObject();
    }
}
