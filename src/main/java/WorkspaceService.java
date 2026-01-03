import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WorkspaceService implements Serializable {

    List<Workspace> workspaces = new ArrayList<>();
    int nextId = 0;
    transient Scanner input = new Scanner(System.in);

    private Scanner getInput() {
        if (input == null) {
            input = new Scanner(System.in);
        }
        return input;
    }

    public void addNewWorkspace() {
        System.out.println("Enter the name of the new workspace: ");
        String type = getInput().nextLine();
        System.out.println("Enter the price of the new workspace: ");
        double price = getInput().nextDouble();
        getInput().nextLine();

        Workspace workspace = new Workspace(nextId, type, price);
        workspaces.add(workspace);
        System.out.println("New workspace created with id: " + nextId);
        nextId++;
    }

    public void removeWorkspace() {
        System.out.println("Enter the id of the workspace to be removed: ");
        int id = getInput().nextInt();
        getInput().nextLine();

        for (Workspace workspace : workspaces) {
            if (workspace.id == id) {
                workspaces.remove(workspace);
                System.out.println("Workspace removed with id: " + id);
                return;
            }
        }
        System.out.println("Workspace not found with id: " + id);
    }

    public void showAvailableWorkspaces() {
        for (Workspace workspace : workspaces) {
            if (workspace.available) {
                System.out.println(workspace);
            }
        }
    }


    public Workspace getWorkspace(int id) {
        for (Workspace workspace : workspaces) {
            if (workspace.id == id && workspace.available) {
                return workspace;
            }
        }
        return null;
    }

    public void setAvailability(int id, boolean available) {
        for (Workspace workspace : workspaces) {
            if (workspace.id == id) {
                workspace.available = available;
            }
        }
    }
}
