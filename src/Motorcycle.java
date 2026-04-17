// Motorcycle inherits from Vehicle
class Motorcycle extends Vehicle {

    public Motorcycle(String brand) {
        super(brand);
    }

    @Override
    public void accelerate() {
        System.out.println("The motorcycle twists the throttle and zooms quick!");
    }

    @Override
    public void stop() {
        System.out.println("The motorcycle uses hand and foot brakes to stop.");
    }

    @Override
    public void gas() {
        System.out.println("Filling the motorcycle tank with gasoline.");
    }
}