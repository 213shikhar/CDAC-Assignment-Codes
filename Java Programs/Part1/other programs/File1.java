abstract class Vehicle{     // abstract class created
    String brand, model;
    int year;
    // methods
    Vehicle(){
        this.brand = "Tata";
        this.model = "Nexon";
        this.year = 2024;
    }
    abstract void speed();  // no definition of abstract class
    
    void display(){
        System.out.println("Brand: "+brand+" Model: "+model+" Year: "+year);
    }
}
interface Engine {      // creating the interface class
    void start();       // methods are public by default
    void stop();
}
class Car extends Vehicle implements Engine{
    void speed(){   // definition of abstr class in derived class
        System.out.println("Speed of Car");
    }
    public void start(){    // mention public because they are by default public in interface class
        System.out.println("The car's engine has started!");
    }
    public void stop(){
        System.out.println("The car's engine has stopped!");
    }
}
final class ElectricCar extends Vehicle implements Engine{
    double BatteryLevel;
    void speed(){
        System.out.println("The electric car is speed");
    }
    public void start(){
        System.out.println("The electric motor is humming");
    }
    public void stop(){
        System.out.println("The electric motor is off");
    }
}
public class File1 {
    public static void main(String[] args) {
        Car c = new Car();
        ElectricCar ec = new ElectricCar();
        System.out.println("For class Car:");
        c.display();
        c.speed();
        c.start();
        c.stop();
        System.out.println();    
        System.out.println("For class ElectricCar");
        // changing details of electric car
        ec.brand="Tesla";
        ec.model="s";
        ec.year=2023;
        ec.display();
        ec.speed();
        ec.start();
        ec.stop();
    }
}
// OUTPUT
/*PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs> java File1       
For class Car:
Brand: Tata Model: Nexon Year: 2024
Speed of Car
The car's engine has started!
The car's engine has stopped!

For class ElectricCar
Brand: Tesla Model: s Year: 2023
The electric car is speed
The electric motor is humming
The electric motor is off */