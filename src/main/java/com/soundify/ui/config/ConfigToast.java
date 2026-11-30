package com.soundify.ui.config;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.gui.components.toasts.ToastManager;
import net.minecraft.client.gui.components.toasts.Toast.Visibility;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FormattedCharSequence;

final class ConfigToast implements Toast {
   private long visibleSinceMillis;
   private static final int MAX_WIDTH = 420;
   private static final int LINE_HEIGHT = 10;
   private Visibility visibility = Visibility.SHOW;
   private int height;
   private static final int BORDER = 1;
   private List<FormattedCharSequence> messageLines;
   private boolean resetTimerPending;
   private static final Object TOKEN;
   private static final int PADDING_Y = 8;
   private static final int MIN_WIDTH = 160;
   private Component message;
   private Component title;
   private long displayMillis;
   private static final int PADDING_X = 10;
   private static final int TITLE_GAP = 4;
   private int width;

   @Override
   public Object getToken() {
      return TOKEN;
   }

   private ConfigToast(Component var1, Component var2) {
      this.reset(var1, var2);
   }

   @Override
   public int height() {
      return this.height;
   }

   @Override
   public void update(ToastManager var1, long var2) {
      if (this.resetTimerPending) {
         this.visibleSinceMillis = var2;
         this.resetTimerPending = false;
      }

      if (Math.max(0L, var2 - this.visibleSinceMillis) >= this.displayMillis * var1.getNotificationDisplayTimeMultiplier()) {
         this.visibility = Visibility.HIDE;
      }
   }

   private void drawBorder(GuiGraphicsExtractor var1) {
      var1.fill(0, 0, this.width, 1, -1644309);
      var1.fill(0, this.height - 1, this.width, this.height, -1644309);
      var1.fill(0, 0, 1, this.height, -1644309);
      var1.fill(this.width - 1, 0, this.width, this.height, -1644309);
   }

   @Override
   public int width() {
      return this.width;
   }

   @Override
   public int occcupiedSlotCount() {
      return Math.max(1, (this.height + 32 - 1) / 32);
   }

   private void reset(Component var1, Component var2) {
      this.title = var1;
      this.message = var2;
      this.width = Math.min(
         420, Math.max(160, Math.max(Minecraft.getInstance().font.width(var1), Math.min(400, Minecraft.getInstance().font.width(var2))) + 20)
      );
      int var3 = Math.max(1, this.width - 20);
      this.messageLines = Minecraft.getInstance().font.split(var2, var3);
      this.height = Math.max(32, 30 + Math.max(1, this.messageLines.size()) * 10);
      this.displayMillis = Math.max(4000L, Math.min(12000L, 2500L + var2.getString().length() * 45L));
      this.visibility = Visibility.SHOW;
      this.resetTimerPending = true;
   }

   static void show(String var0, String var1) {
      Minecraft var2 = Minecraft.getInstance();
      var2.execute(() -> {
         MutableComponent var4 = Component.literal(var0 == null ? "" : var0);
         MutableComponent var5 = Component.literal(ConfigI18n.toast(var1 == null ? "" : var1));
         Object var3 = TOKEN;
         Toast var6 = var2.gui.toastManager().getToast(ConfigToast.class, var3);
         if ((ConfigToast)var6 == null) {
            ToastManager var7 = var2.gui.toastManager();
            ConfigToast var8 = new ConfigToast(var4, var5);
            var7.addToast(var8);
         } else {
            ((ConfigToast)var6).reset(var4, var5);
         }
      });
   }

   @Override
   public Visibility getWantedVisibility() {
      return this.visibility;
   }

   private static byte[] jfkwqecnvfcbqzm() {
      return new byte[0];
   }

   static {
      ByteBuffer.wrap(jfkwqecnvfcbqzm()).asCharBuffer().toString();

      Object var0 = new Object();
      TOKEN = var0;
   }

   @Override
   public void extractRenderState(GuiGraphicsExtractor var1, Font var2, long var3) {
      var1.fill(0, 0, this.width, this.height, -12039862);
      this.drawBorder(var1);
      var1.text(var2, this.title, 11, 9, -1644309);
      byte var5 = 23;
      if (this.messageLines.isEmpty()) {
         var1.text(var2, this.message, 11, 23, -3092014);
      } else {
         var var6 = this.messageLines.iterator();

         while (true) {
            boolean var7 = var6.hasNext();
            if (!var7) {
               return;
            }

            Object var8 = var6.next();
            var1.text(var2, (FormattedCharSequence)var8, 11, var5, -1);
            var5 += 10;
         }
      }
   }
}
