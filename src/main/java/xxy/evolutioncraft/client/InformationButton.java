package xxy.evolutioncraft.client;

import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractOptionSliderButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import xxy.evolutioncraft.EvolutionCraft;

import javax.swing.*;
import java.awt.*;

public class InformationButton extends AbstractButton {
    private static final ResourceLocation BUTTON = new ResourceLocation(EvolutionCraft.MODID,"");
    public InformationButton(int p_93365_, int p_93366_, int p_93367_, int p_93368_, Component p_93369_) {
        super(p_93365_, p_93366_, p_93367_, p_93368_, p_93369_);
    }
    @Override
    public void onPress() {

    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput p_259858_) {

    }
}
