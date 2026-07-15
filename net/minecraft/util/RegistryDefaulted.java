package net.minecraft.util;

public class RegistryDefaulted<K, V> extends RegistrySimple<K, V> {
   private final V defaultObject;

   public RegistryDefaulted(V var1) {
      this.defaultObject = (V)var1;
   }

   @Override
   public V getObject(K var1) {
      Object var2 = super.getObject((K)var1);
      return (V)(var2 == null ? this.defaultObject : var2);
   }
}
