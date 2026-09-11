import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name:");
        String name = sc.next();

        System.out.print("Enter your gender:");
        char gender = Character.toUpperCase( sc.next().charAt(0));

        System.out.print("Enter your age:");
        int age = sc.nextInt();

        System.out.print("Enter your number:");
        long MobileNo = sc.nextLong();

        System.out.print("Enter your gpa:");
        double gpa = sc.nextDouble();

        System.out.println();

        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("Gender:"+gender);
        System.out.println("Mobile No:"+MobileNo);
        System.out.println("Gpa:"+gpa);
    }
}