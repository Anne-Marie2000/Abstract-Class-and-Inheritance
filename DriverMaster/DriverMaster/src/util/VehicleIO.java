package util;

import problemdomain.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class VehicleIO {

    public static List<Vehicle> load(String path) throws IOException {
        List<Vehicle> list = new ArrayList<Vehicle>();
        List<String> lines = Files.readAllLines(Paths.get(path));

        for (String raw : lines) {
            if (raw.trim().isEmpty()) continue;
            String[] t = raw.split(";\\s*");

            long carId = Long.parseLong(t[0]);
            char first = t[0].charAt(0);
            String subtype = t[2];
            int speed = Integer.parseInt(t[3]);
            double fuel = Double.parseDouble(t[4]);
            int seats = Integer.parseInt(t[5]);
            int year = Integer.parseInt(t[6]);
            String drivetrain = t[7];
            int price = Integer.parseInt(t[8]);
            int quantity = Integer.parseInt(t[9]);

            if (first == '1') {
                Sedan.TrunkSize trunk = Sedan.TrunkSize.from(t[10]);
                list.add(new Sedan(carId, subtype, speed, fuel, seats, year, drivetrain, price, quantity, trunk));
            } else if (first == '2') {
                Hatchback.HatchType hatch = Hatchback.HatchType.from(t[10]);
                list.add(new Hatchback(carId, subtype, speed, fuel, seats, year, drivetrain, price, quantity, hatch));
            } else if (first == '3') {
                list.add(new SUV(carId, subtype, speed, fuel, seats, year, drivetrain, price, quantity));
            } else if (first == '4' || first == '5') {
                Hybrid.PowerTrain pt = Hybrid.PowerTrain.from(t[10]);
                int range = Integer.parseInt(t[11]);
                list.add(new Hybrid(carId, subtype, speed, fuel, seats, year, drivetrain, price, quantity, pt, range));
            } else if (first == '6') {
                PickupTruck.CargoBed bed = PickupTruck.CargoBed.from(t[10]);
                int capacity = Integer.parseInt(t[11]);
                list.add(new PickupTruck(carId, subtype, speed, fuel, seats, year, drivetrain, price, quantity, bed, capacity));
            } else {
                System.err.println("Unknown line: " + raw);
            }
        }
        return list;
    }

    public static void save(String path, List<Vehicle> vehicles) throws IOException {
        List<String> out = new ArrayList<String>();
        for (Vehicle v : vehicles) {
            out.add(v.toDataLine());
        }
        Files.write(Paths.get(path), out);
    }
}
