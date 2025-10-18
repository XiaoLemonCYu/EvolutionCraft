package xxy.evolutioncraft.entity.corpse;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.*;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@AutoRegisterCapability
public class CorpseLootCapability implements ICapabilityProvider, INBTSerializable<CompoundTag> {

    private CorpseLoot corpseLoot = null;

    public static Capability<CorpseLoot> capability = CapabilityManager.get(new CapabilityToken<CorpseLoot>() {});

    public CorpseLoot create() {
        if (corpseLoot == null) {
            this.corpseLoot = new CorpseLoot();
        }
        return corpseLoot;
    }
    public final LazyOptional<CorpseLoot> lootLazyOptional = LazyOptional.of(this::create);


    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        return null;
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag nbt = new CompoundTag();
        create().setNBTDate(nbt);
        return nbt;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        create().getNBTDate(nbt);
    }
}
