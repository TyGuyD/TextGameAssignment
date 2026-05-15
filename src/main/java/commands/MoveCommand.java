package commands;
import core.GameEngine;
import rooms.Room;

public class MoveCommand extends Command {
    private String direction;

    public MoveCommand(GameEngine engine, String direction) {
        super(engine);
        this.direction = direction;
    }

    @Override
    public void execute() {
        Room nextRoom = engine.getCurrentRoom().getAdjacentRoom(direction);
        if (nextRoom != null) {
            engine.moveToRoom(nextRoom);
        } else {
            System.out.println("You cannot go that way.");
        }
    }
}
