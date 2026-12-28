class Student{
    int id;
    String name;
    int age;

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
public class ObjectArray {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.id = 1;
        s1.name="Raj";
        s1.age=18;
        Student s2 = new Student();
        s2.id = 2;
        s2.name="Raja";
        s2.age=19;
        Student s3 = new Student();
        s3.id = 3;
        s3.name="Rajesh";
        s3.age=20;
        Student[] students = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;
        for (Student student : students) {
            System.out.println(student);
        }

    }
}
