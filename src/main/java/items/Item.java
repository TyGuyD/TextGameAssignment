package items;

public class Item {
    private String name;
    private String description;
    private boolean canPickup;

    public Item(String name, String description, boolean canPickup) {
        this.name = name;
        this.description = description;
        this.canPickup = canPickup;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean canPickup() {
        return canPickup;
    }
}

