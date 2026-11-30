package com.soundify.ui.widget.panel;

import com.soundify.ui.widget.ConfigUi;
import java.nio.ByteBuffer;
import java.util.Random;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public final class ConfigBrandHeader {
   private final int textureSize;
   private final String title;
   private final int textColor;
   private final Identifier logo;
   private final int gap;
   private final String version;
   private final int logoSize;
   private final int padding;

   public void draw(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6) {
      String var7 = ConfigUi.fitText(var2, this.title, var5 - this.padding * 2 - this.logoSize - this.gap);
      int var8 = var3 + (var5 - (this.logoSize + this.gap + var2.width(var7))) / 2;
      int var9 = var4 + (var6 - 2 - this.logoSize) / 2;
      var1.blit(
         RenderPipelines.GUI_TEXTURED,
         this.logo,
         var8,
         var9,
         0.0F,
         0.0F,
         this.logoSize,
         this.logoSize,
         this.textureSize,
         this.textureSize,
         this.textureSize,
         this.textureSize
      );
      int var10 = var8 + this.logoSize + this.gap;
      byte var12;
      if (this.version.isEmpty()) {
         var12 = 0;
      } else {
         var12 = 5;
      }

      int var11 = var9 + (this.logoSize - 8) / 2 - var12;
      var1.text(var2, var7, var10, var11, this.textColor);
      if (!this.version.isEmpty()) {
         var1.text(var2, this.version, var10, var11 + 11, -3092014);
      }
   }

   static {
      ByteBuffer.wrap(uzystqmnrrhfhww()).asCharBuffer().toString();

   }

   public int width(Font var1) {
      return this.padding * 2 + this.logoSize + this.gap + var1.width(this.title);
   }

   public ConfigBrandHeader(Identifier var1, int var2, int var3, int var4, int var5, String var6, String var7, int var8) {
      this.logo = var1;
      this.textureSize = var2;
      this.logoSize = var3;
      this.padding = var4;
      this.gap = var5;
      this.title = var6;
      if (var7 == null) {
         var7 = "";
      }

      this.version = var7;
      this.textColor = var8;
   }

   private static byte[] uzystqmnrrhfhww() {
      return new byte[0];
   }

   public ConfigBrandHeader(Identifier var1, int var2, int var3, int var4, int var5, String var6, int var7) {
      this(var1, var2, var3, var4, var5, var6, "", var7);
   }
}
