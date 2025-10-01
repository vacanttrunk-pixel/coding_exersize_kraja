package structural.composite;

public class UsageExampleCompositeMenu {
    public static void main(String[] args) {
        MenuCategory mainMenu = new MenuCategory("Main Menu");

        MenuCategory starters = new MenuCategory("Starters");
        starters.add(new MenuItem("Spring Rolls"));
        starters.add(new MenuItem("Garlic Bread"));

        MenuCategory drinks = new MenuCategory("Drinks");
        drinks.add(new MenuItem("Coke"));
        drinks.add(new MenuItem("Orange Juice"));

        MenuCategory combos = new MenuCategory("Special Combos");
        combos.add(new MenuItem("Burger + Fries"));
        combos.add(new MenuItem("Pizza + Coke"));

        mainMenu.add(starters);
        mainMenu.add(drinks);
        mainMenu.add(combos);

        mainMenu.print("");
    }
}
