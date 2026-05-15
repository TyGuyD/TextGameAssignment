package interactions;
import rooms.Room;
import player.Player;
import items.Item;

public class InspectStrategy implements InteractionStrategy {
    @Override
    public String execute(Room room, Player player, String target) {
        Item item = room.findItem(target);
        if (item != null) {
            return "You inspect the " + target + ": " + item.getDescription();
        }
        return "There is no " + target + " here to inspect.";
    }
}
