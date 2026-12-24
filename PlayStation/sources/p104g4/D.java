package p104g4;

import X3.i;
import X3.k;
import Z3.v;
import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: VideoDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class D<T> implements k<T, Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final X3.h<Long> f33808d = X3.h.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final X3.h<Integer> f33809e = X3.h.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e f33810f = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f<T> f33811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p007a4.d f33812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f33813c;

    /* JADX INFO: compiled from: VideoDecoder.java */
    class a implements X3.h.b<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f33814a = ByteBuffer.allocate(8);

        a() {
        }

        @Override // X3.h.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr, Long l10, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f33814a) {
                this.f33814a.position(0);
                messageDigest.update(this.f33814a.putLong(l10.longValue()).array());
            }
        }
    }

    /* JADX INFO: compiled from: VideoDecoder.java */
    class b implements X3.h.b<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f33815a = ByteBuffer.allocate(4);

        b() {
        }

        @Override // X3.h.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f33815a) {
                this.f33815a.position(0);
                messageDigest.update(this.f33815a.putInt(num.intValue()).array());
            }
        }
    }

    /* JADX INFO: compiled from: VideoDecoder.java */
    private static final class c implements f<AssetFileDescriptor> {
        private c() {
        }

        @Override // g4.D.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: VideoDecoder.java */
    static class e {
        e() {
        }

        public MediaMetadataRetriever a() {
            return new MediaMetadataRetriever();
        }
    }

    /* JADX INFO: compiled from: VideoDecoder.java */
    interface f<T> {
        void a(MediaMetadataRetriever mediaMetadataRetriever, T t10);
    }

    /* JADX INFO: compiled from: VideoDecoder.java */
    static final class g implements f<ParcelFileDescriptor> {
        g() {
        }

        @Override // g4.D.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* JADX INFO: compiled from: VideoDecoder.java */
    private static final class h extends RuntimeException {
        h() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    D(p007a4.d dVar, f<T> fVar) {
        this(dVar, fVar, f33810f);
    }

    public static k<AssetFileDescriptor, Bitmap> c(p007a4.d dVar) {
        return new D(dVar, new c(null));
    }

    public static k<ByteBuffer, Bitmap> d(p007a4.d dVar) {
        return new D(dVar, new d());
    }

    private static Bitmap e(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, m mVar) {
        Bitmap bitmapG = (Build.VERSION.SDK_INT < 27 || i11 == Integer.MIN_VALUE || i12 == Integer.MIN_VALUE || mVar == m.f33843f) ? null : g(mediaMetadataRetriever, j10, i10, i11, i12, mVar);
        if (bitmapG == null) {
            bitmapG = f(mediaMetadataRetriever, j10, i10);
        }
        if (bitmapG != null) {
            return bitmapG;
        }
        throw new h();
    }

    private static Bitmap f(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10) {
        return mediaMetadataRetriever.getFrameAtTime(j10, i10);
    }

    @TargetApi(27)
    private static Bitmap g(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, m mVar) {
        try {
            int i13 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i14 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i15 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i15 == 90 || i15 == 270) {
                i14 = i13;
                i13 = i14;
            }
            float fB = mVar.b(i13, i14, i11, i12);
            return mediaMetadataRetriever.getScaledFrameAtTime(j10, i10, Math.round(i13 * fB), Math.round(fB * i14));
        } catch (Throwable th) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th);
            return null;
        }
    }

    public static k<ParcelFileDescriptor, Bitmap> h(p007a4.d dVar) {
        return new D(dVar, new g());
    }

    @Override // X3.k
    public v<Bitmap> a(T t10, int i10, int i11, i iVar) throws IOException {
        long jLongValue = ((Long) iVar.c(f33808d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) iVar.c(f33809e);
        if (num == null) {
            num = 2;
        }
        m mVar = (m) iVar.c(m.f33845h);
        if (mVar == null) {
            mVar = m.f33844g;
        }
        m mVar2 = mVar;
        MediaMetadataRetriever mediaMetadataRetrieverA = this.f33813c.a();
        try {
            this.f33811a.a(mediaMetadataRetrieverA, t10);
            return p104g4.e.d(e(mediaMetadataRetrieverA, jLongValue, num.intValue(), i10, i11, mVar2), this.f33812b);
        } finally {
            mediaMetadataRetrieverA.release();
        }
    }

    @Override // X3.k
    public boolean b(T t10, i iVar) {
        return true;
    }

    D(p007a4.d dVar, f<T> fVar, e eVar) {
        this.f33812b = dVar;
        this.f33811a = fVar;
        this.f33813c = eVar;
    }

    /* JADX INFO: compiled from: VideoDecoder.java */
    static final class d implements f<ByteBuffer> {
        d() {
        }

        @Override // g4.D.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new a(byteBuffer));
        }

        /* JADX INFO: compiled from: VideoDecoder.java */
        class a extends MediaDataSource {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ ByteBuffer f33816q;

            a(ByteBuffer byteBuffer) {
                this.f33816q = byteBuffer;
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f33816q.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j10, byte[] bArr, int i10, int i11) {
                if (j10 >= this.f33816q.limit()) {
                    return -1;
                }
                this.f33816q.position((int) j10);
                int iMin = Math.min(i11, this.f33816q.remaining());
                this.f33816q.get(bArr, i10, iMin);
                return iMin;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }
        }
    }
}
