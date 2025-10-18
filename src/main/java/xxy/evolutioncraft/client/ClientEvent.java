package xxy.evolutioncraft.client;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.Minecart;
import net.minecraft.world.level.GameType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.event.RenderNameTagEvent;
import net.minecraftforge.client.gui.overlay.NamedGuiOverlay;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.apache.commons.lang3.tuple.Pair;
import xxy.evolutioncraft.EvolutionCraft;
import xxy.evolutioncraft.entity.player.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Mod.EventBusSubscriber(modid = EvolutionCraft.MODID,value = Dist.CLIENT)
public class ClientEvent {
    @SubscribeEvent
    public static void onRenderGameOverlay(RenderGuiOverlayEvent.Post event) {
        if (event.getOverlay() != VanillaGuiOverlay.HOTBAR.type()) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.options.hideGui || mc.gameMode.getPlayerMode() == GameType.SPECTATOR) return;

        Player player = mc.player;
        if (player == null) return;

        GuiGraphics guiGraphics = event.getGuiGraphics();
        int width = event.getWindow().getGuiScaledWidth();
        int height = event.getWindow().getGuiScaledHeight();

        // 在这里HUD元素
        renderThirst(guiGraphics, 0, 0, player);
        Font font = Minecraft.getInstance().font;
        int textHeight = font.lineHeight;
        renderWight(guiGraphics,0,textHeight,player);
        renderBodyDisease(guiGraphics,0,2*textHeight,player);

        if (!player.isCreative()) {

        }
    }
    //阻止原版的饥饿度与生命值的渲染
    @SubscribeEvent
    public static void onRenderGui(RenderGuiOverlayEvent.Pre event) {
        NamedGuiOverlay overlay = event.getOverlay();
        if (overlay.id().getPath().equals("food_level") ||
                overlay.id().getPath().equals("player_health")) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onRenderItemName(RenderNameTagEvent event) {
        if (event.getEntity() instanceof ItemEntity) {
            event.setCanceled(true); // 取消掉落物的名称显示
        }
    }
    private static void renderThirst(GuiGraphics guiGraphics , int wight, int height, Player player) {
        if (player.isCreative()) return;

        player.getCapability(ThirstProvider.ThirstManager).ifPresent(thirst -> {
            String THIRST_1 = I18n.get("player.information.not_thirsty");
            String THIRST_2 = I18n.get("player.information.a_little_thirsty");
            String THIRST_3 = I18n.get("player.information.very_thirsty");
            float value = thirst.getThirst();

            if (value <= (ThirstManager.MAX / 4)) {

                guiGraphics.drawString(Minecraft.getInstance().font, THIRST_3, wight, height, new Color(102, 204, 255, 255).getRGB());
            } else if (value <= (ThirstManager.MAX / 2)) {
                guiGraphics.drawString(Minecraft.getInstance().font, THIRST_2, wight, height, Color.YELLOW.getRGB());
            } else {
                guiGraphics.drawString(Minecraft.getInstance().font, THIRST_1, wight, height, Color.BLUE.getRGB());
            }
        });
    }
    private static void renderWight(GuiGraphics guiGraphics,int wight,int height,Player player) {
        if (player.isCreative()) return;
        player.getCapability(PlayerWightProvider.W).ifPresent(playerWight -> {
            float value = playerWight.getWight();
            String WIGHT_1 = I18n.get("player.information.light");
            String WIGHT_2 = I18n.get("player.information.a_little_heavy");
            String WIGHT_3 = I18n.get("player.information.overweight");
            if (value <= PlayerWight.MAX/2) {
                guiGraphics.drawString(Minecraft.getInstance().font,WIGHT_1,wight,height,Color.WHITE.getRGB());
            }else if (value<= ((PlayerWight.MAX/4)*3)) {
                guiGraphics.drawString(Minecraft.getInstance().font,WIGHT_2,wight,height,Color.YELLOW.getRGB());
            }else {
                guiGraphics.drawString(Minecraft.getInstance().font,WIGHT_3,wight,height,Color.RED.getRGB());
            }
        });
    }
    private static void renderBodyPartData(GuiGraphics guiGraphics,int wight,int height,Player player) {
        if (player.isCreative()) return;
        player.getCapability(BodyHealthProvider.bh).ifPresent(bodyHealth -> {


        });
    }
    private static void renderBodyDisease(GuiGraphics guiGraphics,int wight,int height,Player player) {
        if (player.isCreative()) return;
        player.getCapability(DiseaseProvider.capability).ifPresent(diseaseManager -> {
            String OK = I18n.get("player.disease.ok");
            Map<String, Pair<byte[], int[]>> manager = diseaseManager.getDisease();
            Multimap<String, PlayerDiseaseManager.CompleteDisease> gui = ArrayListMultimap.create();
            Font font = Minecraft.getInstance().font;
            int textHeight = font.lineHeight;
            for (String part:manager.keySet()) {
                for (int i = 0;i<manager.get(part).getLeft().length;i++) {
                    if (manager.get(part).getLeft()[i] != 0) {
                        PlayerDiseaseManager.CompleteDisease completeDisease = PlayerDiseaseManager.CompleteDisease.fromId(manager.get(part).getLeft()[i]);
                        gui.put(part, completeDisease);
                    }
                }
            }

            if (gui.isEmpty()) {
                guiGraphics.drawString(Minecraft.getInstance().font,OK,wight,height,Color.GREEN.getRGB());
            }else {
                int i = 0;
                for (String p:PlayerDiseaseManager.PART) {
                    if (gui.containsKey(p)) {
                        guiGraphics.drawString(Minecraft.getInstance().font,I18n.get("player.part."+p),wight,(i*textHeight)+height,Color.WHITE.getRGB());
                        i++;
                        PlayerDiseaseManager.CompleteDisease[] disease = gui.get(p).toArray(new PlayerDiseaseManager.CompleteDisease[0]);
                        for (int i1 = 0;i1<disease.length;i1++) {
                            if (disease[i1].isVisible()) {
                                guiGraphics.drawString(Minecraft.getInstance().font,"player.disease."+ disease[i1].toString(),wight,height+i*textHeight, Color.RED.getRGB());
                                i++;
                            }
                        }
                    }
                }
            }
        });

    }

}
