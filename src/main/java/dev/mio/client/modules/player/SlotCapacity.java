/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.player;

public final class SlotCapacity {
   private final int slotIndex;
   private final int capacity;
   private int count;

   public SlotCapacity(int slotIndex, int capacity, int count) {
      this.slotIndex = slotIndex;
      this.count = count;
      this.capacity = capacity;
   }

   public int getSlotIndex() {
      return this.slotIndex;
   }

   public int getCapacity() {
      return this.capacity;
   }

   public int getCount() {
      return this.count;
   }

   public void setCount(int count) {
      int capacity = this.getCapacity();
      this.count = Math.min(count, capacity);
   }

}
