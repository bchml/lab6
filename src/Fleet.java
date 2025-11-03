public class Fleet {

    private Car town;
    private Car suv;

    public Fleet(double Car1StartOdometer, double Car1EndOdometer, double Car1Liters,
                 double Car2StartOdo, double Car2EndOdo, double Car2Liters) {

        // use the Car constructor to create the 'town' car
        this.town = new Car(Car1StartOdometer, Car1EndOdometer, Car1Liters);

        // use the Car constructor to create the 'suv' car
        this.suv = new Car(Car2StartOdo, Car2EndOdo, Car2Liters);
    }

    public double averageConsumption() {
        // get the individual consumption from each Car object
        double townConsumption = this.town.computeConsumption();
        double suvConsumption = this.suv.computeConsumption();

        // calculate and return the average of the two
        return (townConsumption + suvConsumption) / 2.0;
    }
}
