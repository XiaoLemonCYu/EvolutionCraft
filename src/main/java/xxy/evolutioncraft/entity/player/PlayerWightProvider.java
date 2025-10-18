package xxy.evolutioncraft.entity.player;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.*;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AutoRegisterCapability
public class PlayerWightProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    private PlayerWight wight = null;
    public static Capability<PlayerWight> W = CapabilityManager.get(new CapabilityToken<PlayerWight>() {});
    public final LazyOptional<PlayerWight> lazyOptional = LazyOptional.of(this::createW);
    public PlayerWight createW() {
        if (wight == null) {
            this.wight = new PlayerWight();
            this.wight.setWight(0.0f);
        }
        return wight;
    }
    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == W) {
            return lazyOptional.cast();
        }else return LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag nbt = new CompoundTag();
        createW().setNBTDate(nbt);
        return nbt;
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        createW().getNBTDate(nbt);
    }
}
