package creational.prototype;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import java.util.logging.Logger;

public class PrototypePool<T extends Prototype<T>> {
    private static final Logger LOG = Logger.getLogger(PrototypePool.class.getName());

    private final Deque<T> pool;
    private final T template;
    private final int capacity;
    private final boolean allowCreateBeyondPool;

    public PrototypePool(int capacity, T template, boolean allowCreateBeyondPool) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity>0");
        this.capacity = capacity;
        this.template = Objects.requireNonNull(template);
        this.allowCreateBeyondPool = allowCreateBeyondPool;
        this.pool = new ArrayDeque<>(capacity);
        for (int i = 0; i < capacity; i++) pool.addLast(template.copy());
    }

    /**
     * Borrow immediately. Returns null if none available and creation beyond pool is not allowed.
     */
    public T borrow() {
        T item = pool.pollFirst();
        if (item == null && allowCreateBeyondPool) {
            LOG.info("Pool empty; creating new instance via prototype.copy()");
            return template.copy();
        }
        return item;
    }

    /**
     * Release back to pool. If pool is full, the released instance is discarded.
     */
    public void release(T instance) {
        if (instance == null) return;
        try {
            instance.reset();
            if (pool.size() < capacity) pool.addLast(instance);
            else LOG.fine("Pool full; dropping released instance");
        } catch (Exception e) {
            LOG.warning("Error resetting instance: " + e.getMessage());
        }
    }

    public int available() { return pool.size(); }
}
