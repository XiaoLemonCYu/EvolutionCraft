package xxy.evolutioncraft.entity.player;

import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.AutoRegisterCapability;

@AutoRegisterCapability
public class SanValue implements NBTData{
    public static final int MIN = 0;
    public static final int MAX = 100;
    private int san = 0;

    public int getSan() {
        return san;
    }
    public void addSan(int add) {
        if (this.san + add >= MAX) {
            this.san = MAX;
        }else this.san+=add;
    }
    public void reduceSan(int reduce) {
        if (this.san - reduce<=MIN) {
            this.san = MIN;
        }else this.san -= reduce;
    }

    public void setSan(int san) {
        if (san <= MIN) {
            this.san = MIN;
        }else if (san >= MAX) {
            this.san = MAX;
        }else {
            this.san = san;
        }
    }

    public void getNBTDate(CompoundTag nbt) {
        this.setSan(nbt.getInt("san"));
    }
    public void setNBTDate(CompoundTag nbt) {
        nbt.putFloat("san",san);
    }
}
