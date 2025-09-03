package TypesOfVariables;

public class LocalExample {
    public void show() {
        int age = 25; // Local variable
        String name = "Abhinandan";
        System.out.println("Age: " + age);
        System.out.println("Your Name is : " + name);
    }

    public static void main(String[] args) {
        LocalExample obj = new LocalExample();
        obj.show();
    }
}

