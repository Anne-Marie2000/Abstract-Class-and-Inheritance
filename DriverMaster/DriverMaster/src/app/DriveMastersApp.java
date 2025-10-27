package app;

import problemdomain.*;
import util.VehicleIO;

import java.util.*;
import java.io.IOException;

public class DriveMastersApp {

    private static final String FILE_PATH = "vehicles.txt";
    private final List<Vehicle> inventory = new ArrayList<Vehicle>();
    private final Scanner sc = new Scanner(System.in);
    private final Random rand = new Random();

    public static void main(String[] args) {
        new DriveMastersApp().run();
    }

    private void run() {
        try {
            inventory.addAll(VehicleIO.load(FILE_PATH));
        } catch (IOException e) {
            System.out.println("Error loading vehicles.txt: " + e.getMessage());
            return;
        }

        int choice = 0;
        while (choice != 5) {
            printMenu();
            System.out.print("\nEnter option: ");
            String line = sc.nextLine().trim();
            try { choice = Integer.parseInt(line); } catch (Exception e) { choice = 0; }
            if (choice == 1) purchase();
            else if (choice == 2) displayByType();
            else if (choice == 3) displayBySubtype();
            else if (choice == 4) randomList();
            else if (choice == 5) saveAndExit();
            else System.out.println("Invalid option.\n");
        }
    }

    private void printMenu() {
        System.out.println("Welcome to DriveMasters");
        System.out.println("Please choose any option below");
        System.out.println("---------------------------------");
        System.out.println("1\tPurchase Vehicle");
        System.out.println("2\tDisplay Vehicles by Type");
        System.out.println("3\tDisplay Vehicles by Subtype");
        System.out.println("4\tProduce a Random List of Vehicles");
        System.out.println("5\tSave & Exit");
    }

    private void purchase() {
        System.out.print("Enter CarId: ");
        String s = sc.nextLine().trim();
        long id;
        try { id = Long.parseLong(s); } catch (Exception e) { System.out.println("Invalid CarID.\n"); return; }

        Vehicle v = findById(id);
        if (v == null) {
            System.out.println("\nNo vehicle with CarID " + id + " found.\n");
            return;
        }
        if (!v.isAvailable()) {
            System.out.println("\nThe vehicle is not available.\n");
            return;
        }
        v.checkout();
        System.out.println("\nThe Vehicle \"" + v.getVehicleType() + " " + v.getSubtype() + "\" has been checked out.\n");
    }

    private Vehicle findById(long id) {
        for (Vehicle v : inventory) if (v.getCarId() == id) return v;
        return null;
    }

    private void displayByType() {
        System.out.print("Enter vehicle type to search for: (Sedan, SUV, Hatchback, Pickup Truck and Hybrid car) ");
        String type = sc.nextLine().trim();
        System.out.println("Matching vehicles:");
        boolean any = false;
        for (Vehicle v : inventory) {
            if (v.getVehicleType().equalsIgnoreCase(type) ||
                (type.equalsIgnoreCase("Hybrid car") && v.getVehicleType().equalsIgnoreCase("Hybrid"))) {
                System.out.println(v.toString());
                System.out.println();
                any = true;
            }
        }
        if (!any) System.out.println("(none)\n");
    }

    private void displayBySubtype() {
        System.out.println("#\tSub Type");
        System.out.println("1\tSedan");
        System.out.println("2\tHatchBack");
        System.out.println("3\tSUV");
        System.out.println("4\tHybrid");
        System.out.println("5\tPickup Truck\n");
        System.out.print("Enter type of vehicle: ");
        String choice = sc.nextLine().trim();

        String filter;
        String typeName;

        if ("1".equals(choice)) {
            typeName = "Sedan";
            System.out.print("Enter a format (L for Large/Spacious trunk, S for Small Trunk, or M for Moderate Trunk): ");
            filter = sc.nextLine().trim().toUpperCase();
        } else if ("2".equals(choice)) {
            typeName = "Hatchback";
            System.out.print("Enter HatchType (S for Standard Liftgate, T for Split Liftgate, P for Power Liftgate): ");
            filter = sc.nextLine().trim().toUpperCase();
        } else if ("3".equals(choice)) {
            typeName = "SUV";
            System.out.print("Enter Drivetrain (AWD for All Wheel Drive, 4WD for Four Wheel Drive): ");
            filter = sc.nextLine().trim().toUpperCase();
        } else if ("4".equals(choice)) {
            typeName = "Hybrid";
            System.out.print("Enter a PowerTrain (E for Series Hybrid , A for Parallel Hybrid, PHEV for Plug-in Hybrid): ");
            filter = sc.nextLine().trim().toUpperCase();
        } else if ("5".equals(choice)) {
            typeName = "Pickup Truck";
            System.out.print("Enter CargoBeds (SB for Short Beds , EB for Extended Beds, DB for Dump Beds): ");
            filter = sc.nextLine().trim().toUpperCase();
        } else {
            System.out.println("Invalid selection.\n");
            return;
        }

        System.out.println("\nMatching Vehicles:");
        boolean any = false;
        for (Vehicle v : inventory) {
            if (!v.getVehicleType().equalsIgnoreCase(typeName)) continue;

            if (v instanceof Sedan) {
                Sedan s = (Sedan) v;
                if (s.toDataLine().endsWith(";" + filter)) { System.out.println(s + "\n"); any = true; }
            } else if (v instanceof Hatchback) {
                Hatchback h = (Hatchback) v;
                if (h.toDataLine().endsWith(";" + filter)) { System.out.println(h + "\n"); any = true; }
            } else if (v instanceof SUV) {
                if (v.getDrivetrain().equalsIgnoreCase(filter)) { System.out.println(v + "\n"); any = true; }
            } else if (v instanceof Hybrid) {
                Hybrid h = (Hybrid) v;
                if (h.toDataLine().contains(";" + filter + ";")) { System.out.println(h + "\n"); any = true; }
            } else if (v instanceof PickupTruck) {
                PickupTruck p = (PickupTruck) v;
                if (p.toDataLine().contains(";" + filter + ";")) { System.out.println(p + "\n"); any = true; }
            }
        }
        if (!any) System.out.println("(none)\n");
    }

    private void randomList() {
        System.out.print("Enter number of vehicles to display: ");
        String s = sc.nextLine().trim();
        int n;
        try { n = Integer.parseInt(s); } catch (Exception e) { System.out.println("Invalid number.\n"); return; }
        if (n <= 0) { System.out.println("Must be > 0.\n"); return; }

        List<Vehicle> copy = new ArrayList<Vehicle>(inventory);
        Collections.shuffle(copy, rand);
        int count = Math.min(n, copy.size());
        System.out.println("\nRandom Vehicles:");
        for (int i = 0; i < count; i++) {
            if (i > 0) System.out.println("----------------------------------");
            System.out.println(copy.get(i).toString());
            System.out.println();
        }
    }

    private void saveAndExit() {
        System.out.print("Saving Vehicles... ");
        try {
            VehicleIO.save(FILE_PATH, inventory);
            System.out.println("Done!\n\nGoodbye!");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

