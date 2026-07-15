package a.core.interface;

public interface C280 {
   void onEvent(C121 var1);

   default int priorityFor(Class<? extends C121> var1) {
      return 0;
   }

   default boolean receivesCancelled(Class<? extends C121> var1) {
      return true;
   }
}
