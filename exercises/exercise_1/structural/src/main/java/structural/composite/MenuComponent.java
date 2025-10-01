package structural.composite;

public abstract class MenuComponent {
    protected String name;

    public MenuComponent(String name) {
        if(name == null) throw new IllegalArgumentException("Name cannot be null");
        this.name = name;
    }

    public void add(MenuComponent component) {
        throw new UnsupportedOperationException("Not supported");
    }

    public void remove(MenuComponent component) {
        throw new UnsupportedOperationException("Not supported");
    }

    public abstract void print(String indent);
}
