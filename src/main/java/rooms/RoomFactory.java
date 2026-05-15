package rooms;

import items.ItemFactory;

public class RoomFactory {
    public static Room createRoom(String roomType) {
        Room entrance = new Room(
                "Entrance Hall",
                "You stand in a grand entrance hall with marble floors. Doors lead north and east."
        );

        Room library = new Room(
                "Library",
                "Bookshelves line the walls. The smell of old paper fills the air."
        );

        Room corridor = new Hallway(
                "Long Corridor",
                "A narrow hallway stretches ahead. Torches flicker on the walls."
        );

        // Connect rooms
        entrance.addExit("north", corridor);
        entrance.addExit("east", library);

        corridor.addExit("south", entrance);
        corridor.addExit("east", library);

        library.addExit("west", entrance);
        library.addExit("north", corridor);

        // Seed starter items
        entrance.addItem(ItemFactory.createItem("torch"));
        library.addItem(ItemFactory.createItem("book"));
        corridor.addItem(ItemFactory.createItem("key"));

        return switch (roomType) {
            case "entrance" -> entrance;
            case "library" -> library;
            case "corridor" -> corridor;
            default -> entrance;
        };
    }
}
