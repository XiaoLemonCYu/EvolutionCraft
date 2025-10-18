package xxy.evolutioncraft;

import com.mojang.logging.LogUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;
import org.slf4j.Logger;
import org.spongepowered.asm.launch.MixinBootstrap;
import org.spongepowered.asm.mixin.Mixins;
import xxy.evolutioncraft.entity.corpse.CorpseLoot;
import xxy.evolutioncraft.entity.corpse.CorpseLootCapability;
import xxy.evolutioncraft.entity.player.*;
import xxy.evolutioncraft.event.ModBusListener;
import xxy.evolutioncraft.event.ModEvent;
import xxy.evolutioncraft.event.PartDamageSystem;
import xxy.evolutioncraft.item.Items;
import xxy.evolutioncraft.net.packet.*;

@Mod(EvolutionCraft.MODID)
public class EvolutionCraft
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "evolutioncraft";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final int DAY = 24000;
    public static void sendPlayerMessage(ServerPlayer player,String s) {
        player.sendSystemMessage(Component.literal(s));
    }
    public static float INSTANT_DEATH_HEIGHT = 10.0f;
    public static int DELAY_TIME = 200;

    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(MODID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    public EvolutionCraft() {
        MixinBootstrap.init();
        Mixins.addConfiguration("evolutioncraft.mixins.json");
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::commonSetup);
        Items.register(modEventBus);
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(ModEvent.class);
        MinecraftForge.EVENT_BUS.register(ModBusListener.class);
        CHANNEL.registerMessage(0, PacketThirst.class, PacketThirst::encode, PacketThirst::decode, PacketThirst::handle);
        CHANNEL.registerMessage(1, PacketPlayerWight.class,PacketPlayerWight::encode,PacketPlayerWight::decode,PacketPlayerWight::handle);
        CHANNEL.registerMessage(2, PacketBodyHealth.class,PacketBodyHealth::encode,PacketBodyHealth::decode,PacketBodyHealth::handle);
        CHANNEL.registerMessage(3, PacketDisease.class,PacketDisease::encode,PacketDisease::decode,PacketDisease::handle);
        CHANNEL.registerMessage(4, PacketCorpseLoot.class,PacketCorpseLoot::encode,PacketCorpseLoot::decode,PacketCorpseLoot::handle);
    }
    private void commonSetup(final FMLCommonSetupEvent event)
    {
        event.enqueueWork(()->{
        });
    }

    public static void syncThirstData(ServerPlayer player) {
        player.getCapability(ThirstProvider.ThirstManager).ifPresent(data -> {
            CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new PacketThirst(data.getThirst()));
        });
    }
    public static void syncWightData(ServerPlayer player) {
        player.getCapability(PlayerWightProvider.W).ifPresent(data -> {
            CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new PacketPlayerWight(data.getWight()));
        });
    }
    public static void syncHealthData(ServerPlayer player) {
        player.getCapability(BodyHealthProvider.bh).ifPresent(data -> {
            CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new PacketBodyHealth(data.arrayIntData(),player.getUUID()));
        });
    }
    public static void syncPlayerDisease(ServerPlayer player) {
        player.getCapability(DiseaseProvider.capability).ifPresent(data -> {
            CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new PacketDisease(data.getDisease(),player.getUUID()));
        });
    }
    public static void syncEntityCorpseLoot(LivingEntity entity) {
        entity.getCapability(DiseaseProvider.capability).ifPresent(data -> {
            CHANNEL.send(PacketDistributor.TRACKING_ENTITY.with(() -> entity), new PacketDisease(data.getDisease(),entity.getUUID()));
        });

    }
}