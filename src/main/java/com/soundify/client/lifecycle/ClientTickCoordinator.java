package com.soundify.client.lifecycle;

import com.soundify.client.SoundifyClient;
import com.soundify.client.SoundifyClientScheduler;
import com.soundify.client.performance.SoundifyPerformanceMetrics;
import com.soundify.feature.combat.CombatSoundHandler;
import com.soundify.feature.combat.KillstreakSoundHandler;
import com.soundify.feature.inventory.OffhandSwapSoundHandler;
import com.soundify.feature.item.arrow.ArrowPlayerHitSoundTracker;
import com.soundify.feature.movement.LocalPlayerMountSoundHandler;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.io.IOException;
import java.util.Random;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

public final class ClientTickCoordinator {
   private static boolean registered;

   private ClientTickCoordinator() {
   }

   private static void onClientTick(Minecraft var0) {
      int var5 = 1778642855;
      var5 = 1009760007;
      SoundifyPerformanceMetrics.beginClientTick();
      var5 = 1708411115;

      label101:
      while (true) {
         Throwable var10000;
         label97: {
            label96: {
               label95: {
                  label94: {
                     label93: {
                        label92: {
                           label91: {
                              label117: {
                                 label87: {
                                    label103: {
                                       try {
                                          boolean var1 = SoundifyClient.consumeOpenConfigKey();
                                          if (var1) {
                                             var5 ^= 1942101701;
                                             SoundifyClient.openConfig(null);
                                             break label103;
                                          }
                                       } catch (Throwable var7) {
                                          var10000 = var7;
                                          switch (ewghpsnuxtikprom.ssqvvuaocmkhnmrz(var5)) {
                                             case -1330466448:
                                                break label94;
                                             case -1134866063:
                                                break label87;
                                             case 523992667:
                                                break label92;
                                             case 782387035:
                                                break label93;
                                             case 990274379:
                                                break label117;
                                             case 1309158472:
                                                break label95;
                                             case 1793349329:
                                                break label96;
                                             case 2142193025:
                                                break label91;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }
                                       }

                                       var5 ^= 45384834;

                                       try {
                                          SoundifyClientScheduler.onClientTick();
                                          var5 ^= 1357620807;
                                          KillstreakSoundHandler.getInstance().onClientTick(var0);
                                          var5 ^= 410944158;
                                          CombatSoundHandler.getInstance().onClientTick();
                                          var5 ^= 1276282747;
                                          ArrowPlayerHitSoundTracker.getInstance().onClientTick(var0);
                                          var5 ^= 1320936721;
                                          OffhandSwapSoundHandler.onClientTick(var0);
                                          var5 ^= 614305619;
                                          LocalPlayerMountSoundHandler.onClientTick(var0);
                                          var5 ^= 513653977;
                                       } catch (Throwable var6) {
                                          var10000 = var6;
                                          switch (ewghpsnuxtikprom.ssqvvuaocmkhnmrz(var5)) {
                                             case -1330466448:
                                                break label94;
                                             case -1134866063:
                                                break label87;
                                             case 523992667:
                                                break label92;
                                             case 782387035:
                                                break label93;
                                             case 990274379:
                                                break label117;
                                             case 1309158472:
                                                break label95;
                                             case 1793349329:
                                                break label96;
                                             case 2142193025:
                                                break label91;
                                             default:
                                                throw new RuntimeException("Error in hash");
                                          }
                                       }

                                       SoundifyPerformanceMetrics.endClientTick();
                                       var5 = 530277314 ^ var5;

                                       while (true) {
                                          switch (ewghpsnuxtikprom.intfxjihstfbuyra(var5)) {
                                             case 16990141:
                                                var5 = 1521152094 ^ var5;
                                                return;
                                             case 126327453:
                                                return;
                                             case 541433786:
                                                break;
                                             case 1989170479:
                                             default:
                                                throw com.soundify.internal.Failures.propagate(new IOException());
                                          }
                                       }
                                    }

                                    while (true) {
                                       switch (ewghpsnuxtikprom.intfxjihstfbuyra(var5)) {
                                          case 87324304:
                                             continue label101;
                                          case 181096687:
                                             var5 ^= 1942101701;
                                             continue label101;
                                          case 764419997:
                                             break;
                                          case 1389721567:
                                          default:
                                             throw com.soundify.internal.Failures.propagate(new IOException());
                                       }
                                    }
                                 }

                                 var5 = pcbnytojboutpiyq(var5, 265949762);
                                 break label97;
                              }

                              var5 = pcbnytojboutpiyq(var5, 1597092869);
                              break label97;
                           }

                           var5 = pcbnytojboutpiyq(var5, 396660956);
                           break label97;
                        }

                        var5 = pcbnytojboutpiyq(var5, 1538660263);
                        break label97;
                     }

                     var5 = 1569009799 ^ var5;
                     break label97;
                  }

                  var5 = pcbnytojboutpiyq(var5, 776416834);
                  break label97;
               }

               var5 = pcbnytojboutpiyq(var5, 831552997);
               break label97;
            }

            var5 = 353235638 ^ var5;
         }

         Throwable var2 = var10000;
         SoundifyPerformanceMetrics.endClientTick();
         var5 = 1935278143 ^ var5;
         throw com.soundify.internal.Failures.propagate(var2);
      }
   }

   private static int pcbnytojboutpiyq(int var0, int var1) {
      return var1 ^ var0;
   }

   public static void register() {
      if (!registered) {
         registered = true;
         ClientTickEvents.END_CLIENT_TICK.register(ClientTickCoordinator::onClientTick);
      }
   }

}
