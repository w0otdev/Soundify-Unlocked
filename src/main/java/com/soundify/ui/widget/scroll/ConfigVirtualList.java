package com.soundify.ui.widget.scroll;

import java.nio.ByteBuffer;
import java.util.Random;

public final class ConfigVirtualList {
   private static int clamp(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   public static int firstVisibleIndex(int var0, int var1, int var2, int var3, int var4) {
      return var1 > 0 && var4 > 0 ? clamp(Math.floorDiv(var3 - (var0 - var2), var1), 0, var4) : 0;
   }

   static {
      ByteBuffer.wrap(jeohgeauhtxjazc()).asCharBuffer().toString();

   }

   private static byte[] jeohgeauhtxjazc() {
      return new byte[0];
   }

   private ConfigVirtualList() {
   }

   public static int visibleEndIndex(int var0, int var1, int var2, int var3, int var4) {
      return var1 > 0 && var4 > 0 ? clamp(Math.floorDiv(var3 - (var0 - var2) + var1 - 1, var1), 0, var4) : 0;
   }
}
