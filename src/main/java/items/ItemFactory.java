package items;

public class ItemFactory {
    public static Item createItem(String itemType) {
        return switch(itemType) {
            case "key" -> new Item("Key", "A rusty old key", true);
            case "book" -> new Item("Book", "An ancient tome", true);
            case "torch" -> new Item("Torch", "A burning torch", false);
            default -> new Item("Unknown", "An unknown object", false);
        };
    }
}
