import java.util.*;

class Passenger {
    private String name;
    private int age;
    private String gender;
    private String contactNumber;
    private String ticketStatus;

    public Passenger(String name, int age, String gender, String contactNumber, String ticketStatus) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.ticketStatus = ticketStatus;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setTicketStatus(String ticketStatus) {
        this.ticketStatus = ticketStatus;
    }

    public String getTicketStatus() {
        return ticketStatus;
    }

    @Override
    public String toString() {
        return "Name: " + name +
                ", Age: " + age +
                ", Gender: " + gender +
                ", Contact: " + contactNumber +
                ", Status: " + ticketStatus;
    }
}

class RailwaySystem {
    private final int maxSeats;
    private List<Passenger> confirmedList;
    private Queue<Passenger> waitingList;

    public RailwaySystem(int maxSeats) {
        this.maxSeats = maxSeats;
        this.confirmedList = new ArrayList<>();
        this.waitingList = new LinkedList<>();
    }

    public void bookTicket(Passenger passenger) {
        if (confirmedList.size() < maxSeats) {
            passenger.setTicketStatus("Confirmed");
            confirmedList.add(passenger);
            System.out.println("✅ Ticket booked and confirmed for " + passenger);
        } else {
            passenger.setTicketStatus("Waiting");
            waitingList.add(passenger);
            System.out.println("⚠ All seats full. Added to waiting list: " + passenger);
        }
    }

    public void cancelTicket(String contactNumber) {
        boolean found = false;

        Iterator<Passenger> itr = confirmedList.iterator();
        while (itr.hasNext()) {
            Passenger p = itr.next();
            if (p.getContactNumber().equals(contactNumber)) {
                itr.remove();
                found = true;
                System.out.println("❌ Ticket cancelled for: " + p);
                break;
            }
        }

        if (!found) {
            System.out.println("No confirmed booking found with contact number: " + contactNumber);
            return;
        }

        if (!waitingList.isEmpty()) {
            Passenger next = waitingList.poll();
            next.setTicketStatus("Confirmed");
            confirmedList.add(next);
            System.out.println("✅ Seat allocated to waiting passenger: " + next);
        }
    }

    public void displayConfirmed() {
        if (confirmedList.isEmpty()) {
            System.out.println("No confirmed passengers.");
        } else {
            System.out.println("---- Confirmed Passengers ----");
            for (Passenger p : confirmedList) {
                System.out.println(p);
            }
        }
    }

    public void displayWaiting() {
        if (waitingList.isEmpty()) {
            System.out.println("No passengers in waiting list.");
        } else {
            System.out.println("---- Waiting List ----");
            for (Passenger p : waitingList) {
                System.out.println(p);
            }
        }
    }
}

public class project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RailwaySystem system = new RailwaySystem(3); // Example: max 3 seats

        while (true) {
            System.out.println("\n====== Railway Waiting Queue Management ======");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Show Confirmed Passengers");
            System.out.println("4. Show Waiting List");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Enter Contact Number: ");
                    String contact = sc.nextLine();

                    Passenger p = new Passenger(name, age, gender, contact, "");
                    system.bookTicket(p);
                    break;

                case 2:
                    System.out.print("Enter Contact Number to cancel: ");
                    String cancelContact = sc.nextLine();
                    system.cancelTicket(cancelContact);
                    break;

                case 3:
                    system.displayConfirmed();
                    break;

                case 4:
                    system.displayWaiting();
                    break;

                case 5:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
