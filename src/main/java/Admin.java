import java.io.Serializable;
import java.util.Scanner;

public class Admin implements Serializable {
    WorkspaceService workspaceService;
    ReservationService reservationService;
    transient Scanner input = new Scanner(System.in);

    public Admin(WorkspaceService workspaceService, ReservationService reservationService) {
        this.workspaceService = workspaceService;
        this.reservationService = reservationService;
    }

    void showMenu() {
        int choice;
        do {
            System.out.println("\nAdmin Menu:");
            System.out.println("1. Add a new coworking space");
            System.out.println("2. Remove a coworking space");
            System.out.println("3. View all reservations");
            System.out.println("4. Back");
            System.out.print("Choose: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                workspaceService.addNewWorkspace();
            } else if (choice == 2) {
                workspaceService.removeWorkspace();
            } else if (choice == 3) {
                reservationService.viewAllReservations();
            }
        } while (choice != 4);
    }
}
