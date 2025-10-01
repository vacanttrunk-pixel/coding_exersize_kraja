package stratergy;

public class RockStrategy implements EqualizerStrategy {
    @Override
    public String apply(String trackName) {
        return "Playing '" + trackName + "' in Rock mode (mid emphasis, punchy guitars).";
    }

    @Override
    public String name() { return "Rock"; }
}