package xxy.evolutioncraft.event;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;
import org.apache.commons.lang3.tuple.Pair;
import xxy.evolutioncraft.EvolutionCraft;
import xxy.evolutioncraft.client.PlayerInformationScreen;
import xxy.evolutioncraft.entity.EntityInit;
import xxy.evolutioncraft.entity.corpse.AnimalCorpseEntity;
import xxy.evolutioncraft.entity.player.*;
import xxy.evolutioncraft.item.ItemEC;
import xxy.evolutioncraft.item.ItemWight;

import javax.annotation.Nullable;
import java.awt.*;
import java.util.Map;

@Mod.EventBusSubscriber(modid = EvolutionCraft.MODID)
public class ModEvent {
    @SubscribeEvent
    public static void onAttachCapabilitiesOnPlayer(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player) {
            if (!event.getObject().getCapability(ThirstProvider.ThirstManager).isPresent()) {
                event.addCapability(new ResourceLocation(EvolutionCraft.MODID,"thirst"),new ThirstProvider());
            }
            if (!event.getObject().getCapability(BodyHealthProvider.bh).isPresent()) {
                event.addCapability(new ResourceLocation(EvolutionCraft.MODID,"body_health"),new BodyHealthProvider());
            }
            if (!event.getObject().getCapability(PlayerWightProvider.W).isPresent()) {
                event.addCapability(new ResourceLocation(EvolutionCraft.MODID,"wight"),new PlayerWightProvider());
            }
            if (!event.getObject().getCapability(BrainPointProvider.brainPointProviderCapability).isPresent()) {
                event.addCapability(new ResourceLocation(EvolutionCraft.MODID,"brain_point"),new BrainPointProvider());
            }
            if (!event.getObject().getCapability(DiseaseProvider.capability).isPresent()) {
                event.addCapability(new ResourceLocation(EvolutionCraft.MODID,"player_disease"), new DiseaseProvider());
            }
            if (!event.getObject().getCapability(SanValueProvider.capability).isPresent()) {
                event.addCapability(new ResourceLocation(EvolutionCraft.MODID,"player_san"), new SanValueProvider());
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerCloned(PlayerEvent.Clone event) {
        if(!event.isWasDeath()) {
            /*
            注意，这个从末地里返回的代码还没有测试过
             */
            event.getOriginal().getCapability(ThirstProvider.ThirstManager).ifPresent(oldStore -> {
                event.getOriginal().getCapability(ThirstProvider.ThirstManager).ifPresent(newStore -> {
                    newStore.setThirst(oldStore.getThirst());
                });
            });
            event.getOriginal().getCapability(PlayerWightProvider.W).ifPresent(oldStore -> {
                event.getOriginal().getCapability(PlayerWightProvider.W).ifPresent(newStore -> {
                    newStore.setWight(oldStore.getWight());
                });
            });

            event.getOriginal().getCapability(BodyHealthProvider.bh).ifPresent(oldStore -> {
                event.getOriginal().getCapability(BodyHealthProvider.bh).ifPresent(newStore -> {
                    newStore.setBody(oldStore.getBody());
                    newStore.setHead(oldStore.getHead());
                    newStore.setLeft_arm(oldStore.getLeft_arm());
                    newStore.setRight_arm(oldStore.getRight_arm());
                    newStore.setRight_leg(oldStore.getRight_leg());
                    newStore.setLeft_leg(oldStore.getLeft_leg());
                });
            });
            event.getOriginal().getCapability(DiseaseProvider.capability).ifPresent(oldStore->{
                event.getEntity().getCapability(DiseaseProvider.capability).ifPresent(newStore ->{
                    newStore.setDisease(oldStore.getDisease());
                });
            });
            event.getOriginal().getCapability(BrainPointProvider.brainPointProviderCapability).ifPresent(oldStore->{
                event.getEntity().getCapability(BrainPointProvider.brainPointProviderCapability).ifPresent(newStore ->{
                    newStore.setBrainPoints(oldStore.getBrainPoints());
                });
            });
            event.getOriginal().getCapability(SanValueProvider.capability).ifPresent(oldStore->{
                event.getEntity().getCapability(SanValueProvider.capability).ifPresent(newStore ->{
                    newStore.setSan(oldStore.getSan());
                });
            });

        }else {
            //这里getEntity获取到的是重生的玩家实体
            event.getEntity().getCapability(ThirstProvider.ThirstManager).ifPresent(newStore ->{
                newStore.setThirst(ThirstManager.REBORN);
                event.getEntity().sendSystemMessage(Component.literal("you was died , reduce your thirst"));
            });
            event.getEntity().getCapability(BodyHealthProvider.bh).ifPresent(newStore ->{
                newStore.setHead(BodyHealth.MAX_IM);
                newStore.setBody(BodyHealth.MAX_IM);
                newStore.setLeft_leg(BodyHealth.MAX_UN);
                newStore.setRight_leg(BodyHealth.MAX_UN);
                newStore.setRight_arm(BodyHealth.MAX_UN);
                newStore.setLeft_arm(BodyHealth.MAX_UN);
            });
            event.getOriginal().getCapability(BrainPointProvider.brainPointProviderCapability).ifPresent(oldStore->{
                event.getEntity().getCapability(BrainPointProvider.brainPointProviderCapability).ifPresent(newStore ->{
                    newStore.setBrainPoints(oldStore.getBrainPoints());
                });
            });
            event.getOriginal().getCapability(SanValueProvider.capability).ifPresent(oldStore->{
                event.getEntity().getCapability(SanValueProvider.capability).ifPresent(newStore ->{
                    newStore.setSan(oldStore.getSan());
                });
            });

        }
    }
    static int count = 0;


    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if(event.side == LogicalSide.SERVER) {
            if (event.phase == TickEvent.Phase.START) {
                if(event.side == LogicalSide.SERVER) {
                    ModEvent.upDataDisease((ServerPlayer) event.player);
                }
            }

            if (event.phase == TickEvent.Phase.END) {
                if (count == EvolutionCraft.DELAY_TIME) {
                    if (!event.player.isCreative()) {
                        event.player.getCapability(BodyHealthProvider.bh).ifPresent(bodyHealth -> {
                        });
                        event.player.getCapability(ThirstProvider.ThirstManager).ifPresent(thirst -> {
                            if(thirst.getThirst() > ThirstManager.MIN) {
                                thirst.reduceThirst(1.0f);
                                EvolutionCraft.syncThirstData((ServerPlayer) event.player);
                            }
                        });

                    }
                    count = 0;
                }else count++;
            }
        }
    }
    @SubscribeEvent
    public static void onPlayerRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (!event.getLevel().isClientSide()) {
            ServerPlayer player = (ServerPlayer) event.getEntity();
            BlockPos blockPos1 = event.getHitVec().getBlockPos();
            BlockPos blockPos2 = new BlockPos(blockPos1.getX(),blockPos1.getY()+1,blockPos1.getZ());
            //判断右键点击的是不是水
            Holder<Biome> biomeHolder = player.level().getBiome(player.blockPosition());//玩家所处的群系不能为海有关的群系
            if (player.serverLevel().getFluidState(blockPos1).is(FluidTags.WATER)|| player.serverLevel().getFluidState(blockPos2).is(FluidTags.WATER) ){
                //右键喝水
                if (player.getMainHandItem().isEmpty()) {
                    if (!biomeHolder.is(BiomeTags.IS_OCEAN)) {
                        player.getCapability(ThirstProvider.ThirstManager).ifPresent(thirst -> {
                            thirst.addThirst(20.0f);
                        });
                        EvolutionCraft.syncThirstData(player);
                    }else {
                        Minecraft.getInstance().player.sendSystemMessage(Component.translatable("message.drink.sea"));
                    }
                }
            }
            //更新玩家的负重
            if (!player.getMainHandItem().isEmpty()) {
                player.getCapability(PlayerWightProvider.W).ifPresent(playerWight -> {
                    Inventory inventory = ((ServerPlayer) event.getEntity()).getInventory();
                    playerWight.setWight(0.0f);
                    for (int i = 0; i < inventory.items.size(); i++) {
                        if (!inventory.items.get(i).isEmpty()) {
                            ItemStack itemStack = inventory.items.get(i);
                            if (itemStack.getItem() instanceof ItemWight) {
                                ItemEC ec = (ItemEC) itemStack.getItem();
                                playerWight.addWight(ec.getWight()*itemStack.getCount());
                            }else {
                                playerWight.addWight(ItemWight.DEFAULT*inventory.items.get(i).getCount());
                            }
                        }
                    }
                    EvolutionCraft.syncWightData(player);
                });
            }
        }
        event.setCanceled(false);
    }

    @SubscribeEvent
    public static void onPlayerJoinWorld(EntityJoinLevelEvent event) {
        if (!event.getLevel().isClientSide()) {
            if (event.getEntity() instanceof ServerPlayer player) {
                player.getCapability(PlayerWightProvider.W).ifPresent(playerWight -> {
                    playerWight.setWight(PlayerWight.upWightData(player));
                    EvolutionCraft.syncWightData((ServerPlayer) event.getEntity());
                    event.getEntity().sendSystemMessage(Component.literal("wight:"+playerWight.getWight()));

                });
                player.getCapability(ThirstProvider.ThirstManager).ifPresent(thirst -> {
                    EvolutionCraft.syncThirstData((ServerPlayer) event.getEntity());
                    event.getEntity().sendSystemMessage(Component.literal("thirst:"+thirst.getThirst()));
                });
                player.getCapability(DiseaseProvider.capability).ifPresent(data->{
                    EvolutionCraft.syncPlayerDisease((ServerPlayer) event.getEntity());
                });
                player.getCapability(BodyHealthProvider.bh).ifPresent(data->{
                    EvolutionCraft.syncHealthData((ServerPlayer) event.getEntity());
                });
            }
        }
    }
    @SubscribeEvent
    public static void onPlayerPickupItem(EntityItemPickupEvent event) {
        if (!event.getEntity().level().isClientSide()) {
            if (event.getEntity() instanceof ServerPlayer player) {
                player.getCapability(PlayerWightProvider.W).ifPresent(playerWight -> {
                    if (playerWight.getWight()>= PlayerWight.MAX) {
                        event.setCanceled(true);
                    }else{
                        event.getItem().setNoPickUpDelay();
                        playerWight.addWight(ItemWight.DEFAULT*event.getItem().getItem().getCount());
                        EvolutionCraft.syncWightData(player);
                    }
                });
            }
        }
    }
    @SubscribeEvent
    public static void onPlayerDropItem(ItemTossEvent event) {
        if (!event.getPlayer().level().isClientSide()) {
            if (event.getPlayer() instanceof ServerPlayer player) {
                player.getCapability(PlayerWightProvider.W).ifPresent(playerWight -> {
                    playerWight.reduceWight(ItemWight.DEFAULT*event.getEntity().getItem().getCount());
                    EvolutionCraft.syncWightData((ServerPlayer) event.getPlayer());
                });
            }
        }
    }
    @SubscribeEvent
    public static void onItemUseFinish(LivingEntityUseItemEvent.Finish event) {
        if (event.getEntity() instanceof Player player) {
            if (player instanceof ServerPlayer) {
                player.getCapability(PlayerWightProvider.W).ifPresent(playerWight -> {
                    playerWight.setWight(PlayerWight.upWightData((ServerPlayer) player));
                    EvolutionCraft.syncWightData((ServerPlayer) player);
                });
            }
        }
    }
    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Player p = event.getEntity();
        AttributeInstance attributeInstance = p.getAttribute(ForgeMod.ENTITY_REACH.get());
        AttributeInstance blockAttribute = p.getAttribute(ForgeMod.BLOCK_REACH.get());
        if (attributeInstance != null ) {
            if (p.getMainHandItem().isEmpty()) {
                attributeInstance.setBaseValue(2.0); // 修改的攻击距离
            }
        }
        if (blockAttribute != null) {
            if (p.getMainHandItem().isEmpty()) {
                blockAttribute.setBaseValue(2.0); // 修改的攻击距离
            }
        }
    }
    @SubscribeEvent
    public static void onBodyPartDamage(BodyPartDamageEvent event) {
        DamageSource damageSource = event.getSource();
        if (!damageSource.isCreativePlayer()) {
            if (event.getEntity() instanceof ServerPlayer player) {
                player.getCapability(BodyHealthProvider.bh).ifPresent(bodyHealth -> {
                    switch(event.getBody_part()) {
                        case LEFT_ARM:
                            bodyHealth.reduceLeftArmHealth(event.getAmount());
                            break;
                        case RIGHT_ARM:
                            bodyHealth.reduceRightArmHealth(event.getAmount());
                            break;
                        case LEFT_LEG:
                            bodyHealth.reduceLeftLegHealth(event.getAmount());
                            break;
                        case RIGHT_LEG:
                            bodyHealth.reduceRightLegHealth(event.getAmount());
                            break;
                        case HEAD:
                            bodyHealth.reduceHeadHealth(event.getAmount());
                            break;
                        case BODY:
                            bodyHealth.reduceBodyHealth(event.getAmount());
                    }
                    EvolutionCraft.syncHealthData(player);
                });
            }
        }
    }
    public static void onHurt(LivingHurtEvent event) {
        Entity entity = event.getEntity();

    }

    @SubscribeEvent
    public static void onEntityDeath(LivingDeathEvent event) {
        if (!event.getEntity().level().isClientSide()) {
            if (event.getEntity() instanceof Animal) {
                if (event.getEntity() instanceof Cow) {
                    //AnimalCorpseEntity entity = new AnimalCorpseEntity(.ANIMAL_CORPSE.get());
                }

            }
        }

    }

    @SubscribeEvent
    public static void onLivingFalling(LivingFallEvent event) {
        Entity entity = event.getEntity();
        if (entity instanceof Player) {
            Player player = (Player) entity;
            if (player.isCreative() || player.isSpectator()) {
                return;
            }
            if (player instanceof ServerPlayer) {
                float distance = player.fallDistance;
                // 取消原版摔落伤害计算
                event.setCanceled(true);
                if (distance >= EvolutionCraft.INSTANT_DEATH_HEIGHT) {
                    // 造成足够致命的伤害
                    player.kill();
                }else {
                    player.getCapability(BodyHealthProvider.bh).ifPresent(bodyHealth -> {
                        bodyHealth.reduceRightLegHealth((int) distance);
                        bodyHealth.reduceLeftLegHealth((int) distance);
                    });
                    if (distance>=3) {
                        player.getCapability(DiseaseProvider.capability).ifPresent(capa ->{
                            capa.add(PlayerDiseaseManager.CompleteDisease.FRACTURE,2000,"ll");
                            capa.add(PlayerDiseaseManager.CompleteDisease.FRACTURE,2000,"rl");
                            EvolutionCraft.syncPlayerDisease((ServerPlayer) player);

                        });
                    }
                }
            }

        }

    }
    @SubscribeEvent
    public static void onScreenInit(ScreenEvent.Init.Post event) {
        if (event.getScreen() instanceof InventoryScreen) {
            if (!event.getScreen().getMinecraft().player.isCreative()) {
                event.addListener(
                        Button.builder(Component.literal("gui.button.information"),
                                button -> Minecraft.getInstance().setScreen(new PlayerInformationScreen()))
                                .pos(event.getScreen().width / 2 + 100, event.getScreen().height / 2 - 100)
                                .size(40, 20)
                                .tooltip(Tooltip.create(Component.literal("gui.player.information")))
                                .build()
                );
            }
        }
    }

    public static void upDataDisease(@Nullable ServerPlayer player) {

        player.getCapability(DiseaseProvider.capability).ifPresent(diseaseManager -> {

            boolean rl_fracture = false;
            boolean ll_fracture = false;

            Map<String, Pair<byte[], int[]>> manager = diseaseManager.getDisease();
            Multimap<String, PlayerDiseaseManager.CompleteDisease> gui = ArrayListMultimap.create();

            for (String part:manager.keySet()) {
                for (int i = 0;i<manager.get(part).getLeft().length;i++) {
                    if (manager.get(part).getLeft()[i] != 0) {
                        PlayerDiseaseManager.CompleteDisease completeDisease = PlayerDiseaseManager.CompleteDisease.fromId(manager.get(part).getLeft()[i]);
                        gui.put(part, completeDisease);
                    }
                }
            }

            if (gui.isEmpty()) {
                return;
            }else {
                for (String p:PlayerDiseaseManager.PART) {
                    if (gui.containsKey(p)) {
                        PlayerDiseaseManager.CompleteDisease[] disease = gui.get(p).toArray(new PlayerDiseaseManager.CompleteDisease[0]);
                        for (int i1 = 0;i1<disease.length;i1++) {
                            if (disease[i1].equals(PlayerDiseaseManager.CompleteDisease.FRACTURE)) {
                                if (PlayerDiseaseManager.PART[4].equals(p)) {
                                    ll_fracture = true;
                                }else if (PlayerDiseaseManager.PART[5].equals(p)){
                                    rl_fracture = true;
                                }
                            }
                        }
                    }
                }
            }
            if(rl_fracture && ll_fracture) {
                player.setSpeed(0.0f);
                if (player.isSprinting()) {
                    player.setSprinting(false);
                }
            }else if (rl_fracture || ll_fracture) {
                if (player.isSprinting()) {
                    player.setSprinting(false);
                }
            }
        });

    }
    public static void upDataBodyHealth(@Nullable ServerPlayer player) {

        player.getCapability(BodyHealthProvider.bh).ifPresent(bodyHealth -> {
            if (bodyHealth.getHead() == 0) {
                player.kill();
            }
        });

    }

}
