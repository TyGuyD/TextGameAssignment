package interactions;

import player.Player;
import rooms.Room;

public interface InteractionStrategy {
    String execute(Room room, Player player, String target);
}
