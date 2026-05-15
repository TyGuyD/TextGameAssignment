package player;
import java.util.*;
import items.Item;

public class Player {
    private String name;
    private List<Item> inventory;

    public Player(String name) {
        this.name = name;
        this.inventory = new ArrayList<>();
    }

    public void addItem(Item item) {
        inventory.add(item);
    }

    public Item findItem(String name) {
        return inventory.stream()
                .filter(item -> item.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public List<Item> getInventory() {
        return new ArrayList<>(inventory); // Return copy for encapsulation
    }

    public String getInventoryDescription() {
        if (inventory.isEmpty()) return "Your inventory is empty.";
        return "Inventory: " + inventory.stream()
                .map(Item::getName)
                .reduce((a, b) -> a + ", " + b)
                .orElse("nothing");
    }
}

