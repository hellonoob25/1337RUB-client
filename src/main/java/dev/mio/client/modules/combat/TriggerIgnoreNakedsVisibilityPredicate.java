/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.combat;

import java.util.function.Predicate;

public class TriggerIgnoreNakedsVisibilityPredicate implements Predicate<Object> {
   private TriggerModule trigger;

   public TriggerIgnoreNakedsVisibilityPredicate(TriggerModule trigger) {
      this.trigger = trigger;
   }

   @Override
   public boolean test(Object ignoredValue) {
      if (!this.trigger.targetsSetting.isExpanded()) {
         return false;
      }

      return this.trigger.playersSetting.isExpanded();
   }
}
