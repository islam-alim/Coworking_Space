import java.io.Serializable;

public class Reservation implements Serializable {
    int id;
    String name;
    String date;
    String start;
    String end;
    int workspaceId;

    public Reservation(int id, String name, String date, String start,  String end, int workspaceId) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.start = start;
        this.end = end;
        this.workspaceId = workspaceId;
    }

    public String toString() {
        return "Reservation ID: " + id + ", Name: " + name + ", Workspace ID: " + workspaceId +
                ", Date: " + date + ", Time: " + start + " to " + end;
    }
}
