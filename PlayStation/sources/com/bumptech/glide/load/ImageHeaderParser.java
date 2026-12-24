package com.bumptech.glide.load;

import java.io.InputStream;
import java.nio.ByteBuffer;
import p007a4.b;

/* JADX INFO: loaded from: classes.dex */
public interface ImageHeaderParser {

    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        UNKNOWN(false);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f23317q;

        ImageType(boolean z10) {
            this.f23317q = z10;
        }

        public boolean hasAlpha() {
            return this.f23317q;
        }
    }

    ImageType a(ByteBuffer byteBuffer);

    ImageType b(InputStream inputStream);

    int c(InputStream inputStream, b bVar);
}
