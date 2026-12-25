/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.collections;

import java.util.Collection;
import java.util.Collections;
import net.minecraft.resources.Identifier;

public class EmptyRegistryGroupMatcher implements RegistryGroupMatcher {
   @Override
   public Identifier getRegistryId() {
      return null;
   }

   @Override
   public Collection getGroupNames() {
      return Collections.emptyList();
   }

   @Override
   public Collection getGroupEntries(String groupName) {
      return Collections.emptyList();
   }
}
