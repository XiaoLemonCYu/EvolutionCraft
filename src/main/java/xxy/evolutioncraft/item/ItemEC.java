package xxy.evolutioncraft.item;

import net.minecraft.world.item.Item;

public class ItemEC extends Item implements ItemWight {
    private final float wight;
    public ItemEC(Properties p_41383_, float wight) {
        super(p_41383_);
        this.wight = wight;
    }

    @Override
    public float getWight() {
        return this.wight;
    }
}
