package oops;
abstract class vehicle{
    String brand;
    void start(){
        System.out.println("vehicle started");
    } 
    abstract void fueltype();
}
class car extends vehicle{
    void fueltype(){
        System.out.println("diesel");
    }
}
class bike extends vehicle{
    void fueltype(){
        System.out.println("petrol");
    }
}
public class abstractvehicle{
    public static void main(String[] args){
       
        vehicle b  = new bike();
        vehicle v = new car();
        v.fueltype();
        b.fueltype();
        v.start();
        b.start();
        
    }
}