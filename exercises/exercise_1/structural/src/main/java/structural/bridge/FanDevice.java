package structural.bridge;

public class FanDevice extends SmartDevice {
    public FanDevice(ControlMode controlMode) {
        super("Fan", controlMode);
    }

    @Override
    public void turnOn() {
        controlMode.execute(name, "Starting");
    }

    @Override
    public void turnOff() {
        controlMode.execute(name, "Stopping");
    }
}
