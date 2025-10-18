package xxy.evolutioncraft.entity.corpse;

import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.AutoRegisterCapability;
import xxy.evolutioncraft.entity.player.NBTData;
@AutoRegisterCapability
public class CorpseLoot implements NBTData {
    private NonNullList<ItemStack> items = NonNullList.withSize(6, ItemStack.EMPTY);

    @Override
    public void getNBTDate(CompoundTag nbt) {
        NonNullList<ItemStack> items = this.getItems();
        ListTag list = new ListTag();
        for (ItemStack stack : items) {
            list.add(stack.save(new CompoundTag()));
        }
        nbt.put("CorpseLoot", list);
    }

    @Override
    public void setNBTDate(CompoundTag nbt) {
        ListTag list = nbt.getList("CorpseLoot", Tag.TAG_COMPOUND);
        NonNullList<ItemStack> items = NonNullList.withSize(list.size(), ItemStack.EMPTY);
        for (int i = 0; i < list.size(); i++) {
            items.set(i, ItemStack.of(list.getCompound(i)));
        }
        this.setItems(items);
    }

    public NonNullList<ItemStack> getItems() {
        return items;
    }

    public void setItems(NonNullList<ItemStack> items) {
        this.items = items;
    }
}
