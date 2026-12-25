/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import net.minecraft.client.particle.Particle;

public final class ParticleEngineAddEvent extends CancellableEvent {
   private Particle particle;

   public ParticleEngineAddEvent(Particle particle) {
      this.particle = particle;
   }

   public Particle getParticle() {
      return this.particle;
   }

   public void setParticle(Particle particle) {
      this.particle = particle;
   }
}
