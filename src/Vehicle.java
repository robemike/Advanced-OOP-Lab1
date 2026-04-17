// We use the abstract keyword to define an abstract class
public abstract class Vehicle {
//    Declare attributes for the class Vehicle
    private String brand;
    private int speed;

//    Declare a constructor to initialize the data.
    public Vehicle (String brand) {
        this.brand = brand;
        this.speed = 0;
    }

    /*
    * Declare abstract methods using the 'abstract keyword.'
    * These methods have no-body and are implemented
    * by the inheriting subclasses.
    */
    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();

//    Getter method to access private data
    public String getBrand () {
        return brand;
    }
}