package xxy.evolutioncraft.entity.player;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.AutoRegisterCapability;

@AutoRegisterCapability
public class PlayerWight implements NBTData{
    private float wight;
    public static float MAX = 10.0f;
    public static final float MIN = 0.0f;
    public static final float DEFAULT = 0.5f;
    public PlayerWight(float value) {
        this.setWight(value);
    }
    public PlayerWight() {
        wight = 0.0f;
    }
    public float getWight() {
        return wight;
    }
    public void setWight(float wight) {
        if (wight >= MAX) {
            this.wight = MAX;
        }else if(wight <=MIN){
            this.wight = MIN;
        }else {
            this.wight = wight;
        }
    }
    public void addWight(float add) {
        if (wight+add >= MAX) {
            this.wight = MAX;
        }else if(wight+add <=MIN){
            this.wight = MIN;
        }else {
            this.wight += add;
        }

    }
    public void reduceWight(float re) {
        if(wight-re <=MIN){
            this.wight = MIN;
        }else {
            this.wight -= re;
        }

    }

    public float getMAX() {
        return MAX;
    }

    public void setMAX(float MAX) {
        this.MAX = MAX;
    }

    public void getNBTDate(CompoundTag nbt) {
        this.setMAX(nbt.getFloat("max_wight"));
    }
    public void setNBTDate(CompoundTag nbt) {
        nbt.putFloat("max_wight",MAX);
    }


    public void copyFrom(PlayerWight oldStore) {
        this.setWight(oldStore.getWight());
    }


    public static float upWightData (ServerPlayer serverPlayer) {
        Inventory inventory =  serverPlayer.getInventory();
        Iterable<ItemStack> serverPlayerArmorSlots =  serverPlayer.getArmorSlots();
        Iterable<ItemStack> serverPlayerHandSlots =  serverPlayer.getHandSlots();
        float total = 0.0f;
        for (int i = 0; i < inventory.items.size(); i++) {
            if (!inventory.items.get(i).isEmpty()) {
                total +=0.5f*inventory.items.get(i).getCount();
            }
        }
//        while (serverPlayerArmorSlots.iterator().hasNext()) {
//            if (!serverPlayerArmorSlots.iterator().next().isEmpty()) {
//                total +=0.5f*serverPlayerArmorSlots.iterator().next().getCount();
//            }
//        }
//        while (serverPlayerHandSlots.iterator().hasNext()) {
//            total +=0.5f*serverPlayerHandSlots.iterator().next().getCount();
//
//        }
        return total;
    }
}
