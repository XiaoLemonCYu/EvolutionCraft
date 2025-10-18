package xxy.evolutioncraft.entity.player;

import net.minecraft.nbt.CompoundTag;

public class BrainPowerPoints implements NBTData{
    public static final int MIN = 0;
    private int brain_points;

    public int getBrainPoints() {
        return brain_points;
    }

    public void setBrainPoints(int brain_points) {
        if (brain_points<=MIN) {
            this.brain_points = 0;
        }
        this.brain_points = brain_points;
    }
    public void addPoint(int brain_points) {
        this.brain_points += brain_points;
    }
    public void getNBTDate(CompoundTag nbt) {
        this.setBrainPoints(nbt.getInt("brain_point"));
    }
    public void setNBTDate(CompoundTag nbt) {
        nbt.putInt("brain_point", getBrainPoints());
    }
}
