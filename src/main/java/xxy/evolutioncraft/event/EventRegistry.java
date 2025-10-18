package xxy.evolutioncraft.event;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import xxy.evolutioncraft.EvolutionCraft;

@Mod.EventBusSubscriber(modid = EvolutionCraft.MODID,bus = Mod.EventBusSubscriber.Bus.MOD)
public class EventRegistry {
    @SubscribeEvent
    public static void registerCommon(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            MinecraftForge.EVENT_BUS.register(new PartDamageSystem());
        });
    }
}
