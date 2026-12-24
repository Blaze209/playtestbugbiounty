package p281s1;

import Z0.C1276u;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MediaCodecAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public interface j {

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f45987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaFormat f45988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C1276u f45989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Surface f45990d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final MediaCrypto f45991e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f45992f;

        private a(m mVar, MediaFormat mediaFormat, C1276u c1276u, Surface surface, MediaCrypto mediaCrypto, int i10) {
            this.f45987a = mVar;
            this.f45988b = mediaFormat;
            this.f45989c = c1276u;
            this.f45990d = surface;
            this.f45991e = mediaCrypto;
            this.f45992f = i10;
        }

        public static a a(m mVar, MediaFormat mediaFormat, C1276u c1276u, MediaCrypto mediaCrypto) {
            return new a(mVar, mediaFormat, c1276u, null, mediaCrypto, 0);
        }

        public static a b(m mVar, MediaFormat mediaFormat, C1276u c1276u, Surface surface, MediaCrypto mediaCrypto) {
            return new a(mVar, mediaFormat, c1276u, surface, mediaCrypto, 0);
        }
    }

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface b {
        j a(a aVar);
    }

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface d {
        void a(j jVar, long j10, long j11);
    }

    void a(Bundle bundle);

    void b(int i10, int i11, p131i1.c cVar, long j10, int i12);

    void c(int i10, int i11, int i12, long j10, int i13);

    boolean d();

    MediaFormat e();

    void f(d dVar, Handler handler);

    void flush();

    void g(int i10, long j10);

    int h();

    int i(MediaCodec.BufferInfo bufferInfo);

    void j(int i10, boolean z10);

    void k(int i10);

    ByteBuffer l(int i10);

    void m(Surface surface);

    ByteBuffer n(int i10);

    default boolean o(c cVar) {
        return false;
    }

    void release();

    /* JADX INFO: compiled from: MediaCodecAdapter.java */
    public interface c {
        default void a() {
        }

        default void b() {
        }
    }
}
