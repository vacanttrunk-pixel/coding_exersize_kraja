package structural.bridge;

public abstract class SmartDevice {
    protected ControlMode controlMode;
    protected String name;

    public SmartDevice(String name, ControlMode controlMode) {
        if(name == null || controlMode == null) {
            throw new IllegalArgumentException("Device name and control mode cannot be null");
        }
        this.name = name;
        this.controlMode = controlMode;
    }

    public abstract void turnOn();
    public abstract void turnOff();
}
