package xxy.evolutioncraft.entity.player;

import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.AutoRegisterCapability;

@AutoRegisterCapability
public class ThirstManager implements NBTData{
    private float thirst;
    public static final float MAX = 100.0f;
    public static final float MIN = 0.0f;
    public static final float REBORN = 50.0f;
    public ThirstManager(float value) {
        this.setThirst(value);
    }
    public ThirstManager() {
        thirst = 100.0f;
    }
    public float getThirst() {
        return thirst;
    }
    public void setThirst(float thirst) {
        if (thirst >= 100.0f) {
            this.thirst = MAX;
        }else if(thirst <=MIN){
            this.thirst = MIN;
        }else {
            this.thirst = thirst;
        }
    }
    public void addThirst(float add) {
        if (thirst+add >= 100.0f) {
            this.thirst = MAX;
        }else if(thirst+add <=MIN){
            this.thirst = MIN;
        }else {
            this.thirst += add;
        }

    }
    public void reduceThirst(float re) {
        if(thirst-re <=MIN){
            this.thirst = MIN;
        }else {
            this.thirst -= re;
        }

    }
    public void getNBTDate(CompoundTag nbt) {
        this.setThirst(nbt.getFloat("thirst"));
    }
    public void setNBTDate(CompoundTag nbt) {
        nbt.putFloat("thirst",thirst);
    }


    public void copyFrom(ThirstManager oldStore) {
        this.setThirst(oldStore.getThirst());
    }
}
