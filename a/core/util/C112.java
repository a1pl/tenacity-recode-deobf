package a.core.util;

import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C112 {
   public final int moveSpeed;
   public final int moveSlowdown;
   public final int digSpeed;
   public final int digSlowdown;
   public final int damageBoost;
   public final int heal;
   public final int harm;
   public final int jump;
   public final int confusion;
   public final int regeneration;
   public final int resistance;
   public final int fireResistance;
   public final int waterBreathing;
   public final int invisibility;
   public final int blindness;
   public final int nightVision;
   public final int hunger;
   public final int weakness;
   public final int poison;
   public final int wither;
   public final int healthBoost;
   public final int absorption;
   public final int saturation;
   private static int f640;
   private transient int f641;
   private static String[] f642 = new String[15];

   public C112() {
      int var50 = 849960970;
      this.f641 = 547196436 ^ f640;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var50)) {
            case 36182202:
               var50 = 192524414;
            case 1555709474:
               var50 = 1680759909 ^ var50;
               this.moveSpeed = 1;
               var50 = 765449877 ^ var50;
               this.moveSlowdown = 2;
               var50 = 1478474294 ^ var50;
               this.digSpeed = 3;
               var50 = 672301791 ^ var50;
               this.digSlowdown = 4;
               var50 = 1893400185 ^ var50;
               this.damageBoost = 5;
               var50 = 535533206 ^ var50;
               this.heal = 6;
               var50 = 1572090499 ^ var50;
               this.harm = 7;
               var50 = 2011750447 ^ var50;
               this.jump = 8;
               var50 = 2076650354 ^ var50;
               this.confusion = 9;
               var50 = 395149329 ^ var50;
               this.regeneration = 10;
               var50 = 813760213 ^ var50;
               this.resistance = 11;
               var50 = 1929280515 ^ var50;
               this.fireResistance = 12;
               var50 = 786867863 ^ var50;
               this.waterBreathing = 13;
               var50 = 319210587 ^ var50;
               this.invisibility = 14;
               var50 = 860853705 ^ var50;
               this.blindness = 15;
               var50 = 1527372935 ^ var50;
               this.nightVision = 16;
               var50 = 225359096 ^ var50;
               this.hunger = 17;
               var50 = 1241651775 ^ var50;
               this.weakness = 18;
               var50 = 1250836423 ^ var50;
               this.poison = 19;
               var50 = 670974224 ^ var50;
               this.wither = 20;
               var50 = 2020497814 ^ var50;
               this.healthBoost = 21;
               var50 = 202343643 ^ var50;
               this.absorption = 22;
               int var10000 = 1859079117 ^ var50;
               this.saturation = 23;
               return;
            case 781388046:
               break;
            case 1653116592:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   static {
      f642[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f642[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f642[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f642[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f642[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f642[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f642[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f642[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f642[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f642[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f642[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f642[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f642[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f642[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f642[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var3 = new Random(3740230400653889586L).nextInt();
      f640 = 95699116 ^ var3;
   }
}
