package com.larpclient.loader;

import com.larpclient.module.w3;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ChatComponent.ChatGraphicsAccess;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessage.Line;
import net.minecraft.network.chat.FormattedText;

public interface p3 extends AutoCloseable {
   void arrive(w3 var1, GuiMessage var2, List<GuiMessage> var3, List<Line> var4);

   FormattedText display(w3 var1, GuiMessage var2, FormattedText var3);

   ChatGraphicsAccess wrap(ChatGraphicsAccess var1);

   void frame(GuiGraphicsExtractor var1);

   void line(Line var1, float var2);

   void endLine();

   void flush(ChatGraphicsAccess var1);

   void finish(ChatGraphicsAccess var1);

   void clear();

   @Override
   default void close() {
      this.clear();
   }
}
