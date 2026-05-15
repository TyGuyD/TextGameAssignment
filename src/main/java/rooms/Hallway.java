package rooms;

public class Hallway extends Room {
    // Liskov Substitution Principle - Hallway is a special Room
    public Hallway(String name, String description) {
        super(name, description);
    }

}