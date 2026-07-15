package net.minecraft.world.chunk.storage;

import com.google.common.collect.Lists;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import net.minecraft.server.MinecraftServer;

public class RegionFile {
   private static final byte[] emptySector = new byte[4096];
   private final File fileName;
   private RandomAccessFile dataFile;
   private final int[] offsets = new int[1024];
   private final int[] chunkTimestamps = new int[1024];
   private List<Boolean> sectorFree;
   private int sizeDelta;
   private long lastModified;

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public RegionFile(File var1) {
      this.fileName = var1;
      this.sizeDelta = 0;

      label121: {
         try {
            if (var1.exists()) {
               this.lastModified = var1.lastModified();
            }

            this.dataFile = new RandomAccessFile(var1, "rw");
            if (this.dataFile.length() >= 4096L) {
               break label121;
            }
         } catch (IOException var17) {
            var17.printStackTrace();
            return;
         }

         int var2 = 0;

         while (var2 < 1024) {
            try {
               this.dataFile.writeInt(0);
               var2++;
            } catch (IOException var16) {
               var16.printStackTrace();
               return;
            }
         }

         var2 = 0;

         while (var2 < 1024) {
            try {
               this.dataFile.writeInt(0);
               var2++;
            } catch (IOException var15) {
               var15.printStackTrace();
               return;
            }
         }

         try {
            this.sizeDelta += 8192;
         } catch (IOException var14) {
            var14.printStackTrace();
            return;
         }
      }

      label122: {
         try {
            if ((this.dataFile.length() & 4095L) == 0L) {
               break label122;
            }
         } catch (IOException var13) {
            var13.printStackTrace();
            return;
         }

         int var19 = 0;

         try {
            while (var19 < (this.dataFile.length() & 4095L)) {
               this.dataFile.write(0);
               var19++;
            }
         } catch (IOException var12) {
            var12.printStackTrace();
            return;
         }
      }

      int var3;
      int var20;
      try {
         var20 = (int)this.dataFile.length() / 4096;
         this.sectorFree = Lists.newArrayListWithCapacity(var20);
         var3 = 0;
      } catch (IOException var11) {
         var11.printStackTrace();
         return;
      }

      while (var3 < var20) {
         try {
            this.sectorFree.add(true);
            var3++;
         } catch (IOException var10) {
            var10.printStackTrace();
            return;
         }
      }

      try {
         this.sectorFree.set(0, false);
         this.sectorFree.set(1, false);
         this.dataFile.seek(0L);
         var3 = 0;
      } catch (IOException var8) {
         var8.printStackTrace();
         return;
      }

      for (; var3 < 1024; var3++) {
         int var4;
         try {
            var4 = this.dataFile.readInt();
            this.offsets[var3] = var4;
            if (var4 == 0 || (var4 >> 8) + (var4 & 0xFF) > this.sectorFree.size()) {
               continue;
            }
         } catch (IOException var9) {
            var9.printStackTrace();
            return;
         }

         int var5 = 0;

         while (var5 < (var4 & 0xFF)) {
            try {
               this.sectorFree.set((var4 >> 8) + var5, false);
               var5++;
            } catch (IOException var7) {
               var7.printStackTrace();
               return;
            }
         }
      }

      var3 = 0;

      while (var3 < 1024) {
         try {
            int var23 = this.dataFile.readInt();
            this.chunkTimestamps[var3] = var23;
            var3++;
         } catch (IOException var6) {
            var6.printStackTrace();
            return;
         }
      }
   }

   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public synchronized DataInputStream getChunkDataInputStream(int var1, int var2) {
      if (this.outOfBounds(var1, var2)) {
         return null;
      } else {
         int var3;
         try {
            var3 = this.getOffset(var1, var2);
            if (var3 == 0) {
               return null;
            }
         } catch (IOException var13) {
            return null;
         }

         int var4;
         int var5;
         try {
            var4 = var3 >> 8;
            var5 = var3 & 0xFF;
            if (var4 + var5 > this.sectorFree.size()) {
               return null;
            }
         } catch (IOException var12) {
            return null;
         }

         int var6;
         try {
            this.dataFile.seek(var4 * 4096);
            var6 = this.dataFile.readInt();
            if (var6 > 4096 * var5) {
               return null;
            }
         } catch (IOException var11) {
            return null;
         }

         if (var6 <= 0) {
            return null;
         } else {
            byte var7;
            try {
               var7 = this.dataFile.readByte();
               if (var7 == 1) {
                  byte[] var14 = new byte[var6 - 1];
                  this.dataFile.read(var14);
                  return new DataInputStream(new BufferedInputStream(new GZIPInputStream(new ByteArrayInputStream(var14))));
               }
            } catch (IOException var10) {
               return null;
            }

            if (var7 == 2) {
               try {
                  byte[] var8 = new byte[var6 - 1];
                  this.dataFile.read(var8);
                  return new DataInputStream(new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(var8))));
               } catch (IOException var9) {
                  return null;
               }
            } else {
               return null;
            }
         }
      }
   }

   public DataOutputStream getChunkDataOutputStream(int var1, int var2) {
      return this.outOfBounds(var1, var2) ? null : new DataOutputStream(new DeflaterOutputStream(new RegionFile.ChunkBuffer(var1, var2)));
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   protected synchronized void write(int var1, int var2, byte[] var3, int var4) {
      int var6;
      int var7;
      int var8;
      try {
         int var5 = this.getOffset(var1, var2);
         var6 = var5 >> 8;
         var7 = var5 & 0xFF;
         var8 = (var4 + 5) / 4096 + 1;
         if (var8 >= 256) {
            return;
         }
      } catch (IOException var25) {
         var25.printStackTrace();
         return;
      }

      if (var6 != 0 && var7 == var8) {
         try {
            this.write(var6, var3, var4);
         } catch (IOException var20) {
            var20.printStackTrace();
            return;
         }
      } else {
         int var9 = 0;

         while (var9 < var7) {
            try {
               this.sectorFree.set(var6 + var9, true);
               var9++;
            } catch (IOException var19) {
               var19.printStackTrace();
               return;
            }
         }

         int var10;
         label121: {
            try {
               var9 = this.sectorFree.indexOf(true);
               var10 = 0;
               if (var9 == -1) {
                  break label121;
               }
            } catch (IOException var22) {
               var22.printStackTrace();
               return;
            }

            int var11 = var9;

            while (true) {
               try {
                  if (var11 >= this.sectorFree.size()) {
                     break;
                  }
               } catch (IOException var21) {
                  var21.printStackTrace();
                  return;
               }

               label95:
               if (var10 != 0) {
                  label93: {
                     try {
                        if (this.sectorFree.get(var11)) {
                           break label93;
                        }
                     } catch (IOException var24) {
                        var24.printStackTrace();
                        return;
                     }

                     var10 = 0;
                     break label95;
                  }

                  var10++;
               } else {
                  label88: {
                     try {
                        if (!this.sectorFree.get(var11)) {
                           break label88;
                        }
                     } catch (IOException var23) {
                        var23.printStackTrace();
                        return;
                     }

                     var9 = var11;
                     var10 = 1;
                  }
               }

               if (var10 >= var8) {
                  break;
               }

               var11++;
            }
         }

         if (var10 >= var8) {
            int var29;
            try {
               var6 = var9;
               this.setOffset(var1, var2, var9 << 8 | var8);
               var29 = 0;
            } catch (IOException var18) {
               var18.printStackTrace();
               return;
            }

            while (var29 < var8) {
               try {
                  this.sectorFree.set(var6 + var29, false);
                  var29++;
               } catch (IOException var17) {
                  var17.printStackTrace();
                  return;
               }
            }

            try {
               this.write(var6, var3, var4);
            } catch (IOException var16) {
               var16.printStackTrace();
               return;
            }
         } else {
            int var30;
            try {
               this.dataFile.seek(this.dataFile.length());
               var6 = this.sectorFree.size();
               var30 = 0;
            } catch (IOException var15) {
               var15.printStackTrace();
               return;
            }

            while (var30 < var8) {
               try {
                  this.dataFile.write(emptySector);
                  this.sectorFree.add(false);
                  var30++;
               } catch (IOException var14) {
                  var14.printStackTrace();
                  return;
               }
            }

            try {
               this.sizeDelta += 4096 * var8;
               this.write(var6, var3, var4);
               this.setOffset(var1, var2, var6 << 8 | var8);
            } catch (IOException var13) {
               var13.printStackTrace();
               return;
            }
         }
      }

      try {
         this.setChunkTimestamp(var1, var2, (int)(MinecraftServer.getCurrentTimeMillis() / 1000L));
      } catch (IOException var12) {
         var12.printStackTrace();
      }
   }

   private void write(int var1, byte[] var2, int var3) throws IOException {
      this.dataFile.seek(var1 * 4096);
      this.dataFile.writeInt(var3 + 1);
      this.dataFile.writeByte(2);
      this.dataFile.write(var2, 0, var3);
   }

   private boolean outOfBounds(int var1, int var2) {
      return var1 < 0 || var1 >= 32 || var2 < 0 || var2 >= 32;
   }

   private int getOffset(int var1, int var2) {
      return this.offsets[var1 + var2 * 32];
   }

   public boolean isChunkSaved(int var1, int var2) {
      return this.getOffset(var1, var2) != 0;
   }

   private void setOffset(int var1, int var2, int var3) throws IOException {
      this.offsets[var1 + var2 * 32] = var3;
      this.dataFile.seek((var1 + var2 * 32) * 4);
      this.dataFile.writeInt(var3);
   }

   private void setChunkTimestamp(int var1, int var2, int var3) throws IOException {
      this.chunkTimestamps[var1 + var2 * 32] = var3;
      this.dataFile.seek(4096 + (var1 + var2 * 32) * 4);
      this.dataFile.writeInt(var3);
   }

   public void close() throws IOException {
      if (this.dataFile != null) {
         this.dataFile.close();
      }
   }

   class ChunkBuffer extends ByteArrayOutputStream {
      private int chunkX;
      private int chunkZ;

      public ChunkBuffer(int var2, int var3) {
         super(8096);
         this.chunkX = var2;
         this.chunkZ = var3;
      }

      @Override
      public void close() throws IOException {
         RegionFile.this.write(this.chunkX, this.chunkZ, this.buf, this.count);
      }
   }
}
