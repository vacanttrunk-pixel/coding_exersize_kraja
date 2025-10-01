package stratergy;

public class ClassicalStrategy implements EqualizerStrategy {
    @Override
    public String apply(String trackName) {
        return "Playing '" + trackName + "' in Classical mode (balanced mids, smooth treble).";
    }

    @Override
    public String name() { return "Classical"; }
}