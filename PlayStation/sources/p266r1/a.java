package p266r1;

import Z0.C1276u;
import Z0.I;
import Z0.J;
import android.graphics.Bitmap;
import androidx.media3.exoplayer.v0;
import java.io.IOException;
import java.nio.ByteBuffer;
import p037c1.C1774a;
import p037c1.S;
import p085f1.C2172c;
import p131i1.f;
import p131i1.h;

/* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h<f, e, d> implements p266r1.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final b f45561o;

    /* JADX INFO: renamed from: r1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
    class C0503a extends e {
        C0503a() {
        }

        @Override // p131i1.g
        public void t() {
            a.this.t(this);
        }
    }

    /* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
    public interface b {
        Bitmap a(byte[] bArr, int i10);
    }

    /* JADX INFO: compiled from: BitmapFactoryImageDecoder.java */
    public static final class c implements r1.c.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f45563b = new b() { // from class: r1.b
            @Override // r1.a.b
            public final Bitmap a(byte[] bArr, int i10) {
                return a.x(bArr, i10);
            }
        };

        @Override // r1.c.a
        public int b(C1276u c1276u) {
            String str = c1276u.f12337n;
            if (str == null || !I.p(str)) {
                return v0.B(0);
            }
            return S.N0(c1276u.f12337n) ? v0.B(4) : v0.B(1);
        }

        @Override // r1.c.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this.f45563b, null);
        }
    }

    /* synthetic */ a(b bVar, C0503a c0503a) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap B(byte[] bArr, int i10) throws d {
        try {
            return C2172c.a(bArr, i10, null);
        } catch (J e10) {
            throw new d("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i10 + ")", e10);
        } catch (IOException e11) {
            throw new d(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Bitmap x(byte[] bArr, int i10) {
        return B(bArr, i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p131i1.h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public d k(Throwable th) {
        return new d("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p131i1.h
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public d l(f fVar, e eVar, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C1774a.f(fVar.f36815w);
            C1774a.h(byteBuffer.hasArray());
            C1774a.a(byteBuffer.arrayOffset() == 0);
            eVar.f45565x = this.f45561o.a(byteBuffer.array(), byteBuffer.remaining());
            eVar.f36821u = fVar.f36817y;
            return null;
        } catch (d e10) {
            return e10;
        }
    }

    @Override // p131i1.h, p131i1.d
    public /* bridge */ /* synthetic */ e a() {
        return (e) super.a();
    }

    @Override // p131i1.h
    protected f i() {
        return new f(1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p131i1.h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public e j() {
        return new C0503a();
    }

    private a(b bVar) {
        super(new f[1], new e[1]);
        this.f45561o = bVar;
    }
}
