package stratergy;
/**
 * Strategy interface — small and focused (Interface Segregation).
 * The music player depends on this abstraction (Dependency Inversion).
 */
public interface EqualizerStrategy {
    /**
     * Returns a description of how the track will be played.
     * In a real system this would operate on audio buffers.
     */
    String apply(String trackName);

    String name();
}
