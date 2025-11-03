public class CarTest {

    public static void main(String[] args) {
        // expected: (25 / 400) * 100 = 6.25 L/100km
        Car car1 = new Car(100.0, 500.0, 25.0);

        //expected: (50 / 650) * 100 = approx 7.69 L/100km
        Car car2 = new Car(350.0, 1000.0, 50.0);

        double consumption1 = car1.computeConsumption();
        System.out.println("Consumption 1: " + consumption1 + "L/100km\n");

        double consumption2 = car2.computeConsumption();
        System.out.println("Consumption 2: " + consumption2 + "L/100km\n");
    }
}
