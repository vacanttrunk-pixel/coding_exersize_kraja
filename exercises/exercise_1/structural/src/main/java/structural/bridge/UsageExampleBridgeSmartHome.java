package structural.bridge;

public class UsageExampleBridgeSmartHome {
    public static void main(String[] args) {
        SmartDevice light = new LightDevice(new VoiceControl());
        SmartDevice fan = new FanDevice(new AppControl());
        SmartDevice thermostat = new ThermostatDevice(new SwitchControl());

        light.turnOn();
        fan.turnOn();
        thermostat.turnOn();

        light.turnOff();
        fan.turnOff();
        thermostat.turnOff();
    }
}
