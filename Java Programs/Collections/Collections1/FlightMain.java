import java.util.*;
class Flight{
    String fNum;
    double departure;
    double arrival;
    Flight(){
        fNum="a000";
        departure = 00.00;
        arrival = 00.00;
    }
    Flight(String fn, double d, double a){
        this.fNum = fn;
        this.departure = d;
        this.arrival = a;
    }
    void displayFlights(){
        System.out.println(fNum+" "+departure+" "+arrival);
    }
}
public class FlightMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Flight[] fo = new Flight[3];
        System.out.println("Enter flight details (admin):");
        for(int i=0; i<3; i++){
            fo[i] = new Flight(sc.next(), sc.nextDouble(), sc.nextDouble());
        }

        ArrayList<Flight> fal = new ArrayList<>();
        for(int i=0;i<3;i++){
            fal.add(fo[i]);
        }
        System.out.println("Available Flights: ");
        for(Flight f:fal){
            f.displayFlights();
        }

        System.out.println("Add more flights:");
        fal.add(new Flight(sc.next(),sc.nextDouble(), sc.nextDouble()));
        System.out.println("Available Flights: ");
        for(Flight f:fal){
            f.displayFlights();
        }

    }
}
