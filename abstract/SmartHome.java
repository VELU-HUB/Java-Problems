abstract class Device {

    final int deviceId;
    String deviceName;

    Device(int deviceId, String deviceName) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
    }

    void switchOff() {
        System.out.println(deviceName + " is switched OFF");
    }

    abstract void switchOn();

    void displayDevice() {
        System.out.println("Device ID: " + deviceId);
        System.out.println("Device Name: " + deviceName);
    }
}

class Light extends Device {

    Light(int id) {
        super(id, "Light");
    }

    @Override
    void switchOn() {
        System.out.println("Light is ON - Brightness activated");
    }
}

class Fan extends Device {

    Fan(int id) {
        super(id, "Fan");
    }

    @Override
    void switchOn() {
        System.out.println("Fan is ON - Air circulation started");
    }
}

class AirConditioner extends Device {

    AirConditioner(int id) {
        super(id, "Air Conditioner");
    }

    @Override
    void switchOn() {
        System.out.println("AC is ON - Cooling started");
    }
}

public class SmartHome {
    public static void main(String[] args) {

        Device d1 = new Light(101);
        Device d2 = new Fan(102);
        Device d3 = new AirConditioner(103);

        d1.displayDevice();
        d1.switchOn();
        d1.switchOff();

        System.out.println();

        d2.displayDevice();
        d2.switchOn();
        d2.switchOff();

        System.out.println();

        d3.displayDevice();
        d3.switchOn();
        d3.switchOff();
    }
}
