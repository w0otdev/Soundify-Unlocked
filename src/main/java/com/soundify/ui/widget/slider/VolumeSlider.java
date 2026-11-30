package com.soundify.ui.widget.slider;

import java.util.Random;
import java.util.function.IntConsumer;

public final class VolumeSlider extends ConfigPercentSlider {

   public VolumeSlider(int var1, int var2, int var3, int var4, int var5, int var6, int var7, IntConsumer var8) {
      super(var1, var2, var3, var4, "Volume", 0, 100, var5, var6, var7, var8);
   }
}
