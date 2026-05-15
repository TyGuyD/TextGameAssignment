package interactions;

import items.Item;
import player.Player;
import rooms.Room;

public class PickupStrategy implements InteractionStrategy {
    @Override
    public String execute(Room room, Player player, String target) {
    Item item = room.findItem(target);
    if (item == null) {
      return "There is no " + target + " to pick up.";
    }

    if (!item.canPickup()) {
      return "You can't pick up the " + item.getName() + ".";
    }

    room.removeItem(target);
    player.addItem(item);
    return "You picked up the " + item.getName() + ".";
    }
}