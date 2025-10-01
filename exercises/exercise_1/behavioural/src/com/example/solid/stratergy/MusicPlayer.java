package stratergy;

import java.util.Objects;

/**
 * Context class for Strategy pattern.
 * - Depends on abstraction (EqualizerStrategy) -> DIP
 * - Allows runtime strategy switches (OCP: add new strategies without changing MusicPlayer)
 * - Single responsibility: coordinate playing using the current strategy
 */
public class MusicPlayer {
    private EqualizerStrategy strategy;

    public MusicPlayer(EqualizerStrategy initialStrategy) {
        this.strategy = Objects.requireNonNull(initialStrategy, "strategy");
        System.out.println("[MusicPlayer] Started with strategy: " + strategy.name());
    }

    public synchronized void setStrategy(EqualizerStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "strategy");
        System.out.println("[MusicPlayer] Strategy changed to: " + strategy.name());
    }

    public void play(String trackName) {
        if (trackName == null || trackName.trim().isEmpty()) {
            System.out.println("[MusicPlayer] Invalid track name");
            return;
        }
        String output = strategy.apply(trackName);
        System.out.println("[MusicPlayer] " + output);
    }

    public String currentStrategy() {
        return strategy.name();
    }
}