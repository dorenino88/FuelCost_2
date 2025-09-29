import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        double gasTankVolume = 0;
        double fuelEfficiency = 0;
        double gasPrice = 0;
        String trash = "";
        boolean done = false;
        double driveCost = 0;
        double driveDistance = 0;

        do {
            System.out.print("Please enter number of gallons of gas in the tank: ");
            if (in.hasNextDouble()) {
                gasTankVolume = in.nextDouble();

                do {
                    System.out.print("Please enter the fuel efficiency in miles per gallon: ");
                    if (in.hasNextDouble()) {
                        fuelEfficiency = in.nextDouble();

                        do {
                            System.out.print("Please enter the price of gas per gallon: ");
                            if (in.hasNextDouble()) {
                                gasPrice = in.nextDouble();
                                done = true;
                                driveCost = (100 / fuelEfficiency) * gasPrice;
                                driveDistance = fuelEfficiency * gasTankVolume;
                                System.out.println("The cost to drive 100 miles is: " + driveCost);
                                System.out.println("The car can go " + driveDistance + " miles with a full tank of gas.");
                            } else {
                                trash = in.nextLine();
                                System.out.println("You entered an invalid value. Please try again!");
                            }
                        }
                        while (!done);
                    } else {
                        trash = in.nextLine();
                        System.out.println("You entered an invalid value. Please try again!");
                    }
                }
                while (!done);
            } else {
                trash = in.nextLine();
                System.out.println("You entered an invalid value. Please try again!");
            }
        }
        while (!done);
    }
}