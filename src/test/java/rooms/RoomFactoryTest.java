package rooms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomFactoryTest {
    @Test
    void entranceHasConnectedExits() {
        Room entrance = RoomFactory.createRoom("entrance");
        assertNotNull(entrance);

        assertNotNull(entrance.getAdjacentRoom("north"));
        assertNotNull(entrance.getAdjacentRoom("east"));
        assertNull(entrance.getAdjacentRoom("west"));
    }
}

