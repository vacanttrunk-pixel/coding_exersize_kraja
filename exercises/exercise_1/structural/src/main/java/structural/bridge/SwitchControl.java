package structural.bridge;

public class SwitchControl implements ControlMode {
    @Override
    public void execute(String device, String action) {
        System.out.println("[SwitchControl] " + action + " on " + device);
    }
}
