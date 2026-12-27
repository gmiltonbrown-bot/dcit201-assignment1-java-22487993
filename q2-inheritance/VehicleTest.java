// Name: George Gbagba | Student ID: 22487993 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Accra - Madina"),
            new Taxi("GT-2001-20", 12.00, true),
            new IntercityBus("AS-3003-21", 45, 20.00, "Metro Express"),
            new VipBus("VR-4004-22", 30, 25.00, "Royal VIP", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.printf("%s | Fare for 20 km: GHS %.2f%n",
                    vehicle.getDetails(), vehicle.calculateFare(20));
        }
    }
}
