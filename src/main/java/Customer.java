import java.io.Serializable;
import java.util.Scanner;

public class Customer implements Serializable {

    WorkspaceService workspaceService;
    ReservationService reservationService;
    transient Scanner input = new Scanner(System.in);

    public Customer(WorkspaceService workspaceService, ReservationService reservationService) {
        this.workspaceService = workspaceService;
        this.reservationService = reservationService;
    }

    public void showMenu() {
        System.out.println("Welcome to the Customer Menu! Please enter your name: ");
        String name = input.nextLine();

        int choice;
        do  {
            System.out.println("\nCustomer Menu");
            System.out.println("1. Browse available spaces");
            System.out.println("2. Make a reservation");
            System.out.println("3. View my reservations");
            System.out.println("4. Cancel a reservation");
            System.out.println("5. Back");
            System.out.print("Choose: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
              workspaceService.showAvailableWorkspaces();
            } else if (choice == 2) {
                try { reservationService.makeReservation(name); }
                catch (WorkspaceNotFoundException e) { System.out.println(e.getMessage()); }
            } else if (choice == 3) {
                reservationService.viewReservations(name);
            } else if (choice == 4) {
                reservationService.cancelReservation(name);
            }

        } while (choice != 5);
    }
}