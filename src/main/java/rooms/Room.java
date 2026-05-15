package rooms;
import java.util.*;
import items.Item;

public class Room {
    private String name;
    private String description;
    private List<Item> items;
    private Map<String, Room> exits;

    public Room(String name, String description) {
        this.name = name;
        this.description = description;
        this.items = new ArrayList<>();
        this.exits = new HashMap<>();
    }

    // Encapsulation - private fields with public getters/setters
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getFullDescription() {
        return getDescription() + "\n" + getItemsDescription() + "\n" + getExitsDescription();
    }

    public void addItem(Item item) {
        if (item == null) {
            return;
        }
        items.add(item);
    }

    public Item findItem(String name) {
        return items.stream()
                .filter(item -> item.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public Item removeItem(String name) {
        Item item = findItem(name);
        if (item != null) {
            items.remove(item);
        }
        return item;
    }

    public void addExit(String direction, Room room) {
        exits.put(direction.toLowerCase(), room);
    }

    public Room getAdjacentRoom(String direction) {
        return exits.get(direction.toLowerCase());
    }

    public String getExitsDescription() {
        if (exits.isEmpty()) {
            return "You see no exits.";
        }

        List<String> directions = new ArrayList<>(exits.keySet());
        directions.sort(String.CASE_INSENSITIVE_ORDER);
        return "You can go: " + String.join(", ", directions);
    }

    public String getItemsDescription() {
        if (items.isEmpty()) return "There are no items here.";
        return "You see: " + items.stream()
                .map(Item::getName)
                .reduce((a, b) -> a + ", " + b)
                .orElse("nothing");
    }
}


