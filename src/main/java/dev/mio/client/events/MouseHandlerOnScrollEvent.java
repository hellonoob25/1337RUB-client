/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

public final class MouseHandlerOnScrollEvent extends CancellableEvent {
   private final double horizontalOffset;
   private final double verticalOffset;

   public MouseHandlerOnScrollEvent(double horizontalOffset, double verticalOffset) {
      this.horizontalOffset = horizontalOffset;
      this.verticalOffset = verticalOffset;
   }

   public double getHorizontalOffset() {
      return this.horizontalOffset;
   }

   public double getVerticalOffset() {
      return this.verticalOffset;
   }
}
