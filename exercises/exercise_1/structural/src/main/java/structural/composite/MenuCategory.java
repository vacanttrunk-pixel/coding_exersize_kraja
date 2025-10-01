package structural.composite;

import java.util.ArrayList;
import java.util.List;

public class MenuCategory extends MenuComponent {
    private List<MenuComponent> children = new ArrayList<>();

    public MenuCategory(String name) {
        super(name);
    }

    @Override
    public void add(MenuComponent component) {
        children.add(component);
    }

    @Override
    public void remove(MenuComponent component) {
        children.remove(component);
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "[Category] " + name);
        for(MenuComponent c : children) {
            c.print(indent + "   ");
        }
    }
}
