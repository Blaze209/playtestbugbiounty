package p354x;

import A.AbstractC0616g0;
import A.F;
import A.G0;
import A.I;
import A.InterfaceC0643u0;
import A.J;
import A.Z;
import A.Z0;
import A.e1;
import A.q1;
import A.r1;
import D.t;
import G.m;
import K.e;
import L.a0;
import O.c;
import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p340w0.f;

/* JADX INFO: compiled from: UseCase.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class K0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q1<?> f48493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q1<?> f48494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private q1<?> f48495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e1 f48496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q1<?> f48497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Rect f48498i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private J f48500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private J f48501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AbstractC3243k f48502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f48503n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<b> f48490a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f48491b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f48492c = a.INACTIVE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Matrix f48499j = new Matrix();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Z0 f48504o = Z0.b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Z0 f48505p = Z0.b();

    /* JADX INFO: compiled from: UseCase.java */
    enum a {
        ACTIVE,
        INACTIVE
    }

    /* JADX INFO: compiled from: UseCase.java */
    public interface b {
        void b(K0 k10);

        void f(K0 k10);

        void g(K0 k10);

        void n(K0 k10);
    }

    protected K0(q1<?> q1Var) {
        this.f48494e = q1Var;
        this.f48495f = q1Var;
    }

    private void S(b bVar) {
        this.f48490a.remove(bVar);
    }

    private void a(b bVar) {
        this.f48490a.add(bVar);
    }

    public abstract q1.b<?, ?, ?> A(Z z10);

    public Rect B() {
        return this.f48498i;
    }

    public boolean C(int i10) {
        Iterator<Integer> it = y().iterator();
        while (it.hasNext()) {
            if (a0.c(i10, it.next().intValue())) {
                return true;
            }
        }
        return false;
    }

    public boolean D(J j10) {
        int iO = o();
        if (iO == -1 || iO == 0) {
            return false;
        }
        if (iO == 1) {
            return true;
        }
        if (iO == 2) {
            return j10.e();
        }
        throw new AssertionError("Unknown mirrorMode: " + iO);
    }

    public q1<?> E(I i10, q1<?> q1Var, q1<?> q1Var2) {
        G0 g0F0;
        if (q1Var2 != null) {
            g0F0 = G0.g0(q1Var2);
            g0F0.h0(m.f2670H);
        } else {
            g0F0 = G0.f0();
        }
        if (this.f48494e.b(InterfaceC0643u0.f378k) || this.f48494e.b(InterfaceC0643u0.f382o)) {
            Z.a<c> aVar = InterfaceC0643u0.f386s;
            if (g0F0.b(aVar)) {
                g0F0.h0(aVar);
            }
        }
        q1<?> q1Var3 = this.f48494e;
        Z.a<c> aVar2 = InterfaceC0643u0.f386s;
        if (q1Var3.b(aVar2)) {
            Z.a<Size> aVar3 = InterfaceC0643u0.f384q;
            if (g0F0.b(aVar3) && ((c) this.f48494e.f(aVar2)).d() != null) {
                g0F0.h0(aVar3);
            }
        }
        Iterator<Z.a<?>> it = this.f48494e.c().iterator();
        while (it.hasNext()) {
            Z.l(g0F0, g0F0, this.f48494e, it.next());
        }
        if (q1Var != null) {
            for (Z.a<?> aVar4 : q1Var.c()) {
                if (!aVar4.c().equals(m.f2670H.c())) {
                    Z.l(g0F0, g0F0, q1Var, aVar4);
                }
            }
        }
        if (g0F0.b(InterfaceC0643u0.f382o)) {
            Z.a<Integer> aVar5 = InterfaceC0643u0.f378k;
            if (g0F0.b(aVar5)) {
                g0F0.h0(aVar5);
            }
        }
        Z.a<c> aVar6 = InterfaceC0643u0.f386s;
        if (g0F0.b(aVar6) && ((c) g0F0.f(aVar6)).a() != 0) {
            g0F0.W(q1.f310A, Boolean.TRUE);
        }
        return M(i10, A(g0F0));
    }

    protected final void F() {
        this.f48492c = a.ACTIVE;
        I();
    }

    protected final void G() {
        this.f48492c = a.INACTIVE;
        I();
    }

    protected final void H() {
        Iterator<b> it = this.f48490a.iterator();
        while (it.hasNext()) {
            it.next().f(this);
        }
    }

    public final void I() {
        int iOrdinal = this.f48492c.ordinal();
        if (iOrdinal == 0) {
            Iterator<b> it = this.f48490a.iterator();
            while (it.hasNext()) {
                it.next().g(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator<b> it2 = this.f48490a.iterator();
            while (it2.hasNext()) {
                it2.next().n(this);
            }
        }
    }

    protected final void J() {
        Iterator<b> it = this.f48490a.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    protected q1<?> M(I i10, q1.b<?, ?, ?> bVar) {
        return bVar.c();
    }

    protected e1 P(Z z10) {
        e1 e1Var = this.f48496g;
        if (e1Var != null) {
            return e1Var.g().d(z10).a();
        }
        throw new UnsupportedOperationException("Attempt to update the implementation options for a use case without attached stream specifications.");
    }

    public void T(AbstractC3243k abstractC3243k) {
        f.a(abstractC3243k == null || C(abstractC3243k.g()));
        this.f48502m = abstractC3243k;
    }

    public void U(Matrix matrix) {
        this.f48499j = new Matrix(matrix);
    }

    protected boolean V(int i10) {
        int iY = ((InterfaceC0643u0) k()).Y(-1);
        if (iY != -1 && iY == i10) {
            return false;
        }
        q1.b<?, ?, ?> bVarA = A(this.f48494e);
        e.a(bVarA, i10);
        this.f48494e = bVarA.c();
        J jH = h();
        if (jH == null) {
            this.f48495f = this.f48494e;
            return true;
        }
        this.f48495f = E(jH.q(), this.f48493d, this.f48497h);
        return true;
    }

    public void W(Rect rect) {
        this.f48498i = rect;
    }

    public final void X(J j10) {
        R();
        synchronized (this.f48491b) {
            try {
                J j11 = this.f48500k;
                if (j10 == j11) {
                    S(j11);
                    this.f48500k = null;
                }
                J j12 = this.f48501l;
                if (j10 == j12) {
                    S(j12);
                    this.f48501l = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f48496g = null;
        this.f48498i = null;
        this.f48495f = this.f48494e;
        this.f48493d = null;
        this.f48497h = null;
    }

    protected void Y(List<Z0> list) {
        if (list.isEmpty()) {
            return;
        }
        this.f48504o = list.get(0);
        if (list.size() > 1) {
            this.f48505p = list.get(1);
        }
        Iterator<Z0> it = list.iterator();
        while (it.hasNext()) {
            for (AbstractC0616g0 abstractC0616g0 : it.next().o()) {
                if (abstractC0616g0.g() == null) {
                    abstractC0616g0.s(getClass());
                }
            }
        }
    }

    public void Z(e1 e1Var, e1 e1Var2) {
        this.f48496g = Q(e1Var, e1Var2);
    }

    public void a0(Z z10) {
        this.f48496g = P(z10);
    }

    protected void b(Z0.b bVar, e1 e1Var) {
        if (!e1.f190a.equals(e1Var.c())) {
            bVar.u(e1Var.c());
            return;
        }
        synchronized (this.f48491b) {
            try {
                List listC = ((J) f.g(this.f48500k)).q().t().c(AeFpsRangeQuirk.class);
                boolean z10 = true;
                if (listC.size() > 1) {
                    z10 = false;
                }
                f.b(z10, "There should not have more than one AeFpsRangeQuirk.");
                if (!listC.isEmpty()) {
                    bVar.u(((AeFpsRangeQuirk) listC.get(0)).c());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void c(J j10, J j11, q1<?> q1Var, q1<?> q1Var2) {
        synchronized (this.f48491b) {
            try {
                this.f48500k = j10;
                this.f48501l = j11;
                a(j10);
                if (j11 != null) {
                    a(j11);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f48493d = q1Var;
        this.f48497h = q1Var2;
        this.f48495f = E(j10.q(), this.f48493d, this.f48497h);
        K();
    }

    protected q1<?> d() {
        return this.f48494e;
    }

    protected int e() {
        return ((InterfaceC0643u0) this.f48495f).B(-1);
    }

    public e1 f() {
        return this.f48496g;
    }

    public Size g() {
        e1 e1Var = this.f48496g;
        if (e1Var != null) {
            return e1Var.e();
        }
        return null;
    }

    public J h() {
        J j10;
        synchronized (this.f48491b) {
            j10 = this.f48500k;
        }
        return j10;
    }

    protected F i() {
        synchronized (this.f48491b) {
            try {
                J j10 = this.f48500k;
                if (j10 == null) {
                    return F.f25a;
                }
                return j10.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected String j() {
        return ((J) f.h(h(), "No camera attached to use case: " + this)).q().e();
    }

    public q1<?> k() {
        return this.f48495f;
    }

    public abstract q1<?> l(boolean z10, r1 r1Var);

    public AbstractC3243k m() {
        return this.f48502m;
    }

    public int n() {
        return this.f48495f.s();
    }

    protected int o() {
        return ((InterfaceC0643u0) this.f48495f).Z(-1);
    }

    public String p() {
        String strC = this.f48495f.C("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(strC);
        return strC;
    }

    public String q() {
        return this.f48503n;
    }

    protected int r(J j10) {
        return s(j10, false);
    }

    protected int s(J j10, boolean z10) {
        int iP = j10.q().p(z());
        return (j10.m() || !z10) ? iP : t.v(-iP);
    }

    public J t() {
        J j10;
        synchronized (this.f48491b) {
            j10 = this.f48501l;
        }
        return j10;
    }

    protected String u() {
        if (t() == null) {
            return null;
        }
        return t().q().e();
    }

    public Z0 v() {
        return this.f48505p;
    }

    public Matrix w() {
        return this.f48499j;
    }

    public Z0 x() {
        return this.f48504o;
    }

    protected Set<Integer> y() {
        return Collections.emptySet();
    }

    @SuppressLint({"WrongConstant"})
    protected int z() {
        return ((InterfaceC0643u0) this.f48495f).Y(0);
    }

    public void K() {
    }

    public void L() {
    }

    public void N() {
    }

    public void O() {
    }

    public void R() {
    }

    protected e1 Q(e1 e1Var, e1 e1Var2) {
        return e1Var;
    }
}
