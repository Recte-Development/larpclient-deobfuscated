package com.larpclient.loader;

public interface uu extends AutoCloseable {
   void enable(String var1);

   void disable();

   void tick(uu.n var1);

   void corrected();

   boolean recovering();

   int collisionEntities();

   @Override
   default void close() {
      this.disable();
   }

   interface n {
      String mode();

      double multiplier();

      boolean autoJump();

      boolean onlyOnGround();

      boolean damageBoost();

      double strafeStrength();

      boolean smoothAccel();

      double collisionBoost();

      int collisionLimit();

      boolean moving();
   }
}
