package xxy.evolutioncraft.client;

import xxy.evolutioncraft.entity.player.ThirstManager;

public class ClientThirst {
    private static float playerThirst;
    public static void set(float thirst) {
        ClientThirst.playerThirst = thirst;
    }
    // 获得饥渴值的数值
    public static float getPlayerThirst() {
        return playerThirst;
    }
}
