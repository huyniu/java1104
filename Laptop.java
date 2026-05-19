package baii1104;

public class Laptop extends Device implements Connectable, Chargeable {

    public Laptop(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(name + " đang mở Windows/macOS...");
    }

    @Override
    public void turnOff() {
        System.out.println(name + " đang Shut down...");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " đang dò tìm mạng Wifi...");
    }

    @Override
    public void charge() {
        System.out.println(name + " đang cắm sạc Adapter.");
    }
}