/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.render;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import java.util.function.BiConsumer;

public enum EntityRenderRelation {
   DEFAULT,
   FRIEND,
   ENEMY;

   private final MeshBuffer meshBuffer = MeshBuffer.create()
      .setFormat(Mode.QUADS, DefaultVertexFormat.POSITION_TEX);

   public MeshBuffer getMeshBuffer() {
      return this.meshBuffer;
   }

   public static void forEachMesh(BiConsumer consumer) {
      for (EntityRenderRelation relation : values()) {
         consumer.accept(relation, relation.getMeshBuffer());
      }
   }
}
