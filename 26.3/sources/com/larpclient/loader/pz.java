package com.larpclient.loader;

public interface pz extends fd {
   boolean swapBusy();

   boolean queuePreset(int var1, int[] var2);

   int dealtCards();

   int playerTotal();

   int bankerTotal();

   String presetText();

   String pendingLabel();

   int countTemplates();

   void setTarget(String var1);

   void setPresetValues(int[] var1);
}
