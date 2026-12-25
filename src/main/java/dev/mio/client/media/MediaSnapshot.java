/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.media;

import java.util.Objects;

public record MediaSnapshot(int playbackStatus, String artist, String title,
                            long positionMillis, long durationMillis) {
    public static final int PLAYING = 4;
    public MediaSnapshot {
        Objects.requireNonNull(artist, "artist");
        Objects.requireNonNull(title, "title");
    }
    public static MediaSnapshot empty() { return new MediaSnapshot(0, "", "", 0, 0); }
}
