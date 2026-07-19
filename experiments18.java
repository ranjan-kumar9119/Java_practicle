import java.util.Scanner;

// Interface 1
interface Switchable {
    void turnOn();
    void turnOff();
}

// Interface 2
interface Connectable {
    void connect();
}

// SmartLight class implementing both interfaces
class SmartLight implements Switchable, Connectable {

    public void turnOn() {
        System.out.println("Light is turned ON");
    }

    public void turnOff() {
        System.out.println("Light is turned OFF");
    }

    public void connect() {
        System.out.println("Light connected to Wi-Fi");
    }
}

// SmartTV class implementing both interfaces
class SmartTV implements Switchable, Connectable {

    public void turnOn() {
        System.out.println("TV is turned ON");
    }

    public void turnOff() {
        System.out.println("TV is turned OFF");
    }

    public void connect() {
        System.out.println("TV connected to Wi-Fi");
    }
}

public class experiments18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read device type
        String deviceType = sc.nextLine();

        Switchable device;

        // Create object based on input
        if (deviceType.equalsIgnoreCase("SmartLight")) {
            device = new SmartLight();
        } else {
            device = new SmartTV();
        }

        // Turn ON
        device.turnOn();

        // Connect (need Connectable reference)
        ((Connectable) device).connect();

        // Turn OFF
        device.turnOff();

        sc.close();
    }
}
