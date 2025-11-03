public class Car {
    private double startKm;
    private double endKm;
    private double liters;

    public Car(double startOdometer, double endOdometer, double litersUsed) {
        this.startKm = startOdometer;
        this.endKm = endOdometer;
        this.liters = litersUsed;
    }

    public double computeConsumption() {
        double distanceTraveled = this.endKm - this.startKm;
        double litersPerKm = this.liters / distanceTraveled;

        return litersPerKm * 100.0;
    }
}