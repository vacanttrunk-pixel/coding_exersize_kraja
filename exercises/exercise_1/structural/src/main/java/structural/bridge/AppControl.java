package structural.bridge;

public class AppControl implements ControlMode {
    @Override
    public void execute(String device, String action) {
        System.out.println("[AppControl] " + action + " on " + device);
    }
}
