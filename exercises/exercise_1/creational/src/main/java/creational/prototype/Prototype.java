package creational.prototype;

public interface Prototype<T extends Prototype<T>> {
    T copy();
    void reset();
}
