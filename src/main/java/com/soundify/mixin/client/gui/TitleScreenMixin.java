package com.soundify.mixin.client.gui;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.soundify.client.SoundifyClient;
import com.soundify.feature.gui.SoundifyMenuButton;
import net.minecraft.client.gui.components.SpriteIconButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
   @Shadow
   protected abstract int getHorizontalPosition(int var1, int var2, int var3);

   @Inject(method = "init", at = @At(value = "MIXINEXTRAS:EXPRESSION", shift = Shift.AFTER))
   @Definition(id = "numberOfButtons", local = @Local(type = int.class, name = "numberOfButtons"))
   @Expression("numberOfButtons = ?")
   private void soundify$reserveConfigButton(CallbackInfo var1, @Local(name = "numberOfButtons") LocalIntRef var2) {
      var2.set(var2.get() + 1);
   }

   private TitleScreenMixin(Component var1) {
      super(var1);
   }

   @Inject(method = "init", at = @At("TAIL"))
   private void soundify$addConfigButton(
      CallbackInfo var1,
      @Local(name = "currentButton") int var2,
      @Local(name = "numberOfButtons") int var3,
      @Local(name = "accessibility") SpriteIconButton var4
   ) {
      SoundifyMenuButton var5 = new SoundifyMenuButton(this.getHorizontalPosition(var2 + 1, var3, 20), var4.getY(), var1x -> SoundifyClient.openConfig(this));
      var5.setTooltip(Tooltip.create(Component.literal("Soundify Config")));
      this.addRenderableWidget(var5);
   }

   @WrapOperation(method = "init", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/TitleScreen;getHorizontalPosition(III)I"))
   private int soundify$positionIcon(TitleScreen var1, int var2, int var3, int var4, Operation<Integer> var5, @Local(name = "numberOfButtons") int var6) {
      return (Integer)var5.call(new Object[]{var1, var2, var6, var4});
   }
}
