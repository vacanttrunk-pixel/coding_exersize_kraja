package stratergy;


public class JazzStrategy implements EqualizerStrategy {
    @Override
    public String apply(String trackName) {
        return "Playing '" + trackName + "' in Jazz mode (warm mids, soft treble).";
    }

    @Override
    public String name() { return "Jazz"; }
}