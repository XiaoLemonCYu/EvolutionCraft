package xxy.evolutioncraft.client;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.client.ClientForgeMod;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;

import java.awt.*;

public class ThirstHud {
    public static final IGuiOverlay THIRST_HUD = new IGuiOverlay() {
        @Override
        public void render(ForgeGui gui, GuiGraphics guiGraphics, float partialTick, int screenWidth, int screenHeight) {
            //guiGraphics.drawString(null,"value"+ClientThirst.getTmc().getThirst(),0,0,new Color(0,0,1).getRGB());
        }
    };
}
