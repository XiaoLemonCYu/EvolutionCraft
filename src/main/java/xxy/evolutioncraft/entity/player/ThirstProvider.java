package xxy.evolutioncraft.entity.player;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.*;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AutoRegisterCapability
public class ThirstProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static Capability<ThirstManager> ThirstManager = CapabilityManager.get(new CapabilityToken<ThirstManager>() { });

    private ThirstManager tm = null;
    private ThirstManager create() {
        if (this.tm == null) {
            tm = new ThirstManager();
        }
        return this.tm;
    }
    public final LazyOptional<ThirstManager> lazyOptional = LazyOptional.of(this::create);
    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if(cap == ThirstManager) {
            return lazyOptional.cast();
        }
        return LazyOptional.empty();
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
