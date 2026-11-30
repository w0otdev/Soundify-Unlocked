package com.soundify.ui.config;

import com.soundify.config.SoundifyConfig;
import com.soundify.sound.catalog.CustomSounds;
import java.nio.ByteBuffer;
import java.util.Random;
import net.minecraft.sounds.SoundEvent;

public record ConfigSoundEntry(String id, String label, String searchText, SoundEvent previewSound, String sourcePath, boolean previewOnly) {
   public boolean isEdited() {
      return CustomSounds.isEdited(this.id);
   }

   public int value(SoundifyConfig var1) {
      return var1.getVolume(this.id);
   }

   public void setValue(SoundifyConfig var1, int var2) {
      var1.setVolume(this.id, var2);
   }

   static {
      ByteBuffer.wrap(psboykdhdsybgui()).asCharBuffer().toString();

   }

   public boolean isNew() {
      return CustomSounds.isNew(this.id);
   }

   public ConfigSoundEntry.ChangeKind changeKind() {
      if (this.isNew()) {
         return ConfigSoundEntry.ChangeKind.NEW;
      }

      ConfigSoundEntry.ChangeKind var1;
      if (this.isEdited()) {
         var1 = ConfigSoundEntry.ChangeKind.EDIT;
      } else {
         var1 = ConfigSoundEntry.ChangeKind.NONE;
      }

      return var1;
   }

   private static byte[] psboykdhdsybgui() {
      return new byte[0];
   }

   public enum ChangeKind {
      NONE, NEW, EDIT;
   }
}
