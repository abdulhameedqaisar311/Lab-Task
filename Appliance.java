public class Appliance {
    String Brand;
    int Powerrating;

    public Appliance(String brand, int powerRating) {
        this.Brand = brand;
        this.Powerrating = powerRating;
        System.out.println("Appliance constructor called for " + Brand);
    }

    void turnon(){
        System.out.println("Appliance Turned on");
    }
    void turnoff(){
        System.out.println("Appliance Turned off");
    }
    void display(){
        System.out.println("Brand: "+Brand);
        System.out.println("Powerrating: "+Powerrating);
    }
    @Override
    public String toString() {
        return "Brand=" + Brand + ", Powerrating=" + Powerrating;
    }
}
