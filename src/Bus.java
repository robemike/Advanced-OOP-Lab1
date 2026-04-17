// Subclass Bus which inherits from superclass Vehicle
class Bus extends Vehicle {

    public Bus (String brand) {
        super(brand);
    }

    @Override
    public void accelerate () {
        System.out.println("The bus slowly gains momentum to accelerate.");
    }

    @Override
    public void stop () {
        System.out.println("The bus uses air brakes to come to a gradual halt.");
    }

    @Override
    public void gas () {
        System.out.println("The bus is filled with a huge amount of diesel.");
    }
}
