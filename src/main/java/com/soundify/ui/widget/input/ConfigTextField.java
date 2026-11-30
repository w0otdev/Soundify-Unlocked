package com.soundify.ui.widget.input;

import com.soundify.ui.widget.ConfigUi;
import java.nio.ByteBuffer;
import java.util.Random;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

public class ConfigTextField extends EditBox {
   private final int frameHeight;
   private final int frameX;
   private final int frameY;
   private final int frameWidth;

   public ConfigTextField(Font var1, int var2, int var3, int var4, int var5, Component var6) {
      super(var1, var2 + 5, var3 + (var5 - 8) / 2, Math.max(1, var4 - 10), 8, var6);
      this.frameX = var2;
      this.frameY = var3;
      this.frameWidth = var4;
      this.frameHeight = var5;
      this.setBordered(false);
      this.setTextColor(-1);
      this.setTextColorUneditable(-3092014);
      this.setTextShadow(false);
   }

   @Override
   public void extractWidgetRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      ConfigUi.INPUT_TEMPLATE.draw(var1, this.frameX, this.frameY, this.frameWidth, this.frameHeight);
      int var5 = this.frameX + 1;
      int var6 = this.frameY + 1;
      int var7 = Math.max(0, this.frameWidth - 2);
      int var9 = this.frameHeight - 2;
      int var8 = Math.max(0, var9);
      Runnable var10 = () -> super.extractWidgetRenderState(var1, var2, var3, var4);
      ConfigUi.scissor(var1, var5, var6, var7, var8, var10);
   }

   @Override
   public void setHint(Component var1) {
      super.setHint(var1.copy().withStyle(var0 -> var0.withColor(-5131595)));
   }

   private static byte[] kthyttaanqwlsiz() {
      return new byte[0];
   }

   @Override
   public boolean isMouseOver(double var1, double var3) {
      return ConfigUi.contains(var1, var3, this.frameX, this.frameY, this.frameWidth, this.frameHeight);
   }

   static {
      ByteBuffer.wrap(kthyttaanqwlsiz()).asCharBuffer().toString();

   }
}
