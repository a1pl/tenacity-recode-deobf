package net.minecraft.util;

import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CryptManager {
   private static final Logger LOGGER = LogManager.getLogger();

   public static SecretKey createNewSharedKey() {
      try {
         KeyGenerator var0 = KeyGenerator.getInstance("AES");
         var0.init(128);
         return var0.generateKey();
      } catch (NoSuchAlgorithmException var1) {
         throw new Error(var1);
      }
   }

   public static KeyPair generateKeyPair() {
      try {
         KeyPairGenerator var0 = KeyPairGenerator.getInstance("RSA");
         var0.initialize(1024);
         return var0.generateKeyPair();
      } catch (NoSuchAlgorithmException var1) {
         var1.printStackTrace();
         LOGGER.error("Key pair generation failed!");
         return null;
      }
   }

   public static byte[] getServerIdHash(String var0, PublicKey var1, SecretKey var2) {
      try {
         return digestOperation("SHA-1", var0.getBytes("ISO_8859_1"), var2.getEncoded(), var1.getEncoded());
      } catch (UnsupportedEncodingException var4) {
         var4.printStackTrace();
         return null;
      }
   }

   private static byte[] digestOperation(String param0, byte[]... param1) {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: aload 0
         // Corpseflower: 1: invokestatic java/security/MessageDigest.getInstance (Ljava/lang/String;)Ljava/security/MessageDigest;
         // Corpseflower: 4: astore 2
         // Corpseflower: 5: aload 1
         // Corpseflower: 6: astore 3
         // Corpseflower: 7: aload 3
         // Corpseflower: 8: arraylength
         // Corpseflower: 9: istore 4
         // Corpseflower: b: bipush 0
         // Corpseflower: c: istore 5
         // Corpseflower: targets: block_2, exception -> block_8
      // Corpseflower: block_2:
         // Corpseflower: 0e: iload 5
         // Corpseflower: 10: iload 4
         // Corpseflower: 12: if_icmpge 27
         // Corpseflower: targets: block_4, block_3
      // Corpseflower: block_3:
         // Corpseflower: 15: aload 3
         // Corpseflower: 16: iload 5
         // Corpseflower: 18: aaload
         // Corpseflower: 19: astore 6
         // Corpseflower: 1b: aload 2
         // Corpseflower: 1c: aload 6
         // Corpseflower: 1e: invokevirtual java/security/MessageDigest.update ([B)V
         // Corpseflower: 21: iinc 5 1
         // Corpseflower: targets: block_2, exception -> block_9
      // Corpseflower: block_4:
         // Corpseflower: 27: aload 2
         // Corpseflower: 28: invokevirtual java/security/MessageDigest.digest ()[B
         // Corpseflower: 2b: areturn
         // Corpseflower: targets: exit, exception -> block_8
      // Corpseflower: block_8:
         // Corpseflower: 2c: astore 2
         // Corpseflower: 2d: aload 2
         // Corpseflower: 2e: invokevirtual java/security/NoSuchAlgorithmException.printStackTrace ()V
         // Corpseflower: 31: aconst_null
         // Corpseflower: 32: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_9:
         // Corpseflower: 0: astore 2
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual java/security/NoSuchAlgorithmException.printStackTrace ()V
         // Corpseflower: 0: aconst_null
         // Corpseflower: 0: areturn
         // Corpseflower: targets: exit
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   public static PublicKey decodePublicKey(byte[] var0) {
      try {
         X509EncodedKeySpec var1 = new X509EncodedKeySpec(var0);
         KeyFactory var2 = KeyFactory.getInstance("RSA");
         return var2.generatePublic(var1);
      } catch (NoSuchAlgorithmException var3) {
      } catch (InvalidKeySpecException var4) {
      }

      LOGGER.error("Public key reconstitute failed!");
      return null;
   }

   public static SecretKey decryptSharedKey(PrivateKey var0, byte[] var1) {
      return new SecretKeySpec(decryptData(var0, var1), "AES");
   }

   public static byte[] encryptData(Key var0, byte[] var1) {
      return cipherOperation(1, var0, var1);
   }

   public static byte[] decryptData(Key var0, byte[] var1) {
      return cipherOperation(2, var0, var1);
   }

   private static byte[] cipherOperation(int var0, Key var1, byte[] var2) {
      try {
         return createTheCipherInstance(var0, var1.getAlgorithm(), var1).doFinal(var2);
      } catch (IllegalBlockSizeException var4) {
         var4.printStackTrace();
      } catch (BadPaddingException var5) {
         var5.printStackTrace();
      }

      LOGGER.error("Cipher data failed!");
      return null;
   }

   private static Cipher createTheCipherInstance(int var0, String var1, Key var2) {
      try {
         Cipher var3 = Cipher.getInstance(var1);
         var3.init(var0, var2);
         return var3;
      } catch (InvalidKeyException var4) {
         var4.printStackTrace();
      } catch (NoSuchAlgorithmException var5) {
         var5.printStackTrace();
      } catch (NoSuchPaddingException var6) {
         var6.printStackTrace();
      }

      LOGGER.error("Cipher creation failed!");
      return null;
   }

   public static Cipher createNetCipherInstance(int var0, Key var1) {
      try {
         Cipher var2 = Cipher.getInstance("AES/CFB8/NoPadding");
         var2.init(var0, var1, new IvParameterSpec(var1.getEncoded()));
         return var2;
      } catch (GeneralSecurityException var3) {
         throw new RuntimeException(var3);
      }
   }
}
