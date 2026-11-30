package com.soundify.platform.dialog;

import com.soundify.SoundifyReborn;
import hqbjdypprvhbrvmb.ewghpsnuxtikprom;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Stream;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.lwjgl.util.tinyfd.TinyFileDialogs;

public final class FileDialogs {
   private static final String WINDOWS_NATIVE_PICKER_SCRIPT = "$ErrorActionPreference = 'Stop'\n[Console]::OutputEncoding = New-Object System.Text.UTF8Encoding($false)\nAdd-Type -TypeDefinition @'\nusing System;\nusing System.Collections.Generic;\nusing System.IO;\nusing System.Runtime.InteropServices;\n\npublic static class EchoniXNativeFolderDialog\n{\n    private const uint FOS_FORCEFILESYSTEM = 0x00000040;\n    private const uint FOS_PATHMUSTEXIST = 0x00000800;\n    private const uint FOS_FILEMUSTEXIST = 0x00001000;\n    private const uint FOS_ALLOWMULTISELECT = 0x00000200;\n    private const uint SIGDN_FILESYSPATH = 0x80058000;\n    private static readonly Guid CLSID_FileOpenDialog =\n            new Guid(\"DC1C5A9C-E88A-4DDE-A5A1-60F82A20AEF7\");\n    private static readonly Guid IID_IShellItem =\n            new Guid(\"43826D1E-E718-42EE-BC55-A1E261C37BFE\");\n\n    [ComImport]\n    [Guid(\"42f85136-db7e-439c-85f1-e4075d135fc8\")]\n    [InterfaceType(ComInterfaceType.InterfaceIsIUnknown)]\n    private interface IFileDialog\n    {\n        [PreserveSig] int Show(IntPtr hwndOwner);\n        void SetFileTypes(uint count, IntPtr filters);\n        void SetFileTypeIndex(uint index);\n        void GetFileTypeIndex(out uint index);\n        void Advise(IntPtr events, out uint cookie);\n        void Unadvise(uint cookie);\n        void SetOptions(uint options);\n        void GetOptions(out uint options);\n        void SetDefaultFolder(IShellItem item);\n        void SetFolder(IShellItem item);\n        void GetFolder(out IShellItem item);\n        void GetCurrentSelection(out IShellItem item);\n        void SetFileName([MarshalAs(UnmanagedType.LPWStr)] string name);\n        void GetFileName([MarshalAs(UnmanagedType.LPWStr)] out string name);\n        void SetTitle([MarshalAs(UnmanagedType.LPWStr)] string title);\n        void SetOkButtonLabel([MarshalAs(UnmanagedType.LPWStr)] string label);\n        void SetFileNameLabel([MarshalAs(UnmanagedType.LPWStr)] string label);\n        void GetResult(out IShellItem item);\n        void AddPlace(IShellItem item, uint placement);\n        void SetDefaultExtension([MarshalAs(UnmanagedType.LPWStr)] string extension);\n        void Close(int result);\n        void SetClientGuid(ref Guid guid);\n        void ClearClientData();\n        void SetFilter(IntPtr filter);\n    }\n\n    [ComImport]\n    [Guid(\"D57C7288-D4AD-4768-BE02-9D969532D960\")]\n    [InterfaceType(ComInterfaceType.InterfaceIsIUnknown)]\n    private interface IFileOpenDialog : IFileDialog\n    {\n        void GetResults(out IShellItemArray items);\n        void GetSelectedItems(out IShellItemArray items);\n    }\n\n    [ComImport]\n    [Guid(\"43826D1E-E718-42EE-BC55-A1E261C37BFE\")]\n    [InterfaceType(ComInterfaceType.InterfaceIsIUnknown)]\n    private interface IShellItem\n    {\n        void BindToHandler(IntPtr bindingContext, ref Guid handlerId, ref Guid interfaceId,\n                out IntPtr result);\n        void GetParent(out IShellItem item);\n        void GetDisplayName(uint displayNameType, out IntPtr name);\n        void GetAttributes(uint mask, out uint attributes);\n        void Compare(IShellItem item, uint hint, out int order);\n    }\n\n    [ComImport]\n    [Guid(\"b63ea76d-1f85-456f-a19c-48159efa858b\")]\n    [InterfaceType(ComInterfaceType.InterfaceIsIUnknown)]\n    private interface IShellItemArray\n    {\n        void BindToHandler(IntPtr bindingContext, ref Guid handlerId, ref Guid interfaceId,\n                out IntPtr result);\n        void GetPropertyStore(uint flags, ref Guid interfaceId, out IntPtr result);\n        void GetPropertyDescriptionList(IntPtr keyType, ref Guid interfaceId, out IntPtr result);\n        void GetAttributes(uint attributes, out uint result);\n        void GetCount(out uint count);\n        void GetItemAt(uint index, out IShellItem item);\n        void EnumItems(out IntPtr result);\n    }\n\n    [DllImport(\"shell32.dll\", CharSet = CharSet.Unicode)]\n    private static extern int SHCreateItemFromParsingName(\n            string path, IntPtr bindingContext, ref Guid interfaceId,\n            [MarshalAs(UnmanagedType.Interface)] out IShellItem item);\n\n    public static string Open(string title, string initialDirectory, bool selectContainingFolder)\n    {\n        IFileDialog dialog = null;\n        try\n        {\n            dialog = (IFileDialog)Activator.CreateInstance(\n                    Type.GetTypeFromCLSID(CLSID_FileOpenDialog));\n            uint options;\n            dialog.GetOptions(out options);\n            dialog.SetOptions(options | FOS_FORCEFILESYSTEM | FOS_PATHMUSTEXIST | FOS_FILEMUSTEXIST);\n            dialog.SetTitle(title);\n            if (selectContainingFolder)\n            {\n                dialog.SetOkButtonLabel(\"Select folder\");\n                dialog.SetFileNameLabel(\"File inside folder\");\n            }\n\n            if (Directory.Exists(initialDirectory))\n            {\n                Guid shellItemId = IID_IShellItem;\n                IShellItem folder;\n                if (SHCreateItemFromParsingName(initialDirectory, IntPtr.Zero,\n                        ref shellItemId, out folder) == 0)\n                {\n                    try { dialog.SetFolder(folder); }\n                    finally { Marshal.ReleaseComObject(folder); }\n                }\n            }\n\n            if (dialog.Show(IntPtr.Zero) != 0)\n            {\n                return null;\n            }\n\n            IShellItem result;\n            dialog.GetResult(out result);\n            try\n            {\n                IntPtr name;\n                result.GetDisplayName(SIGDN_FILESYSPATH, out name);\n                try\n                {\n                    string selectedPath = Marshal.PtrToStringUni(name);\n                    if (!selectContainingFolder)\n                    {\n                        return selectedPath;\n                    }\n                    if (Directory.Exists(selectedPath))\n                    {\n                        return selectedPath;\n                    }\n                    DirectoryInfo parent = Directory.GetParent(selectedPath);\n                    return parent == null ? null : parent.FullName;\n                }\n                finally { Marshal.FreeCoTaskMem(name); }\n            }\n            finally { Marshal.ReleaseComObject(result); }\n        }\n        finally\n        {\n            if (dialog != null) { Marshal.ReleaseComObject(dialog); }\n        }\n    }\n\n    public static string[] OpenMany(string title, string initialDirectory)\n    {\n        IFileOpenDialog dialog = null;\n        try\n        {\n            dialog = (IFileOpenDialog)Activator.CreateInstance(\n                    Type.GetTypeFromCLSID(CLSID_FileOpenDialog));\n            uint options;\n            dialog.GetOptions(out options);\n            dialog.SetOptions(options | FOS_FORCEFILESYSTEM | FOS_PATHMUSTEXIST\n                    | FOS_FILEMUSTEXIST | FOS_ALLOWMULTISELECT);\n            dialog.SetTitle(title);\n\n            if (Directory.Exists(initialDirectory))\n            {\n                Guid shellItemId = IID_IShellItem;\n                IShellItem folder;\n                if (SHCreateItemFromParsingName(initialDirectory, IntPtr.Zero,\n                        ref shellItemId, out folder) == 0)\n                {\n                    try { dialog.SetFolder(folder); }\n                    finally { Marshal.ReleaseComObject(folder); }\n                }\n            }\n\n            if (dialog.Show(IntPtr.Zero) != 0)\n            {\n                return Array.Empty<string>();\n            }\n\n            IShellItemArray results;\n            dialog.GetResults(out results);\n            try\n            {\n                uint count;\n                results.GetCount(out count);\n                List<string> paths = new List<string>((int)count);\n                for (uint index = 0; index < count; index++)\n                {\n                    IShellItem result;\n                    results.GetItemAt(index, out result);\n                    try\n                    {\n                        IntPtr name;\n                        result.GetDisplayName(SIGDN_FILESYSPATH, out name);\n                        try\n                        {\n                            string path = Marshal.PtrToStringUni(name);\n                            if (!string.IsNullOrEmpty(path)) { paths.Add(path); }\n                        }\n                        finally { Marshal.FreeCoTaskMem(name); }\n                    }\n                    finally { Marshal.ReleaseComObject(result); }\n                }\n                return paths.ToArray();\n            }\n            finally { Marshal.ReleaseComObject(results); }\n        }\n        finally\n        {\n            if (dialog != null) { Marshal.ReleaseComObject(dialog); }\n        }\n    }\n}\n'@\n";
   private static boolean systemLookAndFeelApplied;
   private static String bwbndylpwi = ByteBuffer.wrap(webssvuqikucrse()).asCharBuffer().toString();

   public static boolean isWindows() {
      return System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("windows");
   }

   private static Optional<Path> chooseTinyJsonFile(String title, Path initial) {
      try (var stack = org.lwjgl.system.MemoryStack.stackPush()) {
         var filters = stack.mallocPointer(1);
         filters.put(stack.UTF8("*.json"));
         filters.flip();
         String selected = TinyFileDialogs.tinyfd_openFileDialog(title,
            initial.toAbsolutePath().normalize().toString(), filters, "JSON profile (*.json)", false);
         return selected == null || selected.isBlank() ? Optional.empty() : Optional.of(Path.of(selected));
      } catch (Throwable error) {
         SoundifyReborn.LOGGER.warn("Failed to open native file chooser", error);
         return Optional.empty();
      }
   }

   private static Optional<Path> chooseTinyFolder(String title, Path initial) {
      try {
         String selected = TinyFileDialogs.tinyfd_selectFolderDialog(title, initial.toAbsolutePath().normalize().toString());
         return selected == null || selected.isBlank() ? Optional.empty() : Optional.of(Path.of(selected));
      } catch (Throwable error) {
         SoundifyReborn.LOGGER.warn("Failed to open native folder chooser", error);
         return Optional.empty();
      }
   }

   private static byte[] oaiwaprcvvpfpht() {
      return new byte[]{0, 0, 0, 27, 0, 0, 0, 50};
   }

   private static String powershellString(String var0) {
      return "'" + var0.replace("'", "''") + "'";
   }

   public static Optional<Path> chooseJsonFile(String var0, Path var1) {
      FileDialogs.ChooserResult var2 = chooseWithSwing(() -> {
         JFileChooser var2x = new JFileChooser(var1.toFile());
         var2x.setDialogTitle(var0);
         var2x.setFileSelectionMode(0);
         var2x.setAcceptAllFileFilterUsed(false);
         String[] var4 = new String[]{"json"};
         FileNameExtensionFilter var3 = new FileNameExtensionFilter("JSON profile (*.json)", var4);
         var2x.setFileFilter(var3);
         var2x.setMultiSelectionEnabled(false);
         return showChooser(var0, var2x);
      });
      return !var2.failed() ? var2.path() : chooseTinyJsonFile(var0, var1);
   }

   public static String bveqxgaoes(byte[] var0, int var1) {
      byte[] var2 = Integer.toString(var1).getBytes();
      byte var6 = var0[0];
      byte var9 = var0[1];
      byte var10 = var0[2];
      byte var11 = var0[3];
      byte var7 = var0[4];
      byte var12 = var0[5];
      byte var13 = var0[6];
      byte var14 = var0[7];
      int var3 = (var7 & 255) << 24 | (var12 & 255) << 16 | (var13 & 255) << 8 | var14 & 255;
      Charset var15 = StandardCharsets.UTF_16BE;
      byte[] var4 = bwbndylpwi.substring(var3, var3 + ((var6 & 255) << 24 | (var9 & 255) << 16 | (var10 & 255) << 8 | var11 & 255)).getBytes(var15);

      for (int var5 = 0; var5 < var4.length; var5++) {
         byte var16 = var4[var5];
         int var19 = var5 % var2.length;
         byte var18 = var2[var19];
         int var17 = var16 ^ var18;
         var4[var5] = (byte)var17;
      }

      return new String(var4, StandardCharsets.UTF_16BE);
   }

   private static Optional<Path> chooseWindowsPath(String title, Path initial, boolean folder, String marker) {
      try {
         if (initial == null) initial = Path.of(".");
         if (java.nio.file.Files.isRegularFile(initial) && initial.getParent() != null) initial = initial.getParent();
         String script = WINDOWS_NATIVE_PICKER_SCRIPT + "\n$result = [EchoniXNativeFolderDialog]::Open("
            + powershellString(title) + ", " + powershellString(initial.toAbsolutePath().normalize().toString())
            + ", " + (folder ? "$true" : "$false") + ")\nif ($result) { Write-Output ('" + marker + "' + $result) }";
         var command = new ProcessBuilder("powershell.exe", "-NoProfile", "-NonInteractive", "-ExecutionPolicy", "Bypass", "-STA", "-WindowStyle", "Hidden", "-EncodedCommand",
            java.util.Base64.getEncoder().encodeToString(script.getBytes(StandardCharsets.UTF_16LE)));
         Process process = command.redirectErrorStream(true).start();
         String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
         int exit = process.waitFor();
         if (exit != 0) {
            SoundifyReborn.LOGGER.warn("Native file chooser failed: {}", output);
            return Optional.empty();
         }
         for (String line : output.lines().toList()) {
            line = line.strip();
            if (line.startsWith(marker)) {
               Path selected = Path.of(line.substring(marker.length()).strip());
               if (folder ? java.nio.file.Files.isDirectory(selected) : java.nio.file.Files.isRegularFile(selected)) return Optional.of(selected);
            }
         }
      } catch (InterruptedException error) {
         Thread.currentThread().interrupt();
      } catch (Exception error) {
         SoundifyReborn.LOGGER.warn("Failed to open Windows file chooser", error);
      }
      return Optional.empty();
   }

   private static void applySystemLookAndFeel() {
      int var3 = 1535442080;
      var3 = 1264274222;
      if (systemLookAndFeelApplied) {
         var3 = 244408608;
      } else {
         var3 = 904034969;

         try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            var3 = 1433868689;
            systemLookAndFeelApplied = true;
         } catch (Exception var4) {
            var3 = 1787644565 ^ switch (ewghpsnuxtikprom.ssqvvuaocmkhnmrz(var3)) {
               case -1413952374 -> 521937772 ^ var3;
               case -1357654839 -> 2139701348 ^ var3;
               default -> throw com.soundify.internal.Failures.propagate(new IOException("Error in hash"));
            };
            return;
         }

         var3 = 1018832339;
         var3 = 551972968;
      }
   }

   private static Optional<Path> chooseWindowsFolder(String var0, Path var1) {
      return chooseWindowsPath(var0, var1, true, "__SOUNDIFY_FOLDER__");
   }

   private static FileDialogs.ChooserResult chooseWithSwing(FileDialogs.ChooserTask var0) {
      int var6 = 2057413731;
      var6 = 591842706;
      if (GraphicsEnvironment.isHeadless()) {
         var6 = 1486098931;
         return FileDialogs.ChooserResult.failure();
      }

      var6 = 437121651;
      AtomicReference var1 = new AtomicReference<>(FileDialogs.ChooserResult.cancelled());
      var6 = 1374801604;
      Runnable var2 = () -> {
         try {
            applySystemLookAndFeel();
            var1.set(FileDialogs.ChooserResult.selected(var0.open()));
         } catch (Throwable var3x) {
            SoundifyReborn.LOGGER.warn("Failed to open file chooser", var3x);
            var1.set(FileDialogs.ChooserResult.failure());
         }
      };
      var6 = 1311786412;

      label55: {
         label67: {
            label52: {
               Throwable var10000;
               label51: {
                  label50: {
                     label49: {
                        label61: {
                           try {
                              if (SwingUtilities.isEventDispatchThread()) {
                                 var6 = 1115955376;
                                 var2.run();
                                 break label52;
                              }
                           } catch (Throwable var8) {
                              var10000 = var8;
                              switch (ewghpsnuxtikprom.ssqvvuaocmkhnmrz(var6)) {
                                 case -1031756677:
                                    break label61;
                                 case 337708418:
                                    break label49;
                                 case 1904356706:
                                    break label50;
                                 default:
                                    throw com.soundify.internal.Failures.propagate(new IOException("Error in hash"));
                              }
                           }

                           var6 = 2018514063;

                           try {
                              SwingUtilities.invokeAndWait(var2);
                              break label67;
                           } catch (Throwable var7) {
                              var10000 = var7;
                              switch (ewghpsnuxtikprom.ssqvvuaocmkhnmrz(var6)) {
                                 case -1031756677:
                                    break;
                                 case 337708418:
                                    break label49;
                                 case 1904356706:
                                    break label50;
                                 default:
                                    throw com.soundify.internal.Failures.propagate(new IOException("Error in hash"));
                              }
                           }
                        }

                        var6 = 2105117798 ^ var6;
                        break label51;
                     }

                     var6 = xcnvbkasiztiuagv(var6, 1202567257);
                     break label51;
                  }

                  var6 = xcnvbkasiztiuagv(var6, 1259986245);
               }

               Throwable var3 = var10000;
               var6 = 203806732 ^ var6;
               SoundifyReborn.LOGGER.warn(bveqxgaoes(oaiwaprcvvpfpht(), var6), var3);
               var6 = 1538504837 ^ var6;
               return FileDialogs.ChooserResult.failure();
            }

            var6 = 292099359;
            break label55;
         }

         var6 = 292099359;
      }

      var6 = 1584342583;
      return (FileDialogs.ChooserResult)var1.get();
   }

   public static Optional<Path> chooseFolder(String var0, Path var1) {
      return isWindows() ? chooseWindowsFolder(var0, var1) : chooseTinyFolder(var0, var1);
   }

   private static Optional<Path> chooseTinySaveJsonFile(String title, Path initial) {
      try (var stack = org.lwjgl.system.MemoryStack.stackPush()) {
         var filters = stack.mallocPointer(1);
         filters.put(stack.UTF8("*.json")).flip();
         String selected = TinyFileDialogs.tinyfd_saveFileDialog(title,
            initial.toAbsolutePath().normalize().toString(), filters, "JSON profile (*.json)");
         return selected == null || selected.isBlank() ? Optional.empty() : Optional.of(Path.of(selected));
      } catch (Throwable error) {
         SoundifyReborn.LOGGER.warn("Failed to open native save chooser", error);
         return Optional.empty();
      }
   }

   private static Optional<Path> showChooser(String title, JFileChooser chooser) {
      JFrame parent = new JFrame();
      parent.setAlwaysOnTop(true);
      parent.setUndecorated(true);
      parent.setSize(0, 0);
      parent.setLocationRelativeTo(null);
      parent.setVisible(true);
      parent.toFront();
      parent.requestFocus();
      try {
         int result = chooser.showOpenDialog(parent);
         return result == JFileChooser.APPROVE_OPTION && chooser.getSelectedFile() != null
            ? Optional.of(chooser.getSelectedFile().toPath()) : Optional.empty();
      } finally {
         parent.dispose();
      }
   }

   private static byte[] aeasmxxswpoomok() {
      return new byte[]{0, 0, 0, 33, 0, 0, 3, 119};
   }

   public static Optional<Path> chooseSoundFile(String var0, Path var1) {
      if (isWindows()) {
         return chooseWindowsPath(var0, var1, false, "__SOUNDIFY_FILE__");
      }

      FileDialogs.ChooserResult var2 = chooseWithSwing(() -> {
         JFileChooser var2x = new JFileChooser(var1.toFile());
         var2x.setDialogTitle(var0);
         var2x.setFileSelectionMode(0);
         var2x.setAcceptAllFileFilterUsed(false);
         var2x.setFileFilter(soundFileFilter());
         var2x.setMultiSelectionEnabled(false);
         return showChooser(var0, var2x);
      });
      return !var2.failed() ? var2.path() : chooseTinySoundFile(var0, var1);
   }

   private FileDialogs() {
   }

   private static Optional<Path> showSaveChooser(JFileChooser chooser) {
      JFrame parent = new JFrame();
      parent.setAlwaysOnTop(true);
      parent.setUndecorated(true);
      parent.setSize(0, 0);
      parent.setLocationRelativeTo(null);
      parent.setVisible(true);
      parent.toFront();
      parent.requestFocus();
      try {
         int result = chooser.showSaveDialog(parent);
         return result == JFileChooser.APPROVE_OPTION && chooser.getSelectedFile() != null
            ? Optional.of(chooser.getSelectedFile().toPath()) : Optional.empty();
      } finally {
         parent.dispose();
      }
   }

   public static Optional<List<Path>> chooseSoundFiles(String var0, Path var1) {
      int var8 = 383561332;
      var8 = 922149331;
      if (isWindows()) {
         var8 = 1929476576;
         return chooseWindowsPaths(var0, var1);
      }

      var8 = 144065732;
      if (GraphicsEnvironment.isHeadless()) {
         var8 = 961189697;
         return Optional.empty();
      }

      var8 = 249702574;
      AtomicReference var2 = new AtomicReference<>(List.of());
      var8 = 550177135;
      Runnable var3 = () -> {
         int var9x = 823999726;
         var9x = 202446664;

         label38: {
            label37: {
               try {
                  applySystemLookAndFeel();
                  var9x = 1449812287;
                  JFileChooser var3x = new JFileChooser(var1.toFile());
                  var9x = 1097398574;
                  var3x.setDialogTitle(var0);
                  var9x = 210782108;
                  var3x.setFileSelectionMode(0);
                  var9x = 82670370;
                  var3x.setAcceptAllFileFilterUsed(false);
                  var9x = 1496750484;
                  var3x.setFileFilter(soundFileFilter());
                  var9x = 1957918836;
                  var3x.setMultiSelectionEnabled(true);
                  var9x = 2086435514;
                  if (var3x.showOpenDialog(null) == 0) {
                     var9x = 1266125629;
                     var var4x = Arrays.stream(var3x.getSelectedFiles());
                     Function<File, Path> var5x = File::toPath;
                     var9x = 1062017656;
                     var9x = 1807657270;
                     var2.set(var4x.map(var5x).toList());
                     break label37;
                  }
               } catch (Throwable var10x) {
                  var9x = 118639149 ^ switch (ewghpsnuxtikprom.ssqvvuaocmkhnmrz(var9x)) {
                     case -1516518493 -> 2051840013 ^ var9x;
                     case -1286403590 -> 1486192966 ^ var9x;
                     case -910898014 -> xcnvbkasiztiuagv(var9x, 1472821741);
                     case -488385069 -> 1923324611 ^ var9x;
                     case -93793343 -> xcnvbkasiztiuagv(var9x, 833812993);
                     case 189254002 -> xcnvbkasiztiuagv(var9x, 1335302487);
                     case 661362960 -> xcnvbkasiztiuagv(var9x, 168989531);
                     case 1539070442 -> 1166568260 ^ var9x;
                     case 1576356275 -> xcnvbkasiztiuagv(var9x, 1698777423);
                     case 1619573312 -> 49215281 ^ var9x;
                     case 1686256864 -> 40871909 ^ var9x;
                     default -> throw com.soundify.internal.Failures.propagate(new IllegalAccessException("Error in hash"));
                  };
                  SoundifyReborn.LOGGER.warn(bveqxgaoes(aeasmxxswpoomok(), var9x), var10x);
                  var9x = 1041725019 ^ var9x;
                  return;
               }

               var9x = 961942777;
               break label38;
            }

            var9x = 961942777;
         }

         var9x = 939187215;
      };
      var8 = 1564310691;

      label65: {
         label79: {
            label62: {
               Throwable var10000;
               label61: {
                  label60: {
                     label59: {
                        label72: {
                           try {
                              if (SwingUtilities.isEventDispatchThread()) {
                                 var8 = 740344041;
                                 var3.run();
                                 break label62;
                              }
                           } catch (Throwable var10) {
                              var10000 = var10;
                              switch (ewghpsnuxtikprom.ssqvvuaocmkhnmrz(var8)) {
                                 case -370416358:
                                    break label60;
                                 case 226162329:
                                    break label59;
                                 case 1627785033:
                                    break label72;
                                 default:
                                    throw com.soundify.internal.Failures.propagate(new IllegalAccessException("Error in hash"));
                              }
                           }

                           var8 = 565141203;

                           try {
                              SwingUtilities.invokeAndWait(var3);
                              break label79;
                           } catch (Throwable var9) {
                              var10000 = var9;
                              switch (ewghpsnuxtikprom.ssqvvuaocmkhnmrz(var8)) {
                                 case -370416358:
                                    break label60;
                                 case 226162329:
                                    break label59;
                                 case 1627785033:
                                    break;
                                 default:
                                    throw com.soundify.internal.Failures.propagate(new IllegalAccessException("Error in hash"));
                              }
                           }
                        }

                        var8 = 1983044189 ^ var8;
                        break label61;
                     }

                     var8 = 2076001383 ^ var8;
                     break label61;
                  }

                  var8 = 120546839 ^ var8;
               }

               Throwable var4 = var10000;
               var8 = 283331356 ^ var8;
               SoundifyReborn.LOGGER.warn(bveqxgaoes(atygyxpinyzbbzx(), var8), var4);
               var8 = 557778340 ^ var8;
               return Optional.empty();
            }

            var8 = 1311930371;
            break label65;
         }

         var8 = 1311930371;
      }

      var8 = 1254043957;
      Optional var5;
      if (((List)var2.get()).isEmpty()) {
         var8 = 425353412;
         var5 = Optional.empty();
         var8 = 595726680;
      } else {
         var8 = 248648171;
         var5 = Optional.of(List.copyOf((Collection)var2.get()));
         var8 = 595726680;
      }

      return var5;
   }

   private static Optional<Path> chooseTinySoundFile(String title, Path initial) {
      try (var stack = org.lwjgl.system.MemoryStack.stackPush()) {
         var filters = stack.mallocPointer(3);
         filters.put(stack.UTF8("*.ogg"));
         filters.put(stack.UTF8("*.wav"));
         filters.put(stack.UTF8("*.mp3"));
         filters.flip();
         String selected = TinyFileDialogs.tinyfd_openFileDialog(title,
            initial.toAbsolutePath().normalize().toString(), filters, "Sound files (*.ogg, *.wav, *.mp3)", false);
         return selected == null || selected.isBlank() ? Optional.empty() : Optional.of(Path.of(selected));
      } catch (Throwable error) {
         SoundifyReborn.LOGGER.warn("Failed to open native file chooser", error);
         return Optional.empty();
      }
   }

   private static FileNameExtensionFilter soundFileFilter() {
      String[] var1 = new String[]{"ogg", "wav", "mp3"};
      return new FileNameExtensionFilter("Sound files (*.ogg, *.wav, *.mp3)", var1);
   }

   private static int xcnvbkasiztiuagv(int var0, int var1) {
      return var1 ^ var0;
   }

   private static Optional<List<Path>> chooseWindowsPaths(String title, Path initial) {
      try {
         if (initial == null) initial = Path.of(".");
         if (java.nio.file.Files.isRegularFile(initial) && initial.getParent() != null) initial = initial.getParent();
         String script = WINDOWS_NATIVE_PICKER_SCRIPT + "\n$results = [EchoniXNativeFolderDialog]::OpenMany("
            + powershellString(title) + ", " + powershellString(initial.toAbsolutePath().normalize().toString())
            + ")\nforeach ($result in $results) { Write-Output ('__SOUNDIFY_FILE__' + $result) }";
         Process process = new ProcessBuilder("powershell.exe", "-NoProfile", "-NonInteractive", "-ExecutionPolicy", "Bypass", "-STA", "-WindowStyle", "Hidden", "-EncodedCommand",
            java.util.Base64.getEncoder().encodeToString(script.getBytes(StandardCharsets.UTF_16LE))).redirectErrorStream(true).start();
         String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
         int exit = process.waitFor();
         if (exit != 0) {
            SoundifyReborn.LOGGER.warn("Native file chooser failed: {}", output);
            return Optional.empty();
         }
         List<Path> selected = output.lines().map(String::strip).filter(line -> line.startsWith("__SOUNDIFY_FILE__"))
            .map(line -> Path.of(line.substring("__SOUNDIFY_FILE__".length()).strip()))
            .filter(java.nio.file.Files::isRegularFile).distinct().toList();
         return selected.isEmpty() ? Optional.empty() : Optional.of(selected);
      } catch (InterruptedException error) {
         Thread.currentThread().interrupt();
      } catch (Exception error) {
         SoundifyReborn.LOGGER.warn("Failed to open Windows multi-file chooser", error);
      }
      return Optional.empty();
   }

   private static byte[] atygyxpinyzbbzx() {
      return new byte[]{0, 0, 0, 33, 0, 0, 0, 17};
   }

   private static byte[] webssvuqikucrse() {
      return new byte[]{
         50,
         104,
         56,
         107,
         55,
         106,
         57,
         124,
         52,
         103,
         55,
         118,
         52,
         115,
         57,
         112,
         51,
         114,
         50,
         110,
         56,
         107,
         55,
         127,
         57,
         122,
         52,
         126,
         55,
         125,
         52,
         104,
         57,
         102,
         49,
         116,
         53,
         86,
         51,
         91,
         57,
         92,
         54,
         81,
         49,
         86,
         53,
         23,
         51,
         70,
         57,
         95,
         54,
         20,
         49,
         65,
         53,
         95,
         51,
         93,
         57,
         71,
         54,
         20,
         49,
         95,
         53,
         66,
         51,
         94,
         57,
         68,
         54,
         93,
         49,
         31,
         53,
         81,
         51,
         91,
         57,
         92,
         54,
         81,
         49,
         18,
         53,
         84,
         51,
         90,
         57,
         95,
         54,
         91,
         49,
         65,
         53,
         82,
         51,
         64,
         49,
         115,
         49,
         86,
         57,
         94,
         57,
         84,
         57,
         84,
         53,
         85,
         55,
         25,
         55,
         77,
         56,
         86,
         49,
         21,
         49,
         68,
         57,
         95,
         57,
         87,
         57,
         70,
         53,
         17,
         55,
         95,
         55,
         80,
         56,
         85,
         49,
         80,
         49,
         23,
         57,
         84,
         57,
         80,
         57,
         94,
         53,
         94,
         55,
         74,
         55,
         92,
         56,
         75,
         55,
         119,
         50,
         85,
         51,
         81,
         53,
         85,
         49,
         82,
         49,
         86,
         52,
         19,
         56,
         65,
         57,
         94,
         55,
         17,
         50,
         91,
         51,
         72,
         53,
         92,
         49,
         89,
         49,
         18,
         52,
         93,
         56,
         84,
         57,
         69,
         55,
         88,
         50,
         66,
         51,
         93,
         53,
         25,
         49,
         81,
         49,
         93,
         52,
         95,
         56,
         81,
         57,
         84,
         55,
         67,
         50,
         20,
         51,
         72,
         53,
         80,
         49,
         84,
         49,
         89,
         52,
         86,
         56,
         71,
         50,
         19,
         51,
         28,
         56,
         92,
         51,
         67,
         52,
         93,
         57,
         93,
         49,
         122,
         56,
         103,
         56,
         127,
         54,
         124,
         57,
         17,
         49,
         64,
         56,
         70,
         56,
         95,
         54,
         84,
         57,
         88,
         49,
         92,
         56,
         81,
         56,
         16,
         54,
         26,
         57,
         27,
         49,
         30,
         56,
         94,
         56,
         67,
         54,
         93,
         57,
         95,
         49,
         25,
         50,
         119,
         55,
         87,
         52,
         89,
         48,
         92,
         50,
         87,
         49,
         83,
         54,
         20,
         48,
         68,
         48,
         93,
         50,
         17,
         55,
         89,
         52,
         64,
         48,
         85,
         50,
         92,
         49,
         23,
         54,
         90,
         48,
         81,
         48,
         70,
         50,
         88,
         55,
         64,
         52,
         85,
         48,
         16,
         50,
         84,
         49,
         94,
         54,
         88,
         48,
         85,
         48,
         18,
         50,
         65,
         55,
         95,
         52,
         83,
         48,
         91,
         50,
         87,
         49,
         69,
         49,
         26,
         53,
         25,
         54,
         64,
         57,
         85,
         56,
         70,
         53,
         118,
         51,
         81,
         51,
         81,
         49,
         93,
         50,
         80,
         48,
         87,
         48,
         19,
         56,
         69,
         49,
         93,
         53,
         16,
         51,
         95,
         51,
         72,
         49,
         84,
         50,
         91,
         48,
         19,
         48,
         93,
         56,
         80,
         49,
         70,
         53,
         89,
         51,
         70,
         51,
         93,
         49,
         17,
         50,
         70,
         48,
         92,
         48,
         70,
         56,
         95,
         49,
         86,
         53,
         16,
         51,
         86,
         51,
         81,
         49,
         93,
         50,
         80,
         48,
         19,
         48,
         67,
         56,
         88,
         49,
         81,
         53,
         91,
         51,
         85,
         51,
         74,
         50,
         27,
         49,
         23,
         54,
         92,
         55,
         94,
         53,
         82,
         50,
         28,
         50,
         29,
         48,
         88,
         57,
         67,
         51,
         1,
         49,
         98,
         50,
         91,
         50,
         71,
         54,
         93,
         55,
         82,
         49,
         17,
         50,
         82,
         50,
         91,
         54,
         95,
         55,
         83,
         49,
         66,
         50,
         20,
         50,
         26,
         54,
         25,
         55,
         24,
         49,
         94,
         50,
         83,
         50,
         85,
         54,
         31,
         55,
         22,
         49,
         27,
         50,
         26,
         50,
         69,
         54,
         82,
         55,
         64,
         49,
         29,
         50,
         20,
         50,
         24,
         54,
         29,
         55,
         91,
         49,
         65,
         50,
         7,
         50,
         27,
         49,
         123,
         54,
         102,
         53,
         119,
         48,
         124,
         53,
         19,
         49,
         65,
         54,
         71,
         53,
         87,
         48,
         84,
         53,
         90,
         49,
         93,
         54,
         80,
         53,
         24,
         48,
         26,
         53,
         25,
         49,
         31,
         54,
         95,
         53,
         75,
         48,
         93,
         53,
         93,
         49,
         24,
         54,
         113,
         53,
         82,
         55,
         81,
         54,
         88,
         57,
         83,
         55,
         81,
         51,
         23,
         56,
         66,
         52,
         86,
         54,
         23,
         53,
         92,
         55,
         72,
         54,
         81,
         57,
         88,
         55,
         21,
         51,
         89,
         56,
         87,
         52,
         77,
         54,
         94,
         53,
         69,
         55,
         93,
         54,
         20,
         57,
         69,
         55,
         84,
         51,
         65,
         56,
         83,
         52,
         25,
         54,
         81,
         53,
         90,
         55,
         84,
         54,
         81,
         57,
         22,
         55,
         69,
         51,
         94,
         56,
         85,
         52,
         82,
         54,
         82,
         53,
         65,
         49,
         102,
         48,
         103,
         51,
         102,
         48,
         127,
         53,
         102,
         49,
         119,
         48,
         124,
         51,
         124,
         48,
         118,
         53,
         106,
         49,
         102,
         48,
         126,
         51,
         122,
         48,
         124,
         53,
         119,
         49,
         124,
         48,
         106,
         51,
         106,
         48,
         111,
         49,
         102,
         48,
         106,
         49,
         102,
         52,
         126,
         50,
         97,
         49,
         119,
         48,
         113,
         49,
         124,
         52,
         119,
         50,
         109,
         49,
         102,
         48,
         115,
         49,
         124,
         52,
         125,
         50,
         113,
         49,
         102,
         48,
         106,
         49,
         29,
         52,
         68,
         56,
         87,
         48,
         69,
         52,
         80,
         52,
         70,
         56,
         75,
         48,
         90,
         52,
         80,
         52,
         88,
         56,
         84,
         48,
         28,
         52,
         80,
         52,
         76,
         56,
         93,
         52,
         25,
         56,
         118,
         48,
         93,
         52,
         101,
         52,
         70,
         56,
         87,
         48,
         84,
         52,
         92,
         52,
         88,
         56,
         93,
         52,
         25,
         56,
         118,
         48,
         93,
         52,
         91,
         52,
         125,
         56,
         86,
         48,
         70,
         52,
         80,
         52,
         70,
         56,
         89,
         48,
         81,
         52,
         65,
         52,
         93,
         56,
         78,
         48,
         87,
         52,
         25,
         56,
         125,
         48,
         74,
         52,
         80,
         52,
         87,
         56,
         77,
         48,
         70,
         52,
         92,
         52,
         91,
         56,
         86,
         48,
         98,
         52,
         90,
         52,
         88,
         56,
         81,
         48,
         81,
         52,
         76,
         52,
         118,
         56,
         65,
         48,
         66,
         52,
         84,
         52,
         71,
         56,
         75,
         52,
         25,
         56,
         107,
         48,
         102,
         52,
         116,
         52,
         25,
         56,
         111,
         48,
         91,
         52,
         91,
         52,
         80,
         56,
         87,
         48,
         69,
         52,
         102,
         52,
         64,
         56,
         65,
         48,
         94,
         52,
         80,
         52,
         124,
         56,
         81,
         48,
         86,
         52,
         81,
         52,
         81,
         56,
         86,
         52,
         25,
         56,
         125,
         48,
         92,
         52,
         86,
         52,
         91,
         56,
         92,
         48,
         87,
         52,
         81,
         52,
         119,
         56,
         87,
         48,
         95,
         52,
         88,
         52,
         85,
         56,
         86,
         48,
         86,
         49,
         50,
         49,
         118,
         53,
         89,
         51,
         89,
         50,
         90,
         57,
         85,
         49,
         84,
         53,
         24,
         51,
         68,
         50,
         89,
         57,
         16,
         49,
         95,
         53,
         72,
         51,
         85,
         50,
         88,
         57,
         16,
         49,
         94,
         53,
         89,
         51,
         68,
         50,
         95,
         57,
         70,
         49,
         85,
         53,
         24,
         51,
         103,
         50,
         95,
         57,
         94,
         49,
         84,
         53,
         87,
         51,
         71,
         50,
         69,
         57,
         16,
         49,
         93,
         53,
         77,
         51,
         92,
         50,
         66,
         57,
         89,
         49,
         29,
         53,
         94,
         51,
         89,
         50,
         90,
         57,
         85,
         49,
         16,
         53,
         72,
         51,
         89,
         50,
         85,
         57,
         91,
         49,
         85,
         53,
         74,
         56,
         109,
         50,
         108,
         48,
         106,
         49,
         126,
         51,
         109,
         50,
         124,
         51,
         116,
         57,
         120,
         49,
         117,
         56,
         107,
         50,
         108,
         48,
         127,
         49,
         120,
         51,
         116,
         50,
         119,
         51,
         111,
         57,
         110,
         55,
         127,
         54,
         84,
         50,
         65,
         53,
         93,
         48,
         65,
         49,
         83,
         53,
         18,
         53,
         98,
         52,
         89,
         55,
         95,
         54,
         81,
         50,
         90,
         53,
         67,
         48,
         68,
         49,
         22,
         53,
         95,
         53,
         64,
         52,
         92,
         55,
         69,
         54,
         92,
         50,
         24,
         53,
         82,
         48,
         94,
         49,
         90,
         53,
         87,
         53,
         21,
         52,
         64,
         55,
         88,
         54,
         86,
         50,
         94,
         53,
         81,
         48,
         69,
         49,
         22,
         53,
         87,
         53,
         77,
         52,
         89,
         55,
         69,
         54,
         80,
         50,
         81,
         53,
         20,
         48,
         64,
         49,
         95,
         53,
         70,
         53,
         93,
         52,
         16,
         55,
         82,
         54,
         90,
         50,
         81,
         53,
         81,
         48,
         23,
         49,
         77,
         53,
         79,
         53,
         15,
         52,
         16,
         55,
         74,
         54,
         72,
         49,
         67,
         53,
         92,
         49,
         65,
         54,
         86,
         51,
         70,
         49,
         64,
         53,
         91,
         49,
         83,
         54,
         95,
         51,
         88,
         49,
         29,
         53,
         86,
         49,
         78,
         54,
         86,
         49,
         30,
         53,
         125,
         49,
         89,
         54,
         99,
         51,
         70,
         49,
         92,
         53,
         85,
         49,
         95,
         54,
         95,
         51,
         81,
         49,
         30,
         53,
         125,
         49,
         89,
         54,
         93,
         51,
         125,
         49,
         93,
         53,
         71,
         49,
         83,
         54,
         65,
         51,
         85,
         49,
         80,
         53,
         71,
         49,
         95,
         54,
         69,
         51,
         81,
         49,
         30,
         53,
         118,
         49,
         78,
         54,
         86,
         51,
         87,
         49,
         70,
         53,
         71,
         49,
         95,
         54,
         92,
         51,
         90,
         49,
         99,
         53,
         92,
         49,
         90,
         54,
         90,
         51,
         87,
         49,
         74,
         49,
         113,
         53,
         74,
         49,
         70,
         54,
         82,
         51,
         71,
         49,
         64,
         49,
         30,
         53,
         96,
         49,
         98,
         54,
         114,
         49,
         30,
         53,
         100,
         49,
         95,
         54,
         93,
         51,
         80,
         49,
         92,
         53,
         68,
         49,
         101,
         54,
         71,
         51,
         77,
         49,
         95,
         53,
         86,
         49,
         123,
         53,
         90,
         49,
         82,
         54,
         87,
         51,
         81,
         49,
         93,
         49,
         30,
         53,
         118,
         49,
         88,
         54,
         80,
         51,
         91,
         49,
         87,
         53,
         86,
         49,
         82,
         54,
         112,
         51,
         91,
         49,
         94,
         53,
         94,
         49,
         87,
         54,
         93,
         51,
         80,
         49,
         123,
         57,
         82,
         51,
         64,
         57,
         90,
         57,
         65,
         49,
         80,
         57,
         19,
         51,
         99,
         57,
         90,
         57,
         89,
         49,
         81,
         57,
         92,
         51,
         67,
         57,
         64,
         57,
         23,
         49,
         83,
         57,
         90,
         51,
         88,
         57,
         86,
         57,
         23,
         49,
         69,
         57,
         90,
         51,
         87,
         57,
         88,
         57,
         82,
         49,
         71,
         57,
         19,
         51,
         81,
         57,
         75,
         57,
         94,
         49,
         65,
         57,
         86,
         51,
         80,
         57,
         19,
         57,
         64,
         49,
         92,
         57,
         71,
         51,
         92,
         57,
         19,
         57,
         84,
         49,
         90,
         57,
         87,
         51,
         81,
         57,
         19,
         57,
         76,
         49,
         72,
         57,
         9,
         51,
         20,
         57,
         72,
         57,
         74,
         56,
         20,
         48,
         64,
         54,
         74,
         57,
         65,
         51,
         93,
         57,
         126,
         56,
         89,
         50,
         94,
         48,
         84,
         49,
         92,
         56,
         92,
         56,
         18,
         55,
         68,
         56,
         94,
         57,
         24,
         56,
         87,
         50,
         71,
         48,
         93,
         49,
         87,
         56,
         24,
         56,
         92,
         55,
         81,
         56,
         69,
         57,
         81,
         56,
         78,
         50,
         82,
         48,
         24,
         49,
         110,
         56,
         81,
         56,
         92,
         55,
         84,
         56,
         94,
         57,
         79,
         56,
         75,
         50,
         23,
         48,
         94,
         49,
         80,
         56,
         84,
         56,
         87,
         55,
         16,
         56,
         65,
         57,
         81,
         56,
         91,
         50,
         92,
         48,
         93,
         49,
         75,
         49,
         22,
         49,
         86,
         55,
         89,
         48,
         93,
         55,
         69,
         49,
         87,
         57,
         63,
         57,
         22,
         49,
         18,
         49,
         18,
         52,
         21,
         49,
         92,
         56,
         74,
         48,
         31,
         56,
         94,
         52,
         88,
         49,
         94,
         56,
         92,
         49,
         68,
         56,
         80,
         48,
         95,
         56,
         84,
         52,
         86,
         49,
         68,
         56,
         74,
         55,
         92,
         53,
         86,
         48,
         85,
         55,
         68,
         53,
         80,
         48,
         68,
         55,
         94,
         53,
         65,
         48,
         1,
         55,
         96,
         53,
         94,
         48,
         71,
         50,
         94,
         50,
         83,
         51,
         21,
         49,
         86,
         50,
         91,
         48,
         94,
         55,
         86,
         53,
         66,
         48,
         18,
         50,
         24,
         50,
         29,
         51,
         27,
         49,
         95,
         50,
         85,
         48,
         85,
         55,
         31,
         53,
         17,
         48,
         24,
         50,
         30,
         50,
         64,
         51,
         84,
         49,
         70,
         50,
         30,
         48,
         18,
         55,
         25,
         53,
         31,
         48,
         95,
         50,
         64,
         50,
         4,
         51,
         28,
         49,
         112,
         57,
         87,
         48,
         94,
         53,
         93,
         55,
         80,
         49,
         82,
         57,
         22,
         48,
         67,
         53,
         94,
         55,
         21,
         49,
         89,
         57,
         70,
         48,
         82,
         53,
         95,
         55,
         21,
         49,
         80,
         57,
         95,
         48,
         91,
         53,
         84,
         55,
         21,
         49,
         85,
         57,
         94,
         48,
         88,
         53,
         94,
         55,
         70,
         49,
         83,
         57,
         68,
         49,
         93,
         49,
         68,
         55,
         88,
         48,
         93,
         49,
         125,
         49,
         100,
         55,
         120,
         48,
         125,
         56,
         24,
         49,
         71,
         49,
         69,
         55,
         88,
         48,
         85,
         56,
         81,
         49,
         91,
         49,
         82,
         55,
         23,
         48,
         27,
         56,
         18,
         49,
         25,
         49,
         93,
         55,
         68,
         48,
         92,
         56,
         86,
         49,
         30,
         49,
         112,
         54,
         84,
         55,
         89,
         53,
         84,
         48,
         84,
         54,
         82,
         53,
         23,
         48,
         65,
         56,
         95,
         49,
         22,
         54,
         90,
         55,
         64,
         53,
         93,
         48,
         95,
         54,
         22,
         53,
         90,
         48,
         64,
         56,
         92,
         49,
         66,
         54,
         92,
         55,
         29,
         53,
         94,
         48,
         88,
         54,
         90,
         53,
         82,
         48,
         21,
         56,
         83,
         49,
         94,
         54,
         90,
         55,
         95,
         53,
         75,
         48,
         84,
         54,
         68,
         50,
         90,
         57,
         65,
         51,
         94,
         49,
         89,
         50,
         122,
         57,
         97,
         51,
         126,
         49,
         121,
         53,
         25,
         50,
         64,
         57,
         64,
         51,
         94,
         49,
         81,
         53,
         80,
         50,
         92,
         57,
         87,
         51,
         17,
         49,
         31,
         53,
         19,
         50,
         30,
         57,
         88,
         51,
         66,
         49,
         88,
         53,
         87,
         50,
         25
      };
   }

   public static Optional<Path> saveJsonFile(String var0, Path var1) {
      FileDialogs.ChooserResult var2 = chooseWithSwing(() -> {
         JFileChooser var2x = new JFileChooser(var1.toFile());
         var2x.setDialogTitle(var0);
         var2x.setFileSelectionMode(0);
         var2x.setAcceptAllFileFilterUsed(false);
         String[] var4 = new String[]{"json"};
         FileNameExtensionFilter var3 = new FileNameExtensionFilter("JSON profile (*.json)", var4);
         var2x.setFileFilter(var3);
         var2x.setSelectedFile(var1.toFile());
         var2x.setMultiSelectionEnabled(false);
         return showSaveChooser(var2x);
      });
      return !var2.failed() ? var2.path() : chooseTinySaveJsonFile(var0, var1);
   }

   private record ChooserResult(Optional<Path> path, boolean failed) {
      static FileDialogs.ChooserResult failure() {
         return new FileDialogs.ChooserResult(Optional.empty(), true);
      }

      static {

      }

      static FileDialogs.ChooserResult selected(Optional<Path> var0) {
         return new FileDialogs.ChooserResult(var0, false);
      }

      static FileDialogs.ChooserResult cancelled() {
         return new FileDialogs.ChooserResult(Optional.empty(), false);
      }
   }

   @FunctionalInterface
   private interface ChooserTask {
      Optional<Path> open();
   }
}
