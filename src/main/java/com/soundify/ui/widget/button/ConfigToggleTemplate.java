package com.soundify.ui.widget.button;

import java.util.Random;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public final class ConfigToggleTemplate {
   public static final int WIDTH = 30;
   private final Identifier on;
   private final Identifier off;
   private final Identifier onHover;
   private final Identifier offHover;
   public static final int HEIGHT = 16;

   public void draw(GuiGraphicsExtractor var1, int var2, int var3, boolean var4, boolean var5) {
      Identifier var6;
      if (var4) {
         if (var5) {
            var6 = this.onHover;
         } else {
            var6 = this.on;
         }
      } else if (var5) {
         var6 = this.offHover;
      } else {
         var6 = this.off;
      }

      var1.blit(RenderPipelines.GUI_TEXTURED, var6, var2, var3, 0.0F, 0.0F, 30, 16, 30, 16, 30, 16);
   }

   public ConfigToggleTemplate(String var1, String var2) {
      this.on = Identifier.fromNamespaceAndPath(var1, var2 + "toggle_on.png");
      this.off = Identifier.fromNamespaceAndPath(var1, var2 + "toggle_off.png");
      this.onHover = Identifier.fromNamespaceAndPath(var1, var2 + "toggle_on_hover.png");
      this.offHover = Identifier.fromNamespaceAndPath(var1, var2 + "toggle_off_hover.png");
   }

}
