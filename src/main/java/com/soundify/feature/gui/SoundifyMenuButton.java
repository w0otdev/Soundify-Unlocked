package com.soundify.feature.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Button.OnPress;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class SoundifyMenuButton extends Button {
   private static final int LOGO_TEXTURE_SIZE = 300;
   private static final Identifier LOGO_TEXTURE = Identifier.fromNamespaceAndPath("soundify-reborn", "textures/gui/logo_rounded.png");
   private static final int ICON_SIZE = 14;

   public SoundifyMenuButton(int var1, int var2, OnPress var3) {
      super(var1, var2, 20, 20, Component.literal("Soundify Config"), var3, DEFAULT_NARRATION);
   }

   private int fadeTint() {
      int var1 = Math.max(0, Math.min(255, Math.round(255.0F * this.getAlpha())));
      return var1 << 24 | 16777215;
   }

   @Override
   protected void extractContents(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      this.extractDefaultSprite(var1);
      int var5 = this.getX() + (this.getWidth() - 14) / 2;
      int var6 = this.getY() + (this.getHeight() - 14) / 2;
      var1.blit(RenderPipelines.GUI_TEXTURED, LOGO_TEXTURE, var5, var6, 0.0F, 0.0F, 14, 14, 300, 300, 300, 300, this.fadeTint());
   }
}
