package EnumRelook;

import java.util.Arrays;

public enum Status {
    Running,
    Pending,
    Failed,
    Success
}
class Demo{
    public static void main(String[] args){
        Status[] statuses = Status.values();
        System.out.println(Arrays.toString(statuses));
        Status s=Status.Success;
        System.out.println(s.ordinal());
        // we can use switch with enums
        // enum special kind of java class use for defining constants object
        // we can also define constructor , methods in enum
        System.out.println(s.getClass().getSuperclass());
    }
}
