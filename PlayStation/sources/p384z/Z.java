package p384z;

import A.i1;
import D.i;
import L.B;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.n;
import java.nio.ByteBuffer;
import java.util.Objects;
import p340w0.f;

/* JADX INFO: compiled from: RgbaImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public final class Z implements n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f50270q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f50271u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f50272v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Rect f50273w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    n.a[] f50274x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p354x.Z f50275y;

    /* JADX INFO: compiled from: RgbaImageProxy.java */
    class a implements n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f50276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f50277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f50278c;

        a(int i10, int i11, ByteBuffer byteBuffer) {
            this.f50276a = i10;
            this.f50277b = i11;
            this.f50278c = byteBuffer;
        }

        @Override // androidx.camera.core.n.a
        public ByteBuffer e() {
            return this.f50278c;
        }

        @Override // androidx.camera.core.n.a
        public int f() {
            return this.f50276a;
        }

        @Override // androidx.camera.core.n.a
        public int g() {
            return this.f50277b;
        }
    }

    /* JADX INFO: compiled from: RgbaImageProxy.java */
    class b implements p354x.Z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f50279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f50280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matrix f50281c;

        b(long j10, int i10, Matrix matrix) {
            this.f50279a = j10;
            this.f50280b = i10;
            this.f50281c = matrix;
        }

        @Override // p354x.Z
        public int a() {
            return this.f50280b;
        }

        @Override // p354x.Z
        public long b() {
            return this.f50279a;
        }

        @Override // p354x.Z
        public i1 c() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        @Override // p354x.Z
        public void d(i.b bVar) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }

        @Override // p354x.Z
        public Matrix e() {
            return new Matrix(this.f50281c);
        }
    }

    public Z(B<Bitmap> b10) {
        this(b10.c(), b10.b(), b10.f(), b10.g(), b10.a().b());
    }

    private void b() {
        synchronized (this.f50270q) {
            f.j(this.f50274x != null, "The image is closed.");
        }
    }

    private static p354x.Z c(long j10, int i10, Matrix matrix) {
        return new b(j10, i10, matrix);
    }

    private static n.a p(ByteBuffer byteBuffer, int i10, int i11) {
        return new a(i10, i11, byteBuffer);
    }

    @Override // androidx.camera.core.n
    public void N0(Rect rect) {
        synchronized (this.f50270q) {
            try {
                b();
                if (rect != null) {
                    this.f50273w.set(rect);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.n, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f50270q) {
            b();
            this.f50274x = null;
        }
    }

    @Override // androidx.camera.core.n
    public int f() {
        synchronized (this.f50270q) {
            b();
        }
        return 1;
    }

    @Override // androidx.camera.core.n
    public int getHeight() {
        int i10;
        synchronized (this.f50270q) {
            b();
            i10 = this.f50272v;
        }
        return i10;
    }

    @Override // androidx.camera.core.n
    public int getWidth() {
        int i10;
        synchronized (this.f50270q) {
            b();
            i10 = this.f50271u;
        }
        return i10;
    }

    @Override // androidx.camera.core.n
    public Image i1() {
        synchronized (this.f50270q) {
            b();
        }
        return null;
    }

    @Override // androidx.camera.core.n
    public p354x.Z l() {
        p354x.Z z10;
        synchronized (this.f50270q) {
            b();
            z10 = this.f50275y;
        }
        return z10;
    }

    @Override // androidx.camera.core.n
    public n.a[] v() {
        n.a[] aVarArr;
        synchronized (this.f50270q) {
            b();
            n.a[] aVarArr2 = this.f50274x;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }

    public Z(Bitmap bitmap, Rect rect, int i10, Matrix matrix, long j10) {
        this(K.b.f(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i10, matrix, j10);
    }

    public Z(ByteBuffer byteBuffer, int i10, int i11, int i12, Rect rect, int i13, Matrix matrix, long j10) {
        this.f50270q = new Object();
        this.f50271u = i11;
        this.f50272v = i12;
        this.f50273w = rect;
        this.f50275y = c(j10, i13, matrix);
        byteBuffer.rewind();
        this.f50274x = new n.a[]{p(byteBuffer, i11 * i10, i10)};
    }
}
