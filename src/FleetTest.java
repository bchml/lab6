public class FleetTest {
    public static void main(String[] args) {

        Fleet myFleet = new Fleet(
            100.0, 500.0, 25.0,
            350.0, 1000.0, 50.0
        );

        // Ccmpute and display the average consumption for the fleet
        double average = myFleet.averageConsumption();
        System.out.println("Consumption 1: " + average + "L/100km\n");
    }
}
