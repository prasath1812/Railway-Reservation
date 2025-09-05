import model.Passenger;
import service.RailwayReservation;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RailwayReservation rr = new RailwayReservation();

        while (true) {
            System.out.println("\n1. Book Ticket\n2. Cancel Ticket\n3. Show Availability\n4. Print Chart\n5. Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    System.out.print("Gender (M/F): ");
                    char g = sc.next().charAt(0);
                    System.out.print("Preference (LB/MB/UB): ");
                    String pref = sc.next();
                    Passenger p = new Passenger(name, age, g, pref);
                    int pnr = rr.bookTicket(p);
                    System.out.println("PNR " + pnr + " -> " + p);
                    break;
                case 2:
                    System.out.print("Enter PNR to cancel: ");
                    int pnrCancel = sc.nextInt();
                    rr.cancelTicket(pnrCancel);
                    break;
                case 3:
                    rr.showAvailability();
                    break;
                case 4:
                    rr.printChart();
                    break;
                case 5:
                    System.out.println("Exit...");
                    return;
            }
        }
    }
}
