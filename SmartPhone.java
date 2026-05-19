package baii1104;

public class SmartPhone extends Device implements Connectable, Chargeable {

    public SmartPhone(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(name + " đang khởi động hệ điều hành Android/iOS...");
    }

    @Override
    public void turnOff() {
        System.out.println(name + " đang tắt nguồn...");
    }

    @Override
    public void connectWifi() {
        System.out.println(name + " đã kết nối Wifi thành công.");
    }

    @Override
    public void charge() {
        System.out.println(name + " đang sạc pin qua cổng Type-C.");
    }
}