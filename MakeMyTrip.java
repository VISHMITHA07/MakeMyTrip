import java.util.ArrayList;

class Flight {
    private String name;
    private int fno;
    private String date;
    private String time;

    public Flight(String name, int fno, String date, String time) {
        this.name = name;
        this.fno = fno;
        this.date = date;
        this.time = time;
    }

    public String toString() {
        return "Name: " + name +
               "\nNo: " + fno +
               "\nDate: " + date +
               "\nTime: " + time +
               "\n------------------";
    }
}

class AirIndia {
    private ArrayList<Flight> list = new ArrayList<>();

    public AirIndia() {
        addF("AI-101", 101, "2025-10-15", "10:30 AM");
        addF("AI-202", 202, "2025-10-16", "3:00 PM");
        addF("AI-303", 303, "2025-10-17", "9:45 PM");
    }

    private void addF(String n, int no, String d, String t) {
        list.add(new Flight(n, no, d, t));
    }

    public void showAF() {
        System.out.println("Air India Flights:\n");
        for (Flight f : list) {
            System.out.println(f);
        }
    }
}

public class MakeMyTrip {
    public static void main(String[] args) {
        AirIndia ai = new AirIndia();
        ai.showAF();
    }
}