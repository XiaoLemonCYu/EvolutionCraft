package xxy.evolutioncraft.entity.player;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BrainPointProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static Capability<BrainPowerPoints> brainPointProviderCapability = CapabilityManager.get(new CapabilityToken<BrainPowerPoints>() {});
    public BrainPowerPoints brainPowerPoints = null;
    public BrainPowerPoints create() {
        if (brainPowerPoints == null) {
            this.brainPowerPoints = new BrainPowerPoints();
        }
        return brainPowerPoints;
    }
    public final LazyOptional<BrainPowerPoints> lazyOptional = LazyOptional.of(this::create);


    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == brainPointProviderCapability) {
            return lazyOptional.cast();
        }else return LazyOptional.empty();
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
