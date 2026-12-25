/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.media;

import java.io.IOException;

public interface MediaSessionSource extends AutoCloseable {
    MediaSnapshot read() throws IOException;
    @Override void close() throws IOException;
}
