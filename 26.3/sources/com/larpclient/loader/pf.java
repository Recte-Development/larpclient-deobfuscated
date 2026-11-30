package com.larpclient.loader;

import com.larpclient.kf;
import java.math.BigDecimal;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.scores.Objective;

public interface pf extends AutoCloseable {
   void attach(pf.y var1);

   void display(kf.q var1);

   void reset();

   BigDecimal shownBalance(Object var1);

   MutableComponent sidebarMoney(Object var1, MutableComponent var2, Component var3, String var4, String var5);

   Component tabMoney(Object var1, Component var2);

   Component balanceMessage(Object var1, Component var2, boolean var3);

   void diagnoseSidebar(Object var1, Objective var2);

   @Override
   default void close() {
      this.reset();
   }

   interface y {
      boolean spoofMoney();

      boolean deductPayments();

      boolean showTax();

      boolean actionBar();

      boolean sound();

      BigDecimal configuredBalance();

      BigDecimal taxOn(BigDecimal var1);

      Component errorMessage(String var1);
   }
}
