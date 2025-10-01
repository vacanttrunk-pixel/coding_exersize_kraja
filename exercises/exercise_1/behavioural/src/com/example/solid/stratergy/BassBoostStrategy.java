package stratergy;


public class BassBoostStrategy implements EqualizerStrategy {
    @Override
    public String apply(String trackName) {
        return "Playing '" + trackName + "' with BassBoost (+6dB low frequencies).";
    }

    @Override
    public String name() { return "BassBoost"; }
}