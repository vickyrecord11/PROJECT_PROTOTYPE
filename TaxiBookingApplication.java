import java.util.*;

class Taxi {
    int taxiId;
    char currentPoint;
    int freeTime;
    int totalEarnings;
    List<Booking> bookings;

    Taxi(int id) {
        this.taxiId = id;
        this.currentPoint = 'A';
        this.freeTime = 0;
        this.totalEarnings = 0;
        this.bookings = new ArrayList<>();
    }

}

class Booking {
    int bookingId;
    int customerId;
    char from;
    char to;
    int pickupTime;
    int dropTime;
    int amount;

    Booking(int bookingId, int customerId, char from, char to, int pickupTime, int dropTime, int amount) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.from = from;
        this.to = to;
        this.pickupTime = pickupTime;
        this.dropTime = dropTime;
        this.amount = amount;
    }
}

class TaxiService {

    static int bookingCounter = 1;

    static void bookTaxi(int customerId, char pickup, char drop, int pickupTime, List<Taxi> taxis) {

        if (taxis == null || taxis.isEmpty()) {
            System.out.println("No taxis available in the system.");
            return;
        }

        if (customerId <= 0) {
            System.out.println("Invalid customer ID.");
            return;
        }

        if (pickup < 'A' || pickup > 'F' || drop < 'A' || drop > 'F') {
            System.out.println("Invalid pickup or drop point. Allowed points are A to F.");
            return;
        }

        if (pickup == drop) {
            System.out.println("Pickup and drop points cannot be the same.");
            return;
        }

        if (pickupTime < 0 || pickupTime >= 24) {
            System.out.println("Invalid pickup time.");
            return;
        }

        Taxi selectedTaxi = null;
        int minDistance = Integer.MAX_VALUE;

        for (Taxi taxi : taxis) {

            if (taxi.freeTime <= pickupTime) {

                int distance = Math.abs(taxi.currentPoint - pickup);

                if (distance < minDistance) {
                    minDistance = distance;
                    selectedTaxi = taxi;
                }

                else if ((distance == minDistance) &&
                        (selectedTaxi == null || taxi.totalEarnings < selectedTaxi.totalEarnings)) {
                    selectedTaxi = taxi;
                }
            }
        }

        if (selectedTaxi == null) {
            System.out.println("Booking Rejected: No Taxi is Available");
            return;
        }

        int points = Math.abs(pickup - drop);
        int distanceKms = points * 15;
        int travelTime = points;

        int amount = 100;
        if (distanceKms > 5) {
            amount += (distanceKms - 5) * 10;
        }

        int dropTime = (pickupTime + travelTime) % 24;

        Booking booking = new Booking(

                bookingCounter++,
                customerId,
                pickup,
                drop,
                pickupTime,
                dropTime,
                amount);

        selectedTaxi.bookings.add(booking);
        selectedTaxi.totalEarnings += amount;
        selectedTaxi.currentPoint = drop;
        selectedTaxi.freeTime = dropTime;

        System.out.println("Taxi can be allotted.");
        System.out.println("Taxi-" + selectedTaxi.taxiId + " is allotted");
    }

    static void displayTaxiDetails(List<Taxi> taxis) {

        for (Taxi taxi : taxis) {

            System.out.println("\nTaxi-" + taxi.taxiId +
                    "    Total Earnings: Rs. " + taxi.totalEarnings);

            System.out.printf(
                    "%-10s %-12s %-6s %-6s %-12s %-10s %-8s%n",
                    "BookingID", "CustomerID", "From", "To",
                    "PickupTime", "DropTime", "Amount");

            for (Booking b : taxi.bookings) {
                System.out.printf(
                        "%-10d %-12d %-6c %-6c %-12d %-10d %-8d%n",
                        b.bookingId,
                        b.customerId,
                        b.from,
                        b.to,
                        b.pickupTime,
                        b.dropTime,
                        b.amount);
            }
        }
    }
}

public class TaxiBookingApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Taxi> taxis = new ArrayList<>();
        for (int i = 1; i <= 4; i++) {
            taxis.add(new Taxi(i));
        }

        while (true) {
            System.out.println("\n\t***Welcome***");
            System.out.println("1. Call Taxi Booking");
            System.out.println("2. Display Taxi Details");
            System.out.println("3. Exit");
            System.out.println("Enter the choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("CustomerId: ");
                int customerId = sc.nextInt();

                System.out.println("Pickup point(Choose from A to F): ");
                char pickup = sc.next().toUpperCase().charAt(0);

                System.out.println("Drop point(Choose from A to F): ");
                char drop = sc.next().toUpperCase().charAt(0);

                System.out.println("Pickup time: ");
                int pickupTime = sc.nextInt();

                TaxiService.bookTaxi(customerId, pickup, drop, pickupTime, taxis);
            }

            else if (choice == 2) {
                TaxiService.displayTaxiDetails(taxis);
            } else {
                System.out.println("***App Closed***");
                break;
            }
        }
        sc.close();
    }
}
