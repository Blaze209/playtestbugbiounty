package p384z;

import A.AbstractC0633p;
import D.s;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.n;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p340w0.f;
import p354x.C3236g0;
import p354x.X;
import p354x.Y;

/* JADX INFO: compiled from: TakePictureRequest.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f50343a = new J.a().a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Boolean> f50344b = new HashMap();

    /* JADX INFO: compiled from: TakePictureRequest.java */
    interface a {
        void f(l0 l0Var);
    }

    public static l0 A(Executor executor, X.e eVar, X.f fVar, X.g gVar, X.g gVar2, Rect rect, Matrix matrix, int i10, int i11, int i12, boolean z10, List<AbstractC0633p> list) {
        f.b((fVar == null) == (gVar == null), "onDiskCallback and outputFileOptions should be both null or both non-null.");
        f.b(!(fVar == null), "One and only one on-disk or in-memory callback should be present.");
        C3331i c3331i = new C3331i(executor, eVar, fVar, gVar, gVar2, rect, matrix, i10, i11, i12, z10, list);
        if (z10) {
            c3331i.r();
        }
        return c3331i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(int i10) {
        if (l() != null) {
            l().onCaptureProcessProgressed(i10);
        } else {
            j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(Y y10) {
        j();
        if (!(l() != null)) {
            throw new IllegalStateException("One and only one callback is allowed.");
        }
        X.f fVarL = l();
        Objects.requireNonNull(fVarL);
        fVarL.d(y10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(Bitmap bitmap) {
        if (l() != null) {
            l().a(bitmap);
        } else {
            j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(X.h hVar) {
        X.f fVarL = l();
        Objects.requireNonNull(fVarL);
        Objects.requireNonNull(hVar);
        fVarL.c(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(n nVar) {
        X.e eVarJ = j();
        Objects.requireNonNull(eVarJ);
        Objects.requireNonNull(nVar);
        eVarJ.c(nVar);
    }

    void B(final int i10) {
        g().execute(new Runnable() { // from class: z.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f50322q.u(i10);
            }
        });
    }

    void C(final Y y10) {
        g().execute(new Runnable() { // from class: z.g0
            @Override // java.lang.Runnable
            public final void run() {
                this.f50318q.v(y10);
            }
        });
    }

    void D(final Bitmap bitmap) {
        g().execute(new Runnable() { // from class: z.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.f50338q.w(bitmap);
            }
        });
    }

    void E(final n nVar) {
        g().execute(new Runnable() { // from class: z.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f50336q.y(nVar);
            }
        });
    }

    void F(final X.h hVar) {
        g().execute(new Runnable() { // from class: z.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.f50341q.x(hVar);
            }
        });
    }

    boolean f() {
        s.b();
        int i10 = this.f50343a;
        if (i10 <= 0) {
            return false;
        }
        this.f50343a = i10 - 1;
        return true;
    }

    abstract Executor g();

    abstract int h();

    public abstract Rect i();

    public abstract X.e j();

    public abstract int k();

    public abstract X.f l();

    public abstract X.g m();

    public abstract int n();

    public abstract X.g o();

    abstract Matrix p();

    abstract List<AbstractC0633p> q();

    void r() {
        Map<Integer, Boolean> map = this.f50344b;
        Boolean bool = Boolean.FALSE;
        map.put(32, bool);
        this.f50344b.put(256, bool);
    }

    boolean s() {
        Iterator<Map.Entry<Integer, Boolean>> it = this.f50344b.entrySet().iterator();
        while (it.hasNext()) {
            if (!it.next().getValue().booleanValue()) {
                return false;
            }
        }
        return true;
    }

    abstract boolean t();

    void z(int i10, boolean z10) {
        if (this.f50344b.containsKey(Integer.valueOf(i10))) {
            this.f50344b.put(Integer.valueOf(i10), Boolean.valueOf(z10));
        } else {
            C3236g0.c("TakePictureRequest", "The format is not supported in simultaneous capture");
        }
    }
}
