import java.io.File;
import java.util.Scanner;

public class MainApplication {

    static String workspacefilename = "WorkspaceStorage.dat";
    static String reservationfilename = "ReservationStorage.dat";
    static SerDeser serDeserWork =  new SerDeser(workspacefilename);
    static SerDeser serDeserRes =  new SerDeser(reservationfilename);

    public static void main(String[] args) {

        File fileWork = new File(workspacefilename);
        File fileRes = new File(reservationfilename);
        Scanner input = new Scanner(System.in);
        WorkspaceService workspaceService;
        ReservationService reservationService;

        if (fileWork.exists() && fileWork.length() > 0) {
            workspaceService = (WorkspaceService) serDeserWork.deserialize(workspacefilename);
        } else {
            workspaceService = new WorkspaceService();
        }

        if (fileRes.exists() && fileRes.length() > 0) {
            reservationService = (ReservationService) serDeserRes.deserialize(reservationfilename);
            reservationService.workspaceService = workspaceService;
        } else {
            reservationService = new ReservationService(workspaceService);
        }

        while (true) {

            System.out.println("\nWelcome to the Coworking Space Reservation System");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();

            if (choice == 1) {
                Admin admin = new Admin(workspaceService, reservationService);
                admin.showMenu();
            } else if (choice == 2) {
                Customer customer = new Customer(workspaceService, reservationService);
                customer.showMenu();
            } else if (choice == 3) {

                // Serialization
                serDeserWork.serialize(workspaceService);
                serDeserRes.serialize(reservationService);

                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Wrong choice!");
            }
        }
    }
}
