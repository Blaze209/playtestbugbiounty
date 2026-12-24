package p036c0;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.util.LruCache;
import java.io.IOException;
import p020b0.InterfaceC1724n;
import p020b0.k0;

/* JADX INFO: compiled from: CodecUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final LruCache<String, MediaCodecInfo> f22405a = new LruCache<>(10);

    public static MediaCodec a(InterfaceC1724n interfaceC1724n) {
        return b(interfaceC1724n.c());
    }

    private static MediaCodec b(String str) throws k0 {
        try {
            return MediaCodec.createEncoderByType(str);
        } catch (IOException | IllegalArgumentException e10) {
            throw new k0(e10);
        }
    }

    public static MediaCodecInfo c(InterfaceC1724n interfaceC1724n) throws Throwable {
        MediaCodecInfo mediaCodecInfo;
        MediaCodec mediaCodecB;
        String strC = interfaceC1724n.c();
        LruCache<String, MediaCodecInfo> lruCache = f22405a;
        synchronized (lruCache) {
            mediaCodecInfo = lruCache.get(strC);
        }
        if (mediaCodecInfo != null) {
            return mediaCodecInfo;
        }
        try {
            mediaCodecB = b(strC);
            try {
                MediaCodecInfo codecInfo = mediaCodecB.getCodecInfo();
                synchronized (lruCache) {
                    lruCache.put(strC, codecInfo);
                }
                mediaCodecB.release();
                return codecInfo;
            } catch (Throwable th) {
                th = th;
                if (mediaCodecB != null) {
                    mediaCodecB.release();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            mediaCodecB = null;
        }
    }
}
