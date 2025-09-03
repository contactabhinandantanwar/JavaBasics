import java.util.Scanner;


public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age : ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Please enter your name : ");
        String name = sc.nextLine();

        System.out.print("Please enter your GPA : ");
        double gpa = sc.nextDouble();

        System.out.print("Are you attending Codeez..?? (true/false) : ");
        boolean answer = sc.nextBoolean();

        System.out.println("Hello " + name);
        System.out.println("Your age is : " + age);
        System.out.println("Your GPA is : " + gpa);

        if(answer)
            System.out.println("Good..!!! Your are on right path");
        else
            System.out.println("You should attend Codeez...!!!");

        sc.close();
    }
}
