// Ride class
class Ride {
    int rideId;
    String pickup;
    String drop;
    double fare;

    Ride(int id, String p, String d, double f) {
        rideId = id;
        pickup = p;
        drop = d;
        fare = f;
    }
}

// Node class
class Node {
    Ride data;
    Node next;

    Node(Ride r) {
        data = r;
        next = null;
    }
}

// Linked List class
class RideHistory {
    Node head;

    // Add ride at end
    void addRide(Ride r) {
        Node newNode = new Node(r);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null)
            temp = temp.next;

        temp.next = newNode;
    }

    // Delete last ride
    void deleteLastRide() {
        if (head == null) return;

        if (head.next == null) {
            head = null;
            return;
        }

        Node temp = head;
        while (temp.next.next != null)
            temp = temp.next;

        temp.next = null;
    }

    // Display rides
    void displayRides() {
        Node temp = head;
        while (temp != null) {
            System.out.println(
                temp.data.rideId + " | " +
                temp.data.pickup + " -> " +
                temp.data.drop + " | ₹" +
                temp.data.fare
            );
            temp = temp.next;
        }
    }

    // Search by location
    void searchRide(String location) {
        Node temp = head;
        boolean found = false;

        while (temp != null) {
            if (temp.data.pickup.equalsIgnoreCase(location) ||
                temp.data.drop.equalsIgnoreCase(location)) {

                System.out.println("Found Ride: " + temp.data.rideId);
                found = true;
            }
            temp = temp.next;
        }

        if (!found)
            System.out.println("No ride found");
    }

    // Reverse history
    void reverseHistory() {
        Node prev = null, curr = head, next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        RideHistory rh = new RideHistory();

        rh.addRide(new Ride(1, "A", "B", 120));
        rh.addRide(new Ride(2, "C", "D", 150));
        rh.addRide(new Ride(3, "A", "E", 200));

        System.out.println("All Rides:");
        rh.displayRides();

        System.out.println("\nSearch (A):");
        rh.searchRide("A");

        System.out.println("\nAfter Deleting Last Ride:");
        rh.deleteLastRide();
        rh.displayRides();

        System.out.println("\nReversed History:");
        rh.reverseHistory();
        rh.displayRides();
    }
}