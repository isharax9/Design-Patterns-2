package bridge_pattern;

// --- 1. Implementor Interface ---
// The 'Device' interface defines the common contract for all concrete implementations.
// This decouples the 'what' (remote control actions) from the 'how' (device specific operations).
interface Device {
    void turnOn();
    void turnOff();
    boolean isPowerOn();
    void printStatus(); // Added for better demonstration of state
}

// --- 2. Concrete Implementors ---
// These are the concrete implementations that implement the 'Device' interface.
// They represent specific types of devices.

class Television implements Device {
    private boolean powerOn = false;

    @Override
    public void turnOn() {
        if (!powerOn) {
            System.out.println("TV: Turning On.");
            powerOn = true;
        } else {
            System.out.println("TV: Already On.");
        }
    }

    @Override
    public void turnOff() {
        if (powerOn) {
            System.out.println("TV: Turning Off.");
            powerOn = false;
        } else {
            System.out.println("TV: Already Off.");
        }
    }

    @Override
    public boolean isPowerOn() {
        return powerOn;
    }

    @Override
    public void printStatus() {
        System.out.println("TV is currently " + (powerOn ? "on" : "off") + ".");
    }
}

class MusicStereo implements Device {
    private boolean powerOn = false;

    @Override
    public void turnOn() {
        if (!powerOn) {
            System.out.println("Music Stereo: Turning On.");
            powerOn = true;
        } else {
            System.out.println("Music Stereo: Already On.");
        }
    }

    @Override
    public void turnOff() {
        if (powerOn) {
            System.out.println("Music Stereo: Turning Off.");
            powerOn = false;
        } else {
            System.out.println("Music Stereo: Already Off.");
        }
    }

    @Override
    public boolean isPowerOn() {
        return powerOn;
    }

    @Override
    public void printStatus() {
        System.out.println("Music Stereo is currently " + (powerOn ? "on" : "off") + ".");
    }
}

// --- 3. Abstraction Abstract Class ---
// The 'RemoteControl' abstract class defines the abstraction.
// It contains a reference to a 'Device' (the implementor), forming the "bridge".
// Its methods delegate the actual work to the linked 'Device' object.
abstract class RemoteControl {
    protected Device device; // The bridge: a reference to the implementor

    public RemoteControl(Device device) {
        this.device = device;
    }

    // Common remote operations that delegate to the device
    public void togglePower() {
        if (device.isPowerOn()) {
            device.turnOff();
        } else {
            device.turnOn();
        }
    }

    public void displayStatus() {
        device.printStatus();
    }
}

// --- 4. Refined Abstractions ---
// These are concrete remote control types that extend the 'RemoteControl' abstraction.
// They can add specific functionalities or variations of remote control.

class BasicRemote extends RemoteControl {
    public BasicRemote(Device device) {
        super(device);
        System.out.println("Initialized Basic Remote for: " + device.getClass().getSimpleName());
    }

    // Basic remote might only offer power control, which is already handled by togglePower()
    // in the parent RemoteControl class. No new methods are strictly necessary here unless
    // it overrides existing behavior or adds new basic functions.
}

class AdvancedRemote extends RemoteControl {
    public AdvancedRemote(Device device) {
        super(device);
        System.out.println("Initialized Advanced Remote for: " + device.getClass().getSimpleName());
    }

    // Adds a specific functionality unique to an advanced remote
    public void mute() {
        if (device.isPowerOn()) {
            System.out.println("Advanced Remote: Muting " + device.getClass().getSimpleName() + ".");
            // In a real application, the Device interface would need a 'mute' method.
            // For this example, we'll just print a message.
        } else {
            System.out.println(device.getClass().getSimpleName() + " is off, cannot mute.");
        }
    }
}

// --- Main Class to demonstrate the Bridge Pattern ---
public class Bridge {
    public static void main(String[] args) {
        System.out.println("--- Bridge Design Pattern Demonstration ---");
        System.out.println("-----------------------------------------\n");

        // Step 1: Create concrete implementations (Devices)
        // These are the 'how' part of the bridge.
        Device livingRoomTv = new Television();
        Device bedroomStereo = new MusicStereo();

        System.out.println("\n--- Scenario 1: Using Basic Remote with TV ---");
        // Step 2: Create an abstraction (RemoteControl) and link it to an implementation (Device)
        // This is where the bridge is formed: a BasicRemote instance is constructed with a Television instance.
        RemoteControl basicTvRemote = new BasicRemote(livingRoomTv);
        basicTvRemote.displayStatus(); // Check initial state
        basicTvRemote.togglePower();   // Turn on the TV
        basicTvRemote.displayStatus(); // Check new state
        basicTvRemote.togglePower();   // Turn off the TV
        basicTvRemote.displayStatus(); // Check final state

        System.out.println("\n--- Scenario 2: Using Basic Remote with Music Stereo ---");
        // The same BasicRemote abstraction can now control a different Device implementation.
        // This shows the independence of abstraction from implementation.
        RemoteControl basicStereoRemote = new BasicRemote(bedroomStereo);
        basicStereoRemote.displayStatus();
        basicStereoRemote.togglePower();
        basicStereoRemote.displayStatus();
        basicStereoRemote.togglePower();
        basicStereoRemote.displayStatus();

        System.out.println("\n--- Scenario 3: Using Advanced Remote with TV ---");
        // Demonstrating a different refined abstraction type with the same Device implementation.
        // This shows how new remote types (abstractions) can be added without modifying existing devices.
        AdvancedRemote advancedTvRemote = new AdvancedRemote(livingRoomTv);
        advancedTvRemote.displayStatus();
        advancedTvRemote.togglePower(); // Uses method from parent RemoteControl
        advancedTvRemote.displayStatus();
        advancedTvRemote.mute();        // Uses method specific to AdvancedRemote
        advancedTvRemote.togglePower();
        advancedTvRemote.displayStatus();

        System.out.println("\n--- Scenario 4: Using Advanced Remote with Music Stereo ---");
        // Combining Advanced Remote with a Music Stereo.
        // This highlights the flexibility of combining any abstraction with any implementation.
        AdvancedRemote advancedStereoRemote = new AdvancedRemote(bedroomStereo);
        advancedStereoRemote.displayStatus();
        advancedStereoRemote.togglePower();
        advancedStereoRemote.mute();
        advancedStereoRemote.togglePower();
        advancedStereoRemote.displayStatus();

        System.out.println("\n-----------------------------------------");
        System.out.println("Bridge Pattern successfully demonstrated.");
    }
}