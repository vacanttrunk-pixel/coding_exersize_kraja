package structural.bridge;

public class LightDevice extends SmartDevice {
    public LightDevice(ControlMode controlMode) {
        super("Light", controlMode);
    }

    @Override
    public void turnOn() {
        controlMode.execute(name, "Turning ON");
    }

    @Override
    public void turnOff() {
        controlMode.execute(name, "Turning OFF");
    }
}
