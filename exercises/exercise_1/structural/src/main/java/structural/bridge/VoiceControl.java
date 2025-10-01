package structural.bridge;

public class VoiceControl implements ControlMode {
    @Override
    public void execute(String device, String action) {
        System.out.println("[VoiceControl] " + action + " on " + device);
    }
}
