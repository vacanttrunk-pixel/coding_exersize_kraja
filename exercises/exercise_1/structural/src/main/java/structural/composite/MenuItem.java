package structural.composite;

public class MenuItem extends MenuComponent {
    public MenuItem(String name) {
        super(name);
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "- Item: " + name);
    }
}
