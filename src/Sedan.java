//Sedan extends the abstract class and implements the interface.
class Sedan extends Vehicle implements Automobile {

    public Sedan (String brand) {
        super(brand);
    }

    @Override
    public void accelerate() {
        System.out.println("The Sedan accelerates smoothly and quietly.");
    }

    public void accelerate(int speed) {
        System.out.println("The Sedan accelerates to " + speed + " km/h.");
    }

    @Override
    public void stop () {
        System.out.println("The brakes brings the car to a safe stop.");
    }

    @Override
    public void gas () {
        System.out.println("Sedan takes in regular fuel.");
    }

    @Override
    public void openTrunk () {
        System.out.println("The Sedan has a wide trunk for luggage.");
    }

    @Override
    public void turnOnHeadLights () {
        System.out.println("Sedan lights turned on.");
    }

    @Override
    public void checkFuelLevel () {
        System.out.println("The Sedan filled with 50l of fuel.");
    }
}
