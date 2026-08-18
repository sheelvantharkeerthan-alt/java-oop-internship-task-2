class Student {
    String name;
    int age;

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class ClassesExample {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "Keerthan";
        student.age = 21;

        student.displayDetails();
    }
}
