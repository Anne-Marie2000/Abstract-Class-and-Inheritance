package problemdomain;

public class SUV extends Vehicle {

    public SUV(long carId, String subtype, int speed, double fuel, int seats,
               int year, String drivetrain, int price, int quantity) {
        super(carId, "SUV", subtype, speed, fuel, seats, year, drivetrain, price, quantity);
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public String toDataLine() {
        return carId + ";SUV;" + subtype + ";" + speed + ";" + fuel + ";" + seats + ";" +
                year + ";" + drivetrain + ";" + price + ";" + quantity;
    }
}
