package TypesOfVariables;

class Student {
    // Instance variables
    String name;
    int age;

    public void display() {
        System.out.println("Name: " + name);  // default = null
        System.out.println("Age: " + age);    // default = 0
    }
}

public class InstanceExample {
    public static void main(String[] args) {
        Student s1 = new Student(); // new object
        s1.name = "Alice";
        s1.age = 22;

        Student s2 = new Student(); // another object
        s2.name = "Bob";
        s2.age = 24;

        s1.display();
        s2.display();
    }
}

