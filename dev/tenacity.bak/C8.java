package dev.tenacity;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class C8 extends C259 {
    private static int f47;
    private transient int f48;
    private static String[] f49 = new String[17];

    public C8() {
        super("setting", "Changes settings of a module", ".setting module_name setting_name value", new String[var5]);
        int var9 = 356407881 ^ 1006532500;
        
        String var2 = "setting";
        String var3 = "Changes settings of a module";
        String var4 = ".setting module_name setting_name value";
        byte var5 = 0;
        String[] var6 = new String[var5];
        
        var9 = 2060909490 ^ var9;
        var9 = 750738259 ^ 1178243160 ^ Integer.parseInt("1049828708");
        this.f48 = 1688485335 ^ f47;
        var9 = 2076085465 ^ var9;
        var9 = 1656575320 ^ var9;
    }

    @Override
    public void execute(String[] par0) {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.tenacity.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.tenacity.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.tenacity.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
        //
        // Bytecode:
        // 0000: ldc 1154805570
        // 0002: ldc 1792353220
        // 0004: ldc 92272743
        // 0006: ixor
        // 0007: ixor
        // 0008: wide istore 295
        // 000c: wide iload 295
        // 0010: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0013: ldc 1542563593
        // 0015: if_icmpne 2f18
        // 0018: ldc 511986427
        // 001a: wide iload 295
        // 001e: ixor
        // 001f: wide istore 295
        // 0023: aload 1
        // 0024: astore 2
        // 0025: aload 2
        // 0026: arraylength
        // 0027: istore 21
        // 0029: ldc 905608731
        // 002b: wide iload 295
        // 002f: ixor
        // 0030: i2b
        // 0031: istore 3
        // 0032: iload 21
        // 0034: iload 3
        // 0035: if_icmpge 012f
        // 0038: wide iload 295
        // 003c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 003f: ldc -1345064751
        // 0041: if_icmpne 294a
        // 0044: ldc 1816759265
        // 0046: wide iload 295
        // 004a: ixor
        // 004b: wide istore 295
        // 004f: aload 0
        // 0050: astore 144
        // 0052: aload 144
        // 0054: invokevirtual a/C8.usage ()V
        // 0057: wide iload 295
        // 005b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 005e: ldc -845172774
        // 0060: if_icmpne 30ec
        // 0063: wide iload 295
        // 0067: ldc 1504780606
        // 0069: invokestatic a/C8.m56 (II)I
        // 006c: wide istore 295
        // 0070: wide iload 295
        // 0074: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 0077: ldc 173946
        // 0079: if_icmpeq 008a
        // 007c: aconst_null
        // 007d: athrow
        // 007e: nop
        // 007f: nop
        // 0080: nop
        // 0081: nop
        // 0082: nop
        // 0083: nop
        // 0084: nop
        // 0085: nop
        // 0086: nop
        // 0087: nop
        // 0088: nop
        // 0089: athrow
        // 008a: new java/io/IOException
        // 008d: dup
        // 008e: invokespecial java/io/IOException.<init> ()V
        // 0091: athrow
        // 0092: nop
        // 0093: nop
        // 0094: nop
        // 0095: nop
        // 0096: nop
        // 0097: nop
        // 0098: nop
        // 0099: nop
        // 009a: nop
        // 009b: nop
        // 009c: nop
        // 009d: athrow
        // 009e: wide iload 295
        // 00a2: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 00a5: lookupswitch 41 2 1484328 27 372249177 51
        // 00c0: ldc 1603870766
        // 00c2: wide iload 295
        // 00c6: ixor
        // 00c7: wide istore 295
        // 00cb: goto 00e3
        // 00ce: new java/io/IOException
        // 00d1: dup
        // 00d2: ldc "Error in hash"
        // 00d4: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 00d7: athrow
        // 00d8: ldc 2103309984
        // 00da: wide iload 295
        // 00de: ixor
        // 00df: wide istore 295
        // 00e3: pop
        // 00e4: wide iload 295
        // 00e8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 00eb: ldc -52451494
        // 00ed: if_icmpne 3899
        // 00f0: wide iload 295
        // 00f4: ldc 334223914
        // 00f6: invokestatic a/C8.m56 (II)I
        // 00f9: wide istore 295
        // 00fd: goto 3800
        // 0100: nop
        // 0101: nop
        // 0102: nop
        // 0103: nop
        // 0104: nop
        // 0105: nop
        // 0106: nop
        // 0107: nop
        // 0108: nop
        // 0109: nop
        // 010a: nop
        // 010b: athrow
        // 010c: nop
        // 010d: nop
        // 010e: nop
        // 010f: nop
        // 0110: nop
        // 0111: nop
        // 0112: nop
        // 0113: nop
        // 0114: nop
        // 0115: nop
        // 0116: nop
        // 0117: nop
        // 0118: nop
        // 0119: nop
        // 011a: nop
        // 011b: nop
        // 011c: athrow
        // 011d: nop
        // 011e: nop
        // 011f: nop
        // 0120: nop
        // 0121: nop
        // 0122: nop
        // 0123: nop
        // 0124: nop
        // 0125: nop
        // 0126: nop
        // 0127: nop
        // 0128: nop
        // 0129: nop
        // 012a: nop
        // 012b: nop
        // 012c: nop
        // 012d: nop
        // 012e: athrow
        // 012f: ldc 1736865170
        // 0131: wide iload 295
        // 0135: ixor
        // 0136: wide istore 295
        // 013a: aload 1
        // 013b: astore 22
        // 013d: ldc 1383861128
        // 013f: wide iload 295
        // 0143: ixor
        // 0144: i2b
        // 0145: istore 145
        // 0147: aload 22
        // 0149: iload 145
        // 014b: aaload
        // 014c: astore 23
        // 014e: invokestatic a/C8.m33 ()[B
        // 0151: invokestatic a/C8.m19 ()[B
        // 0154: wide iload 295
        // 0158: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 015b: astore 146
        // 015d: invokestatic a/C8.m34 ()[B
        // 0160: invokestatic a/C8.m19 ()[B
        // 0163: wide iload 295
        // 0167: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 016a: astore 4
        // 016c: aload 23
        // 016e: aload 146
        // 0170: aload 4
        // 0172: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
        // 0175: astore 24
        // 0177: aload 24
        // 0179: astore 7
        // 017b: wide iload 295
        // 017f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0182: ldc -1814012862
        // 0184: if_icmpne 268a
        // 0187: ldc 1450594011
        // 0189: wide iload 295
        // 018d: ixor
        // 018e: wide istore 295
        // 0192: getstatic a/C361.INSTANCE La/C361;
        // 0195: astore 25
        // 0197: aload 25
        // 0199: invokevirtual a/C361.getModuleCollection ()La/C344;
        // 019c: astore 26
        // 019e: aload 7
        // 01a0: astore 147
        // 01a2: aload 26
        // 01a4: aload 147
        // 01a6: invokevirtual a/C344.getModuleByName (Ljava/lang/String;)La/C73;
        // 01a9: astore 27
        // 01ab: aload 27
        // 01ad: astore 8
        // 01af: wide iload 295
        // 01b3: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 01b6: ldc 542255768
        // 01b8: if_icmpne 3a81
        // 01bb: ldc 2065362010
        // 01bd: wide iload 295
        // 01c1: ixor
        // 01c2: wide istore 295
        // 01c6: aload 8
        // 01c8: astore 28
        // 01ca: aload 28
        // 01cc: ifnonnull 02a0
        // 01cf: wide iload 295
        // 01d3: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 01d6: ldc -125482933
        // 01d8: if_icmpne 0242
        // 01db: ldc 1622268884
        // 01dd: wide iload 295
        // 01e1: ixor
        // 01e2: wide istore 295
        // 01e6: aload 0
        // 01e7: astore 142
        // 01e9: invokestatic a/C8.m54 ()[B
        // 01ec: invokestatic a/C8.m19 ()[B
        // 01ef: wide iload 295
        // 01f3: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 01f6: astore 226
        // 01f8: aload 142
        // 01fa: aload 226
        // 01fc: invokevirtual a/C8.sendChatError (Ljava/lang/String;)V
        // 01ff: wide iload 295
        // 0203: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0206: ldc -49572120
        // 0208: if_icmpne 0271
        // 020b: ldc 187780039
        // 020d: wide iload 295
        // 0211: ixor
        // 0212: wide istore 295
        // 0216: aload 0
        // 0217: astore 143
        // 0219: aload 143
        // 021b: invokevirtual a/C8.usage ()V
        // 021e: wide iload 295
        // 0222: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0225: ldc -1534998320
        // 0227: if_icmpne 39d8
        // 022a: ldc 1609346282
        // 022c: wide iload 295
        // 0230: ixor
        // 0231: wide istore 295
        // 0235: return
        // 0236: nop
        // 0237: nop
        // 0238: nop
        // 0239: nop
        // 023a: nop
        // 023b: nop
        // 023c: nop
        // 023d: nop
        // 023e: nop
        // 023f: nop
        // 0240: nop
        // 0241: athrow
        // 0242: wide iload 295
        // 0246: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0249: ldc -125482933
        // 024b: if_icmpne 0242
        // 024e: wide iload 295
        // 0252: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0255: ldc 983961326
        // 0257: wide iload 295
        // 025b: ixor
        // 025c: if_icmpne 0242
        // 025f: ldc 615193757
        // 0261: wide iload 295
        // 0265: ixor
        // 0266: pop
        // 0267: new java/lang/IllegalAccessException
        // 026a: dup
        // 026b: ldc "double"
        // 026d: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 0270: athrow
        // 0271: wide iload 295
        // 0275: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0278: ldc -49572120
        // 027a: if_icmpne 0271
        // 027d: wide iload 295
        // 0281: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0284: ldc 1616317576
        // 0286: wide iload 295
        // 028a: ixor
        // 028b: if_icmpne 0271
        // 028e: ldc 500962252
        // 0290: wide iload 295
        // 0294: ixor
        // 0295: pop
        // 0296: new java/lang/IllegalAccessException
        // 0299: dup
        // 029a: ldc "double"
        // 029c: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 029f: athrow
        // 02a0: wide iload 295
        // 02a4: ldc 370668259
        // 02a6: invokestatic a/C8.m56 (II)I
        // 02a9: wide istore 295
        // 02ad: aload 1
        // 02ae: astore 29
        // 02b0: aload 1
        // 02b1: astore 148
        // 02b3: aload 148
        // 02b5: arraylength
        // 02b6: istore 149
        // 02b8: ldc 1762089963
        // 02ba: wide iload 295
        // 02be: ixor
        // 02bf: i2b
        // 02c0: istore 227
        // 02c2: iload 149
        // 02c4: iload 227
        // 02c6: isub
        // 02c7: istore 150
        // 02c9: aload 29
        // 02cb: iload 150
        // 02cd: aaload
        // 02ce: astore 30
        // 02d0: aload 30
        // 02d2: astore 9
        // 02d4: wide iload 295
        // 02d8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 02db: ldc 1211817811
        // 02dd: if_icmpne 380e
        // 02e0: ldc 788837379
        // 02e2: wide iload 295
        // 02e6: ixor
        // 02e7: wide istore 295
        // 02eb: aload 9
        // 02ed: astore 31
        // 02ef: invokestatic a/C8.m43 ()[B
        // 02f2: invokestatic a/C8.m19 ()[B
        // 02f5: wide iload 295
        // 02f9: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 02fc: astore 151
        // 02fe: aload 31
        // 0300: aload 151
        // 0302: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
        // 0305: istore 32
        // 0307: iload 32
        // 0309: ldc 1174663145
        // 030b: wide iload 295
        // 030f: ixor
        // 0310: if_icmpeq 0416
        // 0313: wide iload 295
        // 0317: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 031a: ldc 807370570
        // 031c: if_icmpne 0482
        // 031f: ldc 501499317
        // 0321: wide iload 295
        // 0325: ixor
        // 0326: wide istore 295
        // 032a: ldc 1541909084
        // 032c: wide iload 295
        // 0330: ixor
        // 0331: i2b
        // 0332: istore 33
        // 0334: iload 33
        // 0336: putstatic a/C259.sendSuccess Z
        // 0339: wide iload 295
        // 033d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0340: ldc -549629214
        // 0342: if_icmpne 2c5f
        // 0345: ldc 1938178244
        // 0347: wide iload 295
        // 034b: ixor
        // 034c: wide istore 295
        // 0350: aload 1
        // 0351: astore 34
        // 0353: aload 34
        // 0355: arraylength
        // 0356: istore 35
        // 0358: ldc 677505690
        // 035a: wide iload 295
        // 035e: ixor
        // 035f: i2b
        // 0360: istore 152
        // 0362: iload 35
        // 0364: iload 152
        // 0366: if_icmpge 0540
        // 0369: wide iload 295
        // 036d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0370: ldc 1125078209
        // 0372: if_icmpne 0424
        // 0375: ldc 63446074
        // 0377: wide iload 295
        // 037b: ixor
        // 037c: wide istore 295
        // 0380: aload 0
        // 0381: astore 140
        // 0383: new java/lang/StringBuilder
        // 0386: astore 222
        // 0388: aload 222
        // 038a: invokespecial java/lang/StringBuilder.<init> ()V
        // 038d: invokestatic a/C8.m29 ()[B
        // 0390: invokestatic a/C8.m19 ()[B
        // 0393: wide iload 295
        // 0397: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 039a: wide astore 269
        // 039e: aload 222
        // 03a0: wide aload 269
        // 03a4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 03a7: astore 223
        // 03a9: aload 8
        // 03ab: wide astore 270
        // 03af: wide aload 270
        // 03b3: invokevirtual a/C73.getName ()Ljava/lang/String;
        // 03b6: wide astore 271
        // 03ba: aload 223
        // 03bc: wide aload 271
        // 03c0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 03c3: astore 224
        // 03c5: aload 224
        // 03c7: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
        // 03ca: astore 225
        // 03cc: aload 140
        // 03ce: aload 225
        // 03d0: invokevirtual a/C8.sendChatError (Ljava/lang/String;)V
        // 03d3: wide iload 295
        // 03d7: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 03da: ldc 1565504785
        // 03dc: if_icmpne 04b1
        // 03df: ldc 1429220823
        // 03e1: wide iload 295
        // 03e5: ixor
        // 03e6: wide istore 295
        // 03ea: aload 0
        // 03eb: astore 141
        // 03ed: aload 141
        // 03ef: invokevirtual a/C8.usage ()V
        // 03f2: wide iload 295
        // 03f6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 03f9: ldc -187769941
        // 03fb: if_icmpne 0453
        // 03fe: ldc 1451143626
        // 0400: wide iload 295
        // 0404: ixor
        // 0405: wide istore 295
        // 0409: return
        // 040a: nop
        // 040b: nop
        // 040c: nop
        // 040d: nop
        // 040e: nop
        // 040f: nop
        // 0410: nop
        // 0411: nop
        // 0412: nop
        // 0413: nop
        // 0414: nop
        // 0415: athrow
        // 0416: ldc 1851917681
        // 0418: wide iload 295
        // 041c: ixor
        // 041d: wide istore 295
        // 0421: goto 0350
        // 0424: wide iload 295
        // 0428: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 042b: ldc 1125078209
        // 042d: if_icmpne 0424
        // 0430: wide iload 295
        // 0434: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0437: ldc 1451144947
        // 0439: wide iload 295
        // 043d: ixor
        // 043e: if_icmpne 0424
        // 0441: ldc 2015377025
        // 0443: wide iload 295
        // 0447: ixor
        // 0448: pop
        // 0449: new java/lang/IllegalAccessException
        // 044c: dup
        // 044d: ldc "double"
        // 044f: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 0452: athrow
        // 0453: wide iload 295
        // 0457: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 045a: ldc -187769941
        // 045c: if_icmpne 0453
        // 045f: wide iload 295
        // 0463: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0466: ldc 1169070880
        // 0468: wide iload 295
        // 046c: ixor
        // 046d: if_icmpne 0453
        // 0470: ldc 645343938
        // 0472: wide iload 295
        // 0476: ixor
        // 0477: pop
        // 0478: new java/lang/RuntimeException
        // 047b: dup
        // 047c: ldc "double"
        // 047e: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 0481: athrow
        // 0482: wide iload 295
        // 0486: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0489: ldc 807370570
        // 048b: if_icmpne 0482
        // 048e: wide iload 295
        // 0492: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0495: ldc 185469111
        // 0497: wide iload 295
        // 049b: ixor
        // 049c: if_icmpne 0482
        // 049f: ldc 81515337
        // 04a1: wide iload 295
        // 04a5: ixor
        // 04a6: pop
        // 04a7: new java/lang/IllegalAccessException
        // 04aa: dup
        // 04ab: ldc "double"
        // 04ad: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 04b0: athrow
        // 04b1: wide iload 295
        // 04b5: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 04b8: ldc 1565504785
        // 04ba: if_icmpne 04b1
        // 04bd: wide iload 295
        // 04c1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 04c4: ldc 1644749025
        // 04c6: wide iload 295
        // 04ca: ixor
        // 04cb: if_icmpne 04b1
        // 04ce: ldc 1306653306
        // 04d0: wide iload 295
        // 04d4: ixor
        // 04d5: pop
        // 04d6: new java/lang/RuntimeException
        // 04d9: dup
        // 04da: ldc "double"
        // 04dc: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 04df: athrow
        // 04e0: wide iload 295
        // 04e4: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 04e7: lookupswitch 33 3 -187769941 59 1125078209 75 1565504785 43
        // 0508: new java/io/IOException
        // 050b: dup
        // 050c: ldc "Error in hash"
        // 050e: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 0511: athrow
        // 0512: wide iload 295
        // 0516: ldc 1065964214
        // 0518: invokestatic a/C8.m56 (II)I
        // 051b: wide istore 295
        // 051f: goto 3733
        // 0522: wide iload 295
        // 0526: ldc 1790541665
        // 0528: invokestatic a/C8.m56 (II)I
        // 052b: wide istore 295
        // 052f: goto 3733
        // 0532: ldc 1010912908
        // 0534: wide iload 295
        // 0538: ixor
        // 0539: wide istore 295
        // 053d: goto 3733
        // 0540: wide iload 295
        // 0544: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 0547: lookupswitch 11819 4 238919399 41 982493991 11819 1195603925 52 1600803978 -7
        // 0570: ldc 1243330347
        // 0572: wide iload 295
        // 0576: ixor
        // 0577: wide istore 295
        // 057b: ldc 1652186547
        // 057d: wide iload 295
        // 0581: ixor
        // 0582: i2b
        // 0583: istore 36
        // 0585: iload 36
        // 0587: istore 10
        // 0589: wide iload 295
        // 058d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0590: ldc 332590491
        // 0592: if_icmpne 294a
        // 0595: ldc 983577056
        // 0597: wide iload 295
        // 059b: ixor
        // 059c: wide istore 295
        // 05a0: aload 8
        // 05a2: astore 37
        // 05a4: aload 37
        // 05a6: invokevirtual a/C73.getSettingsList ()Ljava/util/concurrent/CopyOnWriteArrayList;
        // 05a9: astore 38
        // 05ab: aload 38
        // 05ad: invokevirtual java/util/concurrent/CopyOnWriteArrayList.iterator ()Ljava/util/Iterator;
        // 05b0: astore 39
        // 05b2: aload 39
        // 05b4: astore 11
        // 05b6: wide iload 295
        // 05ba: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 05bd: ldc -959225190
        // 05bf: if_icmpne 3093
        // 05c2: ldc 615580862
        // 05c4: wide iload 295
        // 05c8: ixor
        // 05c9: wide istore 295
        // 05cd: aload 11
        // 05cf: astore 40
        // 05d1: aload 40
        // 05d3: invokeinterface java/util/Iterator.hasNext ()Z 1
        // 05d8: istore 41
        // 05da: iload 41
        // 05dc: ldc 2087413997
        // 05de: wide iload 295
        // 05e2: ixor
        // 05e3: if_icmpeq 180b
        // 05e6: wide iload 295
        // 05ea: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 05ed: ldc -480557205
        // 05ef: if_icmpne 31e3
        // 05f2: ldc 943378328
        // 05f4: wide iload 295
        // 05f8: ixor
        // 05f9: wide istore 295
        // 05fd: aload 11
        // 05ff: astore 42
        // 0601: aload 42
        // 0603: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
        // 0608: astore 43
        // 060a: aload 43
        // 060c: checkcast a/C41
        // 060f: astore 44
        // 0611: aload 44
        // 0613: astore 12
        // 0615: wide iload 295
        // 0619: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 061c: ldc 579681194
        // 061e: if_icmpne 1e62
        // 0621: ldc 1530538893
        // 0623: wide iload 295
        // 0627: ixor
        // 0628: wide istore 295
        // 062c: aload 12
        // 062e: astore 45
        // 0630: aload 45
        // 0632: getfield a/C41.name Ljava/lang/String;
        // 0635: astore 46
        // 0637: invokestatic a/C8.m39 ()[B
        // 063a: invokestatic a/C8.m19 ()[B
        // 063d: wide iload 295
        // 0641: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 0644: astore 153
        // 0646: invokestatic a/C8.m40 ()[B
        // 0649: invokestatic a/C8.m19 ()[B
        // 064c: wide iload 295
        // 0650: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 0653: astore 228
        // 0655: aload 46
        // 0657: aload 153
        // 0659: aload 228
        // 065b: invokevirtual java/lang/String.replaceAll (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        // 065e: astore 47
        // 0660: aload 47
        // 0662: astore 13
        // 0664: wide iload 295
        // 0668: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 066b: ldc_w -77830208
        // 066e: if_icmpne 1e9d
        // 0671: ldc_w 636007844
        // 0674: wide iload 295
        // 0678: ixor
        // 0679: wide istore 295
        // 067d: aload 1
        // 067e: astore 48
        // 0680: ldc_w 981678429
        // 0683: wide iload 295
        // 0687: ixor
        // 0688: i2b
        // 0689: istore 154
        // 068b: aload 48
        // 068d: iload 154
        // 068f: aaload
        // 0690: astore 49
        // 0692: aload 49
        // 0694: astore 14
        // 0696: wide iload 295
        // 069a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 069d: ldc_w -736507167
        // 06a0: if_icmpne 1f65
        // 06a3: ldc_w 713976186
        // 06a6: wide iload 295
        // 06aa: ixor
        // 06ab: wide istore 295
        // 06af: aload 13
        // 06b1: astore 50
        // 06b3: aload 14
        // 06b5: astore 155
        // 06b7: aload 50
        // 06b9: aload 155
        // 06bb: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
        // 06be: istore 51
        // 06c0: iload 51
        // 06c2: ldc_w 269307942
        // 06c5: wide iload 295
        // 06c9: ixor
        // 06ca: if_icmpeq 1927
        // 06cd: wide iload 295
        // 06d1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 06d4: ldc_w -2140503760
        // 06d7: if_icmpne 1dcc
        // 06da: ldc_w 1847518780
        // 06dd: wide iload 295
        // 06e1: ixor
        // 06e2: wide istore 295
        // 06e6: ldc_w 2115221019
        // 06e9: wide iload 295
        // 06ed: ixor
        // 06ee: i2b
        // 06ef: istore 52
        // 06f1: iload 52
        // 06f3: istore 10
        // 06f5: wide iload 295
        // 06f9: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 06fc: ldc_w -258101037
        // 06ff: if_icmpne 2d44
        // 0702: ldc_w 2134741586
        // 0705: wide iload 295
        // 0709: ixor
        // 070a: wide istore 295
        // 070e: ldc_w 19801160
        // 0711: wide iload 295
        // 0715: ixor
        // 0716: i2b
        // 0717: istore 53
        // 0719: iload 53
        // 071b: istore 15
        // 071d: wide iload 295
        // 0721: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0724: ldc_w 158409280
        // 0727: if_icmpne 3296
        // 072a: ldc_w 631103942
        // 072d: wide iload 295
        // 0731: ixor
        // 0732: wide istore 295
        // 0736: invokestatic a/C8.m42 ()[B
        // 0739: invokestatic a/C8.m19 ()[B
        // 073c: wide iload 295
        // 0740: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 0743: astore 54
        // 0745: aload 1
        // 0746: astore 156
        // 0748: ldc_w 615761292
        // 074b: wide iload 295
        // 074f: ixor
        // 0750: i2b
        // 0751: istore 229
        // 0753: getstatic a/C259.sendSuccess Z
        // 0756: istore 5
        // 0758: iload 5
        // 075a: ldc_w 615761294
        // 075d: wide iload 295
        // 0761: ixor
        // 0762: if_icmpeq 0ba8
        // 0765: wide iload 295
        // 0769: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 076c: ldc_w 631123057
        // 076f: if_icmpne 26ed
        // 0772: ldc_w 334556847
        // 0775: wide iload 295
        // 0779: ixor
        // 077a: wide istore 295
        // 077e: aload 1
        // 077f: wide astore 272
        // 0783: wide aload 272
        // 0787: arraylength
        // 0788: wide istore 276
        // 078c: wide iload 295
        // 0790: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0793: ldc_w -1172743927
        // 0796: if_icmpne 1d68
        // 0799: goto 1703
        // 079c: aload 1
        // 079d: wide astore 274
        // 07a1: wide aload 274
        // 07a5: arraylength
        // 07a6: wide istore 275
        // 07aa: ldc_w 304106923
        // 07ad: wide iload 295
        // 07b1: ixor
        // 07b2: i2b
        // 07b3: istore 6
        // 07b5: wide iload 275
        // 07b9: iload 6
        // 07bb: isub
        // 07bc: wide istore 276
        // 07c0: wide iload 295
        // 07c4: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 07c7: ldc_w -1862111920
        // 07ca: if_icmpne 1e9d
        // 07cd: ldc_w 1976552683
        // 07d0: wide iload 295
        // 07d4: ixor
        // 07d5: wide istore 295
        // 07d9: aload 156
        // 07db: iload 229
        // 07dd: wide iload 276
        // 07e1: invokestatic java/util/Arrays.copyOfRange ([Ljava/lang/Object;II)[Ljava/lang/Object;
        // 07e4: astore 157
        // 07e6: aload 157
        // 07e8: checkcast [Ljava/lang/CharSequence;
        // 07eb: astore 158
        // 07ed: wide iload 295
        // 07f1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 07f4: ldc_w 1065093643
        // 07f7: if_icmpne 1e30
        // 07fa: ldc_w 1823033346
        // 07fd: wide iload 295
        // 0801: ixor
        // 0802: wide istore 295
        // 0806: aload 54
        // 0808: aload 158
        // 080a: invokestatic java/lang/String.join (Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)Ljava/lang/String;
        // 080d: astore 55
        // 080f: aload 55
        // 0811: astore 16
        // 0813: wide iload 295
        // 0817: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 081a: ldc_w 1513507352
        // 081d: if_icmpne 3372
        // 0820: ldc_w 304308571
        // 0823: wide iload 295
        // 0827: ixor
        // 0828: wide istore 295
        // 082c: aload 12
        // 082e: astore 56
        // 0830: aload 56
        // 0832: instanceof a/C53
        // 0835: istore 57
        // 0837: iload 57
        // 0839: ldc_w 426092568
        // 083c: wide iload 295
        // 0840: ixor
        // 0841: if_icmpeq 16f4
        // 0844: wide iload 295
        // 0848: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 084b: ldc_w -886226752
        // 084e: if_icmpne 1d9a
        // 0851: ldc_w 1253641122
        // 0854: wide iload 295
        // 0858: ixor
        // 0859: wide istore 295
        // 085d: aload 12
        // 085f: astore 58
        // 0861: aload 58
        // 0863: checkcast a/C53
        // 0866: astore 59
        // 0868: aload 59
        // 086a: astore 17
        // 086c: wide iload 295
        // 0870: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0873: ldc_w -1629151790
        // 0876: if_icmpne 2d44
        // 0879: ldc_w 90990196
        // 087c: wide iload 295
        // 0880: ixor
        // 0881: wide istore 295
        // 0885: aload 17
        // 0887: astore 60
        // 0889: aload 60
        // 088b: getfield a/C53.modes Ljava/util/List;
        // 088e: astore 61
        // 0890: aload 61
        // 0892: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
        // 0897: astore 62
        // 0899: aload 62
        // 089b: astore 18
        // 089d: wide iload 295
        // 08a1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 08a4: ldc_w -1249497486
        // 08a7: if_icmpne 30ec
        // 08aa: ldc_w 775251490
        // 08ad: wide iload 295
        // 08b1: ixor
        // 08b2: wide istore 295
        // 08b6: aload 18
        // 08b8: astore 63
        // 08ba: aload 63
        // 08bc: invokeinterface java/util/Iterator.hasNext ()Z 1
        // 08c1: istore 64
        // 08c3: iload 64
        // 08c5: ldc_w 2022024172
        // 08c8: wide iload 295
        // 08cc: ixor
        // 08cd: if_icmpeq 17cc
        // 08d0: wide iload 295
        // 08d4: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 08d7: ldc_w -1003675805
        // 08da: if_icmpne 39d8
        // 08dd: ldc_w 129421779
        // 08e0: wide iload 295
        // 08e4: ixor
        // 08e5: wide istore 295
        // 08e9: aload 18
        // 08eb: astore 65
        // 08ed: aload 65
        // 08ef: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
        // 08f4: astore 66
        // 08f6: aload 66
        // 08f8: checkcast java/lang/String
        // 08fb: astore 67
        // 08fd: aload 67
        // 08ff: astore 19
        // 0901: wide iload 295
        // 0905: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0908: ldc_w -107245061
        // 090b: if_icmpne 397e
        // 090e: ldc_w 262295914
        // 0911: wide iload 295
        // 0915: ixor
        // 0916: wide istore 295
        // 091a: aload 19
        // 091c: astore 68
        // 091e: aload 16
        // 0920: astore 159
        // 0922: aload 68
        // 0924: aload 159
        // 0926: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
        // 0929: istore 69
        // 092b: iload 69
        // 092d: ldc_w 1888559957
        // 0930: wide iload 295
        // 0934: ixor
        // 0935: if_icmpeq 1829
        // 0938: wide iload 295
        // 093c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 093f: ldc_w -2071389525
        // 0942: if_icmpne 2e8c
        // 0945: ldc_w 2109826056
        // 0948: wide iload 295
        // 094c: ixor
        // 094d: wide istore 295
        // 0951: aload 17
        // 0953: astore 70
        // 0955: aload 19
        // 0957: astore 160
        // 0959: aload 70
        // 095b: aload 160
        // 095d: invokevirtual a/C53.setCurrentMode (Ljava/lang/String;)V
        // 0960: wide iload 295
        // 0964: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0967: ldc_w 1786919656
        // 096a: if_icmpne 1dfe
        // 096d: ldc_w 371760255
        // 0970: wide iload 295
        // 0974: ixor
        // 0975: wide istore 295
        // 0979: ldc_w 460905251
        // 097c: wide iload 295
        // 0980: ixor
        // 0981: i2b
        // 0982: istore 71
        // 0984: iload 71
        // 0986: istore 15
        // 0988: wide iload 295
        // 098c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 098f: ldc_w -607725296
        // 0992: if_icmpne 32f0
        // 0995: ldc_w 1586237386
        // 0998: wide iload 295
        // 099c: ixor
        // 099d: wide istore 295
        // 09a1: wide iload 295
        // 09a5: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 09a8: ldc_w 799450946
        // 09ab: if_icmpne 2450
        // 09ae: goto 186b
        // 09b1: wide iload 295
        // 09b5: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 09b8: ldc_w 1137381586
        // 09bb: if_icmpne 1f65
        // 09be: goto 0b11
        // 09c1: iload 15
        // 09c3: istore 72
        // 09c5: iload 72
        // 09c7: ldc_w 1930345647
        // 09ca: wide iload 295
        // 09ce: ixor
        // 09cf: if_icmpne 181a
        // 09d2: wide iload 295
        // 09d6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 09d9: ldc_w -1737104005
        // 09dc: if_icmpne 31e3
        // 09df: ldc_w 548599997
        // 09e2: wide iload 295
        // 09e6: ixor
        // 09e7: wide istore 295
        // 09eb: aload 0
        // 09ec: astore 73
        // 09ee: invokestatic a/C8.m20 ()[B
        // 09f1: invokestatic a/C8.m19 ()[B
        // 09f4: wide iload 295
        // 09f8: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 09fb: astore 161
        // 09fd: aload 73
        // 09ff: aload 161
        // 0a01: invokevirtual a/C8.sendChatError (Ljava/lang/String;)V
        // 0a04: wide iload 295
        // 0a08: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0a0b: ldc_w -1646124910
        // 0a0e: if_icmpne 26ed
        // 0a11: ldc_w 1089828611
        // 0a14: wide iload 295
        // 0a18: ixor
        // 0a19: wide istore 295
        // 0a1d: aload 12
        // 0a1f: astore 74
        // 0a21: aload 74
        // 0a23: instanceof a/C61
        // 0a26: istore 75
        // 0a28: iload 75
        // 0a2a: ldc_w 323564305
        // 0a2d: wide iload 295
        // 0a31: ixor
        // 0a32: if_icmpeq 0c83
        // 0a35: wide iload 295
        // 0a39: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0a3c: ldc_w -1706452856
        // 0a3f: if_icmpne 2e8c
        // 0a42: ldc_w 520375032
        // 0a45: wide iload 295
        // 0a49: ixor
        // 0a4a: wide istore 295
        // 0a4e: aload 12
        // 0a50: astore 76
        // 0a52: aload 76
        // 0a54: checkcast a/C61
        // 0a57: astore 77
        // 0a59: aload 77
        // 0a5b: wide astore 281
        // 0a5f: wide iload 295
        // 0a63: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0a66: ldc_w 1651232584
        // 0a69: if_icmpne 32f0
        // 0a6c: ldc_w 51607522
        // 0a6f: wide iload 295
        // 0a73: ixor
        // 0a74: wide istore 295
        // 0a78: aload 16
        // 0a7a: astore 78
        // 0a7c: aload 78
        // 0a7e: invokestatic java/lang/Double.parseDouble (Ljava/lang/String;)D
        // 0a81: dstore 79
        // 0a83: dload 79
        // 0a85: wide dstore 286
        // 0a89: wide iload 295
        // 0a8d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0a90: ldc_w 2062577752
        // 0a93: if_icmpne 1d36
        // 0a96: ldc_w 1161901124
        // 0a99: wide iload 295
        // 0a9d: ixor
        // 0a9e: wide istore 295
        // 0aa2: wide iload 295
        // 0aa6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0aa9: ldc_w 1358549626
        // 0aac: if_icmpne 1cf0
        // 0aaf: goto 0bb9
        // 0ab2: astore 81
        // 0ab4: aload 81
        // 0ab6: astore 20
        // 0ab8: wide iload 295
        // 0abc: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0abf: ldc_w -2088586526
        // 0ac2: if_icmpne 2a88
        // 0ac5: ldc_w 720778443
        // 0ac8: wide iload 295
        // 0acc: ixor
        // 0acd: wide istore 295
        // 0ad1: aload 0
        // 0ad2: astore 82
        // 0ad4: invokestatic a/C8.m38 ()[B
        // 0ad7: invokestatic a/C8.m19 ()[B
        // 0ada: wide iload 295
        // 0ade: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 0ae1: astore 162
        // 0ae3: aload 82
        // 0ae5: aload 162
        // 0ae7: invokevirtual a/C8.sendChatError (Ljava/lang/String;)V
        // 0aea: wide iload 295
        // 0aee: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0af1: ldc_w -734849861
        // 0af4: if_icmpne 3924
        // 0af7: ldc_w 1725067850
        // 0afa: wide iload 295
        // 0afe: ixor
        // 0aff: wide istore 295
        // 0b03: return
        // 0b04: nop
        // 0b05: nop
        // 0b06: nop
        // 0b07: nop
        // 0b08: nop
        // 0b09: nop
        // 0b0a: nop
        // 0b0b: nop
        // 0b0c: nop
        // 0b0d: nop
        // 0b0e: nop
        // 0b0f: nop
        // 0b10: athrow
        // 0b11: wide iload 295
        // 0b15: ldc_w 943924536
        // 0b18: invokestatic a/C8.m56 (II)I
        // 0b1b: wide istore 295
        // 0b1f: wide iload 295
        // 0b23: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 0b26: ldc_w 158374379
        // 0b29: if_icmpeq 0b3b
        // 0b2c: aconst_null
        // 0b2d: athrow
        // 0b2e: nop
        // 0b2f: nop
        // 0b30: nop
        // 0b31: nop
        // 0b32: nop
        // 0b33: nop
        // 0b34: nop
        // 0b35: nop
        // 0b36: nop
        // 0b37: nop
        // 0b38: nop
        // 0b39: nop
        // 0b3a: athrow
        // 0b3b: new java/io/IOException
        // 0b3e: dup
        // 0b3f: invokespecial java/io/IOException.<init> ()V
        // 0b42: athrow
        // 0b43: nop
        // 0b44: nop
        // 0b45: nop
        // 0b46: nop
        // 0b47: nop
        // 0b48: nop
        // 0b49: nop
        // 0b4a: nop
        // 0b4b: nop
        // 0b4c: nop
        // 0b4d: nop
        // 0b4e: nop
        // 0b4f: athrow
        // 0b50: wide iload 295
        // 0b54: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 0b57: lookupswitch 4555 2 -2116929261 25 339169456 40
        // 0b70: ldc_w 1261163111
        // 0b73: wide iload 295
        // 0b77: ixor
        // 0b78: wide istore 295
        // 0b7c: goto 0b8b
        // 0b7f: ldc_w 966229843
        // 0b82: wide iload 295
        // 0b86: ixor
        // 0b87: wide istore 295
        // 0b8b: pop
        // 0b8c: wide iload 295
        // 0b90: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0b93: ldc_w -661870039
        // 0b96: if_icmpne 3372
        // 0b99: ldc_w 1133786793
        // 0b9c: wide iload 295
        // 0ba0: ixor
        // 0ba1: wide istore 295
        // 0ba5: goto 08b6
        // 0ba8: wide iload 295
        // 0bac: ldc_w 915638308
        // 0baf: invokestatic a/C8.m56 (II)I
        // 0bb2: wide istore 295
        // 0bb6: goto 079c
        // 0bb9: wide iload 295
        // 0bbd: ldc_w 28379993
        // 0bc0: invokestatic a/C8.m56 (II)I
        // 0bc3: wide istore 295
        // 0bc7: wide iload 295
        // 0bcb: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 0bce: ldc_w 44119220
        // 0bd1: if_icmpeq 0be3
        // 0bd4: aconst_null
        // 0bd5: athrow
        // 0bd6: nop
        // 0bd7: nop
        // 0bd8: nop
        // 0bd9: nop
        // 0bda: nop
        // 0bdb: nop
        // 0bdc: nop
        // 0bdd: nop
        // 0bde: nop
        // 0bdf: nop
        // 0be0: nop
        // 0be1: nop
        // 0be2: athrow
        // 0be3: new java/io/IOException
        // 0be6: dup
        // 0be7: invokespecial java/io/IOException.<init> ()V
        // 0bea: athrow
        // 0beb: nop
        // 0bec: nop
        // 0bed: nop
        // 0bee: nop
        // 0bef: nop
        // 0bf0: nop
        // 0bf1: nop
        // 0bf2: nop
        // 0bf3: nop
        // 0bf4: nop
        // 0bf5: nop
        // 0bf6: nop
        // 0bf7: athrow
        // 0bf8: wide iload 295
        // 0bfc: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 0bff: lookupswitch 4906 2 -330095293 25 1567721650 40
        // 0c18: ldc_w 178239063
        // 0c1b: wide iload 295
        // 0c1f: ixor
        // 0c20: wide istore 295
        // 0c24: goto 0c35
        // 0c27: wide iload 295
        // 0c2b: ldc_w 1018946537
        // 0c2e: invokestatic a/C8.m56 (II)I
        // 0c31: wide istore 295
        // 0c35: pop
        // 0c36: wide iload 295
        // 0c3a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0c3d: ldc_w -1196517381
        // 0c40: if_icmpne 1f33
        // 0c43: wide iload 295
        // 0c47: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 0c4a: lookupswitch 5730 4 112869339 42 455296612 -7 943600297 74 1529078996 5730
        // 0c74: ldc_w 161267069
        // 0c77: wide iload 295
        // 0c7b: ixor
        // 0c7c: wide istore 295
        // 0c80: goto 0c94
        // 0c83: wide iload 295
        // 0c87: ldc_w 296491765
        // 0c8a: invokestatic a/C8.m56 (II)I
        // 0c8d: wide istore 295
        // 0c91: goto 0e33
        // 0c94: wide aload 281
        // 0c98: astore 87
        // 0c9a: wide dload 286
        // 0c9e: dstore 167
        // 0ca0: aload 87
        // 0ca2: dload 167
        // 0ca4: invokevirtual a/C61.setValue (D)V
        // 0ca7: wide iload 295
        // 0cab: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0cae: ldc_w -196379629
        // 0cb1: if_icmpne 2450
        // 0cb4: ldc_w 1619095280
        // 0cb7: wide iload 295
        // 0cbb: ixor
        // 0cbc: wide istore 295
        // 0cc0: aload 0
        // 0cc1: astore 88
        // 0cc3: new java/lang/StringBuilder
        // 0cc6: astore 169
        // 0cc8: aload 169
        // 0cca: invokespecial java/lang/StringBuilder.<init> ()V
        // 0ccd: wide aload 281
        // 0cd1: astore 233
        // 0cd3: aload 233
        // 0cd5: invokevirtual a/C61.getValue ()Ljava/lang/Double;
        // 0cd8: astore 234
        // 0cda: aload 169
        // 0cdc: aload 234
        // 0cde: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // 0ce1: astore 170
        // 0ce3: invokestatic a/C8.m35 ()[B
        // 0ce6: invokestatic a/C8.m19 ()[B
        // 0ce9: wide iload 295
        // 0ced: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 0cf0: astore 235
        // 0cf2: aload 170
        // 0cf4: aload 235
        // 0cf6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 0cf9: astore 171
        // 0cfb: aload 171
        // 0cfd: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
        // 0d00: astore 172
        // 0d02: aload 88
        // 0d04: aload 172
        // 0d06: invokevirtual a/C8.sendChatWithInfo (Ljava/lang/String;)V
        // 0d09: wide iload 295
        // 0d0d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0d10: ldc_w -264238192
        // 0d13: if_icmpne 2342
        // 0d16: ldc_w 727871279
        // 0d19: wide iload 295
        // 0d1d: ixor
        // 0d1e: wide istore 295
        // 0d22: aload 13
        // 0d24: astore 89
        // 0d26: invokestatic a/C8.m21 ()[B
        // 0d29: invokestatic a/C8.m19 ()[B
        // 0d2c: wide iload 295
        // 0d30: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 0d33: astore 173
        // 0d35: invokestatic a/C8.m22 ()[B
        // 0d38: invokestatic a/C8.m19 ()[B
        // 0d3b: wide iload 295
        // 0d3f: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 0d42: astore 236
        // 0d44: aload 89
        // 0d46: aload 173
        // 0d48: aload 236
        // 0d4a: invokevirtual java/lang/String.replaceAll (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        // 0d4d: astore 90
        // 0d4f: aload 90
        // 0d51: wide astore 278
        // 0d55: wide iload 295
        // 0d59: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0d5c: ldc_w -1420594455
        // 0d5f: if_icmpne 3a81
        // 0d62: ldc_w 92262635
        // 0d65: wide iload 295
        // 0d69: ixor
        // 0d6a: wide istore 295
        // 0d6e: aload 0
        // 0d6f: astore 91
        // 0d71: new java/lang/StringBuilder
        // 0d74: astore 174
        // 0d76: aload 174
        // 0d78: invokespecial java/lang/StringBuilder.<init> ()V
        // 0d7b: invokestatic a/C8.m30 ()[B
        // 0d7e: invokestatic a/C8.m19 ()[B
        // 0d81: wide iload 295
        // 0d85: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 0d88: astore 237
        // 0d8a: aload 174
        // 0d8c: aload 237
        // 0d8e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 0d91: astore 175
        // 0d93: aload 8
        // 0d95: astore 238
        // 0d97: aload 238
        // 0d99: invokevirtual a/C73.getName ()Ljava/lang/String;
        // 0d9c: astore 239
        // 0d9e: aload 175
        // 0da0: aload 239
        // 0da2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 0da5: astore 176
        // 0da7: invokestatic a/C8.m31 ()[B
        // 0daa: invokestatic a/C8.m19 ()[B
        // 0dad: wide iload 295
        // 0db1: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 0db4: astore 240
        // 0db6: aload 176
        // 0db8: aload 240
        // 0dba: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 0dbd: astore 177
        // 0dbf: wide aload 278
        // 0dc3: astore 241
        // 0dc5: aload 177
        // 0dc7: aload 241
        // 0dc9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 0dcc: astore 178
        // 0dce: invokestatic a/C8.m32 ()[B
        // 0dd1: invokestatic a/C8.m19 ()[B
        // 0dd4: wide iload 295
        // 0dd8: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 0ddb: astore 242
        // 0ddd: aload 178
        // 0ddf: aload 242
        // 0de1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 0de4: astore 179
        // 0de6: wide aload 281
        // 0dea: astore 243
        // 0dec: aload 243
        // 0dee: invokevirtual a/C61.getValue ()Ljava/lang/Double;
        // 0df1: astore 244
        // 0df3: aload 179
        // 0df5: aload 244
        // 0df7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
        // 0dfa: astore 180
        // 0dfc: aload 180
        // 0dfe: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
        // 0e01: astore 181
        // 0e03: aload 91
        // 0e05: aload 181
        // 0e07: invokevirtual a/C8.sendChatWithPrefix (Ljava/lang/String;)V
        // 0e0a: wide iload 295
        // 0e0e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0e11: ldc_w -2136083023
        // 0e14: if_icmpne 241e
        // 0e17: ldc_w 550048397
        // 0e1a: wide iload 295
        // 0e1e: ixor
        // 0e1f: wide istore 295
        // 0e23: wide iload 295
        // 0e27: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0e2a: ldc_w -2031787560
        // 0e2d: if_icmpne 26ed
        // 0e30: goto 118f
        // 0e33: aload 12
        // 0e35: astore 94
        // 0e37: aload 94
        // 0e39: instanceof a/C469
        // 0e3c: istore 95
        // 0e3e: iload 95
        // 0e40: ldc_w 48572900
        // 0e43: wide iload 295
        // 0e47: ixor
        // 0e48: if_icmpeq 1180
        // 0e4b: wide iload 295
        // 0e4f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0e52: ldc_w 388583200
        // 0e55: if_icmpne 2450
        // 0e58: ldc_w 1679708076
        // 0e5b: wide iload 295
        // 0e5f: ixor
        // 0e60: wide istore 295
        // 0e64: aload 12
        // 0e66: astore 96
        // 0e68: aload 96
        // 0e6a: checkcast a/C469
        // 0e6d: astore 97
        // 0e6f: aload 97
        // 0e71: wide astore 282
        // 0e75: wide iload 295
        // 0e79: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0e7c: ldc_w 937112131
        // 0e7f: if_icmpne 227a
        // 0e82: ldc_w 411064076
        // 0e85: wide iload 295
        // 0e89: ixor
        // 0e8a: wide istore 295
        // 0e8e: wide aload 282
        // 0e92: astore 98
        // 0e94: aload 16
        // 0e96: astore 183
        // 0e98: aload 98
        // 0e9a: aload 183
        // 0e9c: invokevirtual a/C469.setString (Ljava/lang/String;)V
        // 0e9f: wide iload 295
        // 0ea3: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0ea6: ldc_w -203847133
        // 0ea9: if_icmpne 33cc
        // 0eac: ldc_w 189687041
        // 0eaf: wide iload 295
        // 0eb3: ixor
        // 0eb4: wide istore 295
        // 0eb8: ldc_w 1966429252
        // 0ebb: wide iload 295
        // 0ebf: ixor
        // 0ec0: i2b
        // 0ec1: istore 99
        // 0ec3: iload 99
        // 0ec5: istore 15
        // 0ec7: wide iload 295
        // 0ecb: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0ece: ldc_w -1448435157
        // 0ed1: if_icmpne 39d8
        // 0ed4: ldc_w 964900948
        // 0ed7: wide iload 295
        // 0edb: ixor
        // 0edc: wide istore 295
        // 0ee0: aload 12
        // 0ee2: astore 100
        // 0ee4: aload 100
        // 0ee6: instanceof a/C297
        // 0ee9: istore 101
        // 0eeb: iload 101
        // 0eed: ldc_w 1287023633
        // 0ef0: wide iload 295
        // 0ef4: ixor
        // 0ef5: if_icmpeq 116f
        // 0ef8: wide iload 295
        // 0efc: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0eff: ldc_w 1706254474
        // 0f02: if_icmpne 22de
        // 0f05: ldc_w 355199535
        // 0f08: wide iload 295
        // 0f0c: ixor
        // 0f0d: wide istore 295
        // 0f11: aload 12
        // 0f13: astore 102
        // 0f15: aload 102
        // 0f17: checkcast a/C297
        // 0f1a: astore 103
        // 0f1c: aload 103
        // 0f1e: wide astore 283
        // 0f22: wide iload 295
        // 0f26: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0f29: ldc_w -856935950
        // 0f2c: if_icmpne 31e3
        // 0f2f: ldc_w 1610055148
        // 0f32: wide iload 295
        // 0f36: ixor
        // 0f37: wide istore 295
        // 0f3b: wide aload 283
        // 0f3f: astore 104
        // 0f41: aload 16
        // 0f43: astore 184
        // 0f45: aload 184
        // 0f47: invokestatic java/lang/Boolean.parseBoolean (Ljava/lang/String;)Z
        // 0f4a: istore 185
        // 0f4c: aload 104
        // 0f4e: iload 185
        // 0f50: invokevirtual a/C297.setState (Z)V
        // 0f53: wide iload 295
        // 0f57: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0f5a: ldc_w 861396624
        // 0f5d: if_icmpne 2342
        // 0f60: ldc_w 1250499396
        // 0f63: wide iload 295
        // 0f67: ixor
        // 0f68: wide istore 295
        // 0f6c: ldc_w 1290002583
        // 0f6f: wide iload 295
        // 0f73: ixor
        // 0f74: i2b
        // 0f75: istore 105
        // 0f77: iload 105
        // 0f79: istore 15
        // 0f7b: wide iload 295
        // 0f7f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0f82: ldc_w 1730086066
        // 0f85: if_icmpne 2f18
        // 0f88: ldc_w 51570266
        // 0f8b: wide iload 295
        // 0f8f: ixor
        // 0f90: wide istore 295
        // 0f94: aload 12
        // 0f96: astore 106
        // 0f98: aload 106
        // 0f9a: instanceof a/C216
        // 0f9d: istore 107
        // 0f9f: iload 107
        // 0fa1: ldc_w 1341195980
        // 0fa4: wide iload 295
        // 0fa8: ixor
        // 0fa9: if_icmpeq 1239
        // 0fac: wide iload 295
        // 0fb0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0fb3: ldc_w 2139633250
        // 0fb6: if_icmpne 2310
        // 0fb9: ldc_w 2131300013
        // 0fbc: wide iload 295
        // 0fc0: ixor
        // 0fc1: wide istore 295
        // 0fc5: aload 12
        // 0fc7: astore 125
        // 0fc9: aload 125
        // 0fcb: checkcast a/C216
        // 0fce: astore 126
        // 0fd0: aload 126
        // 0fd2: wide astore 285
        // 0fd6: wide iload 295
        // 0fda: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0fdd: ldc_w -2017443063
        // 0fe0: if_icmpne 2bab
        // 0fe3: ldc_w 478869206
        // 0fe6: wide iload 295
        // 0fea: ixor
        // 0feb: wide istore 295
        // 0fef: aload 16
        // 0ff1: astore 127
        // 0ff3: invokestatic a/C8.m55 ()[B
        // 0ff6: invokestatic a/C8.m19 ()[B
        // 0ff9: wide iload 295
        // 0ffd: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 1000: astore 199
        // 1002: aload 127
        // 1004: aload 199
        // 1006: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
        // 1009: astore 128
        // 100b: aload 128
        // 100d: wide astore 289
        // 1011: wide iload 295
        // 1015: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1018: ldc_w 1670903225
        // 101b: if_icmpne 2590
        // 101e: ldc_w 63902590
        // 1021: wide iload 295
        // 1025: ixor
        // 1026: wide istore 295
        // 102a: wide aload 289
        // 102e: astore 129
        // 1030: ldc_w 800976329
        // 1033: wide iload 295
        // 1037: ixor
        // 1038: i2b
        // 1039: istore 200
        // 103b: aload 129
        // 103d: iload 200
        // 103f: aaload
        // 1040: astore 130
        // 1042: invokestatic a/C8.m51 ()[B
        // 1045: invokestatic a/C8.m19 ()[B
        // 1048: wide iload 295
        // 104c: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 104f: astore 201
        // 1051: invokestatic a/C8.m52 ()[B
        // 1054: invokestatic a/C8.m19 ()[B
        // 1057: wide iload 295
        // 105b: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 105e: astore 253
        // 1060: aload 130
        // 1062: aload 201
        // 1064: aload 253
        // 1066: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
        // 1069: astore 131
        // 106b: aload 131
        // 106d: wide astore 291
        // 1071: wide iload 295
        // 1075: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1078: ldc_w 2112843337
        // 107b: if_icmpne 2248
        // 107e: ldc_w 783065578
        // 1081: wide iload 295
        // 1085: ixor
        // 1086: wide istore 295
        // 108a: wide aload 285
        // 108e: astore 132
        // 1090: wide aload 291
        // 1094: astore 202
        // 1096: aload 132
        // 1098: aload 202
        // 109a: invokevirtual a/C216.getSetting (Ljava/lang/String;)La/C297;
        // 109d: astore 133
        // 109f: aload 133
        // 10a1: wide astore 292
        // 10a5: wide iload 295
        // 10a9: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 10ac: ldc_w 143286552
        // 10af: if_icmpne 26ed
        // 10b2: ldc_w 1717421810
        // 10b5: wide iload 295
        // 10b9: ixor
        // 10ba: wide istore 295
        // 10be: wide aload 292
        // 10c2: astore 134
        // 10c4: aload 134
        // 10c6: ifnonnull 122a
        // 10c9: wide iload 295
        // 10cd: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 10d0: ldc_w 979654283
        // 10d3: if_icmpne 23c4
        // 10d6: ldc_w 470372419
        // 10d9: wide iload 295
        // 10dd: ixor
        // 10de: wide istore 295
        // 10e2: aload 0
        // 10e3: astore 139
        // 10e5: new java/lang/StringBuilder
        // 10e8: astore 217
        // 10ea: aload 217
        // 10ec: invokespecial java/lang/StringBuilder.<init> ()V
        // 10ef: invokestatic a/C8.m23 ()[B
        // 10f2: invokestatic a/C8.m19 ()[B
        // 10f5: wide iload 295
        // 10f9: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 10fc: wide astore 266
        // 1100: aload 217
        // 1102: wide aload 266
        // 1106: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 1109: astore 218
        // 110b: wide aload 291
        // 110f: wide astore 267
        // 1113: aload 218
        // 1115: wide aload 267
        // 1119: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 111c: astore 219
        // 111e: invokestatic a/C8.m24 ()[B
        // 1121: invokestatic a/C8.m19 ()[B
        // 1124: wide iload 295
        // 1128: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 112b: wide astore 268
        // 112f: aload 219
        // 1131: wide aload 268
        // 1135: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 1138: astore 220
        // 113a: aload 220
        // 113c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
        // 113f: astore 221
        // 1141: aload 139
        // 1143: aload 221
        // 1145: invokevirtual a/C8.sendChatError (Ljava/lang/String;)V
        // 1148: wide iload 295
        // 114c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 114f: ldc_w -634465133
        // 1152: if_icmpne 2342
        // 1155: ldc_w 1416167832
        // 1158: wide iload 295
        // 115c: ixor
        // 115d: wide istore 295
        // 1161: return
        // 1162: nop
        // 1163: nop
        // 1164: nop
        // 1165: nop
        // 1166: nop
        // 1167: nop
        // 1168: nop
        // 1169: nop
        // 116a: nop
        // 116b: nop
        // 116c: nop
        // 116d: nop
        // 116e: athrow
        // 116f: wide iload 295
        // 1173: ldc_w 55012061
        // 1176: invokestatic a/C8.m56 (II)I
        // 1179: wide istore 295
        // 117d: goto 0f94
        // 1180: ldc_w 1314080245
        // 1183: wide iload 295
        // 1187: ixor
        // 1188: wide istore 295
        // 118c: goto 0ee0
        // 118f: wide iload 295
        // 1193: ldc_w 1788725657
        // 1196: invokestatic a/C8.m56 (II)I
        // 1199: wide istore 295
        // 119d: wide iload 295
        // 11a1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 11a4: ldc_w 215928488
        // 11a7: if_icmpeq 11b9
        // 11aa: aconst_null
        // 11ab: athrow
        // 11ac: nop
        // 11ad: nop
        // 11ae: nop
        // 11af: nop
        // 11b0: nop
        // 11b1: nop
        // 11b2: nop
        // 11b3: nop
        // 11b4: nop
        // 11b5: nop
        // 11b6: nop
        // 11b7: nop
        // 11b8: athrow
        // 11b9: new java/io/IOException
        // 11bc: dup
        // 11bd: invokespecial java/io/IOException.<init> ()V
        // 11c0: athrow
        // 11c1: nop
        // 11c2: nop
        // 11c3: nop
        // 11c4: nop
        // 11c5: nop
        // 11c6: nop
        // 11c7: nop
        // 11c8: nop
        // 11c9: nop
        // 11ca: nop
        // 11cb: nop
        // 11cc: nop
        // 11cd: athrow
        // 11ce: wide iload 295
        // 11d2: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 11d5: lookupswitch 3602 2 -771019501 27 1634442136 42
        // 11f0: ldc_w 1343841940
        // 11f3: wide iload 295
        // 11f7: ixor
        // 11f8: wide istore 295
        // 11fc: goto 120b
        // 11ff: ldc_w 645230661
        // 1202: wide iload 295
        // 1206: ixor
        // 1207: wide istore 295
        // 120b: pop
        // 120c: wide iload 295
        // 1210: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1213: ldc_w 1388321201
        // 1216: if_icmpne 1ff1
        // 1219: wide iload 295
        // 121d: ldc_w 876662696
        // 1220: invokestatic a/C8.m56 (II)I
        // 1223: wide istore 295
        // 1227: goto 1ace
        // 122a: ldc_w 230551512
        // 122d: wide iload 295
        // 1231: ixor
        // 1232: wide istore 295
        // 1236: goto 124a
        // 1239: wide iload 295
        // 123d: ldc_w 212556797
        // 1240: invokestatic a/C8.m56 (II)I
        // 1243: wide istore 295
        // 1247: goto 13fe
        // 124a: wide aload 292
        // 124e: astore 135
        // 1250: wide aload 289
        // 1254: astore 203
        // 1256: ldc_w 1794204936
        // 1259: wide iload 295
        // 125d: ixor
        // 125e: i2b
        // 125f: istore 254
        // 1261: aload 203
        // 1263: iload 254
        // 1265: aaload
        // 1266: astore 204
        // 1268: aload 204
        // 126a: invokestatic java/lang/Boolean.parseBoolean (Ljava/lang/String;)Z
        // 126d: istore 205
        // 126f: aload 135
        // 1271: iload 205
        // 1273: invokevirtual a/C297.setState (Z)V
        // 1276: wide iload 295
        // 127a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 127d: ldc_w 1468737611
        // 1280: if_icmpne 25f4
        // 1283: ldc_w 1176706811
        // 1286: wide iload 295
        // 128a: ixor
        // 128b: wide istore 295
        // 128f: aload 13
        // 1291: astore 136
        // 1293: invokestatic a/C8.m47 ()[B
        // 1296: invokestatic a/C8.m19 ()[B
        // 1299: wide iload 295
        // 129d: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 12a0: astore 206
        // 12a2: invokestatic a/C8.m48 ()[B
        // 12a5: invokestatic a/C8.m19 ()[B
        // 12a8: wide iload 295
        // 12ac: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 12af: astore 255
        // 12b1: aload 136
        // 12b3: aload 206
        // 12b5: aload 255
        // 12b7: invokevirtual java/lang/String.replaceAll (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        // 12ba: astore 137
        // 12bc: aload 137
        // 12be: wide astore 280
        // 12c2: wide iload 295
        // 12c6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 12c9: ldc_w 1720967057
        // 12cc: if_icmpne 252c
        // 12cf: ldc_w 206565966
        // 12d2: wide iload 295
        // 12d6: ixor
        // 12d7: wide istore 295
        // 12db: aload 0
        // 12dc: astore 138
        // 12de: new java/lang/StringBuilder
        // 12e1: astore 207
        // 12e3: aload 207
        // 12e5: invokespecial java/lang/StringBuilder.<init> ()V
        // 12e8: invokestatic a/C8.m25 ()[B
        // 12eb: invokestatic a/C8.m19 ()[B
        // 12ee: wide iload 295
        // 12f2: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 12f5: wide astore 256
        // 12f9: aload 207
        // 12fb: wide aload 256
        // 12ff: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 1302: astore 208
        // 1304: aload 8
        // 1306: wide astore 257
        // 130a: wide aload 257
        // 130e: invokevirtual a/C73.getName ()Ljava/lang/String;
        // 1311: wide astore 258
        // 1315: aload 208
        // 1317: wide aload 258
        // 131b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 131e: astore 209
        // 1320: invokestatic a/C8.m26 ()[B
        // 1323: invokestatic a/C8.m19 ()[B
        // 1326: wide iload 295
        // 132a: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 132d: wide astore 259
        // 1331: aload 209
        // 1333: wide aload 259
        // 1337: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 133a: astore 210
        // 133c: wide aload 280
        // 1340: wide astore 260
        // 1344: aload 210
        // 1346: wide aload 260
        // 134a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 134d: astore 211
        // 134f: invokestatic a/C8.m27 ()[B
        // 1352: invokestatic a/C8.m19 ()[B
        // 1355: wide iload 295
        // 1359: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 135c: wide astore 261
        // 1360: aload 211
        // 1362: wide aload 261
        // 1366: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 1369: astore 212
        // 136b: wide aload 291
        // 136f: wide astore 262
        // 1373: aload 212
        // 1375: wide aload 262
        // 1379: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 137c: astore 213
        // 137e: invokestatic a/C8.m28 ()[B
        // 1381: invokestatic a/C8.m19 ()[B
        // 1384: wide iload 295
        // 1388: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 138b: wide astore 263
        // 138f: aload 213
        // 1391: wide aload 263
        // 1395: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 1398: astore 214
        // 139a: wide aload 289
        // 139e: wide astore 264
        // 13a2: ldc_w 547195325
        // 13a5: wide iload 295
        // 13a9: ixor
        // 13aa: i2b
        // 13ab: wide istore 273
        // 13af: wide aload 264
        // 13b3: wide iload 273
        // 13b7: aaload
        // 13b8: wide astore 265
        // 13bc: aload 214
        // 13be: wide aload 265
        // 13c2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 13c5: astore 215
        // 13c7: aload 215
        // 13c9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
        // 13cc: astore 216
        // 13ce: aload 138
        // 13d0: aload 216
        // 13d2: invokevirtual a/C8.sendChatWithPrefix (Ljava/lang/String;)V
        // 13d5: wide iload 295
        // 13d9: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 13dc: ldc_w 82595297
        // 13df: if_icmpne 2d44
        // 13e2: ldc_w 211259101
        // 13e5: wide iload 295
        // 13e9: ixor
        // 13ea: wide istore 295
        // 13ee: wide iload 295
        // 13f2: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 13f5: ldc_w 1615870729
        // 13f8: if_icmpne 3296
        // 13fb: goto 15e8
        // 13fe: aload 12
        // 1400: astore 108
        // 1402: aload 108
        // 1404: instanceof a/C97
        // 1407: istore 109
        // 1409: iload 109
        // 140b: ldc_w 1129995569
        // 140e: wide iload 295
        // 1412: ixor
        // 1413: if_icmpeq 16e3
        // 1416: wide iload 295
        // 141a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 141d: ldc_w 450029962
        // 1420: if_icmpne 29ca
        // 1423: ldc_w 1000943532
        // 1426: wide iload 295
        // 142a: ixor
        // 142b: wide istore 295
        // 142f: aload 12
        // 1431: astore 110
        // 1433: aload 110
        // 1435: checkcast a/C97
        // 1438: astore 111
        // 143a: aload 111
        // 143c: wide astore 284
        // 1440: wide iload 295
        // 1444: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1447: ldc_w -946105109
        // 144a: if_icmpne 24d2
        // 144d: ldc_w 1598165037
        // 1450: wide iload 295
        // 1454: ixor
        // 1455: wide istore 295
        // 1459: new java/lang/StringBuilder
        // 145c: astore 112
        // 145e: aload 112
        // 1460: invokespecial java/lang/StringBuilder.<init> ()V
        // 1463: invokestatic a/C8.m50 ()[B
        // 1466: invokestatic a/C8.m19 ()[B
        // 1469: wide iload 295
        // 146d: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 1470: astore 186
        // 1472: aload 112
        // 1474: aload 186
        // 1476: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 1479: astore 113
        // 147b: aload 16
        // 147d: astore 187
        // 147f: aload 113
        // 1481: aload 187
        // 1483: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 1486: astore 114
        // 1488: aload 114
        // 148a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
        // 148d: astore 115
        // 148f: aload 115
        // 1491: invokestatic java/awt/Color.decode (Ljava/lang/String;)Ljava/awt/Color;
        // 1494: astore 116
        // 1496: aload 116
        // 1498: wide astore 288
        // 149c: wide iload 295
        // 14a0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 14a3: ldc_w 1032525185
        // 14a6: if_icmpne 2626
        // 14a9: ldc_w 1346465419
        // 14ac: wide iload 295
        // 14b0: ixor
        // 14b1: wide istore 295
        // 14b5: wide iload 295
        // 14b9: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 14bc: ldc_w -1082105381
        // 14bf: if_icmpne 3011
        // 14c2: goto 1551
        // 14c5: astore 123
        // 14c7: aload 123
        // 14c9: wide astore 290
        // 14cd: wide iload 295
        // 14d1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 14d4: ldc_w 1696293777
        // 14d7: if_icmpne 252c
        // 14da: ldc_w 971825930
        // 14dd: wide iload 295
        // 14e1: ixor
        // 14e2: wide istore 295
        // 14e6: aload 0
        // 14e7: astore 124
        // 14e9: invokestatic a/C8.m41 ()[B
        // 14ec: invokestatic a/C8.m19 ()[B
        // 14ef: wide iload 295
        // 14f3: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 14f6: astore 198
        // 14f8: aload 124
        // 14fa: aload 198
        // 14fc: invokevirtual a/C8.sendChatError (Ljava/lang/String;)V
        // 14ff: wide iload 295
        // 1503: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1506: ldc_w -1434682432
        // 1509: if_icmpne 28c8
        // 150c: ldc_w 575923815
        // 150f: wide iload 295
        // 1513: ixor
        // 1514: wide istore 295
        // 1518: return
        // 1519: nop
        // 151a: nop
        // 151b: nop
        // 151c: nop
        // 151d: nop
        // 151e: nop
        // 151f: nop
        // 1520: nop
        // 1521: nop
        // 1522: nop
        // 1523: nop
        // 1524: nop
        // 1525: athrow
        // 1526: wide iload 295
        // 152a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 152d: tableswitch 4185 1032525185 1032525185 19
        // 1540: wide iload 295
        // 1544: ldc_w 185732802
        // 1547: invokestatic a/C8.m56 (II)I
        // 154a: wide istore 295
        // 154e: goto 14c5
        // 1551: wide iload 295
        // 1555: ldc_w 551522090
        // 1558: invokestatic a/C8.m56 (II)I
        // 155b: wide istore 295
        // 155f: wide iload 295
        // 1563: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 1566: ldc_w 149707487
        // 1569: if_icmpeq 157b
        // 156c: aconst_null
        // 156d: athrow
        // 156e: nop
        // 156f: nop
        // 1570: nop
        // 1571: nop
        // 1572: nop
        // 1573: nop
        // 1574: nop
        // 1575: nop
        // 1576: nop
        // 1577: nop
        // 1578: nop
        // 1579: nop
        // 157a: athrow
        // 157b: new java/lang/RuntimeException
        // 157e: dup
        // 157f: invokespecial java/lang/RuntimeException.<init> ()V
        // 1582: athrow
        // 1583: nop
        // 1584: nop
        // 1585: nop
        // 1586: nop
        // 1587: nop
        // 1588: nop
        // 1589: nop
        // 158a: nop
        // 158b: nop
        // 158c: nop
        // 158d: nop
        // 158e: nop
        // 158f: athrow
        // 1590: wide iload 295
        // 1594: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 1597: lookupswitch 4179 2 -1183049590 40 549567560 25
        // 15b0: ldc_w 302018168
        // 15b3: wide iload 295
        // 15b7: ixor
        // 15b8: wide istore 295
        // 15bc: goto 15cb
        // 15bf: ldc_w 1094179552
        // 15c2: wide iload 295
        // 15c6: ixor
        // 15c7: wide istore 295
        // 15cb: pop
        // 15cc: wide iload 295
        // 15d0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 15d3: ldc_w -1329410168
        // 15d6: if_icmpne 30ec
        // 15d9: ldc_w 1222153408
        // 15dc: wide iload 295
        // 15e0: ixor
        // 15e1: wide istore 295
        // 15e5: goto 1938
        // 15e8: wide iload 295
        // 15ec: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 15ef: lookupswitch 5744 4 54421313 53 66659352 -7 89342529 41 1119690189 5744
        // 1618: ldc_w 286328643
        // 161b: wide iload 295
        // 161f: ixor
        // 1620: wide istore 295
        // 1624: wide iload 295
        // 1628: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 162b: ldc_w 107244890
        // 162e: if_icmpeq 1640
        // 1631: aconst_null
        // 1632: athrow
        // 1633: nop
        // 1634: nop
        // 1635: nop
        // 1636: nop
        // 1637: nop
        // 1638: nop
        // 1639: nop
        // 163a: nop
        // 163b: nop
        // 163c: nop
        // 163d: nop
        // 163e: nop
        // 163f: athrow
        // 1640: new java/lang/IllegalAccessException
        // 1643: dup
        // 1644: invokespecial java/lang/IllegalAccessException.<init> ()V
        // 1647: athrow
        // 1648: nop
        // 1649: nop
        // 164a: nop
        // 164b: nop
        // 164c: nop
        // 164d: nop
        // 164e: nop
        // 164f: nop
        // 1650: nop
        // 1651: nop
        // 1652: nop
        // 1653: nop
        // 1654: athrow
        // 1655: wide iload 295
        // 1659: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 165c: lookupswitch 4132 2 -388497135 28 1494156955 43
        // 1678: ldc_w 1975573813
        // 167b: wide iload 295
        // 167f: ixor
        // 1680: wide istore 295
        // 1684: goto 1695
        // 1687: wide iload 295
        // 168b: ldc_w 603602372
        // 168e: invokestatic a/C8.m56 (II)I
        // 1691: wide istore 295
        // 1695: pop
        // 1696: wide iload 295
        // 169a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 169d: ldc_w 1189013690
        // 16a0: if_icmpne 26bb
        // 16a3: wide iload 295
        // 16a7: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 16aa: lookupswitch 4064 4 220836999 42 1716584606 -7 1880743012 1060 2023165976 4064
        // 16d4: ldc_w 1455624585
        // 16d7: wide iload 295
        // 16db: ixor
        // 16dc: wide istore 295
        // 16e0: goto 1ace
        // 16e3: wide iload 295
        // 16e7: ldc_w 127467870
        // 16ea: invokestatic a/C8.m56 (II)I
        // 16ed: wide istore 295
        // 16f1: goto 198c
        // 16f4: ldc_w 170695433
        // 16f7: wide iload 295
        // 16fb: ixor
        // 16fc: wide istore 295
        // 1700: goto 0a1d
        // 1703: wide iload 295
        // 1707: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 170a: lookupswitch 3078 4 124896419 3078 185734348 42 423480059 54 2069515407 -7
        // 1734: ldc_w 2117737691
        // 1737: wide iload 295
        // 173b: ixor
        // 173c: wide istore 295
        // 1740: wide iload 295
        // 1744: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 1747: ldc_w 240817421
        // 174a: if_icmpeq 175c
        // 174d: aconst_null
        // 174e: athrow
        // 174f: nop
        // 1750: nop
        // 1751: nop
        // 1752: nop
        // 1753: nop
        // 1754: nop
        // 1755: nop
        // 1756: nop
        // 1757: nop
        // 1758: nop
        // 1759: nop
        // 175a: nop
        // 175b: athrow
        // 175c: new java/lang/IllegalAccessException
        // 175f: dup
        // 1760: invokespecial java/lang/IllegalAccessException.<init> ()V
        // 1763: athrow
        // 1764: nop
        // 1765: nop
        // 1766: nop
        // 1767: nop
        // 1768: nop
        // 1769: nop
        // 176a: nop
        // 176b: nop
        // 176c: nop
        // 176d: nop
        // 176e: nop
        // 176f: nop
        // 1770: athrow
        // 1771: wide iload 295
        // 1775: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 1778: lookupswitch 1460 2 -1340040621 43 1271513042 28
        // 1794: ldc_w 970429080
        // 1797: wide iload 295
        // 179b: ixor
        // 179c: wide istore 295
        // 17a0: goto 17af
        // 17a3: ldc_w 111851048
        // 17a6: wide iload 295
        // 17aa: ixor
        // 17ab: wide istore 295
        // 17af: pop
        // 17b0: wide iload 295
        // 17b4: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 17b7: ldc_w -2055918829
        // 17ba: if_icmpne 32f0
        // 17bd: ldc_w 390145059
        // 17c0: wide iload 295
        // 17c4: ixor
        // 17c5: wide istore 295
        // 17c9: goto 07d9
        // 17cc: wide iload 295
        // 17d0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 17d3: lookupswitch 4471 4 159552796 41 586145500 -3602 1408089158 4471 1469469548 -7
        // 17fc: ldc_w 193666883
        // 17ff: wide iload 295
        // 1803: ixor
        // 1804: wide istore 295
        // 1808: goto 09c1
        // 180b: ldc_w 1651745907
        // 180e: wide iload 295
        // 1812: ixor
        // 1813: wide istore 295
        // 1817: goto 1ace
        // 181a: ldc_w 1615302590
        // 181d: wide iload 295
        // 1821: ixor
        // 1822: wide istore 295
        // 1826: goto 0a1d
        // 1829: wide iload 295
        // 182d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 1830: lookupswitch 7068 4 91671406 -3711 168082339 7068 169428197 44 1633846084 -7
        // 185c: ldc_w 954745167
        // 185f: wide iload 295
        // 1863: ixor
        // 1864: wide istore 295
        // 1868: goto 09b1
        // 186b: ldc_w 1414116407
        // 186e: wide iload 295
        // 1872: ixor
        // 1873: wide istore 295
        // 1877: wide iload 295
        // 187b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 187e: ldc_w 39778829
        // 1881: if_icmpeq 1893
        // 1884: aconst_null
        // 1885: athrow
        // 1886: nop
        // 1887: nop
        // 1888: nop
        // 1889: nop
        // 188a: nop
        // 188b: nop
        // 188c: nop
        // 188d: nop
        // 188e: nop
        // 188f: nop
        // 1890: nop
        // 1891: nop
        // 1892: athrow
        // 1893: new java/lang/IllegalAccessException
        // 1896: dup
        // 1897: invokespecial java/lang/IllegalAccessException.<init> ()V
        // 189a: athrow
        // 189b: nop
        // 189c: nop
        // 189d: nop
        // 189e: nop
        // 189f: nop
        // 18a0: nop
        // 18a1: nop
        // 18a2: nop
        // 18a3: nop
        // 18a4: nop
        // 18a5: nop
        // 18a6: nop
        // 18a7: athrow
        // 18a8: wide iload 295
        // 18ac: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 18af: lookupswitch 1508 2 -1913977096 25 1035945155 40
        // 18c8: ldc_w 1402162057
        // 18cb: wide iload 295
        // 18cf: ixor
        // 18d0: wide istore 295
        // 18d4: goto 18e3
        // 18d7: ldc_w 630834126
        // 18da: wide iload 295
        // 18de: ixor
        // 18df: wide istore 295
        // 18e3: pop
        // 18e4: wide iload 295
        // 18e8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 18eb: ldc_w 292641458
        // 18ee: if_icmpne 23c4
        // 18f1: ldc_w 824219641
        // 18f4: wide iload 295
        // 18f8: ixor
        // 18f9: wide istore 295
        // 18fd: goto 09c1
        // 1900: wide iload 295
        // 1904: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 1907: tableswitch 1560 2062577752 2062577752 17
        // 1918: ldc_w 1596872791
        // 191b: wide iload 295
        // 191f: ixor
        // 1920: wide istore 295
        // 1924: goto 0ab2
        // 1927: wide iload 295
        // 192b: ldc_w 175686032
        // 192e: invokestatic a/C8.m56 (II)I
        // 1931: wide istore 295
        // 1935: goto 1abe
        // 1938: wide aload 284
        // 193c: astore 117
        // 193e: wide aload 288
        // 1942: astore 188
        // 1944: aload 117
        // 1946: aload 188
        // 1948: invokevirtual a/C97.setColor (Ljava/awt/Color;)V
        // 194b: wide iload 295
        // 194f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1952: ldc_w -167351926
        // 1955: if_icmpne 2bab
        // 1958: ldc_w 2041413290
        // 195b: wide iload 295
        // 195f: ixor
        // 1960: wide istore 295
        // 1964: ldc_w 661500826
        // 1967: wide iload 295
        // 196b: ixor
        // 196c: i2b
        // 196d: istore 118
        // 196f: iload 118
        // 1971: istore 15
        // 1973: wide iload 295
        // 1977: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 197a: ldc_w 997039321
        // 197d: if_icmpne 39d8
        // 1980: ldc_w 1672409076
        // 1983: wide iload 295
        // 1987: ixor
        // 1988: wide istore 295
        // 198c: iload 15
        // 198e: istore 119
        // 1990: iload 119
        // 1992: ldc_w 1153653871
        // 1995: wide iload 295
        // 1999: ixor
        // 199a: if_icmpeq 1c07
        // 199d: wide iload 295
        // 19a1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 19a4: ldc_w 639296378
        // 19a7: if_icmpne 2c2d
        // 19aa: ldc_w 1413321247
        // 19ad: wide iload 295
        // 19b1: ixor
        // 19b2: wide istore 295
        // 19b6: aload 13
        // 19b8: astore 120
        // 19ba: invokestatic a/C8.m36 ()[B
        // 19bd: invokestatic a/C8.m19 ()[B
        // 19c0: wide iload 295
        // 19c4: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 19c7: astore 189
        // 19c9: invokestatic a/C8.m37 ()[B
        // 19cc: invokestatic a/C8.m19 ()[B
        // 19cf: wide iload 295
        // 19d3: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 19d6: astore 245
        // 19d8: aload 120
        // 19da: aload 189
        // 19dc: aload 245
        // 19de: invokevirtual java/lang/String.replaceAll (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        // 19e1: astore 121
        // 19e3: aload 121
        // 19e5: wide astore 279
        // 19e9: wide iload 295
        // 19ed: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 19f0: ldc_w -2013891712
        // 19f3: if_icmpne 2c5f
        // 19f6: ldc_w 1824496509
        // 19f9: wide iload 295
        // 19fd: ixor
        // 19fe: wide istore 295
        // 1a02: aload 0
        // 1a03: astore 122
        // 1a05: new java/lang/StringBuilder
        // 1a08: astore 190
        // 1a0a: aload 190
        // 1a0c: invokespecial java/lang/StringBuilder.<init> ()V
        // 1a0f: invokestatic a/C8.m44 ()[B
        // 1a12: invokestatic a/C8.m19 ()[B
        // 1a15: wide iload 295
        // 1a19: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 1a1c: astore 246
        // 1a1e: aload 190
        // 1a20: aload 246
        // 1a22: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 1a25: astore 191
        // 1a27: aload 8
        // 1a29: astore 247
        // 1a2b: aload 247
        // 1a2d: invokevirtual a/C73.getName ()Ljava/lang/String;
        // 1a30: astore 248
        // 1a32: aload 191
        // 1a34: aload 248
        // 1a36: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 1a39: astore 192
        // 1a3b: invokestatic a/C8.m45 ()[B
        // 1a3e: invokestatic a/C8.m19 ()[B
        // 1a41: wide iload 295
        // 1a45: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 1a48: astore 249
        // 1a4a: aload 192
        // 1a4c: aload 249
        // 1a4e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 1a51: astore 193
        // 1a53: wide aload 279
        // 1a57: astore 250
        // 1a59: aload 193
        // 1a5b: aload 250
        // 1a5d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 1a60: astore 194
        // 1a62: invokestatic a/C8.m46 ()[B
        // 1a65: invokestatic a/C8.m19 ()[B
        // 1a68: wide iload 295
        // 1a6c: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 1a6f: astore 251
        // 1a71: aload 194
        // 1a73: aload 251
        // 1a75: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 1a78: astore 195
        // 1a7a: aload 16
        // 1a7c: astore 252
        // 1a7e: aload 195
        // 1a80: aload 252
        // 1a82: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 1a85: astore 196
        // 1a87: aload 196
        // 1a89: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
        // 1a8c: astore 197
        // 1a8e: aload 122
        // 1a90: aload 197
        // 1a92: invokevirtual a/C8.sendChatWithPrefix (Ljava/lang/String;)V
        // 1a95: wide iload 295
        // 1a99: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1a9c: ldc_w -502618005
        // 1a9f: if_icmpne 397e
        // 1aa2: ldc_w 492660173
        // 1aa5: wide iload 295
        // 1aa9: ixor
        // 1aaa: wide istore 295
        // 1aae: wide iload 295
        // 1ab2: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1ab5: ldc_w 148997635
        // 1ab8: if_icmpne 2bab
        // 1abb: goto 1b3a
        // 1abe: wide iload 295
        // 1ac2: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1ac5: ldc_w -743666256
        // 1ac8: if_icmpne 30ec
        // 1acb: goto 1c58
        // 1ace: iload 10
        // 1ad0: istore 92
        // 1ad2: iload 92
        // 1ad4: ldc_w 504941726
        // 1ad7: wide iload 295
        // 1adb: ixor
        // 1adc: if_icmpne 1c47
        // 1adf: wide iload 295
        // 1ae3: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1ae6: ldc_w -255433488
        // 1ae9: if_icmpne 2f18
        // 1aec: ldc_w 1500158398
        // 1aef: wide iload 295
        // 1af3: ixor
        // 1af4: wide istore 295
        // 1af8: aload 0
        // 1af9: astore 93
        // 1afb: invokestatic a/C8.m53 ()[B
        // 1afe: invokestatic a/C8.m19 ()[B
        // 1b01: wide iload 295
        // 1b05: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 1b08: astore 182
        // 1b0a: aload 93
        // 1b0c: aload 182
        // 1b0e: invokevirtual a/C8.sendChatError (Ljava/lang/String;)V
        // 1b11: wide iload 295
        // 1b15: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1b18: ldc_w 999467266
        // 1b1b: if_icmpne 2cea
        // 1b1e: ldc_w 698547585
        // 1b21: wide iload 295
        // 1b25: ixor
        // 1b26: wide istore 295
        // 1b2a: wide iload 295
        // 1b2e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1b31: ldc_w 1988445451
        // 1b34: if_icmpne 3093
        // 1b37: goto 2dee
        // 1b3a: ldc_w 1485261018
        // 1b3d: wide iload 295
        // 1b41: ixor
        // 1b42: wide istore 295
        // 1b46: wide iload 295
        // 1b4a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 1b4d: ldc_w 261947689
        // 1b50: if_icmpeq 1b62
        // 1b53: aconst_null
        // 1b54: athrow
        // 1b55: nop
        // 1b56: nop
        // 1b57: nop
        // 1b58: nop
        // 1b59: nop
        // 1b5a: nop
        // 1b5b: nop
        // 1b5c: nop
        // 1b5d: nop
        // 1b5e: nop
        // 1b5f: nop
        // 1b60: nop
        // 1b61: athrow
        // 1b62: new java/lang/RuntimeException
        // 1b65: dup
        // 1b66: invokespecial java/lang/RuntimeException.<init> ()V
        // 1b69: athrow
        // 1b6a: nop
        // 1b6b: nop
        // 1b6c: nop
        // 1b6d: nop
        // 1b6e: nop
        // 1b6f: nop
        // 1b70: nop
        // 1b71: nop
        // 1b72: nop
        // 1b73: nop
        // 1b74: nop
        // 1b75: nop
        // 1b76: athrow
        // 1b77: wide iload 295
        // 1b7b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 1b7e: lookupswitch 3750 2 -858013487 43 -61298128 26
        // 1b98: wide iload 295
        // 1b9c: ldc_w 3646037
        // 1b9f: invokestatic a/C8.m56 (II)I
        // 1ba2: wide istore 295
        // 1ba6: goto 1bb7
        // 1ba9: wide iload 295
        // 1bad: ldc_w 640143113
        // 1bb0: invokestatic a/C8.m56 (II)I
        // 1bb3: wide istore 295
        // 1bb7: pop
        // 1bb8: wide iload 295
        // 1bbc: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1bbf: ldc_w -35276648
        // 1bc2: if_icmpne 2a2e
        // 1bc5: wide iload 295
        // 1bc9: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 1bcc: lookupswitch 3772 4 226344200 44 230859131 3772 573074113 -254 2104234045 -7
        // 1bf8: ldc_w 27556749
        // 1bfb: wide iload 295
        // 1bff: ixor
        // 1c00: wide istore 295
        // 1c04: goto 1ace
        // 1c07: wide iload 295
        // 1c0b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 1c0e: lookupswitch 7307 4 87738324 42 322448762 -7 439047488 -336 863036472 7307
        // 1c38: ldc_w 1589038553
        // 1c3b: wide iload 295
        // 1c3f: ixor
        // 1c40: wide istore 295
        // 1c44: goto 1abe
        // 1c47: wide iload 295
        // 1c4b: ldc_w 1892181055
        // 1c4e: invokestatic a/C8.m56 (II)I
        // 1c51: wide istore 295
        // 1c55: goto 1b2a
        // 1c58: wide iload 295
        // 1c5c: ldc_w 1919312768
        // 1c5f: invokestatic a/C8.m56 (II)I
        // 1c62: wide istore 295
        // 1c66: wide iload 295
        // 1c6a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 1c6d: ldc_w 161926491
        // 1c70: if_icmpeq 1c82
        // 1c73: aconst_null
        // 1c74: athrow
        // 1c75: nop
        // 1c76: nop
        // 1c77: nop
        // 1c78: nop
        // 1c79: nop
        // 1c7a: nop
        // 1c7b: nop
        // 1c7c: nop
        // 1c7d: nop
        // 1c7e: nop
        // 1c7f: nop
        // 1c80: nop
        // 1c81: athrow
        // 1c82: new java/lang/RuntimeException
        // 1c85: dup
        // 1c86: invokespecial java/lang/RuntimeException.<init> ()V
        // 1c89: athrow
        // 1c8a: nop
        // 1c8b: nop
        // 1c8c: nop
        // 1c8d: nop
        // 1c8e: nop
        // 1c8f: nop
        // 1c90: nop
        // 1c91: nop
        // 1c92: nop
        // 1c93: nop
        // 1c94: nop
        // 1c95: nop
        // 1c96: athrow
        // 1c97: wide iload 295
        // 1c9b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 1c9e: lookupswitch 4162 2 -666673048 41 1084199347 26
        // 1cb8: ldc_w 1267060483
        // 1cbb: wide iload 295
        // 1cbf: ixor
        // 1cc0: wide istore 295
        // 1cc4: goto 1cd3
        // 1cc7: ldc_w 949899576
        // 1cca: wide iload 295
        // 1cce: ixor
        // 1ccf: wide istore 295
        // 1cd3: pop
        // 1cd4: wide iload 295
        // 1cd8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1cdb: ldc_w 481421737
        // 1cde: if_icmpne 2c5f
        // 1ce1: ldc_w 1610438104
        // 1ce4: wide iload 295
        // 1ce8: ixor
        // 1ce9: wide istore 295
        // 1ced: goto 05cd
        // 1cf0: wide iload 295
        // 1cf4: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1cf7: ldc_w 1358549626
        // 1cfa: if_icmpne 1cf0
        // 1cfd: wide iload 295
        // 1d01: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1d04: ldc_w 242818528
        // 1d07: wide iload 295
        // 1d0b: ixor
        // 1d0c: if_icmpne 1cf0
        // 1d0f: ldc_w 410441774
        // 1d12: wide iload 295
        // 1d16: ixor
        // 1d17: pop
        // 1d18: new java/lang/IllegalAccessException
        // 1d1b: dup
        // 1d1c: ldc "double"
        // 1d1e: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 1d21: athrow
        // 1d22: new java/lang/IllegalAccessException
        // 1d25: dup
        // 1d26: ldc "Error in hash"
        // 1d28: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 1d2b: athrow
        // 1d2c: new java/lang/RuntimeException
        // 1d2f: dup
        // 1d30: ldc "Error in hash"
        // 1d32: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 1d35: athrow
        // 1d36: wide iload 295
        // 1d3a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1d3d: ldc_w 2062577752
        // 1d40: if_icmpne 1d36
        // 1d43: wide iload 295
        // 1d47: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1d4a: ldc_w 833890838
        // 1d4d: wide iload 295
        // 1d51: ixor
        // 1d52: if_icmpne 1d36
        // 1d55: ldc_w 1438751988
        // 1d58: wide iload 295
        // 1d5c: ixor
        // 1d5d: pop
        // 1d5e: new java/lang/RuntimeException
        // 1d61: dup
        // 1d62: ldc "double"
        // 1d64: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 1d67: athrow
        // 1d68: wide iload 295
        // 1d6c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1d6f: ldc_w -1172743927
        // 1d72: if_icmpne 1d68
        // 1d75: wide iload 295
        // 1d79: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1d7c: ldc_w 195740337
        // 1d7f: wide iload 295
        // 1d83: ixor
        // 1d84: if_icmpne 1d68
        // 1d87: ldc_w 796678871
        // 1d8a: wide iload 295
        // 1d8e: ixor
        // 1d8f: pop
        // 1d90: new java/lang/RuntimeException
        // 1d93: dup
        // 1d94: ldc "double"
        // 1d96: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 1d99: athrow
        // 1d9a: wide iload 295
        // 1d9e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1da1: ldc_w -886226752
        // 1da4: if_icmpne 1d9a
        // 1da7: wide iload 295
        // 1dab: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1dae: ldc_w 2008300532
        // 1db1: wide iload 295
        // 1db5: ixor
        // 1db6: if_icmpne 1d9a
        // 1db9: ldc_w 777874295
        // 1dbc: wide iload 295
        // 1dc0: ixor
        // 1dc1: pop
        // 1dc2: new java/lang/IllegalAccessException
        // 1dc5: dup
        // 1dc6: ldc "double"
        // 1dc8: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 1dcb: athrow
        // 1dcc: wide iload 295
        // 1dd0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1dd3: ldc_w -2140503760
        // 1dd6: if_icmpne 1dcc
        // 1dd9: wide iload 295
        // 1ddd: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1de0: ldc_w 1008267129
        // 1de3: wide iload 295
        // 1de7: ixor
        // 1de8: if_icmpne 1dcc
        // 1deb: ldc_w 207687950
        // 1dee: wide iload 295
        // 1df2: ixor
        // 1df3: pop
        // 1df4: new java/lang/IllegalAccessException
        // 1df7: dup
        // 1df8: ldc "double"
        // 1dfa: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 1dfd: athrow
        // 1dfe: wide iload 295
        // 1e02: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1e05: ldc_w 1786919656
        // 1e08: if_icmpne 1dfe
        // 1e0b: wide iload 295
        // 1e0f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1e12: ldc_w 1758358802
        // 1e15: wide iload 295
        // 1e19: ixor
        // 1e1a: if_icmpne 1dfe
        // 1e1d: ldc_w 1432560648
        // 1e20: wide iload 295
        // 1e24: ixor
        // 1e25: pop
        // 1e26: new java/lang/IllegalAccessException
        // 1e29: dup
        // 1e2a: ldc "double"
        // 1e2c: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 1e2f: athrow
        // 1e30: wide iload 295
        // 1e34: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1e37: ldc_w 1065093643
        // 1e3a: if_icmpne 1e30
        // 1e3d: wide iload 295
        // 1e41: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1e44: ldc_w 1173294672
        // 1e47: wide iload 295
        // 1e4b: ixor
        // 1e4c: if_icmpne 1e30
        // 1e4f: ldc_w 152916179
        // 1e52: wide iload 295
        // 1e56: ixor
        // 1e57: pop
        // 1e58: new java/lang/IllegalAccessException
        // 1e5b: dup
        // 1e5c: ldc "double"
        // 1e5e: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 1e61: athrow
        // 1e62: wide iload 295
        // 1e66: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1e69: ldc 579681194
        // 1e6b: if_icmpne 1e62
        // 1e6e: wide iload 295
        // 1e72: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1e75: ldc_w 1877568308
        // 1e78: wide iload 295
        // 1e7c: ixor
        // 1e7d: if_icmpne 1e62
        // 1e80: ldc_w 1099924634
        // 1e83: wide iload 295
        // 1e87: ixor
        // 1e88: pop
        // 1e89: new java/lang/RuntimeException
        // 1e8c: dup
        // 1e8d: ldc "double"
        // 1e8f: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 1e92: athrow
        // 1e93: new java/io/IOException
        // 1e96: dup
        // 1e97: ldc "Error in hash"
        // 1e99: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 1e9c: athrow
        // 1e9d: wide iload 295
        // 1ea1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1ea4: ldc_w -1913977096
        // 1ea7: if_icmpne 1e9d
        // 1eaa: wide iload 295
        // 1eae: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1eb1: ldc_w 1340114621
        // 1eb4: wide iload 295
        // 1eb8: ixor
        // 1eb9: if_icmpne 1e9d
        // 1ebc: ldc_w 672183968
        // 1ebf: wide iload 295
        // 1ec3: ixor
        // 1ec4: pop
        // 1ec5: wide iload 295
        // 1ec9: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1ecc: ldc_w -1862111920
        // 1ecf: if_icmpne 1e9d
        // 1ed2: wide iload 295
        // 1ed6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1ed9: ldc_w 1246000851
        // 1edc: wide iload 295
        // 1ee0: ixor
        // 1ee1: if_icmpne 1e9d
        // 1ee4: ldc_w 282577396
        // 1ee7: wide iload 295
        // 1eeb: ixor
        // 1eec: pop
        // 1eed: wide iload 295
        // 1ef1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1ef4: ldc_w -77830208
        // 1ef7: if_icmpne 1e9d
        // 1efa: wide iload 295
        // 1efe: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1f01: ldc_w 983918055
        // 1f04: wide iload 295
        // 1f08: ixor
        // 1f09: if_icmpne 1e9d
        // 1f0c: ldc_w 886517363
        // 1f0f: wide iload 295
        // 1f13: ixor
        // 1f14: pop
        // 1f15: new java/lang/RuntimeException
        // 1f18: dup
        // 1f19: ldc "double"
        // 1f1b: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 1f1e: athrow
        // 1f1f: new java/lang/IllegalAccessException
        // 1f22: dup
        // 1f23: ldc "Error in hash"
        // 1f25: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 1f28: athrow
        // 1f29: new java/io/IOException
        // 1f2c: dup
        // 1f2d: ldc "Error in hash"
        // 1f2f: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 1f32: athrow
        // 1f33: wide iload 295
        // 1f37: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1f3a: ldc_w -1196517381
        // 1f3d: if_icmpne 1f33
        // 1f40: wide iload 295
        // 1f44: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1f47: ldc_w 314493455
        // 1f4a: wide iload 295
        // 1f4e: ixor
        // 1f4f: if_icmpne 1f33
        // 1f52: ldc_w 1734003565
        // 1f55: wide iload 295
        // 1f59: ixor
        // 1f5a: pop
        // 1f5b: new java/lang/RuntimeException
        // 1f5e: dup
        // 1f5f: ldc "double"
        // 1f61: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 1f64: athrow
        // 1f65: wide iload 295
        // 1f69: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1f6c: ldc_w 1137381586
        // 1f6f: if_icmpne 1f65
        // 1f72: wide iload 295
        // 1f76: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1f79: ldc_w 321106812
        // 1f7c: wide iload 295
        // 1f80: ixor
        // 1f81: if_icmpne 1f65
        // 1f84: ldc_w 346586405
        // 1f87: wide iload 295
        // 1f8b: ixor
        // 1f8c: pop
        // 1f8d: wide iload 295
        // 1f91: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1f94: ldc_w -736507167
        // 1f97: if_icmpne 1f65
        // 1f9a: wide iload 295
        // 1f9e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1fa1: ldc_w 1916589438
        // 1fa4: wide iload 295
        // 1fa8: ixor
        // 1fa9: if_icmpne 1f65
        // 1fac: ldc_w 498172183
        // 1faf: wide iload 295
        // 1fb3: ixor
        // 1fb4: pop
        // 1fb5: wide iload 295
        // 1fb9: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1fbc: ldc_w 1634442136
        // 1fbf: if_icmpne 1f65
        // 1fc2: wide iload 295
        // 1fc6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1fc9: ldc_w 1012005514
        // 1fcc: wide iload 295
        // 1fd0: ixor
        // 1fd1: if_icmpne 1f65
        // 1fd4: ldc_w 1097327721
        // 1fd7: wide iload 295
        // 1fdb: ixor
        // 1fdc: pop
        // 1fdd: new java/io/IOException
        // 1fe0: dup
        // 1fe1: ldc "double"
        // 1fe3: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 1fe6: athrow
        // 1fe7: new java/lang/IllegalAccessException
        // 1fea: dup
        // 1feb: ldc "Error in hash"
        // 1fed: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 1ff0: athrow
        // 1ff1: wide iload 295
        // 1ff5: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1ff8: ldc_w 1195070969
        // 1ffb: if_icmpne 1ff1
        // 1ffe: wide iload 295
        // 2002: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2005: ldc_w 478000773
        // 2008: wide iload 295
        // 200c: ixor
        // 200d: if_icmpne 1ff1
        // 2010: ldc_w 898482187
        // 2013: wide iload 295
        // 2017: ixor
        // 2018: pop
        // 2019: wide iload 295
        // 201d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2020: ldc_w 1388321201
        // 2023: if_icmpne 1ff1
        // 2026: wide iload 295
        // 202a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 202d: ldc_w 1936332495
        // 2030: wide iload 295
        // 2034: ixor
        // 2035: if_icmpne 1ff1
        // 2038: ldc_w 568956197
        // 203b: wide iload 295
        // 203f: ixor
        // 2040: pop
        // 2041: new java/io/IOException
        // 2044: dup
        // 2045: ldc "double"
        // 2047: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 204a: athrow
        // 204b: wide iload 295
        // 204f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 2052: lookupswitch 268 20 -2136083023 312 -2031787560 423 -2017443063 327 -1448435157 221 -1420594455 359 -856935950 342 -634465133 455 -264238192 187 -203847133 204 -196379629 470 143286552 295 388583200 236 861396624 253 937112131 170 979654283 440 1670903225 374 1706254474 487 1730086066 406 2112843337 389 2139633250 278
        // 20fc: wide iload 295
        // 2100: ldc_w 1927004764
        // 2103: invokestatic a/C8.m56 (II)I
        // 2106: wide istore 295
        // 210a: goto 3733
        // 210d: wide iload 295
        // 2111: ldc_w 170435942
        // 2114: invokestatic a/C8.m56 (II)I
        // 2117: wide istore 295
        // 211b: goto 3733
        // 211e: wide iload 295
        // 2122: ldc_w 1784386896
        // 2125: invokestatic a/C8.m56 (II)I
        // 2128: wide istore 295
        // 212c: goto 3733
        // 212f: ldc_w 1628827729
        // 2132: wide iload 295
        // 2136: ixor
        // 2137: wide istore 295
        // 213b: goto 3733
        // 213e: wide iload 295
        // 2142: ldc_w 382045680
        // 2145: invokestatic a/C8.m56 (II)I
        // 2148: wide istore 295
        // 214c: goto 3733
        // 214f: ldc_w 306864070
        // 2152: wide iload 295
        // 2156: ixor
        // 2157: wide istore 295
        // 215b: goto 3733
        // 215e: new java/io/IOException
        // 2161: dup
        // 2162: ldc "Error in hash"
        // 2164: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 2167: athrow
        // 2168: wide iload 295
        // 216c: ldc_w 1540465368
        // 216f: invokestatic a/C8.m56 (II)I
        // 2172: wide istore 295
        // 2176: goto 3733
        // 2179: wide iload 295
        // 217d: ldc_w 355592247
        // 2180: invokestatic a/C8.m56 (II)I
        // 2183: wide istore 295
        // 2187: goto 3733
        // 218a: ldc_w 607460002
        // 218d: wide iload 295
        // 2191: ixor
        // 2192: wide istore 295
        // 2196: goto 3733
        // 2199: ldc_w 618179701
        // 219c: wide iload 295
        // 21a0: ixor
        // 21a1: wide istore 295
        // 21a5: goto 3733
        // 21a8: wide iload 295
        // 21ac: ldc_w 1304240682
        // 21af: invokestatic a/C8.m56 (II)I
        // 21b2: wide istore 295
        // 21b6: goto 3733
        // 21b9: ldc_w 558549577
        // 21bc: wide iload 295
        // 21c0: ixor
        // 21c1: wide istore 295
        // 21c5: goto 3733
        // 21c8: ldc_w 944921251
        // 21cb: wide iload 295
        // 21cf: ixor
        // 21d0: wide istore 295
        // 21d4: goto 3733
        // 21d7: wide iload 295
        // 21db: ldc_w 1000163805
        // 21de: invokestatic a/C8.m56 (II)I
        // 21e1: wide istore 295
        // 21e5: goto 3733
        // 21e8: wide iload 295
        // 21ec: ldc_w 1489192066
        // 21ef: invokestatic a/C8.m56 (II)I
        // 21f2: wide istore 295
        // 21f6: goto 3733
        // 21f9: wide iload 295
        // 21fd: ldc_w 83626031
        // 2200: invokestatic a/C8.m56 (II)I
        // 2203: wide istore 295
        // 2207: goto 3733
        // 220a: ldc_w 1936469701
        // 220d: wide iload 295
        // 2211: ixor
        // 2212: wide istore 295
        // 2216: goto 3733
        // 2219: ldc_w 1868922502
        // 221c: wide iload 295
        // 2220: ixor
        // 2221: wide istore 295
        // 2225: goto 3733
        // 2228: wide iload 295
        // 222c: ldc_w 1789512598
        // 222f: invokestatic a/C8.m56 (II)I
        // 2232: wide istore 295
        // 2236: goto 3733
        // 2239: ldc_w 1486276613
        // 223c: wide iload 295
        // 2240: ixor
        // 2241: wide istore 295
        // 2245: goto 3733
        // 2248: wide iload 295
        // 224c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 224f: ldc_w 2112843337
        // 2252: if_icmpne 2248
        // 2255: wide iload 295
        // 2259: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 225c: ldc_w 1812475272
        // 225f: wide iload 295
        // 2263: ixor
        // 2264: if_icmpne 2248
        // 2267: ldc_w 1112194201
        // 226a: wide iload 295
        // 226e: ixor
        // 226f: pop
        // 2270: new java/lang/RuntimeException
        // 2273: dup
        // 2274: ldc "double"
        // 2276: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 2279: athrow
        // 227a: wide iload 295
        // 227e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2281: ldc_w 937112131
        // 2284: if_icmpne 227a
        // 2287: wide iload 295
        // 228b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 228e: ldc_w 1049000713
        // 2291: wide iload 295
        // 2295: ixor
        // 2296: if_icmpne 227a
        // 2299: ldc_w 1522232652
        // 229c: wide iload 295
        // 22a0: ixor
        // 22a1: pop
        // 22a2: new java/lang/IllegalAccessException
        // 22a5: dup
        // 22a6: ldc "double"
        // 22a8: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 22ab: athrow
        // 22ac: wide iload 295
        // 22b0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 22b3: ldc_w 2036783185
        // 22b6: if_icmpne 22ac
        // 22b9: wide iload 295
        // 22bd: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 22c0: ldc_w 130798764
        // 22c3: wide iload 295
        // 22c7: ixor
        // 22c8: if_icmpne 22ac
        // 22cb: ldc_w 276566179
        // 22ce: wide iload 295
        // 22d2: ixor
        // 22d3: pop
        // 22d4: new java/lang/IllegalAccessException
        // 22d7: dup
        // 22d8: ldc "double"
        // 22da: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 22dd: athrow
        // 22de: wide iload 295
        // 22e2: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 22e5: ldc_w 1706254474
        // 22e8: if_icmpne 22de
        // 22eb: wide iload 295
        // 22ef: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 22f2: ldc_w 1432419543
        // 22f5: wide iload 295
        // 22f9: ixor
        // 22fa: if_icmpne 22de
        // 22fd: ldc_w 2134263694
        // 2300: wide iload 295
        // 2304: ixor
        // 2305: pop
        // 2306: new java/lang/RuntimeException
        // 2309: dup
        // 230a: ldc "double"
        // 230c: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 230f: athrow
        // 2310: wide iload 295
        // 2314: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2317: ldc_w 2139633250
        // 231a: if_icmpne 2310
        // 231d: wide iload 295
        // 2321: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2324: ldc_w 1685840147
        // 2327: wide iload 295
        // 232b: ixor
        // 232c: if_icmpne 2310
        // 232f: ldc_w 38506398
        // 2332: wide iload 295
        // 2336: ixor
        // 2337: pop
        // 2338: new java/lang/RuntimeException
        // 233b: dup
        // 233c: ldc "double"
        // 233e: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 2341: athrow
        // 2342: wide iload 295
        // 2346: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2349: ldc_w -264238192
        // 234c: if_icmpne 2342
        // 234f: wide iload 295
        // 2353: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2356: ldc_w 464101256
        // 2359: wide iload 295
        // 235d: ixor
        // 235e: if_icmpne 2342
        // 2361: ldc_w 1019863542
        // 2364: wide iload 295
        // 2368: ixor
        // 2369: pop
        // 236a: wide iload 295
        // 236e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2371: ldc_w 861396624
        // 2374: if_icmpne 2342
        // 2377: wide iload 295
        // 237b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 237e: ldc_w 1136453438
        // 2381: wide iload 295
        // 2385: ixor
        // 2386: if_icmpne 2342
        // 2389: ldc_w 279823550
        // 238c: wide iload 295
        // 2390: ixor
        // 2391: pop
        // 2392: wide iload 295
        // 2396: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2399: ldc_w -634465133
        // 239c: if_icmpne 2342
        // 239f: wide iload 295
        // 23a3: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 23a6: ldc_w 680872616
        // 23a9: wide iload 295
        // 23ad: ixor
        // 23ae: if_icmpne 2342
        // 23b1: ldc_w 1352156323
        // 23b4: wide iload 295
        // 23b8: ixor
        // 23b9: pop
        // 23ba: new java/lang/RuntimeException
        // 23bd: dup
        // 23be: ldc "double"
        // 23c0: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 23c3: athrow
        // 23c4: wide iload 295
        // 23c8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 23cb: ldc_w 979654283
        // 23ce: if_icmpne 23c4
        // 23d1: wide iload 295
        // 23d5: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 23d8: ldc_w 994850521
        // 23db: wide iload 295
        // 23df: ixor
        // 23e0: if_icmpne 23c4
        // 23e3: ldc_w 932518767
        // 23e6: wide iload 295
        // 23ea: ixor
        // 23eb: pop
        // 23ec: wide iload 295
        // 23f0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 23f3: ldc_w 292641458
        // 23f6: if_icmpne 23c4
        // 23f9: wide iload 295
        // 23fd: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2400: ldc_w 154827257
        // 2403: wide iload 295
        // 2407: ixor
        // 2408: if_icmpne 23c4
        // 240b: ldc_w 1155177290
        // 240e: wide iload 295
        // 2412: ixor
        // 2413: pop
        // 2414: new java/io/IOException
        // 2417: dup
        // 2418: ldc "double"
        // 241a: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 241d: athrow
        // 241e: wide iload 295
        // 2422: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2425: ldc_w -2136083023
        // 2428: if_icmpne 241e
        // 242b: wide iload 295
        // 242f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2432: ldc_w 1195342604
        // 2435: wide iload 295
        // 2439: ixor
        // 243a: if_icmpne 241e
        // 243d: ldc_w 1007743613
        // 2440: wide iload 295
        // 2444: ixor
        // 2445: pop
        // 2446: new java/lang/IllegalAccessException
        // 2449: dup
        // 244a: ldc "double"
        // 244c: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 244f: athrow
        // 2450: wide iload 295
        // 2454: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2457: ldc_w -196379629
        // 245a: if_icmpne 2450
        // 245d: wide iload 295
        // 2461: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2464: ldc_w 1305512971
        // 2467: wide iload 295
        // 246b: ixor
        // 246c: if_icmpne 2450
        // 246f: ldc_w 1081187122
        // 2472: wide iload 295
        // 2476: ixor
        // 2477: pop
        // 2478: wide iload 295
        // 247c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 247f: ldc_w 388583200
        // 2482: if_icmpne 2450
        // 2485: wide iload 295
        // 2489: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 248c: ldc_w 162885641
        // 248f: wide iload 295
        // 2493: ixor
        // 2494: if_icmpne 2450
        // 2497: ldc_w 271363833
        // 249a: wide iload 295
        // 249e: ixor
        // 249f: pop
        // 24a0: wide iload 295
        // 24a4: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 24a7: ldc_w 799450946
        // 24aa: if_icmpne 2450
        // 24ad: wide iload 295
        // 24b1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 24b4: ldc_w 869166606
        // 24b7: wide iload 295
        // 24bb: ixor
        // 24bc: if_icmpne 2450
        // 24bf: ldc_w 1155908523
        // 24c2: wide iload 295
        // 24c6: ixor
        // 24c7: pop
        // 24c8: new java/lang/IllegalAccessException
        // 24cb: dup
        // 24cc: ldc "double"
        // 24ce: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 24d1: athrow
        // 24d2: wide iload 295
        // 24d6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 24d9: ldc_w -946105109
        // 24dc: if_icmpne 24d2
        // 24df: wide iload 295
        // 24e3: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 24e6: ldc_w 1611420273
        // 24e9: wide iload 295
        // 24ed: ixor
        // 24ee: if_icmpne 24d2
        // 24f1: ldc_w 788266451
        // 24f4: wide iload 295
        // 24f8: ixor
        // 24f9: pop
        // 24fa: wide iload 295
        // 24fe: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2501: ldc_w 1567721650
        // 2504: if_icmpne 24d2
        // 2507: wide iload 295
        // 250b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 250e: ldc_w 1501489659
        // 2511: wide iload 295
        // 2515: ixor
        // 2516: if_icmpne 24d2
        // 2519: ldc_w 232495896
        // 251c: wide iload 295
        // 2520: ixor
        // 2521: pop
        // 2522: new java/io/IOException
        // 2525: dup
        // 2526: ldc "double"
        // 2528: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 252b: athrow
        // 252c: wide iload 295
        // 2530: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2533: ldc_w 1696293777
        // 2536: if_icmpne 252c
        // 2539: wide iload 295
        // 253d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2540: ldc_w 875853627
        // 2543: wide iload 295
        // 2547: ixor
        // 2548: if_icmpne 252c
        // 254b: ldc_w 562166023
        // 254e: wide iload 295
        // 2552: ixor
        // 2553: pop
        // 2554: wide iload 295
        // 2558: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 255b: ldc_w 1720967057
        // 255e: if_icmpne 252c
        // 2561: wide iload 295
        // 2565: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2568: ldc_w 617813848
        // 256b: wide iload 295
        // 256f: ixor
        // 2570: if_icmpne 252c
        // 2573: ldc_w 824198976
        // 2576: wide iload 295
        // 257a: ixor
        // 257b: pop
        // 257c: new java/lang/IllegalAccessException
        // 257f: dup
        // 2580: ldc "double"
        // 2582: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 2585: athrow
        // 2586: new java/lang/IllegalAccessException
        // 2589: dup
        // 258a: ldc "Error in hash"
        // 258c: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 258f: athrow
        // 2590: wide iload 295
        // 2594: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2597: ldc_w 1670903225
        // 259a: if_icmpne 2590
        // 259d: wide iload 295
        // 25a1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 25a4: ldc_w 2142520809
        // 25a7: wide iload 295
        // 25ab: ixor
        // 25ac: if_icmpne 2590
        // 25af: ldc_w 1050521259
        // 25b2: wide iload 295
        // 25b6: ixor
        // 25b7: pop
        // 25b8: wide iload 295
        // 25bc: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 25bf: ldc_w -1183049590
        // 25c2: if_icmpne 2590
        // 25c5: wide iload 295
        // 25c9: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 25cc: ldc_w 1361902592
        // 25cf: wide iload 295
        // 25d3: ixor
        // 25d4: if_icmpne 2590
        // 25d7: ldc_w 157631522
        // 25da: wide iload 295
        // 25de: ixor
        // 25df: pop
        // 25e0: new java/io/IOException
        // 25e3: dup
        // 25e4: ldc "double"
        // 25e6: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 25e9: athrow
        // 25ea: new java/lang/IllegalAccessException
        // 25ed: dup
        // 25ee: ldc "Error in hash"
        // 25f0: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 25f3: athrow
        // 25f4: wide iload 295
        // 25f8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 25fb: ldc_w 1468737611
        // 25fe: if_icmpne 25f4
        // 2601: wide iload 295
        // 2605: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2608: ldc_w 1667254273
        // 260b: wide iload 295
        // 260f: ixor
        // 2610: if_icmpne 25f4
        // 2613: ldc_w 2012936860
        // 2616: wide iload 295
        // 261a: ixor
        // 261b: pop
        // 261c: new java/lang/IllegalAccessException
        // 261f: dup
        // 2620: ldc "double"
        // 2622: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 2625: athrow
        // 2626: wide iload 295
        // 262a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 262d: ldc_w 1484328
        // 2630: if_icmpne 2626
        // 2633: wide iload 295
        // 2637: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 263a: ldc_w 1352643903
        // 263d: wide iload 295
        // 2641: ixor
        // 2642: if_icmpne 2626
        // 2645: ldc_w 631187626
        // 2648: wide iload 295
        // 264c: ixor
        // 264d: pop
        // 264e: wide iload 295
        // 2652: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2655: ldc_w 1032525185
        // 2658: if_icmpne 2626
        // 265b: wide iload 295
        // 265f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2662: ldc_w 570465493
        // 2665: wide iload 295
        // 2669: ixor
        // 266a: if_icmpne 2626
        // 266d: ldc_w 49229027
        // 2670: wide iload 295
        // 2674: ixor
        // 2675: pop
        // 2676: new java/io/IOException
        // 2679: dup
        // 267a: ldc "double"
        // 267c: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 267f: athrow
        // 2680: new java/lang/IllegalAccessException
        // 2683: dup
        // 2684: ldc "Error in hash"
        // 2686: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 2689: athrow
        // 268a: wide iload 295
        // 268e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2691: ldc -1814012862
        // 2693: if_icmpne 268a
        // 2696: wide iload 295
        // 269a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 269d: ldc_w 988166985
        // 26a0: wide iload 295
        // 26a4: ixor
        // 26a5: if_icmpne 268a
        // 26a8: ldc_w 1793565791
        // 26ab: wide iload 295
        // 26af: ixor
        // 26b0: pop
        // 26b1: new java/lang/RuntimeException
        // 26b4: dup
        // 26b5: ldc "double"
        // 26b7: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 26ba: athrow
        // 26bb: wide iload 295
        // 26bf: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 26c2: ldc_w 1189013690
        // 26c5: if_icmpne 26bb
        // 26c8: wide iload 295
        // 26cc: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 26cf: ldc_w 418843997
        // 26d2: wide iload 295
        // 26d6: ixor
        // 26d7: if_icmpne 26bb
        // 26da: ldc_w 554721887
        // 26dd: wide iload 295
        // 26e1: ixor
        // 26e2: pop
        // 26e3: new java/lang/RuntimeException
        // 26e6: dup
        // 26e7: ldc "double"
        // 26e9: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 26ec: athrow
        // 26ed: wide iload 295
        // 26f1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 26f4: ldc_w 143286552
        // 26f7: if_icmpne 26ed
        // 26fa: wide iload 295
        // 26fe: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2701: ldc_w 917494759
        // 2704: wide iload 295
        // 2708: ixor
        // 2709: if_icmpne 26ed
        // 270c: ldc_w 1782906313
        // 270f: wide iload 295
        // 2713: ixor
        // 2714: pop
        // 2715: wide iload 295
        // 2719: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 271c: ldc_w -388497135
        // 271f: if_icmpne 26ed
        // 2722: wide iload 295
        // 2726: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2729: ldc_w 1163252031
        // 272c: wide iload 295
        // 2730: ixor
        // 2731: if_icmpne 26ed
        // 2734: ldc_w 1674328551
        // 2737: wide iload 295
        // 273b: ixor
        // 273c: pop
        // 273d: wide iload 295
        // 2741: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2744: ldc_w 631123057
        // 2747: if_icmpne 26ed
        // 274a: wide iload 295
        // 274e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2751: ldc_w 257268682
        // 2754: wide iload 295
        // 2758: ixor
        // 2759: if_icmpne 26ed
        // 275c: ldc_w 920018442
        // 275f: wide iload 295
        // 2763: ixor
        // 2764: pop
        // 2765: wide iload 295
        // 2769: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 276c: ldc_w -1646124910
        // 276f: if_icmpne 26ed
        // 2772: wide iload 295
        // 2776: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2779: ldc_w 172016118
        // 277c: wide iload 295
        // 2780: ixor
        // 2781: if_icmpne 26ed
        // 2784: ldc_w 1899987652
        // 2787: wide iload 295
        // 278b: ixor
        // 278c: pop
        // 278d: wide iload 295
        // 2791: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2794: ldc_w -2031787560
        // 2797: if_icmpne 26ed
        // 279a: wide iload 295
        // 279e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 27a1: ldc_w 893148224
        // 27a4: wide iload 295
        // 27a8: ixor
        // 27a9: if_icmpne 26ed
        // 27ac: ldc_w 522160924
        // 27af: wide iload 295
        // 27b3: ixor
        // 27b4: pop
        // 27b5: new java/io/IOException
        // 27b8: dup
        // 27b9: ldc "double"
        // 27bb: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 27be: athrow
        // 27bf: wide iload 295
        // 27c3: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 27c6: lookupswitch 248 10 -1434682432 90 -1082105381 139 -946105109 107 82595297 184 450029962 122 1032525185 169 1468737611 214 1615870729 231 1696293777 154 1720967057 199
        // 2820: wide iload 295
        // 2824: ldc_w 24062828
        // 2827: invokestatic a/C8.m56 (II)I
        // 282a: wide istore 295
        // 282e: goto 3733
        // 2831: ldc_w 1825822345
        // 2834: wide iload 295
        // 2838: ixor
        // 2839: wide istore 295
        // 283d: goto 3733
        // 2840: wide iload 295
        // 2844: ldc_w 1467676965
        // 2847: invokestatic a/C8.m56 (II)I
        // 284a: wide istore 295
        // 284e: goto 3733
        // 2851: ldc_w 1674618927
        // 2854: wide iload 295
        // 2858: ixor
        // 2859: wide istore 295
        // 285d: goto 3733
        // 2860: ldc_w 948160614
        // 2863: wide iload 295
        // 2867: ixor
        // 2868: wide istore 295
        // 286c: goto 3733
        // 286f: ldc_w 865191588
        // 2872: wide iload 295
        // 2876: ixor
        // 2877: wide istore 295
        // 287b: goto 3733
        // 287e: ldc_w 884813224
        // 2881: wide iload 295
        // 2885: ixor
        // 2886: wide istore 295
        // 288a: goto 3733
        // 288d: ldc_w 955441126
        // 2890: wide iload 295
        // 2894: ixor
        // 2895: wide istore 295
        // 2899: goto 3733
        // 289c: wide iload 295
        // 28a0: ldc_w 2127675677
        // 28a3: invokestatic a/C8.m56 (II)I
        // 28a6: wide istore 295
        // 28aa: goto 3733
        // 28ad: wide iload 295
        // 28b1: ldc_w 942318453
        // 28b4: invokestatic a/C8.m56 (II)I
        // 28b7: wide istore 295
        // 28bb: goto 3733
        // 28be: new java/io/IOException
        // 28c1: dup
        // 28c2: ldc "Error in hash"
        // 28c4: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 28c7: athrow
        // 28c8: wide iload 295
        // 28cc: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 28cf: ldc_w -1340040621
        // 28d2: if_icmpne 28c8
        // 28d5: wide iload 295
        // 28d9: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 28dc: ldc_w 971298701
        // 28df: wide iload 295
        // 28e3: ixor
        // 28e4: if_icmpne 28c8
        // 28e7: ldc_w 933469946
        // 28ea: wide iload 295
        // 28ee: ixor
        // 28ef: pop
        // 28f0: wide iload 295
        // 28f4: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 28f7: ldc_w 1035945155
        // 28fa: if_icmpne 28c8
        // 28fd: wide iload 295
        // 2901: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2904: ldc_w 1851280636
        // 2907: wide iload 295
        // 290b: ixor
        // 290c: if_icmpne 28c8
        // 290f: ldc_w 730614908
        // 2912: wide iload 295
        // 2916: ixor
        // 2917: pop
        // 2918: wide iload 295
        // 291c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 291f: ldc_w -1434682432
        // 2922: if_icmpne 28c8
        // 2925: wide iload 295
        // 2929: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 292c: ldc_w 327467579
        // 292f: wide iload 295
        // 2933: ixor
        // 2934: if_icmpne 28c8
        // 2937: ldc_w 316917157
        // 293a: wide iload 295
        // 293e: ixor
        // 293f: pop
        // 2940: new java/lang/IllegalAccessException
        // 2943: dup
        // 2944: ldc "double"
        // 2946: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 2949: athrow
        // 294a: wide iload 295
        // 294e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2951: ldc -1345064751
        // 2953: if_icmpne 294a
        // 2956: wide iload 295
        // 295a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 295d: ldc_w 516023844
        // 2960: wide iload 295
        // 2964: ixor
        // 2965: if_icmpne 294a
        // 2968: ldc_w 263803131
        // 296b: wide iload 295
        // 296f: ixor
        // 2970: pop
        // 2971: wide iload 295
        // 2975: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2978: ldc_w 1541713794
        // 297b: if_icmpne 294a
        // 297e: wide iload 295
        // 2982: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2985: ldc_w 196166322
        // 2988: wide iload 295
        // 298c: ixor
        // 298d: if_icmpne 294a
        // 2990: ldc_w 1774033550
        // 2993: wide iload 295
        // 2997: ixor
        // 2998: pop
        // 2999: wide iload 295
        // 299d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 29a0: ldc 332590491
        // 29a2: if_icmpne 294a
        // 29a5: wide iload 295
        // 29a9: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 29ac: ldc_w 916186760
        // 29af: wide iload 295
        // 29b3: ixor
        // 29b4: if_icmpne 294a
        // 29b7: ldc_w 56871064
        // 29ba: wide iload 295
        // 29be: ixor
        // 29bf: pop
        // 29c0: new java/lang/IllegalAccessException
        // 29c3: dup
        // 29c4: ldc "double"
        // 29c6: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 29c9: athrow
        // 29ca: wide iload 295
        // 29ce: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 29d1: ldc_w -61298128
        // 29d4: if_icmpne 29ca
        // 29d7: wide iload 295
        // 29db: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 29de: ldc_w 1232090687
        // 29e1: wide iload 295
        // 29e5: ixor
        // 29e6: if_icmpne 29ca
        // 29e9: ldc_w 1954167807
        // 29ec: wide iload 295
        // 29f0: ixor
        // 29f1: pop
        // 29f2: wide iload 295
        // 29f6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 29f9: ldc_w 450029962
        // 29fc: if_icmpne 29ca
        // 29ff: wide iload 295
        // 2a03: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2a06: ldc_w 1855492700
        // 2a09: wide iload 295
        // 2a0d: ixor
        // 2a0e: if_icmpne 29ca
        // 2a11: ldc_w 1909582374
        // 2a14: wide iload 295
        // 2a18: ixor
        // 2a19: pop
        // 2a1a: new java/lang/RuntimeException
        // 2a1d: dup
        // 2a1e: ldc "double"
        // 2a20: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 2a23: athrow
        // 2a24: new java/io/IOException
        // 2a27: dup
        // 2a28: ldc "Error in hash"
        // 2a2a: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 2a2d: athrow
        // 2a2e: wide iload 295
        // 2a32: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2a35: ldc_w -35276648
        // 2a38: if_icmpne 2a2e
        // 2a3b: wide iload 295
        // 2a3f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2a42: ldc_w 1646848030
        // 2a45: wide iload 295
        // 2a49: ixor
        // 2a4a: if_icmpne 2a2e
        // 2a4d: ldc_w 1563251433
        // 2a50: wide iload 295
        // 2a54: ixor
        // 2a55: pop
        // 2a56: wide iload 295
        // 2a5a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2a5d: ldc_w 1271513042
        // 2a60: if_icmpne 2a2e
        // 2a63: wide iload 295
        // 2a67: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2a6a: ldc_w 1318723448
        // 2a6d: wide iload 295
        // 2a71: ixor
        // 2a72: if_icmpne 2a2e
        // 2a75: ldc_w 116090901
        // 2a78: wide iload 295
        // 2a7c: ixor
        // 2a7d: pop
        // 2a7e: new java/io/IOException
        // 2a81: dup
        // 2a82: ldc "double"
        // 2a84: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 2a87: athrow
        // 2a88: wide iload 295
        // 2a8c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2a8f: ldc_w -2088586526
        // 2a92: if_icmpne 2a88
        // 2a95: wide iload 295
        // 2a99: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2a9c: ldc_w 1610649248
        // 2a9f: wide iload 295
        // 2aa3: ixor
        // 2aa4: if_icmpne 2a88
        // 2aa7: ldc_w 721049390
        // 2aaa: wide iload 295
        // 2aae: ixor
        // 2aaf: pop
        // 2ab0: new java/io/IOException
        // 2ab3: dup
        // 2ab4: ldc "double"
        // 2ab6: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 2ab9: athrow
        // 2aba: wide iload 295
        // 2abe: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 2ac1: lookupswitch 192 9 -2013891712 219 -743666256 128 -502618005 83 -255433488 175 -167351926 143 148997635 202 639296378 98 997039321 160 999467266 113
        // 2b14: ldc_w 1751249177
        // 2b17: wide iload 295
        // 2b1b: ixor
        // 2b1c: wide istore 295
        // 2b20: goto 3733
        // 2b23: ldc_w 1357117563
        // 2b26: wide iload 295
        // 2b2a: ixor
        // 2b2b: wide istore 295
        // 2b2f: goto 3733
        // 2b32: ldc_w 1397944628
        // 2b35: wide iload 295
        // 2b39: ixor
        // 2b3a: wide istore 295
        // 2b3e: goto 3733
        // 2b41: ldc_w 240465314
        // 2b44: wide iload 295
        // 2b48: ixor
        // 2b49: wide istore 295
        // 2b4d: goto 3733
        // 2b50: wide iload 295
        // 2b54: ldc_w 1256220965
        // 2b57: invokestatic a/C8.m56 (II)I
        // 2b5a: wide istore 295
        // 2b5e: goto 3733
        // 2b61: ldc_w 860690319
        // 2b64: wide iload 295
        // 2b68: ixor
        // 2b69: wide istore 295
        // 2b6d: goto 3733
        // 2b70: wide iload 295
        // 2b74: ldc_w 171468938
        // 2b77: invokestatic a/C8.m56 (II)I
        // 2b7a: wide istore 295
        // 2b7e: goto 3733
        // 2b81: new java/lang/IllegalAccessException
        // 2b84: dup
        // 2b85: ldc "Error in hash"
        // 2b87: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 2b8a: athrow
        // 2b8b: wide iload 295
        // 2b8f: ldc_w 1966904532
        // 2b92: invokestatic a/C8.m56 (II)I
        // 2b95: wide istore 295
        // 2b99: goto 3733
        // 2b9c: ldc_w 81685092
        // 2b9f: wide iload 295
        // 2ba3: ixor
        // 2ba4: wide istore 295
        // 2ba8: goto 3733
        // 2bab: wide iload 295
        // 2baf: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2bb2: ldc_w 148997635
        // 2bb5: if_icmpne 2bab
        // 2bb8: wide iload 295
        // 2bbc: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2bbf: ldc_w 384641290
        // 2bc2: wide iload 295
        // 2bc6: ixor
        // 2bc7: if_icmpne 2bab
        // 2bca: ldc_w 1455346407
        // 2bcd: wide iload 295
        // 2bd1: ixor
        // 2bd2: pop
        // 2bd3: wide iload 295
        // 2bd7: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2bda: ldc_w -2017443063
        // 2bdd: if_icmpne 2bab
        // 2be0: wide iload 295
        // 2be4: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2be7: ldc_w 874293027
        // 2bea: wide iload 295
        // 2bee: ixor
        // 2bef: if_icmpne 2bab
        // 2bf2: ldc_w 328016809
        // 2bf5: wide iload 295
        // 2bf9: ixor
        // 2bfa: pop
        // 2bfb: wide iload 295
        // 2bff: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2c02: ldc_w -167351926
        // 2c05: if_icmpne 2bab
        // 2c08: wide iload 295
        // 2c0c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2c0f: ldc_w 1154355174
        // 2c12: wide iload 295
        // 2c16: ixor
        // 2c17: if_icmpne 2bab
        // 2c1a: ldc_w 516616624
        // 2c1d: wide iload 295
        // 2c21: ixor
        // 2c22: pop
        // 2c23: new java/lang/RuntimeException
        // 2c26: dup
        // 2c27: ldc "double"
        // 2c29: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 2c2c: athrow
        // 2c2d: wide iload 295
        // 2c31: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2c34: ldc_w 639296378
        // 2c37: if_icmpne 2c2d
        // 2c3a: wide iload 295
        // 2c3e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2c41: ldc_w 38521847
        // 2c44: wide iload 295
        // 2c48: ixor
        // 2c49: if_icmpne 2c2d
        // 2c4c: ldc_w 1901635051
        // 2c4f: wide iload 295
        // 2c53: ixor
        // 2c54: pop
        // 2c55: new java/lang/RuntimeException
        // 2c58: dup
        // 2c59: ldc "double"
        // 2c5b: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 2c5e: athrow
        // 2c5f: wide iload 295
        // 2c63: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2c66: ldc_w 481421737
        // 2c69: if_icmpne 2c5f
        // 2c6c: wide iload 295
        // 2c70: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2c73: ldc_w 1642941831
        // 2c76: wide iload 295
        // 2c7a: ixor
        // 2c7b: if_icmpne 2c5f
        // 2c7e: ldc_w 410528285
        // 2c81: wide iload 295
        // 2c85: ixor
        // 2c86: pop
        // 2c87: wide iload 295
        // 2c8b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2c8e: ldc_w -2013891712
        // 2c91: if_icmpne 2c5f
        // 2c94: wide iload 295
        // 2c98: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2c9b: ldc_w 1861468621
        // 2c9e: wide iload 295
        // 2ca2: ixor
        // 2ca3: if_icmpne 2c5f
        // 2ca6: ldc_w 1159940629
        // 2ca9: wide iload 295
        // 2cad: ixor
        // 2cae: pop
        // 2caf: wide iload 295
        // 2cb3: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2cb6: ldc -549629214
        // 2cb8: if_icmpne 2c5f
        // 2cbb: wide iload 295
        // 2cbf: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2cc2: ldc_w 1831943715
        // 2cc5: wide iload 295
        // 2cc9: ixor
        // 2cca: if_icmpne 2c5f
        // 2ccd: ldc_w 68462409
        // 2cd0: wide iload 295
        // 2cd4: ixor
        // 2cd5: pop
        // 2cd6: new java/lang/IllegalAccessException
        // 2cd9: dup
        // 2cda: ldc "double"
        // 2cdc: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 2cdf: athrow
        // 2ce0: new java/io/IOException
        // 2ce3: dup
        // 2ce4: ldc "Error in hash"
        // 2ce6: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 2ce9: athrow
        // 2cea: wide iload 295
        // 2cee: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2cf1: ldc_w 999467266
        // 2cf4: if_icmpne 2cea
        // 2cf7: wide iload 295
        // 2cfb: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2cfe: ldc_w 1937882468
        // 2d01: wide iload 295
        // 2d05: ixor
        // 2d06: if_icmpne 2cea
        // 2d09: ldc_w 927639223
        // 2d0c: wide iload 295
        // 2d10: ixor
        // 2d11: pop
        // 2d12: wide iload 295
        // 2d16: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2d19: ldc_w -666673048
        // 2d1c: if_icmpne 2cea
        // 2d1f: wide iload 295
        // 2d23: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2d26: ldc_w 848926290
        // 2d29: wide iload 295
        // 2d2d: ixor
        // 2d2e: if_icmpne 2cea
        // 2d31: ldc_w 383770838
        // 2d34: wide iload 295
        // 2d38: ixor
        // 2d39: pop
        // 2d3a: new java/lang/RuntimeException
        // 2d3d: dup
        // 2d3e: ldc "double"
        // 2d40: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 2d43: athrow
        // 2d44: wide iload 295
        // 2d48: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2d4b: ldc_w -258101037
        // 2d4e: if_icmpne 2d44
        // 2d51: wide iload 295
        // 2d55: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2d58: ldc_w 1597559683
        // 2d5b: wide iload 295
        // 2d5f: ixor
        // 2d60: if_icmpne 2d44
        // 2d63: ldc_w 777189442
        // 2d66: wide iload 295
        // 2d6a: ixor
        // 2d6b: pop
        // 2d6c: wide iload 295
        // 2d70: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2d73: ldc_w 82595297
        // 2d76: if_icmpne 2d44
        // 2d79: wide iload 295
        // 2d7d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2d80: ldc_w 705299255
        // 2d83: wide iload 295
        // 2d87: ixor
        // 2d88: if_icmpne 2d44
        // 2d8b: ldc_w 2069814226
        // 2d8e: wide iload 295
        // 2d92: ixor
        // 2d93: pop
        // 2d94: wide iload 295
        // 2d98: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2d9b: ldc_w 1084199347
        // 2d9e: if_icmpne 2d44
        // 2da1: wide iload 295
        // 2da5: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2da8: ldc_w 95928777
        // 2dab: wide iload 295
        // 2daf: ixor
        // 2db0: if_icmpne 2d44
        // 2db3: ldc_w 1258458959
        // 2db6: wide iload 295
        // 2dba: ixor
        // 2dbb: pop
        // 2dbc: wide iload 295
        // 2dc0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2dc3: ldc_w -1629151790
        // 2dc6: if_icmpne 2d44
        // 2dc9: wide iload 295
        // 2dcd: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2dd0: ldc_w 2124320178
        // 2dd3: wide iload 295
        // 2dd7: ixor
        // 2dd8: if_icmpne 2d44
        // 2ddb: ldc_w 1780299295
        // 2dde: wide iload 295
        // 2de2: ixor
        // 2de3: pop
        // 2de4: new java/lang/IllegalAccessException
        // 2de7: dup
        // 2de8: ldc "double"
        // 2dea: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 2ded: athrow
        // 2dee: wide iload 295
        // 2df2: ldc_w 1914608978
        // 2df5: invokestatic a/C8.m56 (II)I
        // 2df8: wide istore 295
        // 2dfc: wide iload 295
        // 2e00: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 2e03: ldc_w 131044424
        // 2e06: if_icmpeq 2e18
        // 2e09: aconst_null
        // 2e0a: athrow
        // 2e0b: nop
        // 2e0c: nop
        // 2e0d: nop
        // 2e0e: nop
        // 2e0f: nop
        // 2e10: nop
        // 2e11: nop
        // 2e12: nop
        // 2e13: nop
        // 2e14: nop
        // 2e15: nop
        // 2e16: nop
        // 2e17: athrow
        // 2e18: new java/lang/IllegalAccessException
        // 2e1b: dup
        // 2e1c: invokespecial java/lang/IllegalAccessException.<init> ()V
        // 2e1f: athrow
        // 2e20: nop
        // 2e21: nop
        // 2e22: nop
        // 2e23: nop
        // 2e24: nop
        // 2e25: nop
        // 2e26: nop
        // 2e27: nop
        // 2e28: nop
        // 2e29: nop
        // 2e2a: nop
        // 2e2b: nop
        // 2e2c: athrow
        // 2e2d: wide iload 295
        // 2e31: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 2e34: lookupswitch 218 2 -428757096 28 2112690584 45
        // 2e50: wide iload 295
        // 2e54: ldc_w 144670509
        // 2e57: invokestatic a/C8.m56 (II)I
        // 2e5a: wide istore 295
        // 2e5e: goto 2e6d
        // 2e61: ldc_w 468511213
        // 2e64: wide iload 295
        // 2e68: ixor
        // 2e69: wide istore 295
        // 2e6d: pop
        // 2e6e: wide iload 295
        // 2e72: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2e75: ldc_w -1567992080
        // 2e78: if_icmpne 2e8c
        // 2e7b: wide iload 295
        // 2e7f: ldc_w 1229763594
        // 2e82: invokestatic a/C8.m56 (II)I
        // 2e85: wide istore 295
        // 2e89: goto 37d7
        // 2e8c: wide iload 295
        // 2e90: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2e93: ldc_w -1567992080
        // 2e96: if_icmpne 2e8c
        // 2e99: wide iload 295
        // 2e9d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2ea0: ldc_w 316014470
        // 2ea3: wide iload 295
        // 2ea7: ixor
        // 2ea8: if_icmpne 2e8c
        // 2eab: ldc_w 173712273
        // 2eae: wide iload 295
        // 2eb2: ixor
        // 2eb3: pop
        // 2eb4: wide iload 295
        // 2eb8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2ebb: ldc_w -1706452856
        // 2ebe: if_icmpne 2e8c
        // 2ec1: wide iload 295
        // 2ec5: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2ec8: ldc_w 427334124
        // 2ecb: wide iload 295
        // 2ecf: ixor
        // 2ed0: if_icmpne 2e8c
        // 2ed3: ldc_w 1702436722
        // 2ed6: wide iload 295
        // 2eda: ixor
        // 2edb: pop
        // 2edc: wide iload 295
        // 2ee0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2ee3: ldc_w -2071389525
        // 2ee6: if_icmpne 2e8c
        // 2ee9: wide iload 295
        // 2eed: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2ef0: ldc_w 2072538242
        // 2ef3: wide iload 295
        // 2ef7: ixor
        // 2ef8: if_icmpne 2e8c
        // 2efb: ldc_w 1651557630
        // 2efe: wide iload 295
        // 2f02: ixor
        // 2f03: pop
        // 2f04: new java/io/IOException
        // 2f07: dup
        // 2f08: ldc "double"
        // 2f0a: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 2f0d: athrow
        // 2f0e: new java/lang/IllegalAccessException
        // 2f11: dup
        // 2f12: ldc "Error in hash"
        // 2f14: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 2f17: athrow
        // 2f18: wide iload 295
        // 2f1c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2f1f: ldc_w 1730086066
        // 2f22: if_icmpne 2f18
        // 2f25: wide iload 295
        // 2f29: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2f2c: ldc_w 1076955763
        // 2f2f: wide iload 295
        // 2f33: ixor
        // 2f34: if_icmpne 2f18
        // 2f37: ldc_w 1611789267
        // 2f3a: wide iload 295
        // 2f3e: ixor
        // 2f3f: pop
        // 2f40: wide iload 295
        // 2f44: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2f47: ldc_w -428757096
        // 2f4a: if_icmpne 2f18
        // 2f4d: wide iload 295
        // 2f51: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2f54: ldc_w 1510198852
        // 2f57: wide iload 295
        // 2f5b: ixor
        // 2f5c: if_icmpne 2f18
        // 2f5f: ldc_w 1394008199
        // 2f62: wide iload 295
        // 2f66: ixor
        // 2f67: pop
        // 2f68: wide iload 295
        // 2f6c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2f6f: ldc 1542563593
        // 2f71: if_icmpne 2f18
        // 2f74: wide iload 295
        // 2f78: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2f7b: ldc_w 965578313
        // 2f7e: wide iload 295
        // 2f82: ixor
        // 2f83: if_icmpne 2f18
        // 2f86: ldc_w 1010292370
        // 2f89: wide iload 295
        // 2f8d: ixor
        // 2f8e: pop
        // 2f8f: wide iload 295
        // 2f93: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2f96: ldc_w 1494156955
        // 2f99: if_icmpne 2f18
        // 2f9c: wide iload 295
        // 2fa0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2fa3: ldc_w 26633869
        // 2fa6: wide iload 295
        // 2faa: ixor
        // 2fab: if_icmpne 2f18
        // 2fae: ldc_w 1591067316
        // 2fb1: wide iload 295
        // 2fb5: ixor
        // 2fb6: pop
        // 2fb7: wide iload 295
        // 2fbb: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2fbe: ldc_w -255433488
        // 2fc1: if_icmpne 2f18
        // 2fc4: wide iload 295
        // 2fc8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2fcb: ldc_w 744958788
        // 2fce: wide iload 295
        // 2fd2: ixor
        // 2fd3: if_icmpne 2f18
        // 2fd6: ldc_w 314856151
        // 2fd9: wide iload 295
        // 2fdd: ixor
        // 2fde: pop
        // 2fdf: wide iload 295
        // 2fe3: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2fe6: ldc_w -858013487
        // 2fe9: if_icmpne 2f18
        // 2fec: wide iload 295
        // 2ff0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2ff3: ldc_w 329553119
        // 2ff6: wide iload 295
        // 2ffa: ixor
        // 2ffb: if_icmpne 2f18
        // 2ffe: ldc_w 54464527
        // 3001: wide iload 295
        // 3005: ixor
        // 3006: pop
        // 3007: new java/lang/RuntimeException
        // 300a: dup
        // 300b: ldc "double"
        // 300d: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 3010: athrow
        // 3011: wide iload 295
        // 3015: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3018: ldc_w 2112690584
        // 301b: if_icmpne 3011
        // 301e: wide iload 295
        // 3022: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3025: ldc_w 113675628
        // 3028: wide iload 295
        // 302c: ixor
        // 302d: if_icmpne 3011
        // 3030: ldc_w 1248310812
        // 3033: wide iload 295
        // 3037: ixor
        // 3038: pop
        // 3039: wide iload 295
        // 303d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3040: ldc_w -1082105381
        // 3043: if_icmpne 3011
        // 3046: wide iload 295
        // 304a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 304d: ldc_w 2129833530
        // 3050: wide iload 295
        // 3054: ixor
        // 3055: if_icmpne 3011
        // 3058: ldc_w 2138650553
        // 305b: wide iload 295
        // 305f: ixor
        // 3060: pop
        // 3061: wide iload 295
        // 3065: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3068: ldc_w -771019501
        // 306b: if_icmpne 3011
        // 306e: wide iload 295
        // 3072: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3075: ldc_w 600355661
        // 3078: wide iload 295
        // 307c: ixor
        // 307d: if_icmpne 3011
        // 3080: ldc_w 1508834568
        // 3083: wide iload 295
        // 3087: ixor
        // 3088: pop
        // 3089: new java/io/IOException
        // 308c: dup
        // 308d: ldc "double"
        // 308f: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 3092: athrow
        // 3093: wide iload 295
        // 3097: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 309a: ldc_w 1988445451
        // 309d: if_icmpne 3093
        // 30a0: wide iload 295
        // 30a4: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 30a7: ldc_w 1960132233
        // 30aa: wide iload 295
        // 30ae: ixor
        // 30af: if_icmpne 3093
        // 30b2: ldc_w 1501632159
        // 30b5: wide iload 295
        // 30b9: ixor
        // 30ba: pop
        // 30bb: wide iload 295
        // 30bf: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 30c2: ldc -959225190
        // 30c4: if_icmpne 3093
        // 30c7: wide iload 295
        // 30cb: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 30ce: ldc_w 541405376
        // 30d1: wide iload 295
        // 30d5: ixor
        // 30d6: if_icmpne 3093
        // 30d9: ldc_w 2128937983
        // 30dc: wide iload 295
        // 30e0: ixor
        // 30e1: pop
        // 30e2: new java/io/IOException
        // 30e5: dup
        // 30e6: ldc "double"
        // 30e8: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 30eb: athrow
        // 30ec: wide iload 295
        // 30f0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 30f3: ldc_w -1329410168
        // 30f6: if_icmpne 30ec
        // 30f9: wide iload 295
        // 30fd: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3100: ldc_w 2003377014
        // 3103: wide iload 295
        // 3107: ixor
        // 3108: if_icmpne 30ec
        // 310b: ldc_w 475345502
        // 310e: wide iload 295
        // 3112: ixor
        // 3113: pop
        // 3114: wide iload 295
        // 3118: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 311b: ldc -845172774
        // 311d: if_icmpne 30ec
        // 3120: wide iload 295
        // 3124: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3127: ldc_w 309923472
        // 312a: wide iload 295
        // 312e: ixor
        // 312f: if_icmpne 30ec
        // 3132: ldc_w 1118307070
        // 3135: wide iload 295
        // 3139: ixor
        // 313a: pop
        // 313b: wide iload 295
        // 313f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3142: ldc_w -2116929261
        // 3145: if_icmpne 30ec
        // 3148: wide iload 295
        // 314c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 314f: ldc_w 2106778940
        // 3152: wide iload 295
        // 3156: ixor
        // 3157: if_icmpne 30ec
        // 315a: ldc_w 381751715
        // 315d: wide iload 295
        // 3161: ixor
        // 3162: pop
        // 3163: wide iload 295
        // 3167: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 316a: ldc_w -1193064199
        // 316d: if_icmpne 30ec
        // 3170: wide iload 295
        // 3174: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3177: ldc_w 1720737892
        // 317a: wide iload 295
        // 317e: ixor
        // 317f: if_icmpne 30ec
        // 3182: ldc_w 2056070671
        // 3185: wide iload 295
        // 3189: ixor
        // 318a: pop
        // 318b: wide iload 295
        // 318f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3192: ldc_w -1249497486
        // 3195: if_icmpne 30ec
        // 3198: wide iload 295
        // 319c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 319f: ldc_w 351582812
        // 31a2: wide iload 295
        // 31a6: ixor
        // 31a7: if_icmpne 30ec
        // 31aa: ldc_w 1173552476
        // 31ad: wide iload 295
        // 31b1: ixor
        // 31b2: pop
        // 31b3: wide iload 295
        // 31b7: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 31ba: ldc_w -743666256
        // 31bd: if_icmpne 30ec
        // 31c0: wide iload 295
        // 31c4: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 31c7: ldc_w 624053496
        // 31ca: wide iload 295
        // 31ce: ixor
        // 31cf: if_icmpne 30ec
        // 31d2: ldc_w 912338210
        // 31d5: wide iload 295
        // 31d9: ixor
        // 31da: pop
        // 31db: new java/io/IOException
        // 31de: dup
        // 31df: invokespecial java/io/IOException.<init> ()V
        // 31e2: athrow
        // 31e3: wide iload 295
        // 31e7: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 31ea: ldc_w -1737104005
        // 31ed: if_icmpne 31e3
        // 31f0: wide iload 295
        // 31f4: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 31f7: ldc_w 1198792392
        // 31fa: wide iload 295
        // 31fe: ixor
        // 31ff: if_icmpne 31e3
        // 3202: ldc_w 191194487
        // 3205: wide iload 295
        // 3209: ixor
        // 320a: pop
        // 320b: wide iload 295
        // 320f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3212: ldc_w -856935950
        // 3215: if_icmpne 31e3
        // 3218: wide iload 295
        // 321c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 321f: ldc_w 1856308813
        // 3222: wide iload 295
        // 3226: ixor
        // 3227: if_icmpne 31e3
        // 322a: ldc_w 1459077899
        // 322d: wide iload 295
        // 3231: ixor
        // 3232: pop
        // 3233: wide iload 295
        // 3237: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 323a: ldc -480557205
        // 323c: if_icmpne 31e3
        // 323f: wide iload 295
        // 3243: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3246: ldc_w 1169687170
        // 3249: wide iload 295
        // 324d: ixor
        // 324e: if_icmpne 31e3
        // 3251: ldc_w 1038473451
        // 3254: wide iload 295
        // 3258: ixor
        // 3259: pop
        // 325a: new java/lang/RuntimeException
        // 325d: dup
        // 325e: ldc "double"
        // 3260: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 3263: athrow
        // 3264: nop
        // 3265: nop
        // 3266: nop
        // 3267: nop
        // 3268: nop
        // 3269: nop
        // 326a: nop
        // 326b: nop
        // 326c: nop
        // 326d: nop
        // 326e: nop
        // 326f: nop
        // 3270: athrow
        // 3271: nop
        // 3272: nop
        // 3273: nop
        // 3274: nop
        // 3275: nop
        // 3276: nop
        // 3277: nop
        // 3278: nop
        // 3279: nop
        // 327a: nop
        // 327b: nop
        // 327c: nop
        // 327d: nop
        // 327e: nop
        // 327f: nop
        // 3280: nop
        // 3281: nop
        // 3282: athrow
        // 3283: nop
        // 3284: nop
        // 3285: nop
        // 3286: nop
        // 3287: nop
        // 3288: nop
        // 3289: nop
        // 328a: nop
        // 328b: nop
        // 328c: nop
        // 328d: nop
        // 328e: nop
        // 328f: nop
        // 3290: nop
        // 3291: nop
        // 3292: nop
        // 3293: nop
        // 3294: nop
        // 3295: athrow
        // 3296: wide iload 295
        // 329a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 329d: ldc_w 158409280
        // 32a0: if_icmpne 3296
        // 32a3: wide iload 295
        // 32a7: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 32aa: ldc_w 1004265784
        // 32ad: wide iload 295
        // 32b1: ixor
        // 32b2: if_icmpne 3296
        // 32b5: ldc_w 1167518746
        // 32b8: wide iload 295
        // 32bc: ixor
        // 32bd: pop
        // 32be: wide iload 295
        // 32c2: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 32c5: ldc_w 1615870729
        // 32c8: if_icmpne 3296
        // 32cb: wide iload 295
        // 32cf: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 32d2: ldc_w 260896999
        // 32d5: wide iload 295
        // 32d9: ixor
        // 32da: if_icmpne 3296
        // 32dd: ldc_w 1467688482
        // 32e0: wide iload 295
        // 32e4: ixor
        // 32e5: pop
        // 32e6: new java/lang/RuntimeException
        // 32e9: dup
        // 32ea: ldc "double"
        // 32ec: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 32ef: athrow
        // 32f0: wide iload 295
        // 32f4: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 32f7: ldc_w 1651232584
        // 32fa: if_icmpne 32f0
        // 32fd: wide iload 295
        // 3301: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3304: ldc_w 1173533991
        // 3307: wide iload 295
        // 330b: ixor
        // 330c: if_icmpne 32f0
        // 330f: ldc_w 1332054579
        // 3312: wide iload 295
        // 3316: ixor
        // 3317: pop
        // 3318: wide iload 295
        // 331c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 331f: ldc_w -607725296
        // 3322: if_icmpne 32f0
        // 3325: wide iload 295
        // 3329: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 332c: ldc_w 1518729486
        // 332f: wide iload 295
        // 3333: ixor
        // 3334: if_icmpne 32f0
        // 3337: ldc_w 676549799
        // 333a: wide iload 295
        // 333e: ixor
        // 333f: pop
        // 3340: wide iload 295
        // 3344: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3347: ldc_w -2055918829
        // 334a: if_icmpne 32f0
        // 334d: wide iload 295
        // 3351: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3354: ldc_w 2076462484
        // 3357: wide iload 295
        // 335b: ixor
        // 335c: if_icmpne 32f0
        // 335f: ldc_w 1431127154
        // 3362: wide iload 295
        // 3366: ixor
        // 3367: pop
        // 3368: new java/lang/IllegalAccessException
        // 336b: dup
        // 336c: ldc "double"
        // 336e: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 3371: athrow
        // 3372: wide iload 295
        // 3376: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3379: ldc_w 1513507352
        // 337c: if_icmpne 3372
        // 337f: wide iload 295
        // 3383: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3386: ldc_w 1369009418
        // 3389: wide iload 295
        // 338d: ixor
        // 338e: if_icmpne 3372
        // 3391: ldc_w 2002061943
        // 3394: wide iload 295
        // 3398: ixor
        // 3399: pop
        // 339a: wide iload 295
        // 339e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 33a1: ldc_w -661870039
        // 33a4: if_icmpne 3372
        // 33a7: wide iload 295
        // 33ab: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 33ae: ldc_w 876582116
        // 33b1: wide iload 295
        // 33b5: ixor
        // 33b6: if_icmpne 3372
        // 33b9: ldc_w 235943082
        // 33bc: wide iload 295
        // 33c0: ixor
        // 33c1: pop
        // 33c2: new java/lang/RuntimeException
        // 33c5: dup
        // 33c6: ldc "double"
        // 33c8: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 33cb: athrow
        // 33cc: wide iload 295
        // 33d0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 33d3: ldc_w -330095293
        // 33d6: if_icmpne 33cc
        // 33d9: wide iload 295
        // 33dd: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 33e0: ldc_w 1746345297
        // 33e3: wide iload 295
        // 33e7: ixor
        // 33e8: if_icmpne 33cc
        // 33eb: ldc_w 1217263393
        // 33ee: wide iload 295
        // 33f2: ixor
        // 33f3: pop
        // 33f4: wide iload 295
        // 33f8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 33fb: ldc_w -203847133
        // 33fe: if_icmpne 33cc
        // 3401: wide iload 295
        // 3405: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3408: ldc_w 231032594
        // 340b: wide iload 295
        // 340f: ixor
        // 3410: if_icmpne 33cc
        // 3413: ldc_w 1665323556
        // 3416: wide iload 295
        // 341a: ixor
        // 341b: pop
        // 341c: new java/io/IOException
        // 341f: dup
        // 3420: ldc "double"
        // 3422: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 3425: athrow
        // 3426: wide iload 295
        // 342a: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 342d: lookupswitch 299 32 -2140503760 341 -2088586526 546 -2071389525 326 -1862111920 309 -1737104005 653 -1706452856 730 -1646124910 747 -1629151790 371 -1249497486 623 -1172743927 450 -1003675805 435 -959225190 683 -886226752 267 -736507167 284 -734849861 467 -607725296 578 -480557205 638 -258101037 529 -107245061 762 -77830208 356 158409280 561 332590491 386 579681194 668 631123057 700 799450946 715 1065093643 514 1137381586 593 1358549626 403 1513507352 608 1651232584 499 1786919656 484 2062577752 420
        // 3538: wide iload 295
        // 353c: ldc_w 222628876
        // 353f: invokestatic a/C8.m56 (II)I
        // 3542: wide istore 295
        // 3546: goto 3733
        // 3549: ldc_w 782474568
        // 354c: wide iload 295
        // 3550: ixor
        // 3551: wide istore 295
        // 3555: goto 3733
        // 3558: new java/lang/IllegalAccessException
        // 355b: dup
        // 355c: ldc "Error in hash"
        // 355e: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 3561: athrow
        // 3562: wide iload 295
        // 3566: ldc_w 100723134
        // 3569: invokestatic a/C8.m56 (II)I
        // 356c: wide istore 295
        // 3570: goto 3733
        // 3573: ldc_w 1689356097
        // 3576: wide iload 295
        // 357a: ixor
        // 357b: wide istore 295
        // 357f: goto 3733
        // 3582: ldc_w 70120498
        // 3585: wide iload 295
        // 3589: ixor
        // 358a: wide istore 295
        // 358e: goto 3733
        // 3591: ldc_w 189475052
        // 3594: wide iload 295
        // 3598: ixor
        // 3599: wide istore 295
        // 359d: goto 3733
        // 35a0: ldc_w 1207699374
        // 35a3: wide iload 295
        // 35a7: ixor
        // 35a8: wide istore 295
        // 35ac: goto 3733
        // 35af: wide iload 295
        // 35b3: ldc_w 1985673639
        // 35b6: invokestatic a/C8.m56 (II)I
        // 35b9: wide istore 295
        // 35bd: goto 3733
        // 35c0: wide iload 295
        // 35c4: ldc_w 1581227611
        // 35c7: invokestatic a/C8.m56 (II)I
        // 35ca: wide istore 295
        // 35ce: goto 3733
        // 35d1: ldc_w 461285919
        // 35d4: wide iload 295
        // 35d8: ixor
        // 35d9: wide istore 295
        // 35dd: goto 3733
        // 35e0: ldc_w 1822754808
        // 35e3: wide iload 295
        // 35e7: ixor
        // 35e8: wide istore 295
        // 35ec: goto 3733
        // 35ef: wide iload 295
        // 35f3: ldc_w 593727285
        // 35f6: invokestatic a/C8.m56 (II)I
        // 35f9: wide istore 295
        // 35fd: goto 3733
        // 3600: wide iload 295
        // 3604: ldc_w 1856423555
        // 3607: invokestatic a/C8.m56 (II)I
        // 360a: wide istore 295
        // 360e: goto 3733
        // 3611: ldc_w 426828617
        // 3614: wide iload 295
        // 3618: ixor
        // 3619: wide istore 295
        // 361d: goto 3733
        // 3620: ldc_w 409853437
        // 3623: wide iload 295
        // 3627: ixor
        // 3628: wide istore 295
        // 362c: goto 3733
        // 362f: ldc_w 1942955349
        // 3632: wide iload 295
        // 3636: ixor
        // 3637: wide istore 295
        // 363b: goto 3733
        // 363e: wide iload 295
        // 3642: ldc_w 1781731854
        // 3645: invokestatic a/C8.m56 (II)I
        // 3648: wide istore 295
        // 364c: goto 3733
        // 364f: ldc_w 1146155592
        // 3652: wide iload 295
        // 3656: ixor
        // 3657: wide istore 295
        // 365b: goto 3733
        // 365e: wide iload 295
        // 3662: ldc_w 353271900
        // 3665: invokestatic a/C8.m56 (II)I
        // 3668: wide istore 295
        // 366c: goto 3733
        // 366f: ldc_w 257457974
        // 3672: wide iload 295
        // 3676: ixor
        // 3677: wide istore 295
        // 367b: goto 3733
        // 367e: ldc_w 1549387278
        // 3681: wide iload 295
        // 3685: ixor
        // 3686: wide istore 295
        // 368a: goto 3733
        // 368d: ldc_w 526806359
        // 3690: wide iload 295
        // 3694: ixor
        // 3695: wide istore 295
        // 3699: goto 3733
        // 369c: ldc_w 1116758490
        // 369f: wide iload 295
        // 36a3: ixor
        // 36a4: wide istore 295
        // 36a8: goto 3733
        // 36ab: ldc_w 1749798137
        // 36ae: wide iload 295
        // 36b2: ixor
        // 36b3: wide istore 295
        // 36b7: goto 3733
        // 36ba: ldc_w 1731074235
        // 36bd: wide iload 295
        // 36c1: ixor
        // 36c2: wide istore 295
        // 36c6: goto 3733
        // 36c9: ldc_w 1349583713
        // 36cc: wide iload 295
        // 36d0: ixor
        // 36d1: wide istore 295
        // 36d5: goto 3733
        // 36d8: wide iload 295
        // 36dc: ldc_w 1291503687
        // 36df: invokestatic a/C8.m56 (II)I
        // 36e2: wide istore 295
        // 36e6: goto 3733
        // 36e9: ldc_w 814965146
        // 36ec: wide iload 295
        // 36f0: ixor
        // 36f1: wide istore 295
        // 36f5: goto 3733
        // 36f8: ldc_w 1372877052
        // 36fb: wide iload 295
        // 36ff: ixor
        // 3700: wide istore 295
        // 3704: goto 3733
        // 3707: wide iload 295
        // 370b: ldc_w 124360453
        // 370e: invokestatic a/C8.m56 (II)I
        // 3711: wide istore 295
        // 3715: goto 3733
        // 3718: ldc_w 1201463302
        // 371b: wide iload 295
        // 371f: ixor
        // 3720: wide istore 295
        // 3724: goto 3733
        // 3727: ldc_w 1796462123
        // 372a: wide iload 295
        // 372e: ixor
        // 372f: wide istore 295
        // 3733: astore 83
        // 3735: aload 83
        // 3737: wide astore 277
        // 373b: wide iload 295
        // 373f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3742: ldc_w -1593499488
        // 3745: if_icmpne 3899
        // 3748: ldc_w 937308961
        // 374b: wide iload 295
        // 374f: ixor
        // 3750: wide istore 295
        // 3754: aload 0
        // 3755: astore 84
        // 3757: new java/lang/StringBuilder
        // 375a: astore 163
        // 375c: aload 163
        // 375e: invokespecial java/lang/StringBuilder.<init> ()V
        // 3761: invokestatic a/C8.m49 ()[B
        // 3764: invokestatic a/C8.m19 ()[B
        // 3767: wide iload 295
        // 376b: invokestatic a/C8.swrbyihzlj ([B[BI)Ljava/lang/String;
        // 376e: astore 230
        // 3770: aload 163
        // 3772: aload 230
        // 3774: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 3777: astore 164
        // 3779: wide aload 277
        // 377d: astore 231
        // 377f: aload 231
        // 3781: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
        // 3784: astore 232
        // 3786: aload 164
        // 3788: aload 232
        // 378a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
        // 378d: astore 165
        // 378f: aload 165
        // 3791: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
        // 3794: astore 166
        // 3796: aload 84
        // 3798: aload 166
        // 379a: invokevirtual a/C8.sendChatError (Ljava/lang/String;)V
        // 379d: wide iload 295
        // 37a1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 37a4: ldc_w 536132009
        // 37a7: if_icmpne 38f2
        // 37aa: ldc_w 501429422
        // 37ad: wide iload 295
        // 37b1: ixor
        // 37b2: wide istore 295
        // 37b6: aload 0
        // 37b7: astore 85
        // 37b9: aload 85
        // 37bb: invokevirtual a/C8.usage ()V
        // 37be: wide iload 295
        // 37c2: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 37c5: ldc_w -252896039
        // 37c8: if_icmpne 3867
        // 37cb: ldc_w 1660968271
        // 37ce: wide iload 295
        // 37d2: ixor
        // 37d3: wide istore 295
        // 37d7: ldc_w 1562246869
        // 37da: wide iload 295
        // 37de: ixor
        // 37df: i2b
        // 37e0: istore 86
        // 37e2: iload 86
        // 37e4: putstatic a/C8.sendSuccess Z
        // 37e7: wide iload 295
        // 37eb: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 37ee: ldc_w -386926942
        // 37f1: if_icmpne 380e
        // 37f4: ldc_w 292409365
        // 37f7: wide iload 295
        // 37fb: ixor
        // 37fc: wide istore 295
        // 3800: return
        // 3801: nop
        // 3802: nop
        // 3803: nop
        // 3804: nop
        // 3805: nop
        // 3806: nop
        // 3807: nop
        // 3808: nop
        // 3809: nop
        // 380a: nop
        // 380b: nop
        // 380c: nop
        // 380d: athrow
        // 380e: wide iload 295
        // 3812: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3815: ldc 1211817811
        // 3817: if_icmpne 380e
        // 381a: wide iload 295
        // 381e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3821: ldc_w 1604750302
        // 3824: wide iload 295
        // 3828: ixor
        // 3829: if_icmpne 380e
        // 382c: ldc_w 1710806465
        // 382f: wide iload 295
        // 3833: ixor
        // 3834: pop
        // 3835: wide iload 295
        // 3839: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 383c: ldc_w -386926942
        // 383f: if_icmpne 380e
        // 3842: wide iload 295
        // 3846: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3849: ldc_w 1763251290
        // 384c: wide iload 295
        // 3850: ixor
        // 3851: if_icmpne 380e
        // 3854: ldc_w 5076627
        // 3857: wide iload 295
        // 385b: ixor
        // 385c: pop
        // 385d: new java/lang/IllegalAccessException
        // 3860: dup
        // 3861: ldc "double"
        // 3863: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 3866: athrow
        // 3867: wide iload 295
        // 386b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 386e: ldc_w -252896039
        // 3871: if_icmpne 3867
        // 3874: wide iload 295
        // 3878: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 387b: ldc_w 1196651778
        // 387e: wide iload 295
        // 3882: ixor
        // 3883: if_icmpne 3867
        // 3886: ldc_w 1147376400
        // 3889: wide iload 295
        // 388d: ixor
        // 388e: pop
        // 388f: new java/lang/RuntimeException
        // 3892: dup
        // 3893: ldc "double"
        // 3895: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 3898: athrow
        // 3899: wide iload 295
        // 389d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 38a0: ldc_w -1593499488
        // 38a3: if_icmpne 3899
        // 38a6: wide iload 295
        // 38aa: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 38ad: ldc_w 2042680768
        // 38b0: wide iload 295
        // 38b4: ixor
        // 38b5: if_icmpne 3899
        // 38b8: ldc_w 1847775583
        // 38bb: wide iload 295
        // 38bf: ixor
        // 38c0: pop
        // 38c1: wide iload 295
        // 38c5: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 38c8: ldc -52451494
        // 38ca: if_icmpne 3899
        // 38cd: wide iload 295
        // 38d1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 38d4: ldc_w 455640649
        // 38d7: wide iload 295
        // 38db: ixor
        // 38dc: if_icmpne 3899
        // 38df: ldc_w 1882441021
        // 38e2: wide iload 295
        // 38e6: ixor
        // 38e7: pop
        // 38e8: new java/io/IOException
        // 38eb: dup
        // 38ec: ldc "double"
        // 38ee: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 38f1: athrow
        // 38f2: wide iload 295
        // 38f6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 38f9: ldc_w 536132009
        // 38fc: if_icmpne 38f2
        // 38ff: wide iload 295
        // 3903: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3906: ldc_w 1376416827
        // 3909: wide iload 295
        // 390d: ixor
        // 390e: if_icmpne 38f2
        // 3911: ldc_w 735522850
        // 3914: wide iload 295
        // 3918: ixor
        // 3919: pop
        // 391a: new java/lang/RuntimeException
        // 391d: dup
        // 391e: ldc "double"
        // 3920: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 3923: athrow
        // 3924: wide iload 295
        // 3928: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 392b: ldc_w -734849861
        // 392e: if_icmpne 3924
        // 3931: wide iload 295
        // 3935: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3938: ldc_w 514340548
        // 393b: wide iload 295
        // 393f: ixor
        // 3940: if_icmpne 3924
        // 3943: ldc_w 2011868510
        // 3946: wide iload 295
        // 394a: ixor
        // 394b: pop
        // 394c: wide iload 295
        // 3950: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3953: ldc_w 549567560
        // 3956: if_icmpne 3924
        // 3959: wide iload 295
        // 395d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3960: ldc_w 281233641
        // 3963: wide iload 295
        // 3967: ixor
        // 3968: if_icmpne 3924
        // 396b: ldc_w 911525648
        // 396e: wide iload 295
        // 3972: ixor
        // 3973: pop
        // 3974: new java/lang/RuntimeException
        // 3977: dup
        // 3978: ldc "double"
        // 397a: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 397d: athrow
        // 397e: wide iload 295
        // 3982: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3985: ldc_w -107245061
        // 3988: if_icmpne 397e
        // 398b: wide iload 295
        // 398f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3992: ldc_w 2015277793
        // 3995: wide iload 295
        // 3999: ixor
        // 399a: if_icmpne 397e
        // 399d: ldc_w 1764320037
        // 39a0: wide iload 295
        // 39a4: ixor
        // 39a5: pop
        // 39a6: wide iload 295
        // 39aa: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 39ad: ldc_w -502618005
        // 39b0: if_icmpne 397e
        // 39b3: wide iload 295
        // 39b7: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 39ba: ldc_w 823902582
        // 39bd: wide iload 295
        // 39c1: ixor
        // 39c2: if_icmpne 397e
        // 39c5: ldc_w 587186644
        // 39c8: wide iload 295
        // 39cc: ixor
        // 39cd: pop
        // 39ce: new java/io/IOException
        // 39d1: dup
        // 39d2: ldc "double"
        // 39d4: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 39d7: athrow
        // 39d8: wide iload 295
        // 39dc: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 39df: ldc_w -1448435157
        // 39e2: if_icmpne 39d8
        // 39e5: wide iload 295
        // 39e9: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 39ec: ldc_w 19539173
        // 39ef: wide iload 295
        // 39f3: ixor
        // 39f4: if_icmpne 39d8
        // 39f7: ldc_w 154851782
        // 39fa: wide iload 295
        // 39fe: ixor
        // 39ff: pop
        // 3a00: wide iload 295
        // 3a04: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3a07: ldc_w -1003675805
        // 3a0a: if_icmpne 39d8
        // 3a0d: wide iload 295
        // 3a11: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3a14: ldc_w 1187235381
        // 3a17: wide iload 295
        // 3a1b: ixor
        // 3a1c: if_icmpne 39d8
        // 3a1f: ldc_w 1931061621
        // 3a22: wide iload 295
        // 3a26: ixor
        // 3a27: pop
        // 3a28: wide iload 295
        // 3a2c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3a2f: ldc -1534998320
        // 3a31: if_icmpne 39d8
        // 3a34: wide iload 295
        // 3a38: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3a3b: ldc_w 1329761696
        // 3a3e: wide iload 295
        // 3a42: ixor
        // 3a43: if_icmpne 39d8
        // 3a46: ldc_w 798033750
        // 3a49: wide iload 295
        // 3a4d: ixor
        // 3a4e: pop
        // 3a4f: wide iload 295
        // 3a53: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3a56: ldc_w 997039321
        // 3a59: if_icmpne 39d8
        // 3a5c: wide iload 295
        // 3a60: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3a63: ldc_w 27761805
        // 3a66: wide iload 295
        // 3a6a: ixor
        // 3a6b: if_icmpne 39d8
        // 3a6e: ldc_w 757000519
        // 3a71: wide iload 295
        // 3a75: ixor
        // 3a76: pop
        // 3a77: new java/lang/RuntimeException
        // 3a7a: dup
        // 3a7b: ldc "double"
        // 3a7d: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 3a80: athrow
        // 3a81: wide iload 295
        // 3a85: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3a88: ldc_w 339169456
        // 3a8b: if_icmpne 3a81
        // 3a8e: wide iload 295
        // 3a92: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3a95: ldc_w 1009511558
        // 3a98: wide iload 295
        // 3a9c: ixor
        // 3a9d: if_icmpne 3a81
        // 3aa0: ldc_w 2064361461
        // 3aa3: wide iload 295
        // 3aa7: ixor
        // 3aa8: pop
        // 3aa9: wide iload 295
        // 3aad: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3ab0: ldc_w 1669428746
        // 3ab3: if_icmpne 3a81
        // 3ab6: wide iload 295
        // 3aba: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3abd: ldc_w 1323852428
        // 3ac0: wide iload 295
        // 3ac4: ixor
        // 3ac5: if_icmpne 3a81
        // 3ac8: ldc_w 1913684437
        // 3acb: wide iload 295
        // 3acf: ixor
        // 3ad0: pop
        // 3ad1: wide iload 295
        // 3ad5: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3ad8: ldc_w -1420594455
        // 3adb: if_icmpne 3a81
        // 3ade: wide iload 295
        // 3ae2: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3ae5: ldc_w 949605806
        // 3ae8: wide iload 295
        // 3aec: ixor
        // 3aed: if_icmpne 3a81
        // 3af0: ldc_w 455734844
        // 3af3: wide iload 295
        // 3af7: ixor
        // 3af8: pop
        // 3af9: wide iload 295
        // 3afd: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3b00: ldc 542255768
        // 3b02: if_icmpne 3a81
        // 3b05: wide iload 295
        // 3b09: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3b0c: ldc_w 1859023476
        // 3b0f: wide iload 295
        // 3b13: ixor
        // 3b14: if_icmpne 3a81
        // 3b17: ldc_w 2124795252
        // 3b1a: wide iload 295
        // 3b1e: ixor
        // 3b1f: pop
        // 3b20: new java/lang/RuntimeException
        // 3b23: dup
        // 3b24: ldc "double"
        // 3b26: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 3b29: athrow
        // try (1051 -> 1066): 2364 java/lang/NumberFormatException
        // try (1980 -> 2015): 2063 java/lang/NumberFormatException
        // try (382 -> 453): 547 java/lang/Exception
        // try (577 -> 1100): 4782 java/lang/Exception
        // try (1251 -> 1700): 3033 java/lang/Exception
        // try (1796 -> 2049): 3661 java/lang/Exception
        // try (2377 -> 2560): 3903 java/lang/Exception
        // try (2647 -> 2653): 2683 java/lang/RuntimeException
        // try (2666 -> 2670): 2683 java/lang/RuntimeException
        // try (2306 -> 2312): 2342 java/lang/IllegalAccessException
        // try (2325 -> 2329): 2342 java/lang/IllegalAccessException
        // try (1728 -> 1734): 1764 java/io/IOException
        // try (1747 -> 1751): 1764 java/io/IOException
        // try (2075 -> 2081): 2111 java/lang/RuntimeException
        // try (2094 -> 2098): 2111 java/lang/RuntimeException
        // try (47 -> 53): 81 java/io/IOException
        // try (65 -> 69): 81 java/io/IOException
        // try (1118 -> 1124): 1154 java/io/IOException
        // try (1137 -> 1141): 1154 java/io/IOException
        // try (2140 -> 2146): 2176 java/lang/IllegalAccessException
        // try (2159 -> 2163): 2176 java/lang/IllegalAccessException
        // try (2569 -> 2575): 2605 java/lang/RuntimeException
        // try (2588 -> 2592): 2605 java/lang/RuntimeException
        // try (4172 -> 4178): 4208 java/lang/IllegalAccessException
        // try (4191 -> 4195): 4208 java/lang/IllegalAccessException
        // try (2218 -> 2224): 2254 java/lang/IllegalAccessException
        // try (2237 -> 2241): 2254 java/lang/IllegalAccessException
        // try (1185 -> 1191): 1221 java/io/IOException
        // try (1204 -> 1208): 1221 java/io/IOException
    }

    static {
        f49[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f49[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f49[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f49[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f49[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f49[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f49[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f49[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f49[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f49[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f49[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f49[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f49[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f49[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f49[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f49[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f49[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(5288636859106227895L).nextInt();
        f47 = 294779925 ^ var3;
    }

    public static String swrbyihzlj(byte[] par0, byte[] par1, int par2) {
        int var3 = par2;
        String var11 = Integer.toString(var3);
        byte[] var12 = var11.getBytes();
        byte[] var9 = var12;
        byte var13 = 0;
        int var10 = var13;

        while (true) {
            int var14 = var10;
            byte[] var4 = par0;
            int var18 = var4.length;
            if (var14 >= var18) {
                byte[] var5 = par0;
                Charset var6 = StandardCharsets.UTF_16;
                return new String(var5, var6);
            }

            byte[] var16 = par0;
            int var19 = var10;
            byte var21 = var16[var19];
            byte[] var27 = var9;
            int var7 = var10;
            byte[] var8 = var9;
            int var34 = var8.length;
            int var31 = var7 % var34;
            byte var28 = var27[var31];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var16[var19] = var23;
            byte[] var17 = par0;
            int var20 = var10;
            byte var24 = var17[var20];
            byte[] var29 = par1;
            int var32 = var10;
            byte[] var35 = par1;
            int var36 = var35.length;
            int var33 = var32 % var36;
            byte var30 = var29[var33];
            int var25 = var24 ^ var30;
            byte var26 = (byte)var25;
            var17[var20] = var26;
            var10++;
        }
    }

    private static byte[] m19() {
        return new byte[]{
            23,
            5,
            81,
            62,
            40,
            23,
            76,
            114,
            42,
            35,
            44,
            123,
            66,
            5,
            25,
            99,
            45,
            30,
            9,
            24,
            105,
            2,
            74,
            98,
            12,
            69,
            122,
            112,
            119,
            73,
            33,
            38,
            9,
            51,
            115,
            16,
            29,
            84,
            70,
            22,
            49,
            11,
            106,
            5,
            121,
            51,
            42,
            97,
            89,
            47,
            127,
            102,
            51,
            87,
            116,
            2,
            49,
            12,
            92,
            65,
            4,
            97,
            75,
            98,
            107,
            5,
            35,
            68,
            102,
            7,
            58,
            121,
            68,
            34,
            54,
            110,
            104,
            4,
            10,
            72,
            81,
            88,
            71,
            83,
            69,
            15,
            58,
            116,
            24,
            39,
            92,
            57,
            4,
            2,
            95,
            43,
            54,
            119,
            118,
            4,
            10,
            31,
            102,
            4,
            111,
            53,
            102,
            3,
            90,
            3,
            3,
            111,
            84,
            55,
            25,
            3,
            54,
            30,
            12,
            70,
            28,
            73,
            106,
            66,
            93
        };
    }

    private static byte[] m20() {
        return new byte[]{
            -40,
            -50,
            97,
            67,
            16,
            77,
            123,
            53,
            24,
            112,
            29,
            35,
            114,
            88,
            33,
            51,
            26,
            15,
            59,
            71,
            88,
            89,
            122,
            50,
            52,
            20
        };
    }

    private static byte[] m21() {
        return new byte[]{-47, -61, 103, 80};
    }

    private static byte[] m22() {
        return new byte[]{-47, -61, 103, 47};
    }

    private static byte[] m23() {
        return new byte[]{
            -37,
            -54,
            103,
            79,
            25,
            78,
            121,
            49,
            26,
            116,
            30,
            39,
            116,
            84,
            40,
            48,
            24,
            11,
            57,
            76,
            91,
            93,
            124,
            53,
            61,
            30,
            79,
            32,
            71,
            30,
            19,
            120,
            63,
            43,
            66,
            84,
            40,
            4,
            118,
            84,
            3,
            79,
            92,
            84,
            72,
            106,
            31,
            51,
            105,
            57,
            77,
            56,
            5,
            14,
            69,
            88,
            4,
            92,
            108,
            91,
            54,
            113
        };
    }

    private static byte[] m24() {
        return new byte[]{
            -37,
            -54,
            103,
            40,
            25,
            0,
            121,
            111,
            26,
            92,
            30,
            37,
            116,
            29,
            40,
            57,
            24,
            94,
            57,
            66,
            91,
            70,
            124,
            51,
            61,
            2,
            79,
            41,
            71,
            26,
            19,
            54,
            63,
            105,
            66,
            72,
            40,
            14,
            118,
            76,
            3,
            27,
            92,
            78,
            72,
            97,
            31,
            32,
            105,
            109,
            77,
            63,
            5,
            1,
            69,
            82,
            4,
            16
        };
    }

    private static byte[] m25() {
        return new byte[]{-36, -50, 102, 92, 17, 71, 127, 52, 30, 54};
    }

    private static byte[] m26() {
        return new byte[]{-36, -50, 102, 47, 17, 79, 127, 47, 30, 114, 24, 57, 115, 80, 44, 53, 31, 13, 60, 95, 94, 19};
    }

    private static byte[] m27() {
        return new byte[]{-36, -50, 102, 40, 17, 81, 127, 96};
    }

    private static byte[] m28() {
        return new byte[]{-36, -50, 102, 47, 17, 86, 127, 47, 30, 54};
    }

    private static byte[] m29() {
        return new byte[]{
            -34,
            -55,
            99,
            69,
            29,
            65,
            124,
            99,
            26,
            103,
            31,
            44,
            119,
            68,
            32,
            39,
            28,
            71,
            62,
            69,
            91,
            80,
            127,
            123,
            60,
            7,
            74,
            55,
            68,
            30,
            20,
            112,
            48,
            106,
            66,
            70,
            42,
            14,
            116,
            70,
            4,
            86,
            90,
            20,
            73,
            98,
            25,
            60,
            108,
            104,
            70,
            118,
            2,
            19,
            67,
            89,
            3,
            92,
            105,
            88,
            52,
            61,
            123,
            58,
            88,
            83,
            22,
            4,
            95,
            91,
            11,
            44,
            115,
            49
        };
    }

    private static byte[] m30() {
        return new byte[]{-47, -54, 103, 90, 27, 67, 120, 50, 28, 59};
    }

    private static byte[] m31() {
        return new byte[]{-47, -54, 103, 41, 27, 75, 120, 41, 28, 127, 28, 56, 117, 90, 40, 50, 25, 15, 49, 91, 95, 21};
    }

    private static byte[] m32() {
        return new byte[]{-47, -54, 103, 41, 27, 82, 120, 41, 28, 59};
    }

    private static byte[] m33() {
        return new byte[]{-40, -55, 105, 82};
    }

    private static byte[] m34() {
        return new byte[]{-40, -55, 105, 45};
    }

    private static byte[] m35() {
        return new byte[]{-36, -54, 98, 38, 28, 80, 125, 32, 18, 122, 28, 61, 122, 84};
    }

    private static byte[] m36() {
        return new byte[]{-37, -62, 100, 80};
    }

    private static byte[] m37() {
        return new byte[]{-37, -62, 100, 47};
    }

    private static byte[] m38() {
        return new byte[]{
            -37,
            -54,
            100,
            66,
            30,
            75,
            123,
            48,
            27,
            119,
            30,
            39,
            119,
            89,
            47,
            53,
            26,
            10,
            56,
            67,
            91,
            71,
            127,
            58,
            58,
            21,
            77,
            33,
            70,
            14
        };
    }

    private static byte[] m39() {
        return new byte[]{-36, -56, 102, 47};
    }

    private static byte[] m40() {
        return new byte[]{-36, -56, 102, 80};
    }

    private static byte[] m41() {
        return new byte[]{
            -38, -49, 102, 66, 27, 76, 122, 52, 18, 113, 25, 32, 119, 95, 44, 49, 29, 6, 58, 69, 94, 82, 121, 47
        };
    }

    private static byte[] m42() {
        return new byte[]{-33, -53, 100, 41};
    }

    private static byte[] m43() {
        return new byte[]{
            -40,
            -53,
            102,
            121,
            30,
            68,
            127,
            45,
            30,
            114,
            29,
            25,
            117,
            68,
            47,
            54,
            30,
            76,
            61,
            72,
            88,
            64,
            125,
            37,
            58,
            78,
            73,
            39,
            67,
            29,
            16,
            123,
            62,
            116,
            69,
            67
        };
    }

    private static byte[] m44() {
        return new byte[]{-37, -54, 105, 89, 30, 71, 122, 53, 19, 52};
    }

    private static byte[] m45() {
        return new byte[]{-37, -54, 105, 42};
    }

    private static byte[] m46() {
        return new byte[]{-37, -54, 105, 42, 30, 86, 122, 46, 19, 52};
    }

    private static byte[] m47() {
        return new byte[]{-34, -49, 96, 88};
    }

    private static byte[] m48() {
        return new byte[]{-34, -49, 96, 39};
    }

    private static byte[] m49() {
        return new byte[]{-33, -54, 98, 67, 16, 82, 120, 49, 25, 122, 28, 58, 122, 7, 46, 119};
    }

    private static byte[] m50() {
        return new byte[]{-33, -52, 100, 36};
    }

    private static byte[] m51() {
        return new byte[]{-47, -54, 97, 88};
    }

    private static byte[] m52() {
        return new byte[]{-47, -54, 97, 39};
    }

    private static byte[] m53() {
        return new byte[]{
            -40,
            -53,
            104,
            85,
            30,
            69,
            121,
            52,
            25,
            101,
            29,
            35,
            123,
            83,
            47,
            51,
            24,
            12,
            58,
            68,
            88,
            92,
            115,
            46,
            58,
            82,
            79,
            36,
            68,
            20,
            16,
            98,
            48,
            101,
            69,
            67
        };
    }

    private static byte[] m54() {
        return new byte[]{
            -36,
            -55,
            97,
            69,
            31,
            76,
            127,
            47,
            29,
            99,
            31,
            39,
            116,
            87,
            45,
            112,
            20,
            71,
            60,
            68,
            89,
            64,
            125,
            118,
            63,
            26,
            77,
            42,
            68,
            12,
            23,
            127,
            61,
            100
        };
    }

    private static byte[] m55() {
        return new byte[]{-34, -50, 100, 41};
    }

    private static int m56(int par0, int par1) {
        return par0 ^ par1;
    }
}
