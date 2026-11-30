package com.soundify.ui.widget.waveform;

import com.soundify.sound.replacement.CustomSoundReplacements;
import com.soundify.ui.widget.ConfigClippedWidget;
import com.soundify.ui.widget.ConfigUi;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.io.IOException;
import java.util.Random;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public final class ConfigWaveformEditor extends ConfigClippedWidget {
   private CustomSoundReplacements.AudioWaveform waveform;
   private float zoom;
   private float fadeInSeconds;
   private float targetViewStart;
   private double grabOffset;
   private static final long ZOOM_ANIMATION_NANOS = 180000000L;
   public static final float MIN_ZOOM = 1.0F;
   private float fadeOutSeconds;
   private static final int SCROLLBAR_HEIGHT = 8;
   private float selectionStart;
   private String status = "";
   private float selectionEnd = 1.0F;
   private ConfigWaveformEditor.DragHandle dragging;
   private float viewStart;
   public static final float MAX_ZOOM = 8.0F;
   private float zoomAnimationStart;
   private static final int HANDLE_HEIGHT = 28;
   private static final float ZOOM_SCROLL_STEP = 0.5F;
   private Runnable playheadInteraction;
   private Consumer<Float> zoomInteraction;
   private float viewAnimationStart;
   private float playhead;
   private long zoomAnimationStartedNanos;
   private boolean rendered;
   private float targetZoom;
   private static final int HANDLE_WIDTH = 7;

   public float playhead() {
      return this.playhead;
   }

   public void setSelection(float var1, float var2) {
      float var3 = clamp(var1);
      float var4 = clamp(var2);
      if (var4 < var3) {
         float var5 = var3;
         var3 = var4;
         var4 = var5;
      }

      this.selectionStart = var3;
      this.selectionEnd = var4;
      this.playhead = Math.max(this.selectionStart, Math.min(this.selectionEnd, this.playhead));
   }

   private int scrollbarThumbX() {
      int var1 = this.scrollbarThumbWidth();
      int var2 = Math.max(0, this.getWidth() - var1);
      float var3 = Math.max(1.0E-4F, 1.0F - 1.0F / this.zoom);
      return this.getX() + Math.round(this.viewStart / var3 * var2);
   }

   public float fadeInSeconds() {
      return this.fadeInSeconds;
   }

   private static float clamp(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }

   public float fadeOutSeconds() {
      return this.fadeOutSeconds;
   }

   private void panViewport(double var1) {
      this.finishZoomAnimation();
      if (this.zoom <= 1.0F) {
         this.grabOffset = var1;
      } else {
         this.viewStart = Math.max(0.0F, Math.min(1.0F - 1.0F / this.zoom, this.viewStart + (float)(-(var1 - this.grabOffset) / (this.getWidth() * this.zoom))));
         this.targetViewStart = this.viewStart;
         this.grabOffset = var1;
      }
   }

   private static float clampViewStart(float var0, float var1) {
      return Math.max(0.0F, Math.min(1.0F - 1.0F / var1, var0));
   }

   private int visualHeight() {
      return Math.max(1, this.getHeight() - 8 - 4);
   }

   public void setStatus(String var1) {
      if (var1 == null) {
         var1 = "";
      }

      this.status = var1;
   }

   public float playheadSeconds() {
      float var1;
      if (this.waveform == null) {
         var1 = 0.0F;
      } else {
         var1 = this.waveform.durationSeconds() * this.playhead;
      }

      return var1;
   }

   private void updateHandle(double var1) {
      this.autoPanWhileDragging(var1);
      float var3 = this.progressAt(var1);
      int var6 = Minecraft.getInstance().getWindow().getGuiScale();
      double var4 = 1.0 / (this.getWidth() * this.zoom * var6);
      if (this.dragging == ConfigWaveformEditor.DragHandle.START) {
         this.selectionStart = Math.max(0.0F, Math.min(var3, this.selectionEnd - (float)var4));
      } else if (this.dragging == ConfigWaveformEditor.DragHandle.END) {
         this.selectionEnd = Math.min(1.0F, Math.max(var3, this.selectionStart + (float)var4));
      }
   }

   private int scrollbarY() {
      return this.getY() + this.getHeight() - 8;
   }

   private void updatePlayhead(double var1) {
      this.autoPanWhileDragging(var1);
      this.playhead = this.progressAt(var1);
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      if (this.waveform == null) {
         return false;
      }

      if (var1.button() == 2) {
         if (!this.isMouseOver(var1.x(), var1.y())) {
            return false;
         }

         this.dragging = ConfigWaveformEditor.DragHandle.PAN;
         this.grabOffset = var1.x();
         this.setFocused(true);
         return true;
      } else {
         if (var1.button() != 1) {
            return false;
         }

         int var3 = this.positionX(this.selectionStart);
         int var4 = this.positionX(this.selectionEnd);
         boolean var5 = this.containsHandle(var1.x(), var1.y(), var3);
         boolean var6 = this.containsHandle(var1.x(), var1.y(), var4);
         boolean var7 = this.isMouseOver(var1.x(), var1.y());
         if (!var7 && !var5 && !var6) {
            return false;
         }

         this.dragging = ConfigWaveformEditor.DragHandle.NONE;
         int var8 = this.scrollbarY();
         if (var7 && var1.y() >= var8) {
            if (this.zoom > 1.0F) {
               int var9 = this.scrollbarThumbX();
               int var10 = this.scrollbarThumbWidth();
               if (ConfigUi.contains(var1.x(), var1.y(), var9, var8 - 2, var10, 8)) {
                  this.dragging = ConfigWaveformEditor.DragHandle.SCROLLBAR;
                  this.grabOffset = var1.x() - var9;
               }
            }

            return true;
         } else {
            if (var5) {
               this.dragging = ConfigWaveformEditor.DragHandle.START;
               float var12 = (this.selectionStart - this.viewStart) * this.zoom;
               this.grabOffset = var1.x() - (this.getX() + var12 * this.getWidth());
            } else if (var6) {
               this.dragging = ConfigWaveformEditor.DragHandle.END;
               float var11 = (this.selectionEnd - this.viewStart) * this.zoom;
               this.grabOffset = var1.x() - (this.getX() + var11 * this.getWidth());
            } else {
               this.playheadInteraction.run();
               this.dragging = ConfigWaveformEditor.DragHandle.PLAYHEAD;
               this.updatePlayhead(var1.x());
            }

            this.setFocused(true);
            return true;
         }
      }
   }

   public void setWaveform(CustomSoundReplacements.AudioWaveform var1) {
      this.waveform = var1;
   }

   public ConfigWaveformEditor(int var1, int var2, int var3, int var4) {
      super(var1, var2, var3, var4, Component.empty(), Integer.MIN_VALUE, Integer.MAX_VALUE);
      this.zoom = 1.0F;
      this.targetZoom = 1.0F;
      this.dragging = ConfigWaveformEditor.DragHandle.NONE;
      this.playheadInteraction = () -> {};
      this.zoomInteraction = var0 -> {};
   }

   private int handleY() {
      return this.getY() + (this.visualHeight() - 28) / 2;
   }

   public void setZoom(float var1) {
      float var2 = Math.max(1.0F, Math.min(8.0F, var1));
      if (!(Math.abs(var2 - this.targetZoom) < 1.0E-4F)) {
         float var3 = (this.playhead - this.targetViewStart) * this.targetZoom;
         this.targetZoom = var2;
         this.targetViewStart = clampViewStart(this.playhead - var3 / var2, var2);
         if (!this.rendered) {
            this.zoom = this.targetZoom;
            this.viewStart = this.targetViewStart;
         } else {
            this.zoomAnimationStart = this.zoom;
            this.viewAnimationStart = this.viewStart;
            this.zoomAnimationStartedNanos = System.nanoTime();
         }

         this.zoomInteraction.accept(this.targetZoom);
      }
   }

   private int positionX(float var1) {
      float var2 = (var1 - this.viewStart) * this.zoom;
      return this.getX() + Math.round(var2 * this.getWidth());
   }

   @Override
   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      if (this.dragging == ConfigWaveformEditor.DragHandle.PAN) {
         if (var1.button() != 2) {
            return false;
         }

         this.panViewport(var1.x());
         return true;
      } else if (this.dragging != ConfigWaveformEditor.DragHandle.NONE && var1.button() == 1) {
         if (this.dragging == ConfigWaveformEditor.DragHandle.PLAYHEAD) {
            this.updatePlayhead(var1.x());
         } else if (this.dragging == ConfigWaveformEditor.DragHandle.SCROLLBAR) {
            this.updateScrollbar(var1.x() - this.grabOffset);
         } else {
            this.updateHandle(var1.x() - this.grabOffset);
         }

         return true;
      } else {
         return false;
      }
   }

   private float fadeInEndProgress() {
      return this.waveform != null && !(this.waveform.durationSeconds() <= 0.0F)
         ? Math.min(this.selectionEnd, this.selectionStart + this.fadeInSeconds / this.waveform.durationSeconds())
         : this.selectionStart;
   }

   protected int renderClipLeft(int var1) {
      int var3 = 1821004530 ^ 858084033 ^ 1248924497 ^ var1;
      var3 = 157661818 ^ var3;
      return this.getX() - 3;
   }

   private void updateScrollbar(double var1) {
      this.finishZoomAnimation();
      if (this.zoom <= 1.0F) {
         this.viewStart = 0.0F;
         this.targetViewStart = 0.0F;
      } else {
         int var3 = this.scrollbarThumbWidth();
         int var4 = Math.max(1, this.getWidth() - var3);
         this.viewStart = Math.max(0.0F, Math.min(1.0F, (float)((var1 - this.getX()) / var4))) * (1.0F - 1.0F / this.zoom);
         this.targetViewStart = this.viewStart;
      }
   }

   private void drawHorizontalScrollbar(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      var1.fill(var2, var3, var2 + var4, var3 + 2, -10724002);
      if (!(this.zoom <= 1.0F)) {
         int var5 = this.scrollbarThumbWidth();
         ConfigUi.BUTTON_TEMPLATE.draw(var1, this.scrollbarThumbX(), var3 - 2, var5, 8, true, true);
      }
   }

   private int playheadPositionX() {
      int var3 = Minecraft.getInstance().getWindow().getGuiScale();
      double var1 = Math.max(1.0, (double)this.getWidth() * var3 * this.zoom);
      return this.positionX((float)(this.viewStart + Math.round((this.playhead - this.viewStart) * var1) / var1));
   }

   private void drawHandle(GuiGraphicsExtractor var1, int var2) {
      if (var2 >= this.getX() && var2 <= this.getX() + this.getWidth()) {
         ConfigUi.BUTTON_TEMPLATE.draw(var1, var2 - 3, this.handleY(), 7, 28, true, true);
      }
   }

   private float progressAt(double var1) {
      int var3 = Minecraft.getInstance().getWindow().getGuiScale();
      float var4 = this.viewStart;
      int var5 = this.getX();
      float var6 = this.getWidth() * this.zoom;
      return clamp(var4 + (float)(((double)Math.round(var1 * var3) / var3 - var5) / var6));
   }

   public void setFadeDurations(float var1, float var2) {
      this.fadeInSeconds = Math.max(0.0F, var1);
      this.fadeOutSeconds = Math.max(0.0F, var2);
   }

   public void setZoomInteraction(Consumer<Float> var1) {
      if (var1 == null) {
         var1 = var0 -> {};
      }

      this.zoomInteraction = var1;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (!this.isMouseOver(var1, var3)) {
         return false;
      }

      byte var9 = 0;
      if (var7 != 0.0) {
         this.setZoom(this.targetZoom + (float)var7 * 0.5F);
         var9 = 1;
      }

      if (var5 != 0.0 && this.zoom > 1.0F) {
         this.finishZoomAnimation();
         this.viewStart = Math.max(0.0F, Math.min(1.0F - 1.0F / this.zoom, this.viewStart + (float)var5 * 0.1F / this.zoom));
         this.targetViewStart = this.viewStart;
         var9 = 1;
      }

      return (var9 != 0);
   }

   public float selectionEnd() {
      return this.selectionEnd;
   }

   protected boolean isAdditionalMouseOver(double var1, double var3, int var5) {
      int var10 = 1131077141 ^ 807221475 ^ 1248924497 ^ var5;
      var10 = 1366724832 ^ var10;
      if (this.waveform == null) {
         var10 = 525118499 ^ var10;
         return false;
      }

      var10 = rjbxoeomevgypper(var10, 73028306);
      int var6 = this.positionX(this.selectionStart);
      var10 = 1692203397 ^ var10;
      int var7 = this.positionX(this.selectionEnd);
      var10 = 1546104397 ^ var10;
      if (!this.containsHandle(var1, var3, var6)) {
         var10 = 562254991 ^ var10;
         if (!this.containsHandle(var1, var3, var7)) {
            var10 = 919027156 ^ var10;
            byte var8 = 0;
            var10 = 1190286997 ^ var10;
            return (var8 != 0);
         }

         var10 = 61511041 ^ var10;
      } else {
         var10 = 573161742 ^ var10;
      }

      byte var21 = 1;

      while (true) {
         switch (ewghpsnuxtikprom.intfxjihstfbuyra(var10)) {
            case 121304911:
               var10 = 1939865280 ^ var10;
               return (var21 != 0);
            case 280581413:
               return (var21 != 0);
            case 1410522910:
            default:
               throw com.soundify.internal.Failures.propagate(new IOException());
            case 2051573935:
         }
      }
   }

   private static int rjbxoeomevgypper(int var0, int var1) {
      return var0 ^ var1;
   }

   private float fadeOutStartProgress() {
      return this.waveform != null && !(this.waveform.durationSeconds() <= 0.0F)
         ? Math.max(this.selectionStart, this.selectionEnd - this.fadeOutSeconds / this.waveform.durationSeconds())
         : this.selectionEnd;
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private void finishZoomAnimation() {
      this.zoom = this.targetZoom;
      this.viewStart = this.targetViewStart;
      this.zoomAnimationStartedNanos = 0L;
   }

   @Override
   protected void drawWidget(GuiGraphicsExtractor var1, int var2, int var3, float var4, int var5) {
      int var14 = 789805501 ^ 814401215 ^ 1248924497 ^ var5;
      var14 = 1380023362 ^ var14;
      this.rendered = true;
      var14 = 1326317043 ^ var14;
      this.animateZoom();
      var14 = 1535079953 ^ var14;
      int var6 = this.getX();
      var14 = 623422342 ^ var14;
      int var7 = this.getY();
      var14 = 1123174530 ^ var14;
      int var8 = this.getWidth();
      var14 = 326585234 ^ var14;
      int var9 = this.getHeight();
      var14 = 1225780331 ^ var14;
      int var10 = this.visualHeight();
      var14 = 360240359 ^ var14;
      var1.fill(var6, var7, var6 + var8, var7 + var9, -12039862);
      var14 = 1580536015 ^ var14;
      if (this.waveform == null) {
         var14 = 282055940 ^ var14;
         if (!this.status.isBlank()) {
            var14 = 1308981773 ^ var14;
            var1.centeredText(Minecraft.getInstance().font, Component.literal(this.status), var6 + var8 / 2, var7 + var9 / 2 - 4, -3092014);
            var14 = 452671848 ^ var14;
         } else {
            var14 = rjbxoeomevgypper(var14, 1425949541);
         }

         this.drawHorizontalScrollbar(var1, var6, var7 + var10 + 3, var8);
         var14 = 1809435647 ^ var14;
      } else {
         while (true) {
            switch (ewghpsnuxtikprom.intfxjihstfbuyra(var14)) {
               case 156505571:
                  var14 ^= 323129368;
               case 1606342197:
                  int var11 = this.positionX(this.selectionStart);
                  var14 = 605830138 ^ var14;
                  int var12 = this.positionX(this.selectionEnd);
                  var14 = 2024283223 ^ var14;
                  ConfigUi.scissor(var1, var6, var7, var8, var10, () -> {
                     if (var12 > var6 && var11 < var6 + var8) {
                        var1.fill(Math.max(var6, var11), var7, Math.min(var6 + var8, var12), var7 + var10, 1430026400);
                     }

                     int var8x = this.positionX(this.fadeInEndProgress());
                     int var9x = this.positionX(this.fadeOutStartProgress());
                     if (var8x > var11) {
                        var1.fill(Math.max(var6, var11), var7, Math.min(var6 + var8, var8x), var7 + var10, 1727322219);
                     }

                     if (var9x < var12) {
                        var1.fill(Math.max(var6, var9x), var7, Math.min(var6 + var8, var12), var7 + var10, 1727322219);
                     }

                     float[] var10x = this.waveform.peaks();

                     for (int var11x = 0; var11x < var10x.length; var11x++) {
                        float var18x = (float)var11x / var10x.length;
                        int var12x = this.positionX(var18x);
                        float var30x = this.zoom;
                        float var19x = var8 * var30x;
                        float var20x = var19x / var10x.length;
                        int var21x = Math.round(var20x);
                        int var22x = var21x - 1;
                        int var13 = Math.max(1, var22x);
                        int var16x = var12x + var13;
                        if (var16x > var6) {
                           int var23x = var6 + var8;
                           if (var12x < var23x) {
                              float var24x = var10x[var11x];
                              int var31x = var10 - 12;
                              float var25x = var24x * var31x;
                              int var26x = Math.round(var25x);
                              int var14x = Math.max(2, var26x);
                              int var27x = var10 - var14x;
                              int var28x = var27x / 2;
                              int var15x = var7 + var28x;
                              int var17x;
                              if (var12x >= var11 && var12x <= var12) {
                                 var17x = -1;
                              } else {
                                 var17x = -3092014;
                              }

                              int var29x = Math.max(var6, var12x);
                              int var32x = var6 + var8;
                              int var34 = var12x + var13;
                              int var33x = Math.min(var32x, var34);
                              int var35 = var15x + var14x;
                              var1.fill(var29x, var15x, var33x, var35, var17x);
                           }
                        }
                     }

                     int var36 = this.playheadPositionX();
                     if (var36 >= var6 && var36 < var6 + var8) {
                        var1.fill(var36, var7, var36 + 1, var7 + var10, -11696464);
                     }
                  });
                  var14 = 1061552283 ^ var14;
                  this.drawHandle(var1, var11);
                  var14 = 775742 ^ var14;
                  this.drawHandle(var1, var12);
                  var14 = 2062704685 ^ var14;
                  this.drawHorizontalScrollbar(var1, var6, var7 + var10 + 3, var8);
                  var14 = 927769412 ^ var14;
                  return;
               case 1580467726:
                  break;
               case 1918199680:
               default:
                  throw com.soundify.internal.Failures.propagate(new IOException());
            }
         }
      }
   }

   public void setPlayhead(float var1) {
      this.playhead = clamp(var1);
   }

   private boolean containsHandle(double var1, double var3, int var5) {
      return var5 >= this.getX() && var5 <= this.getX() + this.getWidth() ? ConfigUi.contains(var1, var3, var5 - 3, this.handleY(), 7, 28) : false;
   }

   private void animateZoom() {
      if (Math.abs(this.zoom - this.targetZoom) < 1.0E-4F && Math.abs(this.viewStart - this.targetViewStart) < 1.0E-4F) {
         this.zoom = this.targetZoom;
         this.viewStart = this.targetViewStart;
      } else {
         if (this.zoomAnimationStartedNanos == 0L) {
            this.zoomAnimationStart = this.zoom;
            this.viewAnimationStart = this.viewStart;
            this.zoomAnimationStartedNanos = System.nanoTime();
         }

         float var1 = Math.min(1.0F, (float)(System.nanoTime() - this.zoomAnimationStartedNanos) / 1.8E8F);
         float var2 = var1 * var1 * (3.0F - 2.0F * var1);
         this.zoom = lerp(this.zoomAnimationStart, this.targetZoom, var2);
         this.viewStart = lerp(this.viewAnimationStart, this.targetViewStart, var2);
         if (var1 >= 1.0F) {
            this.zoom = this.targetZoom;
            this.viewStart = this.targetViewStart;
            this.zoomAnimationStartedNanos = 0L;
         }
      }
   }

   private void autoPanWhileDragging(double var1) {
      if (!(this.zoom <= 1.0F)) {
         this.finishZoomAnimation();
         double var3 = this.getX() + 3.5;
         double var5 = this.getX() + this.getWidth() - 3.5;
         double var10;
         if (var1 < var3) {
            var10 = var1 - var3;
         } else {
            if (!(var1 > var5)) {
               return;
            }

            var10 = var1 - var5;
         }

         double var8 = var10 / (this.getWidth() * this.zoom);
         float var7 = 0.0025F / this.zoom;
         float var12;
         if ((float)var8 > 0.0F) {
            var12 = Math.max((float)var8, var7);
         } else {
            var12 = Math.min((float)var8, var7);
         }

         this.viewStart = Math.max(0.0F, Math.min(1.0F - 1.0F / this.zoom, this.viewStart + var12));
         this.targetViewStart = this.viewStart;
      }
   }

   protected int renderClipRight(int var1) {
      int var4 = 845418634 ^ 1742634248 ^ 1248924497 ^ var1;
      var4 = 693476498 ^ var4;
      return this.getX() + this.getWidth() + 4;
   }

   public void setPlayheadInteraction(Runnable var1) {
      if (var1 == null) {
         var1 = () -> {};
      }

      this.playheadInteraction = var1;
   }

   @Override
   public boolean mouseReleased(MouseButtonEvent var1) {
      if (this.dragging == ConfigWaveformEditor.DragHandle.PAN) {
         if (var1.button() != 2) {
            return false;
         }

         this.dragging = ConfigWaveformEditor.DragHandle.NONE;
         return true;
      } else if (this.dragging != ConfigWaveformEditor.DragHandle.NONE && var1.button() == 1) {
         this.dragging = ConfigWaveformEditor.DragHandle.NONE;
         return true;
      } else {
         return false;
      }
   }

   public float selectionStart() {
      return this.selectionStart;
   }

   private int scrollbarThumbWidth() {
      return Math.max(8, Math.round(this.getWidth() / this.zoom));
   }

   private enum DragHandle {
      NONE, START, END, PLAYHEAD, SCROLLBAR, PAN;
   }
}
