package net.optifine.expr;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class TestExpressions {
   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public static void main(String[] var0) throws Exception {
      ExpressionParser var1 = new ExpressionParser((IExpressionResolver)null);

      while (true) {
         String var4;
         try {
            InputStreamReader var2 = new InputStreamReader(System.in);
            BufferedReader var3 = new BufferedReader(var2);
            var4 = var3.readLine();
            if (var4.length() <= 0) {
               return;
            }
         } catch (Exception var10) {
            var10.printStackTrace();
            continue;
         }

         IExpression var5;
         try {
            var5 = var1.parse(var4);
            if (var5 instanceof IExpressionFloat) {
               IExpressionFloat var6 = (IExpressionFloat)var5;
               float var7 = var6.eval();
               System.out.println("" + var7);
            }
         } catch (Exception var9) {
            var9.printStackTrace();
            continue;
         }

         if (var5 instanceof IExpressionBool) {
            try {
               IExpressionBool var11 = (IExpressionBool)var5;
               boolean var12 = var11.eval();
               System.out.println("" + var12);
            } catch (Exception var8) {
               var8.printStackTrace();
            }
         }
      }
   }
}
