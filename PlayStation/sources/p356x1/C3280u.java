package p356x1;

import B1.z;
import S8.d;
import Z0.C1276u;
import Z0.a0;
import android.net.Uri;
import androidx.media3.exoplayer.X;
import com.google.common.util.concurrent.j;
import com.google.common.util.concurrent.k;
import com.google.common.util.concurrent.q;
import com.google.common.util.concurrent.t;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p131i1.f;
import p146j1.r;
import p146j1.w;

/* JADX INFO: renamed from: x1.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExternallyLoadedMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
final class C3280u implements C {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Uri f49154q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final InterfaceC3279t f49155u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final m0 f49156v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final byte[] f49157w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AtomicBoolean f49158x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AtomicReference<Throwable> f49159y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private q<?> f49160z;

    /* JADX INFO: renamed from: x1.u$a */
    /* JADX INFO: compiled from: ExternallyLoadedMediaPeriod.java */
    class a implements j<Object> {
        a() {
        }

        @Override // com.google.common.util.concurrent.j
        public void a(Throwable th) {
            C3280u.this.f49159y.set(th);
        }

        @Override // com.google.common.util.concurrent.j
        public void onSuccess(Object obj) {
            C3280u.this.f49158x.set(true);
        }
    }

    /* JADX INFO: renamed from: x1.u$b */
    /* JADX INFO: compiled from: ExternallyLoadedMediaPeriod.java */
    private final class b implements b0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f49162q = 0;

        public b() {
        }

        @Override // p356x1.b0
        public void a() throws IOException {
            Throwable th = (Throwable) C3280u.this.f49159y.get();
            if (th != null) {
                throw new IOException(th);
            }
        }

        @Override // p356x1.b0
        public int e(r rVar, f fVar, int i10) {
            int i11 = this.f49162q;
            if (i11 == 2) {
                fVar.h(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                rVar.f37512b = C3280u.this.f49156v.b(0).c(0);
                this.f49162q = 1;
                return -5;
            }
            if (!C3280u.this.f49158x.get()) {
                return -3;
            }
            int length = C3280u.this.f49157w.length;
            fVar.h(1);
            fVar.f36817y = 0L;
            if ((i10 & 4) == 0) {
                fVar.u(length);
                fVar.f36815w.put(C3280u.this.f49157w, 0, length);
            }
            if ((i10 & 1) == 0) {
                this.f49162q = 2;
            }
            return -4;
        }

        @Override // p356x1.b0
        public boolean g() {
            return C3280u.this.f49158x.get();
        }

        @Override // p356x1.b0
        public int o(long j10) {
            return 0;
        }
    }

    public C3280u(Uri uri, String str, InterfaceC3279t interfaceC3279t) {
        this.f49154q = uri;
        C1276u c1276uK = new C1276u.b().o0(str).K();
        this.f49155u = interfaceC3279t;
        this.f49156v = new m0(new a0(c1276uK));
        this.f49157w = uri.toString().getBytes(d.f7951c);
        this.f49158x = new AtomicBoolean();
        this.f49159y = new AtomicReference<>();
    }

    @Override // p356x1.C, p356x1.c0
    public boolean c(X x10) {
        return !this.f49158x.get();
    }

    @Override // p356x1.C, p356x1.c0
    public long d() {
        return this.f49158x.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // p356x1.C, p356x1.c0
    public long f() {
        return this.f49158x.get() ? Long.MIN_VALUE : 0L;
    }

    public void j() {
        q<?> qVar = this.f49160z;
        if (qVar != null) {
            qVar.cancel(false);
        }
    }

    @Override // p356x1.C, p356x1.c0
    public boolean l() {
        return !this.f49158x.get();
    }

    @Override // p356x1.C
    public void m(C.a aVar, long j10) {
        aVar.i(this);
        q<?> qVarA = this.f49155u.a(new InterfaceC3279t.a(this.f49154q));
        this.f49160z = qVarA;
        k.a(qVarA, new a(), t.a());
    }

    @Override // p356x1.C
    public long r() {
        return -9223372036854775807L;
    }

    @Override // p356x1.C
    public long s(z[] zVarArr, boolean[] zArr, b0[] b0VarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < zVarArr.length; i10++) {
            if (b0VarArr[i10] != null && (zVarArr[i10] == null || !zArr[i10])) {
                b0VarArr[i10] = null;
            }
            if (b0VarArr[i10] == null && zVarArr[i10] != null) {
                b0VarArr[i10] = new b();
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // p356x1.C
    public m0 t() {
        return this.f49156v;
    }

    @Override // p356x1.C
    public void k() {
    }

    @Override // p356x1.C, p356x1.c0
    public void h(long j10) {
    }

    @Override // p356x1.C
    public long n(long j10) {
        return j10;
    }

    @Override // p356x1.C
    public long b(long j10, w wVar) {
        return j10;
    }

    @Override // p356x1.C
    public void u(long j10, boolean z10) {
    }
}
