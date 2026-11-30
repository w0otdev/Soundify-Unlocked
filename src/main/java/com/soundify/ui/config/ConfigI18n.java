package com.soundify.ui.config;

import com.soundify.config.SoundifyConfig;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.function.Supplier;

public final class ConfigI18n {
   private static final Map<String, String> WORD_VI = wordsVietnamese();
   private static final Map<String, String> UI_VI = uiVietnamese();
   private static final Map<String, String> DESCRIPTION_VI = descriptionsVietnamese();
   private static final Map<String, String> TOAST_VI = toastVietnamese();
   private static final Map<String, String> DESCRIPTION_EN = descriptionsEnglish();

   static String soundLabel(String var0, String var1) {
      String var2 = ConfigText.normalizeWords(soundEventName(var0));
      String var4;
      if (var1 == null) {
         var4 = "";
      } else {
         var4 = ConfigText.normalizeWords(var1);
      }

      if (var2.startsWith(var4 + " ")) {
         return label(var2.substring(var4.length()).trim());
      }

      if (var4.endsWith("s") && var4.length() > 1) {
         String var3 = var4.substring(0, var4.length() - 1);
         if (var2.startsWith(var3 + " ")) {
            return label(var2.substring(var3.length()).trim());
         }
      }

      return label(var2);
   }

   private static String translateStatus(String var0) {
      var0 = var0;
      if (var0 == null) {
         return null;
      }

      Object var2 = UI_VI.get(var0);
      if ((String)var2 != null) {
         return (String)var2;
      }

      if (var0.startsWith("Network error:")) {
         String var5 = var0.substring(14).stripLeading();
         String var1 = translateStatus(var5);
         if (var1 == null) {
            var1 = var5;
         }

         Object var3 = UI_VI.get("Network error:");
         String var4;
         if (var1.isBlank()) {
            var4 = "";
         } else {
            var4 = " " + var1;
         }

         return (String)var3 + var4;
      } else {
         return var0.startsWith("Resource download failed: HTTP ") ? UI_VI.get("Resource download failed: HTTP ") + var0.substring(31) : null;
      }
   }

   public static String uiStatus(String var0) {
      var0 = var0;
      if (!vietnamese()) {
         return var0;
      }

      String var1 = translateStatus(var0);
      if (var1 != null) {
         var0 = var1;
      }

      return var0;
   }

   private ConfigI18n() {
   }

   public static String ui(String var0) {
      var0 = var0;
      return !vietnamese() ? var0 : UI_VI.getOrDefault(var0, var0);
   }

   private static int gvhdleknwtjxcvsh(int var0) {
      return 1114133595 ^ var0;
   }

   public static String languageLabel() {
      String var0;
      if (vietnamese()) {
         var0 = "VI";
      } else {
         var0 = "EN";
      }

      return var0;
   }

   static String soundLabel(String var0) {
      return label(soundEventName(var0));
   }

   static String label(String var0) {
      var0 = var0;
      int var21 = 963506809;
      var21 = 1640850787;
      String var2 = ConfigText.label(var0);
      var21 = 506680610;
      if (!vietnamese()) {
         var21 = 1488685860;
         return var2;
      }

      var21 = 488748288;
      String var3 = ConfigText.normalizeWords(var0);
      var21 = 1416615877;
      StringBuilder var4 = new StringBuilder();
      var21 = 1399819885;
      String[] var5 = var3.split(" ");
      int var6 = 0;
      var21 = 1758326548;

      while (var6 < var5.length) {
         var21 = 1915167885 ^ var21;
         String var8 = var5[var6];
         String var7 = var8;
         var21 = 256936117 ^ var21;
         String var9 = var7;
         boolean var10 = var9.isBlank();
         if (var10) {
            var21 = 766507581 ^ var21;

            label37:
            while (true) {
               switch (ewghpsnuxtikprom.intfxjihstfbuyra(var21)) {
                  case 212479621:
                     var21 ^= 394832385;
                     break label37;
                  case 867748937:
                     break;
                  case 1222693365:
                     break label37;
                  case 1757033260:
                  default:
                     throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
               }
            }
         } else {
            var21 = 1601305620 ^ var21;
            var var11 = WORD_VI;
            String var17 = var7;
            String var1 = var7;
            String var18 = ConfigText.label(var1);
            Object var12 = var11.getOrDefault(var17, var18);
            var21 = 1900672752 ^ var21;
            boolean var13 = var4.isEmpty();
            if (!var13) {
               var21 = 1915688230 ^ var21;
               var4.append(' ');
               var21 = 817918661 ^ var21;
            } else {
               var21 = 1122985955 ^ var21;
            }

            var4.append((String)var12);
            var21 = 1458584891 ^ var21;
         }

         var6++;
         var21 = 1196489732 ^ var21;
      }

      var21 = gvhdleknwtjxcvsh(var21);
      if (!var4.isEmpty()) {
         var21 = 1790802715 ^ var21;
         String var42 = var4.toString();
         var21 = 999210119 ^ var21;
         return var42;
      }

      var21 = 1233773815 ^ var21;
      String var16 = var2;

      while (true) {
         switch (ewghpsnuxtikprom.intfxjihstfbuyra(var21)) {
            case 2464344:
               var21 = 414851947 ^ var21;
               return var16;
            case 220855521:
            default:
               throw com.soundify.internal.Failures.propagate(new IllegalAccessException());
            case 1713975783:
               break;
            case 1842850969:
               return var16;
         }
      }
   }

   private static String translateToastPrefix(String var0) {
      if (var0.startsWith("No ") && var0.endsWith(" files found in selected path")) {
         return "Không tìm thấy tệp âm thanh hỗ trợ trong đường dẫn đã chọn: " + var0.substring(3, var0.length() - 29);
      }

      if (var0.startsWith("No ") && var0.endsWith(" sound file(s) found")) {
         return "Không tìm thấy tệp âm thanh hỗ trợ: " + var0.substring(3, var0.length() - 20);
      }

      var var1 = replaceToastPrefix(var0, "Unknown sound id: ", "Không tìm thấy mã âm thanh: ");
      Supplier var15 = () -> replaceToastPrefix(var0, "Unknown custom sound: ", "Không tìm thấy âm thanh tùy chỉnh: ");
      var var2 = var1.or(var15);
      Supplier var16 = () -> replaceToastPrefix(var0, "Custom sound is not available: ", "Âm thanh tùy chỉnh không khả dụng: ");
      var var3 = var2.or(var16);
      Supplier var17 = () -> replaceToastPrefix(var0, "Replaced ", "Đã thay thế ");
      var var4 = var3.or(var17);
      Supplier var18 = () -> replaceToastPrefix(var0, "Added library sound ", "Đã thêm âm thanh thư viện ");
      var var5 = var4.or(var18);
      Supplier var19 = () -> replaceToastPrefix(var0, "Updated library sound ", "Đã cập nhật âm thanh thư viện ");
      var var6 = var5.or(var19);
      Supplier var20 = () -> replaceToastPrefix(var0, "Imported profile: ", "Đã nhập hồ sơ: ");
      var var7 = var6.or(var20);
      Supplier var21 = () -> replaceToastPrefix(var0, "Imported ", "Đã nhập ");
      var var8 = var7.or(var21);
      Supplier var22 = () -> replaceToastPrefix(var0, "Reloaded ", "Đã tải lại ");
      var var9 = var8.or(var22);
      Supplier var23 = () -> replaceToastPrefix(var0, "Updated custom sound ", "Đã cập nhật âm thanh tùy chỉnh ");
      var var10 = var9.or(var23);
      Supplier var24 = () -> replaceToastPrefix(var0, "Removed custom sound ", "Đã xóa âm thanh tùy chỉnh ");
      var var11 = var10.or(var24);
      Supplier var25 = () -> replaceToastPrefix(var0, "Cleared replacement for ", "Đã xóa thay thế cho ");
      var var12 = var11.or(var25);
      Supplier var26 = () -> replaceToastPrefix(var0, "Selected sound: ", "Đã chọn âm thanh: ");
      var var13 = var12.or(var26);
      Supplier var27 = () -> replaceToastPrefix(var0, "Exported profile: ", "Đã xuất hồ sơ: ");
      var var14 = var13.or(var27);
      Supplier var28 = () -> replaceToastPrefix(var0, "Loaded profile: ", "Đã tải hồ sơ: ");
      return (String)var14.or(var28).orElse(null);
   }

   private static Map<String, String> toastVietnamese() {
      LinkedHashMap var0 = new LinkedHashMap();
      var0.put("Drop a sound folder or file first", "Hãy thả thư mục hoặc tệp âm thanh trước");
      var0.put("Drop one sound folder or file at a time", "Chỉ thả một thư mục hoặc tệp âm thanh mỗi lần");
      var0.put("Drop a sound file first", "Hãy thả tệp âm thanh trước");
      var0.put("Drop one sound file at a time", "Chỉ thả một tệp âm thanh mỗi lần");
      var0.put("Folder import is no longer supported; drop sound files instead", "Không còn hỗ trợ nhập thư mục; hãy thả các tệp âm thanh");
      var0.put("No playable sound file selected", "Chưa chọn tệp âm thanh có thể phát");
      var0.put("Select at least one playable sound file", "Hãy chọn ít nhất một tệp âm thanh có thể phát");
      var0.put("Selected sound files", "Đã chọn các tệp âm thanh");
      var0.put("Select a sound folder or file first", "Hãy chọn thư mục hoặc tệp âm thanh trước");
      var0.put("No previewable custom sound file(s) found", "Không tìm thấy tệp âm thanh tùy chỉnh có thể nghe thử");
      var0.put("Sound folder is unavailable", "Thư mục âm thanh không khả dụng");
      var0.put("Failed to open sound folder", "Không thể mở thư mục âm thanh");
      var0.put("Selected path is not a sound folder or file", "Đường dẫn đã chọn không phải thư mục hoặc tệp âm thanh");
      var0.put("Found audio file(s), but no playable sound file(s)", "Tìm thấy tệp âm thanh nhưng không có tệp nào có thể phát");
      var0.put("Resources are not ready yet", "Tài nguyên chưa sẵn sàng");
      var0.put("Open Library or a sound category before dropping audio", "Hãy mở Thư viện hoặc nhóm âm thanh trước khi thả tệp");
      var0.put("Drop audio on a sound row to replace it", "Thả tệp âm thanh vào dòng âm thanh để thay thế");
      var0.put("Drop audio inside the Library panel", "Thả tệp âm thanh trong phần Thư viện");
      var0.put("Enter a profile name first", "Hãy nhập tên hồ sơ trước");
      var0.put("Failed to export profile", "Xuất hồ sơ thất bại");
      var0.put("Invalid Soundify profile", "Hồ sơ Soundify không hợp lệ");
      return Map.copyOf(var0);
   }

   private static Map<String, String> descriptionsEnglish() {
      LinkedHashMap var0 = new LinkedHashMap();
      var0.put("Open Config Key", "Choose the key used to open Soundify settings");
      var0.put("Show Suggestion", "Show a suggestion when joining a server");
      var0.put("Crafting Sounds", "Play sounds for crafting actions");
      var0.put("Swing Sound Cooldown", "Delay between repeated swing sounds");
      var0.put("Follow Vanilla GUI Scale", "Use Minecraft's GUI scale for Soundify");
      var0.put("Soundify GUI Scale", "Set the scale of the Soundify interface");
      var0.put("Underwater Audio", "Enable underwater audio effects");
      var0.put("Underwater Lowpass", "Reduce high frequencies underwater");
      var0.put("Underwater Bass Reverb", "Add bass reverb underwater");
      var0.put("Underwater Pitch", "Lower the pitch of underwater audio");
      var0.put("Wide Reverb", "Enable the wide reverb effect");
      var0.put("Reverb Level", "Set the strength of wide reverb");
      var0.put("Killstreak Sounds", "Enable sounds for consecutive kills");
      var0.put("Killstreak Timeout", "Time before a killstreak resets");
      return Map.copyOf(var0);
   }

   private static String soundEventName(String var0) {
      if (var0 != null && var0.startsWith("minecraft:")) {
         String var1 = var0.substring(10);
         int var2 = var1.lastIndexOf(46);
         String var3;
         if (var2 >= 0) {
            var3 = var1.substring(var2 + 1);
         } else {
            var3 = var1;
         }

         return var3;
      } else {
         if (var0 == null) {
            var0 = "";
         }

         return var0;
      }
   }

   private static Optional<String> replaceToastPrefix(String var0, String var1, String var2) {
      Optional var3;
      if (var0.startsWith(var1)) {
         var3 = Optional.of(var2 + var0.substring(var1.length()));
      } else {
         var3 = Optional.empty();
      }

      return var3;
   }

   private static Map<String, String> descriptionsVietnamese() {
      LinkedHashMap var0 = new LinkedHashMap();
      var0.put("Open Config Key", "Chọn phím dùng để mở cài đặt Soundify");
      var0.put("Show Suggestion", "Hiện gợi ý mở bảng cấu hình Soundify khi tham gia máy chủ");
      var0.put("Crafting Sounds", "Phát âm thanh khi chế tạo");
      var0.put("Swing Sound Cooldown", "Thời gian chờ giữa các âm thanh vung liên tiếp");
      var0.put("Follow Vanilla GUI Scale", "Dùng tỷ lệ giao diện của Minecraft cho Soundify");
      var0.put("Soundify GUI Scale", "Đặt tỷ lệ giao diện Soundify");
      var0.put("Underwater Audio", "Bật hiệu ứng âm thanh dưới nước");
      var0.put("Underwater Lowpass", "Giảm âm cao khi ở dưới nước");
      var0.put("Underwater Bass Reverb", "Thêm vang âm trầm dưới nước");
      var0.put("Underwater Pitch", "Giảm cao độ âm thanh dưới nước");
      var0.put("Wide Reverb", "Bật hiệu ứng âm vang rộng");
      var0.put("Reverb Level", "Đặt mức độ âm vang rộng");
      var0.put("Killstreak Sounds", "Bật âm thanh cho chuỗi hạ gục liên tiếp");
      var0.put("Killstreak Timeout", "Thời gian trước khi chuỗi hạ gục đặt lại");
      return Map.copyOf(var0);
   }

   public static boolean vietnamese() {
      return "vi_vn".equals(SoundifyConfig.get().getUiLanguage());
   }

   static String categoryLabel(String var0) {
      if (var0 != null && var0.startsWith("minecraft_")) {
         return label(var0.substring(10));
      }

      if (var0 == null) {
         var0 = "";
      }

      return label(var0);
   }

   static String searchIndex(String... var0) {
      StringBuilder var1 = new StringBuilder(ConfigText.searchIndex(var0));
      if (vietnamese()) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            String var4 = var0[var2];
            String var3 = var4;
            StringBuilder var5 = var1.append('\n');
            String var7 = var3;
            String var8 = label(var7);
            Locale var10 = Locale.ROOT;
            String var9 = var8.toLowerCase(var10);
            var5.append(var9);
         }
      }

      return var1.toString();
   }

   public static String description(String var0) {
      Object var1 = DESCRIPTION_EN.getOrDefault(var0, var0);
      String var2;
      if (vietnamese()) {
         var2 = DESCRIPTION_VI.getOrDefault(var0, (String)var1);
      } else {
         var2 = (String)var1;
      }

      return var2;
   }

   public static String toast(String var0) {
      if (vietnamese() && var0 != null) {
         Object var2 = TOAST_VI.get(var0);
         if ((String)var2 != null) {
            return (String)var2;
         }

         String var1 = translateToastPrefix(var0);
         if (var1 != null) {
            var0 = var1.replace(" with ", " bằng ")
               .replace(" custom sound file(s)", " tệp âm thanh tùy chỉnh")
               .replace(" audio file(s)", " tệp âm thanh")
               .replace(" playable sound file(s)", " tệp âm thanh có thể phát");
         }

         return var0;
      } else {
         return var0;
      }
   }

   private static Map<String, String> wordsVietnamese() {
      LinkedHashMap var0 = new LinkedHashMap();
      var0.put("bedwars", "Bedwars");
      var0.put("minecraft", "Minecraft");
      var0.put("player", "Người chơi");
      var0.put("item", "Vật phẩm");
      var0.put("gui", "Giao diện");
      var0.put("effects", "Hiệu ứng");
      var0.put("effect", "Hiệu ứng");
      var0.put("block", "Khối");
      var0.put("explosion", "Nổ");
      var0.put("environment", "Môi trường");
      var0.put("misc", "Khác");
      var0.put("root", "Gốc");
      var0.put("general", "Chung");
      var0.put("status", "Trạng thái");
      var0.put("movement", "Di chuyển");
      var0.put("interact", "Tương tác");
      var0.put("container", "Container");
      var0.put("hud", "HUD");
      var0.put("type", "Gõ phím");
      var0.put("tools", "Công cụ");
      var0.put("throwables", "Đồ ném");
      var0.put("sword", "Kiếm");
      var0.put("axe", "Rìu");
      var0.put("bow", "Cung");
      var0.put("crossbow", "Nỏ");
      var0.put("shield", "Khiên");
      var0.put("trident", "Đinh ba");
      var0.put("spear", "Giáo");
      var0.put("elytra", "Cánh cứng");
      var0.put("armor", "Giáp");
      var0.put("bucket", "Xô");
      var0.put("potion", "Thuốc");
      var0.put("paper", "Giấy");
      var0.put("fireball", "Cầu lửa");
      var0.put("arrow", "Mũi tên");
      var0.put("pearl", "Ngọc Ender");
      var0.put("clock", "Đồng hồ");
      var0.put("compass", "La bàn");
      var0.put("shear", "Kéo");
      var0.put("flint", "Đá lửa");
      var0.put("redstone", "Redstone");
      var0.put("brush", "Cọ");
      var0.put("metal", "Kim loại");
      var0.put("oak", "Sồi");
      var0.put("birch", "Bạch dương");
      var0.put("spruce", "Vân sam");
      var0.put("acacia", "Keo");
      var0.put("log", "Gỗ");
      var0.put("ice", "Băng");
      var0.put("packed", "Nén");
      var0.put("hay", "Cỏ khô");
      var0.put("open", "Mở");
      var0.put("close", "Đóng");
      var0.put("select", "Chọn");
      var0.put("use", "Dùng");
      var0.put("throw", "Ném");
      var0.put("swing", "Vung");
      var0.put("hit", "Trúng");
      var0.put("break", "Phá");
      var0.put("place", "Đặt");
      var0.put("step", "Bước");
      var0.put("dig", "Đào");
      var0.put("jumpboost", "Nhảy cao");
      var0.put("headhit", "Đập đầu");
      var0.put("heartbeat", "Nhịp tim");
      var0.put("levelup", "Lên cấp");
      var0.put("advancement", "Thành tựu");
      var0.put("revive", "Hồi sinh");
      var0.put("sneak", "Đi lén");
      var0.put("run", "Chạy");
      var0.put("stand", "Đứng lên");
      var0.put("water", "Nước");
      var0.put("crawl", "Bò dưới nước");
      var0.put("crit", "Chí mạng");
      var0.put("kill", "Kết liễu");
      var0.put("killstreak", "Chuỗi hạ gục");
      var0.put("drop", "Thả");
      var0.put("drink", "Uống");
      var0.put("deflect", "Đỡ");
      var0.put("server", "Máy chủ");
      var0.put("join", "Vào");
      var0.put("inventory", "Túi đồ");
      var0.put("enchanting", "Phù phép");
      var0.put("table", "Bàn");
      var0.put("reject", "Từ chối");
      var0.put("craft", "Chế tạo");
      var0.put("denied", "thiếu nguyên liệu");
      var0.put("accept", "Chấp nhận");
      var0.put("swap", "Đổi đồ tay phụ");
      var0.put("slot", "Ô đồ");
      var0.put("hold", "Giữ ô đồ");
      var0.put("loom", "Khung cửi");
      var0.put("button", "Nút");
      var0.put("hover", "Hover");
      var0.put("chat", "Chat");
      var0.put("tab", "Mở tab");
      var0.put("key", "Phím");
      var0.put("speed", "Tốc độ");
      var0.put("slowness", "Chậm chạp");
      var0.put("strength", "Sức mạnh");
      var0.put("weakness", "Yếu đuối");
      var0.put("poison", "Độc");
      var0.put("hunger", "Đói");
      var0.put("regen", "Hồi máu");
      var0.put("resistance", "Kháng cự");
      var0.put("absorption", "Hấp thụ");
      var0.put("invisibility", "Tàng hình");
      var0.put("nightvision", "Nhìn đêm");
      var0.put("leaping", "Nhảy cao");
      var0.put("mining", "Đào");
      var0.put("fatigue", "Mệt mỏi");
      var0.put("slowfalling", "Rơi chậm");
      var0.put("breathing", "Thở dưới nước");
      var0.put("creeper", "Creeper");
      var0.put("crystal", "Pha lê End");
      var0.put("boom", "Nổ");
      var0.put("purchase", "Mua");
      var0.put("upgrade", "Nâng cấp");
      var0.put("event", "Sự kiện");
      var0.put("team", "Đội");
      var0.put("victory", "Chiến thắng");
      var0.put("defeat", "Thua");
      var0.put("deathmatch", "Tử chiến");
      var0.put("disconnect", "Mất kết nối");
      var0.put("rejoin", "Vào lại");
      var0.put("claim", "Nhận");
      var0.put("error", "Lỗi");
      var0.put("warning", "Cảnh báo");
      var0.put("timer", "TNT đếm ngược");
      var0.put("void", "Kết liễu rơi void");
      var0.put("yes", "Mua thành công");
      var0.put("no", "Mua thất bại");
      return Map.copyOf(var0);
   }

   private static Map<String, String> uiVietnamese() {
      LinkedHashMap var0 = new LinkedHashMap();
      var0.put("Reverb settings", "Thiết lập âm vang");
      var0.put("Choose a starting sound for the selected profile.", "Chọn chất âm cơ sở cho bộ thông số đang dùng.");
      var0.put("Shared: balances environment detail and processing cost.", "Dùng chung: cân bằng độ chi tiết không gian và hiệu năng.");
      var0.put("Customize", "Tùy chỉnh");
      var0.put("Above water", "Trên cạn");
      var0.put("Underwater", "Dưới nước");
      var0.put("Basic", "Cơ bản");
      var0.put("Advanced", "Nâng cao");
      var0.put("Materials", "Vật liệu");
      var0.put("Preset", "Kiểu âm vang");
      var0.put("Quality", "Chất lượng");
      var0.put("Strength", "Cường độ");
      var0.put("Natural", "Tự nhiên");
      var0.put("Spatial", "Rõ không gian");
      var0.put("Cinematic", "Điện ảnh");
      var0.put("Custom", "Tùy chỉnh");
      var0.put("Low", "Thấp");
      var0.put("Balanced", "Cân bằng");
      var0.put("High", "Cao");
      var0.put("Reset profile", "Đặt lại kiểu vang");
      var0.put("Reset materials", "Đặt lại vật liệu");
      var0.put("Reverb level", "Âm lượng tiếng vang");
      var0.put("Tail length", "Độ dài đuôi vang");
      var0.put("Brightness", "Độ sáng");
      var0.put("Density", "Mật độ phản xạ");
      var0.put("Diffusion", "Độ khuếch tán");
      var0.put("Early reflections", "Phản xạ sớm");
      var0.put("Reflection delay", "Độ trễ phản xạ");
      var0.put("Late reflections", "Âm lượng đuôi vang");
      var0.put("Tail delay", "Độ trễ đuôi vang");
      var0.put("Bass level", "Âm trầm");
      var0.put("Treble decay ratio", "Tỉ lệ đuôi âm cao");
      var0.put("Bass decay ratio", "Tỉ lệ đuôi âm trầm");
      var0.put("Environment influence", "Ảnh hưởng không gian");
      var0.put("Material influence", "Ảnh hưởng vật liệu");
      var0.put("Transition time", "Thời gian chuyển tiếp");
      var0.put("Stone", "Đá");
      var0.put("Metal", "Kim loại");
      var0.put("Glass", "Kính");
      var0.put("Wood", "Gỗ");
      var0.put("Earth / sand", "Đất / cát");
      var0.put("Wool / foliage", "Len / lá cây");
      var0.put("Other materials", "Vật liệu khác");
      var0.put("Reflection", "Phản xạ");
      var0.put("Absorption", "Hấp thụ");
      var0.put("Scales the amount of sound sent to reverb.", "Điều chỉnh lượng âm thanh đưa vào hiệu ứng vang.");
      var0.put("Volume of the reflected sound; the original sound stays unchanged.", "Âm lượng tiếng phản xạ; giữ nguyên âm thanh gốc.");
      var0.put(
         "Base tail length. Room size and materials adjust the final duration.",
         "Độ dài đuôi vang cơ sở. Không gian và vật liệu điều chỉnh thời lượng thực tế."
      );
      var0.put("Treble level of the reverb. Lower values sound darker.", "Âm cao của tiếng vang. Giảm để tiếng vang trầm hơn.");
      var0.put("How densely packed the reflections sound.", "Điều chỉnh mật độ của các tiếng phản xạ.");
      var0.put("How smoothly reflections blend together.", "Điều chỉnh độ hòa quyện giữa các tiếng phản xạ.");
      var0.put("Level of the first reflections from nearby surfaces.", "Âm lượng phản xạ đầu tiên từ các bề mặt gần đó.");
      var0.put("Base delay before the first reflections arrive.", "Độ trễ cơ sở trước khi nghe tiếng phản xạ đầu tiên.");
      var0.put("Level of the diffuse reverb tail.", "Âm lượng phần đuôi vang khuếch tán.");
      var0.put("Base delay before the reverb tail builds up.", "Độ trễ cơ sở trước khi phần đuôi vang hình thành.");
      var0.put("Low-frequency reverb level. Requires extended reverb support.", "Âm lượng tiếng vang dải trầm. Cần thiết bị hỗ trợ reverb mở rộng.");
      var0.put("Treble tail duration relative to the main tail.", "Thời lượng đuôi âm cao so với đuôi vang chính.");
      var0.put(
         "Bass tail duration relative to the main tail. Requires extended reverb support.",
         "Thời lượng đuôi âm trầm so với đuôi vang chính. Cần hỗ trợ reverb mở rộng."
      );
      var0.put("Shared: how strongly room size and enclosure shape the reverb.", "Dùng chung: mức ảnh hưởng của kích thước và độ kín không gian lên âm vang.");
      var0.put("Shared: how strongly surfaces shape reflections and treble absorption.", "Dùng chung: mức ảnh hưởng của bề mặt lên phản xạ và hấp thụ âm cao.");
      var0.put("Shared: smooths room changes and entering or leaving water.", "Dùng chung: làm mượt khi đổi không gian hoặc lặn/nổi.");
      var0.put(
         "Shared material groups: higher reflection gives stronger, longer reverb.", "Nhóm vật liệu dùng chung: phản xạ cao làm tiếng vang mạnh và dài hơn."
      );
      var0.put("Shared material groups: higher absorption makes reflected sound darker.", "Nhóm vật liệu dùng chung: hấp thụ cao làm tiếng phản xạ trầm hơn.");
      var0.put("User guide", "Hướng dẫn sử dụng");
      var0.put("Quick start", "Bắt đầu nhanh");
      var0.put(
         "Choose a sound, import a file, assign it to the sound, then press Play to check it. The steps below walk you through that process.",
         "Chọn một âm thanh, nhập file, gán file cho âm thanh rồi bấm Phát để kiểm tra. Các bước dưới đây sẽ hướng dẫn bạn."
      );
      var0.put("Find the sound to replace", "Tìm âm thanh cần thay");
      var0.put(
         "Choose a category in the left panel, then use Search to find the sound. Click the sound row you want to change.",
         "Chọn nhóm ở bảng bên trái, dùng Tìm kiếm để tìm âm thanh rồi bấm vào dòng bạn muốn thay."
      );
      var0.put("Import your audio file", "Nhập file âm thanh");
      var0.put(
         "Open the Playback menu on that row and choose + Import. Choose a single file or a sound folder, then select .ogg, .mp3 or .wav audio. Unsupported formats are ignored.",
         "Mở menu Âm phát trên dòng đó và chọn + Nhập. Chọn một file hoặc thư mục âm thanh, rồi chọn file .ogg, .mp3 hoặc .wav. Định dạng không hỗ trợ sẽ bị bỏ qua."
      );
      var0.put("Assign the imported sound", "Gán âm thanh đã nhập");
      var0.put(
         "After importing, choose the file name in the same Playback menu. The sound row now uses your file. You can also choose a source already shown in Library.",
         "Sau khi nhập, chọn tên file trong cùng menu Âm phát. Dòng âm thanh sẽ dùng file của bạn. Bạn cũng có thể chọn nguồn đã có trong Thư viện."
      );
      var0.put("Preview and adjust", "Nghe thử và điều chỉnh");
      var0.put(
         "Press Play on a Library card to listen. Use Edit to trim the selection or change preview speed. Adjust Volume and Pitch on the sound row until it feels right.",
         "Bấm Phát trên thẻ Thư viện để nghe. Dùng Sửa để cắt vùng chọn hoặc đổi tốc độ nghe thử. Chỉnh Âm lượng và Cao độ trên dòng âm thanh."
      );
      var0.put("Use drag and drop (optional)", "Kéo thả (tùy chọn)");
      var0.put(
         "Drag a supported file or sound folder onto a sound row to replace it immediately. Drop it onto Library first if you want to reuse it on several rows.",
         "Kéo file hoặc thư mục được hỗ trợ vào một dòng âm thanh để thay ngay. Thả vào Thư viện trước nếu muốn dùng lại cho nhiều dòng."
      );
      var0.put("Restore the original sound", "Khôi phục âm thanh gốc");
      var0.put(
         "Open the sound's Playback menu and choose Default. The original Soundify audio returns and your replacement is removed.",
         "Mở menu Âm phát của âm thanh và chọn Mặc định. Âm thanh gốc của Soundify sẽ trở lại và bản thay thế bị gỡ."
      );
      var0.put("Save your changes", "Lưu thay đổi");
      var0.put(
         "When you are happy with the result, close the config screen. Soundify keeps the selected files and settings for the next time you play.",
         "Khi đã hài lòng, đóng bảng cấu hình. Soundify sẽ giữ các file và thiết lập cho lần phát tiếp theo."
      );
      var0.put("Back", "Quay lại");
      var0.put("Start", "Bắt đầu");
      var0.put("Interactive tutorial coming soon.", "Hướng dẫn thực hành từng bước sẽ được bổ sung sau.");
      var0.put("Reading sound cards", "Nhận biết badge NEW / MỚI");
      var0.put(
         "NEW marks a sound event added since the previous release. Each event has one badge, even when it contains several audio files.",
         "NEW / MỚI đánh dấu âm thanh được thêm mới so với phiên bản trước. Mỗi âm chỉ có một badge, dù gồm nhiều file âm thanh."
      );
      var0.put("Edited sounds", "Nhận biết badge EDIT / SỬA");
      var0.put(
         "EDIT marks an existing event whose audio-file count, duration or bitrate changed between releases. Metadata, volume or pitch changes alone do not create EDIT.",
         "EDIT / SỬA đánh dấu âm đã có từ trước nhưng số file âm thanh, duration hoặc bitrate thay đổi giữa các phiên bản. Chỉ thay đổi metadata, volume hoặc pitch không tạo badge SỬA."
      );
      var0.put("Your sound replacement", "Vạch cam: âm thanh bạn đã thay thế");
      var0.put("Your replacement", "Âm bạn đã thay");
      var0.put(
         "The orange stripe at the left of a card means you assigned your own sound files to that sound. It can appear together with NEW or EDIT. Changing only volume or pitch does not add this stripe.",
         "Vạch cam ở đầu thẻ cho biết bạn đã gán các file âm thanh riêng cho âm này. Vạch cam có thể xuất hiện cùng badge MỚI hoặc SỬA. Chỉ chỉnh âm lượng hoặc cao độ không tạo vạch cam."
      );
      var0.put("1. Find the sound", "1. Tìm âm thanh cần thay");
      var0.put(
         "Choose a sound category in the left panel. Use Search to find the specific sound you want to replace. NEW and EDIT filters show release changes; Changed shows your own replacements.",
         "Chọn nhóm âm thanh ở panel trái, rồi dùng ô Tìm kiếm để tìm âm cụ thể cần thay. Bộ lọc MỚI và SỬA hiển thị thay đổi giữa các phiên bản; Đã thay đổi hiển thị các âm bạn đã thay thế."
      );
      var0.put("Supported formats", "Định dạng hỗ trợ");
      var0.put(
         "Only .ogg, .mp3 and .wav audio files are supported. Other formats are not imported.",
         "Chỉ hỗ trợ file âm thanh .ogg, .mp3 và .wav. Các định dạng khác sẽ không được nhập."
      );
      var0.put("2. Choose sound files", "2. Chọn file âm thanh");
      var0.put(
         "Open the Playback dropdown on that sound's row, choose + Import, then choose a sound folder or a single .ogg, .wav or .mp3 file. Imported sources appear in Library; selecting multiple Library sources enables random playback.",
         "Mở danh sách Âm phát trên dòng âm thanh đó, chọn + Nhập, rồi chọn thư mục âm thanh hoặc một file .ogg, .wav, .mp3. Nguồn đã nhập sẽ xuất hiện trong Thư viện; chọn nhiều nguồn trong Thư viện sẽ bật phát ngẫu nhiên."
      );
      var0.put("3. Reuse sounds from Library", "3. Dùng lại âm trong Thư viện");
      var0.put(
         "If your source is already in Library, select its name directly in the sound's Playback dropdown. You can also use Library > Import to add a source first, then assign it to any sound row.",
         "Nếu nguồn âm đã có trong Thư viện, chọn trực tiếp tên nguồn trong danh sách Âm phát của dòng cần thay. Bạn cũng có thể mở Thư viện > Nhập để thêm nguồn trước, rồi gán cho dòng âm thanh mong muốn."
      );
      var0.put("4. Drag and drop", "4. Kéo và thả");
      var0.put(
         "You can drag a supported file or sound folder onto the specific sound row to replace it. Drop onto Library to add a source without assigning it to a row.",
         "Bạn có thể kéo file hoặc thư mục âm thanh được hỗ trợ và thả vào đúng dòng âm thanh cần thay. Thả vào Thư viện để thêm nguồn mà chưa gán cho dòng nào."
      );
      var0.put("5. Listen and adjust", "5. Nghe thử và điều chỉnh");
      var0.put(
         "Use Play on a Library card to preview its audio. Use Edit to adjust the selection and preview speed. Adjust Volume and Pitch on the same row.",
         "Dùng Chạy trên thẻ Thư viện để nghe thử âm thanh. Dùng Chỉnh sửa để chỉnh vùng chọn và tốc độ nghe thử. Chỉnh Âm lượng và Âm sắc ngay trên dòng đó."
      );
      var0.put("6. Restore the original sound", "6. Khôi phục âm gốc");
      var0.put(
         "Open the sound's Playback dropdown and choose Default. The original Soundify audio returns and the orange stripe disappears. Release badges stay unchanged.",
         "Mở danh sách Âm phát của âm đó và chọn Mặc định. Âm gốc của Soundify sẽ được khôi phục và vạch cam biến mất. Badge phiên bản vẫn giữ nguyên."
      );
      var0.put("New Sounds", "Âm mới");
      var0.put("New sounds", "Âm mới");
      var0.put("Expand", "Mở rộng");
      var0.put("Collapse", "Thu gọn");
      var0.put("Library", "Thư viện");
      var0.put("Unlinked assets", "Âm thanh chưa liên kết");
      var0.put("Preview", "Nghe thử");
      var0.put("Profiles", "Hồ sơ");
      var0.put("Settings", "Cài đặt");
      var0.put("Language", "Ngôn ngữ");
      var0.put("Soundify Sounds", "Âm thanh Soundify");
      var0.put("Vanilla Sounds", "Âm thanh Vanilla");
      var0.put("Sounds", "Âm thanh");
      var0.put("Other", "Khác");
      var0.put("Others", "Khác");
      var0.put("Import", "Nhập");
      var0.put("Random", "Ngẫu nhiên");
      var0.put("+ Import", "+ Nhập");
      var0.put("Sound Folder", "Thư mục âm thanh");
      var0.put("Single Sound File", "Tệp âm thanh lẻ");
      var0.put("Sound folder", "Thư mục âm thanh");
      var0.put("Single sound file", "Tệp âm thanh lẻ");
      var0.put("Open", "Mở");
      var0.put("Back", "Quay lại");
      var0.put("Play", "Chạy");
      var0.put("Edit", "Chỉnh sửa");
      var0.put("Done", "Xong");
      var0.put("Speed", "Tốc độ");
      var0.put("Start", "Bắt đầu");
      var0.put("End", "Kết thúc");
      var0.put("Length", "Độ dài");
      var0.put("Drag handles to adjust selection", "Kéo hai tay nắm để chỉnh vùng chọn");
      var0.put("Loading waveform...", "Đang tải waveform...");
      var0.put("No audio file found", "Không tìm thấy tệp âm thanh");
      var0.put("Change", "Đổi");
      var0.put("Remove", "Xóa");
      var0.put("Fade in", "Fade in");
      var0.put("Fade out", "Fade out");
      var0.put("Zoom", "Zoom");
      var0.put("Save", "Lưu");
      var0.put("Load", "Tải");
      var0.put("Delete", "Xóa");
      var0.put("Default", "Mặc định");
      var0.put("Dropped", "Đã thả");
      var0.put("On", "Bật");
      var0.put("Off", "Tắt");
      var0.put("Enabled", "Đã bật");
      var0.put("Disabled", "Đã tắt");
      var0.put("Open Config Key", "Phím mở cấu hình");
      var0.put("Show Join Suggestion", "Hiện gợi ý cấu hình Soundify");
      var0.put("Show Suggestion", "Hiện gợi ý mở bảng cấu hình Soundify");
      var0.put("Crafting Sounds", "Âm thanh chế tạo");
      var0.put("Follow Vanilla GUI Scale", "Theo tỷ lệ GUI Minecraft");
      var0.put("Soundify GUI Scale", "Tỷ lệ GUI Soundify");
      var0.put("Swing Sound Cooldown", "Thời gian giữa các lần thanh vung");
      var0.put("Killstreak Sounds", "Âm thanh chuỗi hạ gục");
      var0.put("Killstreak Timeout", "Thời gian reset chuỗi hạ gục");
      var0.put("Underwater Audio", "Hiệu ứng âm thanh dưới nước");
      var0.put("Underwater Lowpass", "Độ trầm");
      var0.put("Underwater Bass Reverb", "Độ vang");
      var0.put("Underwater Pitch", "Âm sắc được giảm");
      var0.put("Wide Reverb", "Hiệu ứng âm vang");
      var0.put("Reverb Level", "Mức âm vang");
      var0.put("Sound Name", "Tên âm thanh");
      var0.put("Volume", "Âm lượng");
      var0.put("Pitch", "Âm sắc");
      var0.put("Playback", "Âm phát");
      var0.put("Search", "Tìm kiếm");
      var0.put("Search Sounds...", "Tìm âm thanh...");
      var0.put("Search sounds...", "Tìm âm thanh...");
      var0.put("Press a key...", "Nhấn phím...");
      var0.put("Press a key, Esc to cancel", "Nhấn phím, Esc để hủy");
      var0.put("Press a key, Esc to cancel, Backspace to clear", "Nhấn phím, Esc để hủy, Backspace để xóa");
      var0.put("No custom sounds added.", "Chưa thêm âm thanh tùy chỉnh.");
      var0.put("Missing", "Không tìm thấy");
      var0.put("No sound categories found.", "Không tìm thấy nhóm âm thanh.");
      var0.put("No sounds available.", "Không có âm thanh.");
      var0.put("No matching sounds.", "Không có âm thanh phù hợp.");
      var0.put("No profiles saved.", "Chưa lưu hồ sơ nào.");
      var0.put("No items", "Không có mục");
      var0.put("Unknown folder", "Thư mục không xác định");
      var0.put("Filter", "Lọc");
      var0.put("All", "Tất cả");
      var0.put("All Sounds", "Tất cả");
      var0.put("Changed", "Đã thay đổi");
      var0.put("Unchanged", "Chưa thay đổi");
      var0.put("New", "MỚI");
      var0.put("Edited", "ĐƯỢC SỬA");
      var0.put("NEW", "MỚI");
      var0.put("EDIT", "SỬA");
      return Map.copyOf(var0);
   }
}
