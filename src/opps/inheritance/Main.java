package opps.inheritance;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SportsCar car1 = new SportsCar("Bmw e36",160,90000);
        Truck truck1 = new Truck("Toyota",90,70000);

        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("1. View Sports Car");
            System.out.println("2. View Truck");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            if (choice == 1){
                System.out.println("Vehicle: "+car1.getModel());
                System.out.println("Speed: "+car1.getSpeed());
                System.out.println("Price: "+car1.getPrice());
            } else if (choice == 2) {
                System.out.println("Vehicle: "+truck1.getModel());
                System.out.println("Speed: "+truck1.getSpeed());
                System.out.println("Price: "+truck1.getPrice());

            } else if (choice == 3) {
                running = false;
            }

        }
    }
}
