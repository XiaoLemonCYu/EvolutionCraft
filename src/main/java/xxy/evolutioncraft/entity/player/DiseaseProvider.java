package xxy.evolutioncraft.entity.player;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.*;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.common.util.LazyOptional;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AutoRegisterCapability
public class DiseaseProvider implements ICapabilityProvider, INBTSerializable<CompoundTag> {
    public static Capability<PlayerDiseaseManager> capability = CapabilityManager.get(new CapabilityToken<PlayerDiseaseManager>() {});
    private PlayerDiseaseManager playerDiseaseManager = null;
    public PlayerDiseaseManager create() {
        if (playerDiseaseManager == null) {
            this.playerDiseaseManager = new PlayerDiseaseManager();
        }
        return playerDiseaseManager;
    }
    public final LazyOptional<PlayerDiseaseManager> lazyOptional = LazyOptional.of(this::create);



    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if (cap == capability) {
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
