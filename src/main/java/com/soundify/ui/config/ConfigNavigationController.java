package com.soundify.ui.config;

import java.util.Random;

final class ConfigNavigationController {
   private ConfigNavigationState snapshot;

   void capture(ConfigNavigationState var1) {
      this.snapshot = var1;
   }

   ConfigNavigationState snapshot() {
      return this.snapshot;
   }
}
