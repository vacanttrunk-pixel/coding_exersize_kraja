package creational.contextual;

public interface ProductCreator {
    Product create(Context ctx) throws TransientCreationException;
}
