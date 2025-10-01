package creational.contextual;

import java.util.*;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ContextualFactory {
    private static final Logger LOG = Logger.getLogger(ContextualFactory.class.getName());

    private static final class Selector {
        final String name;
        final Predicate<Context> predicate;
        final ProductCreator creator;
        Selector(String name, Predicate<Context> predicate, ProductCreator creator) {
            this.name = Objects.requireNonNull(name);
            this.predicate = Objects.requireNonNull(predicate);
            this.creator = Objects.requireNonNull(creator);
        }
    }

    private final List<Selector> selectors = new ArrayList<>();

    public void register(String name, Predicate<Context> predicate, ProductCreator creator) {
        selectors.add(new Selector(name, predicate, creator));
        LOG.info(() -> "Registered creator: " + name);
    }

    /**
     * Attempt creation up to maxAttempts. This method is synchronous and performs immediate retries.
     *
     * Returns Optional.empty() if no matching selector or creation failed.
     */
    public Optional<Product> createWithImmediateRetry(Context ctx, int maxAttempts) {
        Objects.requireNonNull(ctx, "ctx");
        if (maxAttempts < 1) throw new IllegalArgumentException("maxAttempts >= 1 required");
        Selector sel = findSelector(ctx).orElse(null);
        if (sel == null) {
            LOG.warning("No matching creator for context");
            return Optional.empty();
        }
        LOG.info(() -> "Selected creator: " + sel.name);
        int attempt = 0;
        while (attempt < maxAttempts) {
            attempt++;
            try {
                Product p = sel.creator.create(ctx);
                LOG.info(() -> "Creation succeeded on attempt " + attempt + " by " + sel.name);
                return Optional.ofNullable(p);
            } catch (TransientCreationException tce) {
                LOG.log(Level.WARNING, "Transient error on attempt " + attempt + ": " + tce.getMessage());
                // immediate retry (no waiting)
            } catch (RuntimeException re) {
                LOG.log(Level.SEVERE, "Non-transient failure - aborting", re);
                return Optional.empty();
            }
        }
        LOG.severe("All attempts exhausted, creation failed");
        return Optional.empty();
    }

    private Optional<Selector> findSelector(Context ctx) {
        for (Selector s : selectors) if (s.predicate.test(ctx)) return Optional.of(s);
        return Optional.empty();
    }
}
