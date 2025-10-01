package structural.bridge;

public class ThermostatDevice extends SmartDevice {
    public ThermostatDevice(ControlMode controlMode) {
        super("Thermostat", controlMode);
    }

    @Override
    public void turnOn() {
        controlMode.execute(name, "Heating ON");
    }

    @Override
    public void turnOff() {
        controlMode.execute(name, "Heating OFF");
    }
}
