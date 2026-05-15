package core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameEngineTest {
    @Test
    void singletonReturnsSameInstance() {
        GameEngine a = GameEngine.getInstance();
        GameEngine b = GameEngine.getInstance();
        assertSame(a, b);
    }
}

