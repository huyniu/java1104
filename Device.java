package baii1104;

public abstract class Device {
    protected int id;
    protected String name;

    public Device(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract void turnOn();
    public abstract void turnOff();

    public void displayInfo() {
        System.out.println("Thiết bị: " + name + " (ID: " + id + ")");
    }
}
