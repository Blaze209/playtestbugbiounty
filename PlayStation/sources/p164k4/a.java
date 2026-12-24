package p164k4;

import V3.c;
import V3.d;
import V3.e;
import X3.i;
import X3.k;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import p284s4.f;

/* JADX INFO: compiled from: ByteBufferGifDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements k<ByteBuffer, c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0427a f38047f = new C0427a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f38048g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f38049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ImageHeaderParser> f38050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f38051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0427a f38052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p164k4.b f38053e;

    /* JADX INFO: renamed from: k4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    static class C0427a {
        C0427a() {
        }

        V3.a a(V3.a.InterfaceC0139a interfaceC0139a, c cVar, ByteBuffer byteBuffer, int i10) {
            return new e(interfaceC0139a, cVar, byteBuffer, i10);
        }
    }

    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<d> f38054a = p284s4.k.f(0);

        b() {
        }

        synchronized d a(ByteBuffer byteBuffer) {
            d dVarPoll;
            try {
                dVarPoll = this.f38054a.poll();
                if (dVarPoll == null) {
                    dVarPoll = new d();
                }
            } catch (Throwable th) {
                throw th;
            }
            return dVarPoll.p(byteBuffer);
        }

        synchronized void b(d dVar) {
            dVar.a();
            this.f38054a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, p007a4.d dVar, p007a4.b bVar) {
        this(context, list, dVar, bVar, f38048g, f38047f);
    }

    private e c(ByteBuffer byteBuffer, int i10, int i11, d dVar, i iVar) {
        long jB = f.b();
        try {
            c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = iVar.c(i.f38094a) == X3.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                V3.a aVarA = this.f38052d.a(this.f38053e, cVarC, byteBuffer, e(cVarC, i10, i11));
                aVarA.e(config);
                aVarA.c();
                Bitmap bitmapB = aVarA.b();
                if (bitmapB == null) {
                    return null;
                }
                return new e(new c(this.f38049a, aVarA, p088f4.e.c(), i10, i11, bitmapB));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + f.a(jB));
            }
        }
    }

    private static int e(c cVar, int i10, int i11) {
        int iMin = Math.min(cVar.a() / i11, cVar.d() / i10);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i10 + "x" + i11 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return iMax;
    }

    @Override // X3.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e a(ByteBuffer byteBuffer, int i10, int i11, i iVar) {
        d dVarA = this.f38051c.a(byteBuffer);
        try {
            return c(byteBuffer, i10, i11, dVarA, iVar);
        } finally {
            this.f38051c.b(dVarA);
        }
    }

    @Override // X3.k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, i iVar) {
        return !((Boolean) iVar.c(i.f38095b)).booleanValue() && com.bumptech.glide.load.a.f(this.f38050b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    a(Context context, List<ImageHeaderParser> list, p007a4.d dVar, p007a4.b bVar, b bVar2, C0427a c0427a) {
        this.f38049a = context.getApplicationContext();
        this.f38050b = list;
        this.f38052d = c0427a;
        this.f38053e = new p164k4.b(dVar, bVar);
        this.f38051c = bVar2;
    }
}
