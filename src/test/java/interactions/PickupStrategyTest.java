package interactions;

import items.Item;
import org.junit.jupiter.api.Test;
import player.Player;
import rooms.Room;

import static org.junit.jupiter.api.Assertions.*;

class PickupStrategyTest {
    @Test
    void pickupRemovesFromRoomAndAddsToInventory() {
        Room room = new Room("Test", "Test room");
        Player player = new Player("Tester");

        room.addItem(new Item("Key", "A key", true));

        PickupStrategy strategy = new PickupStrategy();
        String result = strategy.execute(room, player, "Key");

        assertTrue(result.toLowerCase().contains("picked up") || result.toLowerCase().contains("picked"));
        assertNull(room.findItem("Key"));
        assertNotNull(player.findItem("Key"));
    }

  @Test
  void cannotPickUpNonPickupableItem() {
    Room room = new Room("Test", "Test room");
    Player player = new Player("Tester");

    room.addItem(new Item("Anvil", "Very heavy", false));

    PickupStrategy strategy = new PickupStrategy();
    String result = strategy.execute(room, player, "Anvil");

    assertTrue(result.toLowerCase().contains("can't") || result.toLowerCase().contains("cannot"));
    assertNotNull(room.findItem("Anvil"));
    assertNull(player.findItem("Anvil"));
  }
}

