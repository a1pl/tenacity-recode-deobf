package net.optifine;

public class VersionCheckThread extends Thread {
   public VersionCheckThread() {
      super("VersionCheck");
   }

   @Override
   public void run() {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 00: ldc "Checking for new version"
         // Corpseflower: 02: invokestatic net/minecraft/src/Config.dbg (Ljava/lang/String;)V
         // Corpseflower: 05: new java/net/URL
         // Corpseflower: 08: dup
         // Corpseflower: 09: ldc "http://optifine.net/version/1.8.9/HD_U.txt"
         // Corpseflower: 0b: invokespecial java/net/URL.<init> (Ljava/lang/String;)V
         // Corpseflower: 0e: astore 2
         // Corpseflower: 0f: aload 2
         // Corpseflower: 10: invokevirtual java/net/URL.openConnection ()Ljava/net/URLConnection;
         // Corpseflower: 13: checkcast java/net/HttpURLConnection
         // Corpseflower: 16: astore 1
         // Corpseflower: 17: invokestatic net/minecraft/src/Config.getGameSettings ()Lnet/minecraft/client/settings/GameSettings;
         // Corpseflower: 1a: getfield net/minecraft/client/settings/GameSettings.snooperEnabled Z
         // Corpseflower: 1d: ifeq c1
         // Corpseflower: targets: block_3, block_2, exception -> block_27
      // Corpseflower: block_2:
         // Corpseflower: 20: aload 1
         // Corpseflower: 21: ldc "OF-MC-Version"
         // Corpseflower: 23: ldc "1.8.9"
         // Corpseflower: 25: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
         // Corpseflower: 28: aload 1
         // Corpseflower: 29: ldc "OF-MC-Brand"
         // Corpseflower: 2b: new java/lang/StringBuilder
         // Corpseflower: 2e: dup
         // Corpseflower: 2f: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 32: ldc ""
         // Corpseflower: 34: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 37: invokestatic net/minecraft/client/ClientBrandRetriever.getClientModName ()Ljava/lang/String;
         // Corpseflower: 3a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 3d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 40: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
         // Corpseflower: 43: aload 1
         // Corpseflower: 44: ldc "OF-Edition"
         // Corpseflower: 46: ldc "HD_U"
         // Corpseflower: 48: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
         // Corpseflower: 4b: aload 1
         // Corpseflower: 4c: ldc "OF-Release"
         // Corpseflower: 4e: ldc "M5"
         // Corpseflower: 50: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
         // Corpseflower: 53: aload 1
         // Corpseflower: 54: ldc "OF-Java-Version"
         // Corpseflower: 56: new java/lang/StringBuilder
         // Corpseflower: 59: dup
         // Corpseflower: 5a: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 5d: ldc ""
         // Corpseflower: 5f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 62: ldc "java.version"
         // Corpseflower: 64: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
         // Corpseflower: 67: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 6a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 6d: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
         // Corpseflower: 70: aload 1
         // Corpseflower: 71: ldc "OF-CpuCount"
         // Corpseflower: 73: new java/lang/StringBuilder
         // Corpseflower: 76: dup
         // Corpseflower: 77: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 7a: ldc ""
         // Corpseflower: 7c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 7f: invokestatic net/minecraft/src/Config.getAvailableProcessors ()I
         // Corpseflower: 82: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
         // Corpseflower: 85: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 88: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
         // Corpseflower: 8b: aload 1
         // Corpseflower: 8c: ldc "OF-OpenGL-Version"
         // Corpseflower: 8e: new java/lang/StringBuilder
         // Corpseflower: 91: dup
         // Corpseflower: 92: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 95: ldc ""
         // Corpseflower: 97: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 9a: getstatic net/minecraft/src/Config.openGlVersion Ljava/lang/String;
         // Corpseflower: 9d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: a0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: a3: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
         // Corpseflower: a6: aload 1
         // Corpseflower: a7: ldc "OF-OpenGL-Vendor"
         // Corpseflower: a9: new java/lang/StringBuilder
         // Corpseflower: ac: dup
         // Corpseflower: ad: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: b0: ldc ""
         // Corpseflower: b2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: b5: getstatic net/minecraft/src/Config.openGlVendor Ljava/lang/String;
         // Corpseflower: b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: bb: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: be: invokevirtual java/net/HttpURLConnection.setRequestProperty (Ljava/lang/String;Ljava/lang/String;)V
         // Corpseflower: targets: block_3, exception -> block_27
      // Corpseflower: block_3:
         // Corpseflower: c1: aload 1
         // Corpseflower: c2: bipush 1
         // Corpseflower: c3: invokevirtual java/net/HttpURLConnection.setDoInput (Z)V
         // Corpseflower: c6: aload 1
         // Corpseflower: c7: bipush 0
         // Corpseflower: c8: invokevirtual java/net/HttpURLConnection.setDoOutput (Z)V
         // Corpseflower: cb: aload 1
         // Corpseflower: cc: invokevirtual java/net/HttpURLConnection.connect ()V
         // Corpseflower: targets: block_4, exception -> block_27
      // Corpseflower: block_4:
         // Corpseflower: cf: aload 1
         // Corpseflower: d0: invokevirtual java/net/HttpURLConnection.getInputStream ()Ljava/io/InputStream;
         // Corpseflower: d3: astore 3
         // Corpseflower: d4: aload 3
         // Corpseflower: d5: invokestatic net/minecraft/src/Config.readInputStream (Ljava/io/InputStream;)Ljava/lang/String;
         // Corpseflower: d8: astore 4
         // Corpseflower: da: aload 3
         // Corpseflower: db: invokevirtual java/io/InputStream.close ()V
         // Corpseflower: de: aload 4
         // Corpseflower: e0: ldc "\n\r"
         // Corpseflower: e2: invokestatic net/minecraft/src/Config.tokenize (Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;
         // Corpseflower: e5: astore 5
         // Corpseflower: e7: aload 5
         // Corpseflower: e9: arraylength
         // Corpseflower: ea: bipush 1
         // Corpseflower: eb: if_icmplt 12f
         // Corpseflower: targets: block_36, block_5, exception -> block_24, exception -> block_27
      // Corpseflower: block_5:
         // Corpseflower: 0ee: aload 5
         // Corpseflower: 0f0: bipush 0
         // Corpseflower: 0f1: aaload
         // Corpseflower: 0f2: invokevirtual java/lang/String.trim ()Ljava/lang/String;
         // Corpseflower: 0f5: astore 6
         // Corpseflower: 0f7: new java/lang/StringBuilder
         // Corpseflower: 0fa: dup
         // Corpseflower: 0fb: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0fe: ldc "Version found: "
         // Corpseflower: 100: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 103: aload 6
         // Corpseflower: 105: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 108: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 10b: invokestatic net/minecraft/src/Config.dbg (Ljava/lang/String;)V
         // Corpseflower: 10e: aload 6
         // Corpseflower: 110: ldc "M5"
         // Corpseflower: 112: invokestatic net/minecraft/src/Config.compareRelease (Ljava/lang/String;Ljava/lang/String;)I
         // Corpseflower: 115: ifgt 121
         // Corpseflower: targets: block_9, block_6, exception -> block_24, exception -> block_27
      // Corpseflower: block_6:
         // Corpseflower: 118: aload 1
         // Corpseflower: 119: ifnull 120
         // Corpseflower: targets: block_8, block_7
      // Corpseflower: block_7:
         // Corpseflower: 11c: aload 1
         // Corpseflower: 11d: invokevirtual java/net/HttpURLConnection.disconnect ()V
         // Corpseflower: targets: block_8, exception -> block_27
      // Corpseflower: block_8:
         // Corpseflower: 120: return
         // Corpseflower: targets: exit
      // Corpseflower: block_9:
         // Corpseflower: 121: aload 6
         // Corpseflower: 123: invokestatic net/minecraft/src/Config.setNewRelease (Ljava/lang/String;)V
         // Corpseflower: targets: block_10, exception -> block_28, exception -> block_31
      // Corpseflower: block_10:
         // Corpseflower: 126: aload 1
         // Corpseflower: 127: ifnull 12e
         // Corpseflower: targets: block_12, block_11
      // Corpseflower: block_11:
         // Corpseflower: 12a: aload 1
         // Corpseflower: 12b: invokevirtual java/net/HttpURLConnection.disconnect ()V
         // Corpseflower: targets: block_12, exception -> block_29
      // Corpseflower: block_12:
         // Corpseflower: 12e: return
         // Corpseflower: targets: exit
      // Corpseflower: block_13:
         // Corpseflower: 12f: aload 1
         // Corpseflower: 130: ifnull 147
         // Corpseflower: targets: block_37, block_14
      // Corpseflower: block_14:
         // Corpseflower: 133: aload 1
         // Corpseflower: 134: invokevirtual java/net/HttpURLConnection.disconnect ()V
         // Corpseflower: targets: block_37, exception -> block_32
      // Corpseflower: block_17:
         // Corpseflower: 140: aload 1
         // Corpseflower: 141: invokevirtual java/net/HttpURLConnection.disconnect ()V
         // Corpseflower: targets: block_18, exception -> block_30
      // Corpseflower: block_18:
         // Corpseflower: 144: aload 7
         // Corpseflower: 146: athrow
         // Corpseflower: targets: exit, exception -> block_33
      // Corpseflower: block_21:
         // Corpseflower: 16e: return
         // Corpseflower: targets: exit
      // Corpseflower: block_24:
         // Corpseflower: 13a: astore 7
         // Corpseflower: 13c: aload 1
         // Corpseflower: 13d: ifnull 144
         // Corpseflower: targets: block_18, block_17
      // Corpseflower: block_27:
         // Corpseflower: 14a: astore 2
         // Corpseflower: 14b: new java/lang/StringBuilder
         // Corpseflower: 14e: dup
         // Corpseflower: 14f: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 152: aload 2
         // Corpseflower: 153: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
         // Corpseflower: 156: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
         // Corpseflower: 159: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 15c: ldc ": "
         // Corpseflower: 15e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 161: aload 2
         // Corpseflower: 162: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 165: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 168: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 16b: invokestatic net/minecraft/src/Config.dbg (Ljava/lang/String;)V
         // Corpseflower: targets: block_37
      // Corpseflower: block_28:
         // Corpseflower: 0: astore 7
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: ifnull 7
         // Corpseflower: targets: block_18, block_17
      // Corpseflower: block_29:
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
         // Corpseflower: 0: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: ldc ": "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.dbg (Ljava/lang/String;)V
         // Corpseflower: targets: block_37
      // Corpseflower: block_30:
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
         // Corpseflower: 0: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: ldc ": "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.dbg (Ljava/lang/String;)V
         // Corpseflower: targets: block_37
      // Corpseflower: block_31:
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
         // Corpseflower: 0: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: ldc ": "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.dbg (Ljava/lang/String;)V
         // Corpseflower: targets: block_37
      // Corpseflower: block_32:
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
         // Corpseflower: 0: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: ldc ": "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.dbg (Ljava/lang/String;)V
         // Corpseflower: targets: block_37
      // Corpseflower: block_33:
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
         // Corpseflower: 0: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: ldc ": "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.dbg (Ljava/lang/String;)V
         // Corpseflower: targets: block_37
      // Corpseflower: block_34:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 21
         // Corpseflower: 0: lookupswitch -4 2 0 -3 1 -2
         // Corpseflower: targets: block_35, block_13, block_21
      // Corpseflower: block_35:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_36
      // Corpseflower: block_36:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 21
         // Corpseflower: targets: block_34
      // Corpseflower: block_37:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 21
         // Corpseflower: targets: block_34
      throw new IllegalStateException("Corpseflower linearized fallback");
   }
}
