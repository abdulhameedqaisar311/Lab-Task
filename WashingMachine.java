class WashingMachine extends Appliance {
    int capacity;
    String[] washmodes;

    public WashingMachine(String brand, int Powerrating, int capacity, String[] washmodes) {
        super(brand, Powerrating);
        this.capacity = capacity;
        this.washmodes = washmodes;
        System.out.println("WashingMachine constructor called for " + brand);
    }

    @Override
    public void display() {
        super.display();
        System.out.println("capacity: "+capacity);
        System.out.println("Wash Modes: ");
        for (String mode : washmodes) {
            System.out.print(mode +" ");
        }
        System.out.println();
    }
    @Override
    public String toString() {
        return super.toString() + ", Capacity: "+capacity + ", Wash Modes: "+ String.join(", ", washmodes);
    }
}
