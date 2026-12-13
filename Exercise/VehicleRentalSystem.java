import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VehicleRentalSystem {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        List<Vehicle> rentedVehicles = new ArrayList<>();

        int choice;

        do {
            System.out.println("\nVehicle Rental System");
            System.out.println("1. Rent a Car");
            System.out.println("2. Rent a Bike");
            System.out.println("3. Rent a Truck");
            System.out.println("4. View Rented Vehicles");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Car Model: ");
                    String model = input.nextLine();
                    System.out.print("Enter Rental Days: ");
                    int days = input.nextInt();

                    Vehicle car = new Car(model, days);
                    rentedVehicles.add(car);
                    System.out.println("\nRental Details:");
                    car.displayDetails();
                    break;

                case 2:
                    System.out.print("Enter Bike Brand: ");
                    String brand = input.nextLine();
                    System.out.print("Enter Rental Hours: ");
                    int hours = input.nextInt();

                    Vehicle bike = new Bike(brand, hours);
                    rentedVehicles.add(bike);
                    System.out.println("\nRental Details:");
                    bike.displayDetails();
                    break;

                case 3:
                    System.out.print("Enter Truck Type: ");
                    String type = input.nextLine();
                    System.out.print("Enter Rental Weeks: ");
                    int weeks = input.nextInt();

                    Vehicle truck = new Truck(type, weeks);
                    rentedVehicles.add(truck);
                    System.out.println("\nRental Details:");
                    truck.displayDetails();
                    break;

                case 4:
                    System.out.println("\n----------Rented Vehicles:----------");
                    if (rentedVehicles.isEmpty()) {
                        System.out.println("No vehicles rented yet.");
                    }
                    for (Vehicle v : rentedVehicles) {
                        v.displayDetails();
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using the Vehicle Rental System!");
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
            }

        } while (choice != 5);

        input.close();
    }
}
