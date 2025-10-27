package problemdomain;

public class PickupTruck extends Vehicle {

    public enum CargoBed {
        SB("Short Bed"),
        EB("Extended Bed"),
        DB("Dump Bed");

        private final String desc;

        CargoBed(String d) {
            this.desc = d;
        }

        public String toString() {
            return desc;
        }

        public static CargoBed from(String code) {
            code = code.toUpperCase();
            if (code.equals("EB")) return EB;
            else if (code.equals("DB")) return DB;
            else return SB;
        }
    }

    private CargoBed cargoBed;
    private int cargoCapacity;

    public PickupTruck(long carId, String subtype, int speed, double fuel, int seats,
                       int year, String drivetrain, int price, int quantity,
                       CargoBed cargoBed, int cargoCapacity) {
        super(carId, "Pickup Truck", subtype, speed, fuel, seats, year, drivetrain, price, quantity);
        this.cargoBed = cargoBed;
        this.cargoCapacity = cargoCapacity;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nCargo Capacity:\t" + cargoCapacity +
                "\nCargo Beds:\t" + cargoBed;
    }

    @Override
    public String toDataLine() {
        return carId + ";Pickup Truck;" + subtype + ";" + speed + ";" + fuel + ";" + seats + ";" +
                year + ";" + drivetrain + ";" + price + ";" + quantity + ";" +
                cargoBed.name() + ";" + cargoCapacity;
    }
}
