package baii1104;

public class Television extends Device implements Connectable {

    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(name + " đang bật màn hình lên...");
    }

    @Override
    public void turnOff() {
        System.out.println(name + " đã tắt màn hình.");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " đã kết nối mạng LAN/Wifi để xem Youtube.");
    }
}