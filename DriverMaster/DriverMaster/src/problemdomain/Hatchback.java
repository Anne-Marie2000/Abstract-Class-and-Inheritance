package problemdomain;

public class Hatchback extends Vehicle {

    public enum HatchType {
        S("Standard Liftgate"),
        T("Split Liftgate"),
        P("Power Liftgate");

        private final String desc;

        HatchType(String d) {
            this.desc = d;
        }

        public String toString() {
            return desc;
        }

        public static HatchType from(String code) {
            code = code.toUpperCase();
            if (code.equals("T")) return T;
            else if (code.equals("P")) return P;
            else return S;
        }
    }

    private HatchType hatchType;

    public Hatchback(long carId, String subtype, int speed, double fuel, int seats, int year,
                     String drivetrain, int price, int quantity, HatchType hatchType) {
        super(carId, "Hatchback", subtype, speed, fuel, seats, year, drivetrain, price, quantity);
        this.hatchType = hatchType;
    }

    @Override
    public String toString() {
        return super.toString() + "\nHatch Type:\t" + hatchType;
    }

    @Override
    public String toDataLine() {
        return carId + ";Hatchback;" + subtype + ";" + speed + ";" + fuel + ";" + seats + ";" +
                year + ";" + drivetrain + ";" + price + ";" + quantity + ";" + hatchType.name();
    }
}


