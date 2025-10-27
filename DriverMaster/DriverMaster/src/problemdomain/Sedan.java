package problemdomain;

public class Sedan extends Vehicle {

    public enum TrunkSize {
        L("Large/spacious Trunk"),
        S("Small Trunk"),
        M("Moderate Trunk");

        private final String desc;

        TrunkSize(String d) {
            this.desc = d;
        }

        public String toString() {
            return desc;
        }

        public static TrunkSize from(String code) {
            code = code.toUpperCase();
            if (code.equals("L")) return L;
            else if (code.equals("S")) return S;
            else return M;
        }
    }

    private TrunkSize trunkSize;

    public Sedan(long carId, String subtype, int speed, double fuel, int seats,
                 int year, String drivetrain, int price, int quantity,
                 TrunkSize trunkSize) {
        super(carId, "Sedan", subtype, speed, fuel, seats, year, drivetrain, price, quantity);
        this.trunkSize = trunkSize;
    }

    @Override
    public String toString() {
        return super.toString() + "\nTrunk Size:\t" + trunkSize;
    }

    @Override
    public String toDataLine() {
        String code = trunkSize.name();
        return carId + ";Sedan;" + subtype + ";" + speed + ";" + fuel + ";" + seats + ";" +
                year + ";" + drivetrain + ";" + price + ";" + quantity + ";" + code;
    }
}
