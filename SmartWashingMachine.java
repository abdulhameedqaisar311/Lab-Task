public class SmartWashingMachine extends WashingMachine {
    boolean Wifienabled;
    boolean appcontrol;

    public SmartWashingMachine(String Brand, int Powerrating, int capacity, String[] washmodes, boolean Wifienabled, boolean appcontrol) {
        super(Brand, Powerrating, capacity, washmodes);
        this.Wifienabled = Wifienabled;
        this.appcontrol = appcontrol;
        System.out.println("SmartWashingMachine constructor called for " + Brand);
    }

    @Override
    public void display(){
        super.display();
        System.out.println("Wifi Enabled: "+Wifienabled);
        System.out.println("App Control: "+appcontrol);
    }
    @Override
    public String toString(){
        return super.toString() + ",Wifi Enabled: "+Wifienabled+ ", App Control: "+appcontrol;
    }
}
