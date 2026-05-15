package interactions;

import player.Player;
import rooms.Room;

public class LookStrategy implements InteractionStrategy {
    @Override
    public String execute(Room room, Player player, String target) {
        return room.getDescription() + "\n" + room.getItemsDescription();
    }
}
