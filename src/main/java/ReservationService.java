import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReservationService implements Serializable {

    List<Reservation> reservations = new ArrayList<>();
    int nextId = 0;
    WorkspaceService workspaceService;
    transient Scanner input = new Scanner(System.in);

    private Scanner getInput() {
        if (input == null) {
            input = new Scanner(System.in);
        }
        return input;
    }

    public ReservationService(WorkspaceService workspaceService) {
        this.workspaceService = workspaceService;
    }

    public void makeReservation(String reservationName) throws WorkspaceNotFoundException {
        workspaceService.showAvailableWorkspaces();
        System.out.println("Please enter the workspace ID you would like to book: ");
        int id =  getInput().nextInt();
        getInput().nextLine();

        Workspace workspace = workspaceService.getWorkspace(id);
        if (workspace == null) {
            throw new WorkspaceNotFoundException();
        }

        System.out.println("Enter date: ");
        String date = getInput().nextLine();
        System.out.println("Enter start time: ");
        String start = getInput().nextLine();
        System.out.println("Enter end time: ");
        String end = getInput().nextLine();

        Reservation reservation =  new Reservation(nextId, reservationName, date, start, end, id);
        reservations.add(reservation);
        nextId++;
        workspaceService.setAvailability(id, false);
        System.out.println("Reservation has been booked successfully");
    }

    public void viewReservations(String reservationName) {
        for (Reservation reservation : reservations) {
            if (reservation.name.equalsIgnoreCase(reservationName)) {
                System.out.println(reservation);
            }
        }
    }

    public void cancelReservation(String reservationName) {
        viewReservations(reservationName);
        System.out.println("Please enter the reservation ID you would like to cancel: ");
        int id = getInput().nextInt();
        getInput().nextLine();

        for (Reservation reservation : reservations) {
            if (reservation.id == id && reservation.name.equalsIgnoreCase(reservationName)) {
                reservations.remove(reservation);
                workspaceService.setAvailability(reservation.workspaceId, true);
                System.out.println("Reservation has been cancelled successfully");
                return;
            }
        }
        System.out.println("Reservation not found");
    }

    public void viewAllReservations() {
        for (Reservation reservation : reservations) {
            System.out.println(reservation);
        }
    }

}
