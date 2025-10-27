package problemdomain;

public class Hybrid extends Vehicle {

    public enum PowerTrain {
        E("Series Hybrid"),
        A("Parallel Hybrid"),
        PHEV("Plug-in Hybrid");

        private final String desc;

        PowerTrain(String d) {
            this.desc = d;
        }

        public String toString() {
            return desc;
        }

        public static PowerTrain from(String code) {
            code = code.toUpperCase();
            if (code.equals("A")) return A;
            else if (code.equals("PHEV")) return PHEV;
            else return E;
        }
    }

    private PowerTrain powerTrain;
    private int electricRange;

    public Hybrid(long carId, String subtype, int speed, double fuel, int seats,
                  int year, String drivetrain, int price, int quantity,
                  PowerTrain powerTrain, int electricRange) {
        super(carId, "Hybrid", subtype, speed, fuel, seats, year, drivetrain, price, quantity);
        this.powerTrain = powerTrain;
        this.electricRange = electricRange;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nPower Train:\t" + powerTrain +
                "\nElectric Range:\t" + electricRange;
    }

    @Override
    public String toDataLine() {
        return carId + ";Hybrid;" + subtype + ";" + speed + ";" + fuel + ";" + seats + ";" +
                year + ";" + drivetrain + ";" + price + ";" + quantity + ";" +
                powerTrain.name() + ";" + electricRange;
    }
}
