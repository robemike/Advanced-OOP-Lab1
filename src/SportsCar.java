// SportsCar extends the Vehicle class and implements Automobile
class SportsCar extends Vehicle implements Automobile{

    public SportsCar (String brand) {
        super(brand);
    }

    @Override
    public void accelerate () {
        System.out.println("The Sports Car hits 60km/h in just 3 seconds.");
    }

    @Override
    public void stop () {
        System.out.println("The Sports Car uses high performance brakes.");
    }

    @Override
    public void gas () {
        System.out.println("Sports Car takes in racing fuel.");
    }

    @Override
    public void openTrunk () {
        System.out.println("Limited space for luggage.");
    }

    @Override
    public void turnOnHeadLights () {
        System.out.println("High performance LED Lights turned on.");
    }

    @Override
    public void checkFuelLevel () {
        System.out.println("Digital display shows 40% fuel left.");
    }
}
