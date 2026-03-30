public class Demo {
    public static void main(String[] args) {

        Appliance a = new Appliance("LG", 2000);

        WashingMachine wm = new WashingMachine("Samsung", 1500, 7, new String[]{"Quick","Normal","Delicate"});

        SmartWashingMachine swm = new SmartWashingMachine("Haier", 2500, 9, new String[]{"Quick","Eco","Heavy"}, true, true);

        a.turnon();
        a.display();
        System.out.println(a);
        a.turnoff();

        wm.turnon();
        wm.display();
        System.out.println(wm);
        wm.turnoff();

        swm.turnon();
        swm.display();
        System.out.println(swm);
        swm.turnoff();


    }
}