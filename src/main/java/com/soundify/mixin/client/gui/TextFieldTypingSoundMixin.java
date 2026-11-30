package com.soundify.mixin.client.gui;

import com.soundify.feature.gui.typing.KeyboardSoundHandler;
import net.minecraft.client.gui.components.EditBox;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EditBox.class)
public class TextFieldTypingSoundMixin {
   @Unique
   private String soundify$deleteOldText;
   @Unique
   private boolean soundify$deleteInProgress;
   @Unique
   private String soundify$insertOldText;
   @Unique
   private boolean soundify$deleteHandledByInsert;

   @Inject(method = "deleteCharsToPos", at = @At("HEAD"))
   private void soundify$captureTextBeforeDelete(int var1, CallbackInfo var2) {
      this.soundify$deleteOldText = ((EditBox)(Object)this).getValue();
      this.soundify$deleteInProgress = true;
      this.soundify$deleteHandledByInsert = false;
   }

   @Inject(method = "insertText", at = @At("HEAD"))
   private void soundify$captureTextBeforeInsert(String var1, CallbackInfo var2) {
      this.soundify$insertOldText = ((EditBox)(Object)this).getValue();
   }

   @Inject(method = "deleteCharsToPos", at = @At("RETURN"))
   private void soundify$playDeleteTextSound(int var1, CallbackInfo var2) {
      String var3 = ((EditBox)(Object)this).getValue();
      this.soundify$deleteInProgress = false;
      if (!this.soundify$deleteHandledByInsert) {
         if (this.soundify$deleteOldText != null) {
            if (var3 != null && !var3.equals(this.soundify$deleteOldText)) {
               int var4 = this.soundify$codePointCount(this.soundify$deleteOldText);
               int var5 = this.soundify$codePointCount(var3);
               if (var5 < var4) {
                  KeyboardSoundHandler.queueDeleteSound(var4 - var5);
                  KeyboardSoundHandler.flushQueuedSounds();
               }
            }
         }
      }
   }

   @Unique
   private int soundify$codePointCount(String var1) {
      return var1.codePointCount(0, var1.length());
   }

   @Inject(method = "insertText", at = @At("RETURN"))
   private void soundify$playInsertTextSound(String var1, CallbackInfo var2) {
      String var3 = ((EditBox)(Object)this).getValue();
      if (this.soundify$insertOldText != null && var3 != null && !var3.equals(this.soundify$insertOldText)) {
         int var4 = this.soundify$codePointCount(this.soundify$insertOldText);
         int var5 = this.soundify$codePointCount(var3);
         if (var5 < var4) {
            if (this.soundify$deleteInProgress) {
               this.soundify$deleteHandledByInsert = true;
            }

            if (var1 == null || var1.isEmpty()) {
               KeyboardSoundHandler.queueDeleteSound(1);
               KeyboardSoundHandler.flushQueuedSounds();
               return;
            }
         }

         KeyboardSoundHandler.cancelQueuedDeleteSound();
         KeyboardSoundHandler.playTypeSound(false);
      }
   }
}
