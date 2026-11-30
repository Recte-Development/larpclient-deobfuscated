package com.larpclient;

public record kk(
   int left,
   int top,
   int width,
   int height,
   int contentX,
   int right,
   int bodyTop,
   int bottom,
   int inspectorX,
   boolean columns,
   int inspectorWidth,
   int catalogRight
) {
   public static final int SIDEBAR_WIDTH = 124;
   public static final int SIDEBAR_GAP = 10;
   static final int WINDOW_MAX = 566;
   static final int WINDOW_MAX_NARROW = 476;
   static final int SETTINGS_WIDTH = 224;
   public static final int ROW_HEIGHT = 28;
   public static final int ROW_PITCH = 34;
   public static final int GRID_GAP = 8;

   public kk(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, boolean var10) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, 0, 0);
   }

   public kk(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, boolean var10, int var11) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, 0);
   }

   public boolean detachedInspector() {
      boolean var1 = mz.Y;
      int var10000 = this.inspectorWidth;
      if (!var1) {
         var10000 = this.inspectorWidth > 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public boolean catalog() {
      boolean var1 = mz.Y;
      int var10000 = this.catalogRight;
      if (!var1) {
         var10000 = this.catalogRight > 0 ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   public int sidebarX() {
      return this.left - 10 - 124;
   }

   public int sidebarRight() {
      return this.left - 10;
   }

   public boolean containsSidebar(double var1, double var3) {
      boolean var5 = mz.Y;
      double var10000 = var1;
      if (!var5) {
         if (!(var1 >= this.sidebarX())) {
            return false;
         }

         var10000 = var1;
      }

      kk var7;
      label42: {
         int var10001 = this.sidebarRight();
         if (!var5) {
            if (!(var10000 < var10001)) {
               return false;
            }

            var10000 = var3;
            var7 = this;
            if (var5) {
               break label42;
            }

            var10001 = this.top;
         }

         if (!(var10000 >= var10001)) {
            return false;
         }

         var10000 = var3;
         var7 = this;
      }

      double var8;
      int var6 = (var8 = var10000 - (var7.top + this.height)) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
      return (boolean)(var5 ? (var6 != 0) : var6 < 0);
   }

   public boolean containsNavigation(double var1, double var3) {
      boolean var5;
      double var6;
      double var10001;
      label34: {
         var5 = mz.Y;
         byte var10000 = (byte)(com.larpclient.DecompiledValues.byteValue(this.containsSidebar(var1, var3)));
         if (!var5) {
            if (var10000 == 0) {
               return false;
            }

            var6 = var3;
            var10001 = this.navigationTop();
            if (var5) {
               break label34;
            }

            double var8;
            var10000 = (byte)((var8 = var3 - var10001) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1));
         }

         if (var10000 < 0) {
            return false;
         }

         var6 = var3;
         var10001 = this.navigationBottom();
      }

      double var9;
      int var7 = (var9 = var6 - var10001) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
      return (boolean)(var5 ? (var7 != 0) : var7 < 0);
   }

   public int logoY() {
      return this.top + 14;
   }

   public int moduleCardRight(double var1) {
      return this.moduleListRight(var1) - 10;
   }

   public int moduleScrollbarX(double var1) {
      return this.moduleListRight(var1) - 3;
   }

   public int presetLeft() {
      return this.left + 8;
   }

   public int presetWidth() {
      return Math.min(108, (this.right - this.presetLeft() - 80) / 2);
   }

   public int larpPresetLeft() {
      return this.presetLeft() + this.presetWidth() + 8;
   }

   public int navigationTop() {
      return this.top + 54;
   }

   public int navigationGap() {
      return 10;
   }

   public int accountY() {
      return this.top + this.height - 36;
   }

   public int accountSize() {
      return 24;
   }

   public int navigationBottom() {
      return this.accountY() - 12;
   }

   public int navigationPitch(int var1) {
      boolean var2 = mz.Y;
      int var10000 = var1;
      if (!var2) {
         if (var1 <= 0) {
            return 28;
         }

         var10000 = Math.clamp((this.navigationBottom() - this.navigationTop() - this.navigationGap()) / var1, 22, 28);
      }

      return var10000;
   }

   public int navigationScrollLimit(int var1) {
      return Math.max(0, this.navigationPitch(var1) * var1 + this.navigationGap() - (this.navigationBottom() - this.navigationTop()));
   }

   public int themeSwitchY() {
      return this.bottom + 6;
   }

   public int themeSwitchHeight() {
      return 20;
   }

   public int profileLeft() {
      return this.larpPresetLeft() + this.presetWidth() + 12;
   }

   public int profileWidth() {
      return Math.max(1, this.right - this.profileLeft() - 4);
   }

   public int profileY() {
      return this.bottom + 12;
   }

   public int helpLeft() {
      return this.left + 12;
   }

   public int helpWidth() {
      return Math.max(1, this.width - 24);
   }

   public int helpY() {
      return this.bottom + 31;
   }

   public int moduleListLeft(double var1) {
      return this.contentX - (int)Math.round(12.0 * (1.0 - Math.clamp(var1, 0.0, 1.0)));
   }

   public int moduleClipLeft() {
      return this.contentX - 6;
   }

   public int moduleListRight(double var1) {
      boolean var3 = mz.Y;
      kk var10000 = this;
      if (!var3) {
         if (this.catalog()) {
            return this.inspectorX - 10;
         }

         var10000 = this;
      }

      if (!var3) {
         label28:
         if (var10000.columns) {
            int var5 = (com.larpclient.DecompiledValues.integer(this.detachedInspector()));
            if (!var3) {
               if (var5 != 0) {
                  break label28;
               }

               var5 = Math.min(72, (this.right - this.contentX) / 8);
            }

            int var4 = var5;
            return this.inspectorX - 10 + (int)Math.round(var4 * (1.0 - Math.clamp(var1, 0.0, 1.0)));
         }

         var10000 = this;
      }

      return var10000.right;
   }

   public kk moduleInspector(double var1) {
      boolean var3 = mz.Y;
      kk var10000 = this;
      if (!var3) {
         if (this.catalog()) {
            int var5 = (int)Math.round(12.0 * (1.0 - Math.clamp(var1, 0.0, 1.0)));
            return new kk(
               this.left, this.top, this.width, this.height, this.contentX, this.catalogRight + var5, this.top + 12, this.bottom, this.inspectorX + var5, true
            );
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.detachedInspector()) {
            return new kk(
               this.inspectorX,
               this.top,
               this.inspectorWidth,
               this.height,
               this.inspectorX,
               this.inspectorX + this.inspectorWidth,
               this.top + 12,
               this.top + this.height - 10,
               this.inspectorX,
               true
            );
         }

         var10000 = this;
      }

      int var6 = (com.larpclient.DecompiledValues.integer(var10000.columns));
      if (!var3) {
         if (!var10000.columns) {
            return new kk(this.left, this.top, this.width, this.height, this.contentX, this.right, this.bodyTop, this.bottom, this.contentX, false);
         }

         var6 = (int)Math.round(12.0 * (1.0 - Math.clamp(var1, 0.0, 1.0)));
      }

      int var4 = var6;
      return new kk(
         this.left,
         this.top,
         this.width,
         this.height,
         this.columns ? this.contentX : this.contentX + var4,
         this.right + var4,
         this.bodyTop,
         this.bottom,
         this.inspectorX + var4,
         this.columns
      );
   }

   public int moduleInspectorClipLeft(double var1) {
      boolean var3 = mz.Y;
      kk var10000 = this;
      if (!var3) {
         label31:
         if (!this.detachedInspector()) {
            var10000 = this;
            if (!var3) {
               if (this.catalog()) {
                  break label31;
               }

               var10000 = this;
            }

            if (!var3) {
               if (var10000.columns) {
                  return Math.max(this.moduleListRight(var1) + 10, this.moduleInspector(var1).inspectorX());
               }

               var10000 = this;
            }

            return var10000.contentX;
         }

         var10000 = this;
      }

      return var10000.inspectorX;
   }

   public int moduleGridColumns() {
      boolean var1 = mz.Y;
      kk var10000 = this;
      if (!var1) {
         if (this.catalog()) {
            return 1;
         }

         var10000 = this;
      }

      int var2 = var10000.moduleCardRight(0.0);
      if (var1) {
         return var2;
      } else {
         return var2 - this.contentX >= 340 ? 2 : 1;
      }
   }

   public int moduleCardWidth() {
      return Math.max(1, (this.moduleCardRight(0.0) - this.contentX - (this.moduleGridColumns() - 1) * 8) / this.moduleGridColumns());
   }

   public int moduleCardX(int var1, double var2) {
      return this.moduleListLeft(var2) + var1 % this.moduleGridColumns() * (this.moduleCardWidth() + 8);
   }

   public int moduleContentHeight(int var1) {
      return (var1 + this.moduleGridColumns() - 1) / this.moduleGridColumns() * 34;
   }

   public boolean containsWorkspace(double var1, double var3) {
      boolean var5 = mz.Y;
      double var10000 = var1;
      kk var10001 = this;
      if (!var5) {
         if (!(var1 >= this.contentX)) {
            return false;
         }

         var10000 = var1;
         var10001 = this;
      }

      label42: {
         int var7 = var10001.right;
         if (!var5) {
            if (!(var10000 < var10001.right)) {
               return false;
            }

            var10000 = var3;
            if (var5) {
               break label42;
            }

            var7 = this.top + 12;
         }

         if (!(var10000 >= var7)) {
            return false;
         }

         var10000 = var3;
      }

      double var8;
      int var6 = (var8 = var10000 - this.bottom) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
      return (boolean)(var5 ? (var6 != 0) : var6 < 0);
   }

   public kk offset(int var1, int var2) {
      return new kk(
         this.left + var1,
         this.top + var2,
         this.width,
         this.height,
         this.contentX + var1,
         this.right + var1,
         this.bodyTop + var2,
         this.bottom + var2,
         this.inspectorX + var1,
         this.columns,
         this.inspectorWidth,
         this.catalog() ? this.catalogRight + var1 : 0
      );
   }

   public static kk calculateModules(int var0, int var1, double var2) {
      short var5 = 134;
      byte var6 = 8;
      boolean var4 = mz.Y;
      int var10000 = var0;
      if (!var4) {
         var10000 = var0 >= 766 ? 1 : 0;
      }

      int var7;
      label45: {
         var7 = var10000;
         var10000 = var7;
         if (!var4) {
            if (var7 != 0) {
               var10000 = Math.min(var5 + 566, var0 - 2 * var6 - 12 - 224);
               break label45;
            }

            var10000 = var5 + 476;
         }

         var10000 = Math.min(var10000, var0 - 2 * var6);
      }

      int var8 = var10000;
      var8 = Math.max(var5 + 1, var8);
      int var9 = Math.max(1, Math.min(408, var1 - 16));
      var10000 = var7;
      if (!var4) {
         var10000 = var7 != 0 ? 224 : 0;
      }

      int var10 = var10000;
      int var11 = Math.max(var6, (var0 - var8) / 2);
      int var12 = Math.max(var6, (var0 - var8 - 12 - var10) / 2);
      double var13 = Math.clamp(var2 * 2.0, 0.0, 1.0);
      var10000 = var7;
      if (!var4) {
         var10000 = var7 != 0 ? var11 + (int)Math.round((var12 - var11) * var13) : var11;
      }

      int var15 = var10000;
      int var16 = (var1 - var9) / 2;
      int var17 = var15 + var5;
      int var18 = var8 - var5;
      int var19 = var17 + 12;
      int var20 = var17 + var18 - 10;
      var10000 = var7;
      if (!var4) {
         var10000 = var7 != 0 ? var12 + var8 + 12 : var19;
      }

      int var21 = var10000;
      return com.larpclient.DecompiledValues.bool(new kk(var17, var16, var18, var9, var19, var20, var16 + 50, var16 + var9 - 44, var21, (var7 != 0), var10));
   }

   public static kk calculateCatalog(int var0, int var1, double var2) {
      boolean var10000 = mz.Y;
      kk var5 = calculateModules(var0, var1, var2);
      boolean var4 = var10000;
      kk var12 = var5;
      if (!var4) {
         if (var5.detachedInspector()) {
            double var6 = Math.clamp(var2, 0.0, 1.0);
            kk var8 = calculateModules(var0, var1, 1.0);
            int var9 = var8.inspectorX() + var8.inspectorWidth() - var8.left();
            int var10 = var5.width() + (int)Math.round((var9 - var5.width()) * var6);
            int var11 = var5.contentX() + var5.moduleCardWidth() + 20;
            return new kk(
               var5.left(),
               var5.top(),
               var10,
               var5.height(),
               var5.contentX(),
               var5.left() + var10 - 10,
               var5.bodyTop(),
               var5.bottom(),
               var11,
               true,
               0,
               var5.left() + var9 - 10
            );
         }

         var12 = var5;
      }

      return var12;
   }

   public static kk calculate(int var0, int var1) {
      return calculate(var0, var1, 0.0);
   }

   public static kk calculate(int var0, int var1, double var2) {
      kk var4 = calculateModules(var0, var1, var2);
      return new kk(var4.left(), var4.top(), var4.width(), var4.height(), var4.contentX(), var4.right(), var4.bodyTop(), var4.bottom(), var4.contentX(), false);
   }
}
