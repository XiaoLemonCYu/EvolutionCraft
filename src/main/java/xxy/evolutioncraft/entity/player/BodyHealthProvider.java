package xxy.evolutioncraft.entity.player;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.*;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AutoRegisterCapability
public class BodyHealthProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static Capability<BodyHealth> bh = CapabilityManager.get(new CapabilityToken<BodyHealth>() {});
    private BodyHealth bodyHealth = null;
    public BodyHealth createBH() {
        if (bodyHealth == null) {
            this.bodyHealth = new BodyHealth();
        }
        return bodyHealth;
    }
    public final LazyOptional<BodyHealth> lazyOptional = LazyOptional.of(this::createBH);

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == bh) {
            return lazyOptional.cast();
        }
        return LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag nbt = new CompoundTag();
        createBH().setNBTDate(nbt);
        return nbt;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        createBH().getNBTDate(nbt);
    }
}
