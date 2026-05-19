package baii1104;

public class Main {
    public static void main(String[] args) {
        // Tạo mảng quản lý danh sách thiết bị
        Device[] devices = new Device[3];
        devices[0] = new SmartPhone(1, "iPhone 15 Pro");
        devices[1] = new Laptop(2, "Dell XPS 13");
        devices[2] = new Television(3, "Samsung Smart TV 65-inch");
        for (Device device : devices) {
            device.displayInfo();
            device.turnOn();
            if (device instanceof Connectable) {
                ((Connectable) device).connectWifi();
            }
            if (device instanceof Chargeable) {
                ((Chargeable) device).charge();
            }
            device.turnOff();
        }
    }
}