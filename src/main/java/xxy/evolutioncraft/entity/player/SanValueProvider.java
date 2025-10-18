package xxy.evolutioncraft.entity.player;

import com.sun.jdi.connect.spi.TransportService;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.*;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AutoRegisterCapability
public class SanValueProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static Capability<SanValue> capability = CapabilityManager.get(new CapabilityToken<SanValue>(){});
    private SanValue sanValue = null;
    private SanValue create() {
        if (this.sanValue == null) {
            sanValue = new SanValue();
        }
        return this.sanValue;
    }
    public final LazyOptional<SanValue> lazyOptional = LazyOptional.of(this::create);

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if(cap == capability) {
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
