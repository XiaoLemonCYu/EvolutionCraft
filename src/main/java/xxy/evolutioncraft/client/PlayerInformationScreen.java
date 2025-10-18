package xxy.evolutioncraft.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import org.lwjgl.glfw.GLFW;
import xxy.evolutioncraft.EvolutionCraft;


public class PlayerInformationScreen extends Screen {
    private static final ResourceLocation BACKGROUND = new ResourceLocation(EvolutionCraft.MODID,"textures/gui/player_information.png");
    private static final int WIGHT = 175;
    private static final int HEIGHT = 164;
    public PlayerInformationScreen() {
        super(Component.literal("PlayerInformation"));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void render(GuiGraphics p_281549_, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(p_281549_);
        int x = (this.width-WIGHT)/2;
        int y = (this.height-HEIGHT)/2;
        Player player = this.getMinecraft().player;


        super.render(p_281549_, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean keyPressed(int p_96552_, int p_96553_, int p_96554_) {
        if (p_96552_ == GLFW.GLFW_KEY_ESCAPE) {
            this.onClose();
            return true;
        }
        if (p_96552_ == GLFW.GLFW_KEY_E) {
            this.onClose();
            return true;
        }
        return super.keyPressed(p_96552_, p_96553_, p_96554_);
    }
}
