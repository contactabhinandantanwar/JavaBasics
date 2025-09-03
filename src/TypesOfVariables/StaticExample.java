package TypesOfVariables;

class NewStudent {
    // Static variable (shared by all objects)
    static String schoolName = "ABC School";
    String name;

    public void display() {
        System.out.println("Name: " + name + ", School: " + schoolName);
    }
}

public class StaticExample {
    public static void main(String[] args) {
        NewStudent s1 = new NewStudent();
        s1.name = "Alice";

        NewStudent s2 = new NewStudent();
        s2.name = "Bob";

        s1.display();
        s2.display();

        // Changing static variable
        NewStudent.schoolName = "XYZ School";
        s1.display();
        s2.display();
    }
}

