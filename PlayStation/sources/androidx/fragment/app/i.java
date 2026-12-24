package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.view.C1420z;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.AbstractC1449t;
import androidx.p018lifecycle.C1430V;
import androidx.p018lifecycle.C1445o;
import androidx.p018lifecycle.I;
import androidx.p018lifecycle.InterfaceC1438h;
import androidx.p018lifecycle.InterfaceC1442l;
import androidx.p018lifecycle.InterfaceC1444n;
import androidx.p018lifecycle.Q;
import androidx.p018lifecycle.S;
import androidx.p018lifecycle.T;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Fragment.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC1444n, T, InterfaceC1438h, p342w2.f {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    static final Object f16859v0 = new Object();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    i f16860A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    int f16862C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    boolean f16864E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    boolean f16865F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    boolean f16866G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    boolean f16867H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    boolean f16868I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    boolean f16869J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    boolean f16870K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    int f16871L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    q f16872M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    n<?> f16873N;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    i f16875P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    int f16876Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    int f16877R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    String f16878S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    boolean f16879T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    boolean f16880U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    boolean f16881V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    boolean f16882W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    boolean f16883X;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f16885Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    ViewGroup f16886a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    View f16887b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    boolean f16888c0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    g f16890e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    Handler f16891f0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    boolean f16893h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    LayoutInflater f16894i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    boolean f16895j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public String f16896k0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    C1445o f16898m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    B f16899n0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    Q.c f16901p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    p342w2.e f16903q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f16904r0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Bundle f16907u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    SparseArray<Parcelable> f16909v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Bundle f16910w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Boolean f16911x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    Bundle f16913z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f16902q = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    String f16912y = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    String f16861B = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Boolean f16863D = null;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    q f16874O = new r();

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    boolean f16884Y = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    boolean f16889d0 = true;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    Runnable f16892g0 = new a();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    AbstractC1440j.b f16897l0 = AbstractC1440j.b.RESUMED;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    androidx.p018lifecycle.w<InterfaceC1444n> f16900o0 = new androidx.p018lifecycle.w<>();

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final AtomicInteger f16905s0 = new AtomicInteger();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final ArrayList<j> f16906t0 = new ArrayList<>();

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final j f16908u0 = new b();

    /* JADX INFO: compiled from: Fragment.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.i2();
        }
    }

    /* JADX INFO: compiled from: Fragment.java */
    class b extends j {
        b() {
            super(null);
        }

        @Override // androidx.fragment.app.i.j
        void a() {
            i.this.f16903q0.c();
            I.c(i.this);
            Bundle bundle = i.this.f16907u;
            i.this.f16903q0.d(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* JADX INFO: compiled from: Fragment.java */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.s(false);
        }
    }

    /* JADX INFO: compiled from: Fragment.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ F f16917q;

        d(F f10) {
            this.f16917q = f10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16917q.k();
        }
    }

    /* JADX INFO: compiled from: Fragment.java */
    class e extends Q0.k {
        e() {
        }

        @Override // Q0.k
        public View h(int i10) {
            View view = i.this.f16887b0;
            if (view != null) {
                return view.findViewById(i10);
            }
            throw new IllegalStateException("Fragment " + i.this + " does not have a view");
        }

        @Override // Q0.k
        public boolean j() {
            return i.this.f16887b0 != null;
        }
    }

    /* JADX INFO: compiled from: Fragment.java */
    class f implements InterfaceC1442l {
        f() {
        }

        @Override // androidx.p018lifecycle.InterfaceC1442l
        public void p(InterfaceC1444n interfaceC1444n, AbstractC1440j.a aVar) {
            View view;
            if (aVar != AbstractC1440j.a.ON_STOP || (view = i.this.f16887b0) == null) {
                return;
            }
            h.a(view);
        }
    }

    /* JADX INFO: compiled from: Fragment.java */
    static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f16921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f16922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f16923c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f16924d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f16925e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f16926f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f16927g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        ArrayList<String> f16928h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        ArrayList<String> f16929i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f16930j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f16931k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f16932l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f16933m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Object f16934n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f16935o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Boolean f16936p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Boolean f16937q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        androidx.core.app.w f16938r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        androidx.core.app.w f16939s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        float f16940t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        View f16941u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f16942v;

        g() {
            Object obj = i.f16859v0;
            this.f16931k = obj;
            this.f16932l = null;
            this.f16933m = obj;
            this.f16934n = null;
            this.f16935o = obj;
            this.f16938r = null;
            this.f16939s = null;
            this.f16940t = 1.0f;
            this.f16941u = null;
        }
    }

    /* JADX INFO: compiled from: Fragment.java */
    static class h {
        static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Fragment.java */
    public static class C0224i extends RuntimeException {
        public C0224i(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: compiled from: Fragment.java */
    private static abstract class j {
        private j() {
        }

        abstract void a();

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    public i() {
        p0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0() {
        this.f16899n0.d(this.f16910w);
        this.f16910w = null;
    }

    private void M1(j jVar) {
        if (this.f16902q >= 0) {
            jVar.a();
        } else {
            this.f16906t0.add(jVar);
        }
    }

    private int R() {
        AbstractC1440j.b bVar = this.f16897l0;
        return (bVar == AbstractC1440j.b.INITIALIZED || this.f16875P == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.f16875P.R());
    }

    private void S1() {
        if (q.I0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.f16887b0 != null) {
            Bundle bundle = this.f16907u;
            T1(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.f16907u = null;
    }

    private i k0(boolean z10) {
        String str;
        if (z10) {
            R0.c.j(this);
        }
        i iVar = this.f16860A;
        if (iVar != null) {
            return iVar;
        }
        q qVar = this.f16872M;
        if (qVar == null || (str = this.f16861B) == null) {
            return null;
        }
        return qVar.e0(str);
    }

    private void p0() {
        this.f16898m0 = new C1445o(this);
        this.f16903q0 = p342w2.e.a(this);
        this.f16901p0 = null;
        if (this.f16906t0.contains(this.f16908u0)) {
            return;
        }
        M1(this.f16908u0);
    }

    @Deprecated
    public static i r0(Context context, String str, Bundle bundle) {
        try {
            i iVarNewInstance = m.d(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            if (bundle != null) {
                bundle.setClassLoader(iVarNewInstance.getClass().getClassLoader());
                iVarNewInstance.V1(bundle);
            }
            return iVarNewInstance;
        } catch (IllegalAccessException e10) {
            throw new C0224i("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e10);
        } catch (InstantiationException e11) {
            throw new C0224i("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e11);
        } catch (NoSuchMethodException e12) {
            throw new C0224i("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e12);
        } catch (InvocationTargetException e13) {
            throw new C0224i("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e13);
        }
    }

    private g w() {
        if (this.f16890e0 == null) {
            this.f16890e0 = new g();
        }
        return this.f16890e0;
    }

    @Override // p342w2.f
    public final p342w2.d A() {
        return this.f16903q0.getSavedStateRegistry();
    }

    public final boolean A0() {
        return this.f16902q >= 7;
    }

    void A1(Menu menu) {
        if (this.f16879T) {
            return;
        }
        if (this.f16883X && this.f16884Y) {
            a1(menu);
        }
        this.f16874O.J(menu);
    }

    public boolean B() {
        Boolean bool;
        g gVar = this.f16890e0;
        if (gVar == null || (bool = gVar.f16936p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public final boolean B0() {
        q qVar = this.f16872M;
        if (qVar == null) {
            return false;
        }
        return qVar.P0();
    }

    void B1() {
        this.f16874O.L();
        if (this.f16887b0 != null) {
            this.f16899n0.a(AbstractC1440j.a.ON_PAUSE);
        }
        this.f16898m0.h(AbstractC1440j.a.ON_PAUSE);
        this.f16902q = 6;
        this.f16885Z = false;
        b1();
        if (this.f16885Z) {
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onPause()");
    }

    View C() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return null;
        }
        return gVar.f16921a;
    }

    public final boolean C0() {
        View view;
        return (!s0() || u0() || (view = this.f16887b0) == null || view.getWindowToken() == null || this.f16887b0.getVisibility() != 0) ? false : true;
    }

    void C1(boolean z10) {
        c1(z10);
    }

    public final Bundle D() {
        return this.f16913z;
    }

    boolean D1(Menu menu) {
        boolean z10 = false;
        if (this.f16879T) {
            return false;
        }
        if (this.f16883X && this.f16884Y) {
            d1(menu);
            z10 = true;
        }
        return z10 | this.f16874O.N(menu);
    }

    public final q E() {
        if (this.f16873N != null) {
            return this.f16874O;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    void E0() {
        this.f16874O.X0();
    }

    void E1() {
        boolean zN0 = this.f16872M.N0(this);
        Boolean bool = this.f16863D;
        if (bool == null || bool.booleanValue() != zN0) {
            this.f16863D = Boolean.valueOf(zN0);
            e1(zN0);
            this.f16874O.O();
        }
    }

    public Context F() {
        n<?> nVar = this.f16873N;
        if (nVar == null) {
            return null;
        }
        return nVar.l();
    }

    @Deprecated
    public void F0(Bundle bundle) {
        this.f16885Z = true;
    }

    void F1() {
        this.f16874O.X0();
        this.f16874O.Z(true);
        this.f16902q = 7;
        this.f16885Z = false;
        g1();
        if (!this.f16885Z) {
            throw new H("Fragment " + this + " did not call through to super.onResume()");
        }
        C1445o c1445o = this.f16898m0;
        AbstractC1440j.a aVar = AbstractC1440j.a.ON_RESUME;
        c1445o.h(aVar);
        if (this.f16887b0 != null) {
            this.f16899n0.a(aVar);
        }
        this.f16874O.P();
    }

    int G() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return 0;
        }
        return gVar.f16923c;
    }

    @Deprecated
    public void G0(int i10, int i11, Intent intent) {
        if (q.I0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i10 + " resultCode: " + i11 + " data: " + intent);
        }
    }

    void G1(Bundle bundle) {
        h1(bundle);
    }

    public Object H() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return null;
        }
        return gVar.f16930j;
    }

    @Deprecated
    public void H0(Activity activity) {
        this.f16885Z = true;
    }

    void H1() {
        this.f16874O.X0();
        this.f16874O.Z(true);
        this.f16902q = 5;
        this.f16885Z = false;
        i1();
        if (!this.f16885Z) {
            throw new H("Fragment " + this + " did not call through to super.onStart()");
        }
        C1445o c1445o = this.f16898m0;
        AbstractC1440j.a aVar = AbstractC1440j.a.ON_START;
        c1445o.h(aVar);
        if (this.f16887b0 != null) {
            this.f16899n0.a(aVar);
        }
        this.f16874O.Q();
    }

    androidx.core.app.w I() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return null;
        }
        return gVar.f16938r;
    }

    public void I0(Context context) {
        this.f16885Z = true;
        n<?> nVar = this.f16873N;
        Activity activityK = nVar == null ? null : nVar.k();
        if (activityK != null) {
            this.f16885Z = false;
            H0(activityK);
        }
    }

    void I1() {
        this.f16874O.S();
        if (this.f16887b0 != null) {
            this.f16899n0.a(AbstractC1440j.a.ON_STOP);
        }
        this.f16898m0.h(AbstractC1440j.a.ON_STOP);
        this.f16902q = 4;
        this.f16885Z = false;
        j1();
        if (this.f16885Z) {
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onStop()");
    }

    int J() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return 0;
        }
        return gVar.f16924d;
    }

    void J1() {
        Bundle bundle = this.f16907u;
        k1(this.f16887b0, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.f16874O.T();
    }

    public Object K() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return null;
        }
        return gVar.f16932l;
    }

    public boolean K0(MenuItem menuItem) {
        return false;
    }

    public void K1() {
        w().f16942v = true;
    }

    androidx.core.app.w L() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return null;
        }
        return gVar.f16939s;
    }

    public void L0(Bundle bundle) {
        this.f16885Z = true;
        R1();
        if (this.f16874O.O0(1)) {
            return;
        }
        this.f16874O.A();
    }

    public void L1(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    View M() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return null;
        }
        return gVar.f16941u;
    }

    public Animation M0(int i10, boolean z10, int i11) {
        return null;
    }

    @Deprecated
    public final q N() {
        return this.f16872M;
    }

    public Animator N0(int i10, boolean z10, int i11) {
        return null;
    }

    public final androidx.fragment.app.j N1() {
        androidx.fragment.app.j jVarY = y();
        if (jVarY != null) {
            return jVarY;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Object O() {
        n<?> nVar = this.f16873N;
        if (nVar == null) {
            return null;
        }
        return nVar.s();
    }

    public final Bundle O1() {
        Bundle bundleD = D();
        if (bundleD != null) {
            return bundleD;
        }
        throw new IllegalStateException("Fragment " + this + " does not have any arguments.");
    }

    public final int P() {
        return this.f16876Q;
    }

    public View P0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = this.f16904r0;
        if (i10 != 0) {
            return layoutInflater.inflate(i10, viewGroup, false);
        }
        return null;
    }

    public final Context P1() {
        Context contextF = F();
        if (contextF != null) {
            return contextF;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @Deprecated
    public LayoutInflater Q(Bundle bundle) {
        n<?> nVar = this.f16873N;
        if (nVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterV = nVar.v();
        C1420z.a(layoutInflaterV, this.f16874O.w0());
        return layoutInflaterV;
    }

    public void Q0() {
        this.f16885Z = true;
    }

    public final View Q1() {
        View viewN0 = n0();
        if (viewN0 != null) {
            return viewN0;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    void R1() {
        Bundle bundle;
        Bundle bundle2 = this.f16907u;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.f16874O.k1(bundle);
        this.f16874O.A();
    }

    int S() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return 0;
        }
        return gVar.f16927g;
    }

    public void S0() {
        this.f16885Z = true;
    }

    public final i T() {
        return this.f16875P;
    }

    public void T0() {
        this.f16885Z = true;
    }

    final void T1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f16909v;
        if (sparseArray != null) {
            this.f16887b0.restoreHierarchyState(sparseArray);
            this.f16909v = null;
        }
        this.f16885Z = false;
        l1(bundle);
        if (this.f16885Z) {
            if (this.f16887b0 != null) {
                this.f16899n0.a(AbstractC1440j.a.ON_CREATE);
            }
        } else {
            throw new H("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    public final q U() {
        q qVar = this.f16872M;
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public LayoutInflater U0(Bundle bundle) {
        return Q(bundle);
    }

    void U1(int i10, int i11, int i12, int i13) {
        if (this.f16890e0 == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        w().f16923c = i10;
        w().f16924d = i11;
        w().f16925e = i12;
        w().f16926f = i13;
    }

    boolean V() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return false;
        }
        return gVar.f16922b;
    }

    public void V1(Bundle bundle) {
        if (this.f16872M != null && B0()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f16913z = bundle;
    }

    int W() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return 0;
        }
        return gVar.f16925e;
    }

    @Deprecated
    public void W0(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.f16885Z = true;
    }

    void W1(View view) {
        w().f16941u = view;
    }

    int X() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return 0;
        }
        return gVar.f16926f;
    }

    public void X0(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.f16885Z = true;
        n<?> nVar = this.f16873N;
        Activity activityK = nVar == null ? null : nVar.k();
        if (activityK != null) {
            this.f16885Z = false;
            W0(activityK, attributeSet, bundle);
        }
    }

    @Deprecated
    public void X1(boolean z10) {
        if (this.f16883X != z10) {
            this.f16883X = z10;
            if (!s0() || u0()) {
                return;
            }
            this.f16873N.z();
        }
    }

    float Y() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return 1.0f;
        }
        return gVar.f16940t;
    }

    public void Y1(boolean z10) {
        if (this.f16884Y != z10) {
            this.f16884Y = z10;
            if (this.f16883X && s0() && !u0()) {
                this.f16873N.z();
            }
        }
    }

    public Object Z() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return null;
        }
        Object obj = gVar.f16933m;
        return obj == f16859v0 ? K() : obj;
    }

    @Deprecated
    public boolean Z0(MenuItem menuItem) {
        return false;
    }

    void Z1(int i10) {
        if (this.f16890e0 == null && i10 == 0) {
            return;
        }
        w();
        this.f16890e0.f16927g = i10;
    }

    public final Resources a0() {
        return P1().getResources();
    }

    void a2(boolean z10) {
        if (this.f16890e0 == null) {
            return;
        }
        w().f16922b = z10;
    }

    @Deprecated
    public final boolean b0() {
        R0.c.h(this);
        return this.f16881V;
    }

    public void b1() {
        this.f16885Z = true;
    }

    void b2(float f10) {
        w().f16940t = f10;
    }

    public Object c0() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return null;
        }
        Object obj = gVar.f16931k;
        return obj == f16859v0 ? H() : obj;
    }

    @Deprecated
    public void c2(boolean z10) {
        R0.c.k(this);
        this.f16881V = z10;
        q qVar = this.f16872M;
        if (qVar == null) {
            this.f16882W = true;
        } else if (z10) {
            qVar.j(this);
        } else {
            qVar.i1(this);
        }
    }

    public Object d0() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return null;
        }
        return gVar.f16934n;
    }

    void d2(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        w();
        g gVar = this.f16890e0;
        gVar.f16928h = arrayList;
        gVar.f16929i = arrayList2;
    }

    public Object e0() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return null;
        }
        Object obj = gVar.f16935o;
        return obj == f16859v0 ? d0() : obj;
    }

    @Deprecated
    public void e2(boolean z10) {
        R0.c.l(this, z10);
        if (!this.f16889d0 && z10 && this.f16902q < 5 && this.f16872M != null && s0() && this.f16895j0) {
            q qVar = this.f16872M;
            qVar.Z0(qVar.u(this));
        }
        this.f16889d0 = z10;
        this.f16888c0 = this.f16902q < 5 && !z10;
        if (this.f16907u != null) {
            this.f16911x = Boolean.valueOf(z10);
        }
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    ArrayList<String> f0() {
        ArrayList<String> arrayList;
        g gVar = this.f16890e0;
        return (gVar == null || (arrayList = gVar.f16928h) == null) ? new ArrayList<>() : arrayList;
    }

    public void f2(Intent intent) {
        g2(intent, null);
    }

    ArrayList<String> g0() {
        ArrayList<String> arrayList;
        g gVar = this.f16890e0;
        return (gVar == null || (arrayList = gVar.f16929i) == null) ? new ArrayList<>() : arrayList;
    }

    public void g1() {
        this.f16885Z = true;
    }

    public void g2(Intent intent, Bundle bundle) {
        n<?> nVar = this.f16873N;
        if (nVar != null) {
            nVar.x(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final String h0(int i10) {
        return a0().getString(i10);
    }

    @Deprecated
    public void h2(Intent intent, int i10, Bundle bundle) {
        if (this.f16873N != null) {
            U().V0(this, intent, i10, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final String i0() {
        return this.f16878S;
    }

    public void i1() {
        this.f16885Z = true;
    }

    public void i2() {
        if (this.f16890e0 == null || !w().f16942v) {
            return;
        }
        if (this.f16873N == null) {
            w().f16942v = false;
        } else if (Looper.myLooper() != this.f16873N.n().getLooper()) {
            this.f16873N.n().postAtFrontOfQueue(new c());
        } else {
            s(true);
        }
    }

    @Deprecated
    public final i j0() {
        return k0(true);
    }

    public void j1() {
        this.f16885Z = true;
    }

    public void j2(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    @Override // androidx.p018lifecycle.InterfaceC1438h
    public U0.a k() {
        Application application;
        Context applicationContext = P1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && q.I0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + P1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        U0.b bVar = new U0.b();
        if (application != null) {
            bVar.c(Q.a.f17177h, application);
        }
        bVar.c(I.f17148a, this);
        bVar.c(I.f17149b, this);
        if (D() != null) {
            bVar.c(I.f17150c, D());
        }
        return bVar;
    }

    @Deprecated
    public final int l0() {
        R0.c.i(this);
        return this.f16862C;
    }

    public void l1(Bundle bundle) {
        this.f16885Z = true;
    }

    @Deprecated
    public boolean m0() {
        return this.f16889d0;
    }

    void m1(Bundle bundle) {
        this.f16874O.X0();
        this.f16902q = 3;
        this.f16885Z = false;
        F0(bundle);
        if (this.f16885Z) {
            S1();
            this.f16874O.w();
        } else {
            throw new H("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    public View n0() {
        return this.f16887b0;
    }

    void n1() {
        Iterator<j> it = this.f16906t0.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f16906t0.clear();
        this.f16874O.l(this.f16873N, u(), this);
        this.f16902q = 0;
        this.f16885Z = false;
        I0(this.f16873N.l());
        if (this.f16885Z) {
            this.f16872M.G(this);
            this.f16874O.x();
        } else {
            throw new H("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    @Override // androidx.p018lifecycle.T
    public S o() {
        if (this.f16872M == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (R() != AbstractC1440j.b.INITIALIZED.ordinal()) {
            return this.f16872M.D0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    public AbstractC1449t<InterfaceC1444n> o0() {
        return this.f16900o0;
    }

    void o1(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.f16885Z = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        N1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f16885Z = true;
    }

    @Override // androidx.p018lifecycle.InterfaceC1444n
    public AbstractC1440j p() {
        return this.f16898m0;
    }

    boolean p1(MenuItem menuItem) {
        if (this.f16879T) {
            return false;
        }
        if (K0(menuItem)) {
            return true;
        }
        return this.f16874O.z(menuItem);
    }

    void q0() {
        p0();
        this.f16896k0 = this.f16912y;
        this.f16912y = UUID.randomUUID().toString();
        this.f16864E = false;
        this.f16865F = false;
        this.f16867H = false;
        this.f16868I = false;
        this.f16869J = false;
        this.f16871L = 0;
        this.f16872M = null;
        this.f16874O = new r();
        this.f16873N = null;
        this.f16876Q = 0;
        this.f16877R = 0;
        this.f16878S = null;
        this.f16879T = false;
        this.f16880U = false;
    }

    void q1(Bundle bundle) {
        this.f16874O.X0();
        this.f16902q = 1;
        this.f16885Z = false;
        this.f16898m0.a(new f());
        L0(bundle);
        this.f16895j0 = true;
        if (this.f16885Z) {
            this.f16898m0.h(AbstractC1440j.a.ON_CREATE);
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onCreate()");
    }

    boolean r1(Menu menu, MenuInflater menuInflater) {
        boolean z10 = false;
        if (this.f16879T) {
            return false;
        }
        if (this.f16883X && this.f16884Y) {
            O0(menu, menuInflater);
            z10 = true;
        }
        return z10 | this.f16874O.B(menu, menuInflater);
    }

    void s(boolean z10) {
        ViewGroup viewGroup;
        q qVar;
        g gVar = this.f16890e0;
        if (gVar != null) {
            gVar.f16942v = false;
        }
        if (this.f16887b0 == null || (viewGroup = this.f16886a0) == null || (qVar = this.f16872M) == null) {
            return;
        }
        F fR = F.r(viewGroup, qVar);
        fR.t();
        if (z10) {
            this.f16873N.n().post(new d(fR));
        } else {
            fR.k();
        }
        Handler handler = this.f16891f0;
        if (handler != null) {
            handler.removeCallbacks(this.f16892g0);
            this.f16891f0 = null;
        }
    }

    public final boolean s0() {
        return this.f16873N != null && this.f16864E;
    }

    void s1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f16874O.X0();
        this.f16870K = true;
        this.f16899n0 = new B(this, o(), new Runnable() { // from class: Q0.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f7476q.D0();
            }
        });
        View viewP0 = P0(layoutInflater, viewGroup, bundle);
        this.f16887b0 = viewP0;
        if (viewP0 == null) {
            if (this.f16899n0.c()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f16899n0 = null;
            return;
        }
        this.f16899n0.b();
        if (q.I0(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.f16887b0 + " for Fragment " + this);
        }
        androidx.p018lifecycle.View.a(this.f16887b0, this.f16899n0);
        C1430V.a(this.f16887b0, this.f16899n0);
        p342w2.g.a(this.f16887b0, this.f16899n0);
        this.f16900o0.o(this.f16899n0);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i10) {
        h2(intent, i10, null);
    }

    public final boolean t0() {
        return this.f16880U;
    }

    void t1() {
        this.f16874O.C();
        this.f16898m0.h(AbstractC1440j.a.ON_DESTROY);
        this.f16902q = 0;
        this.f16885Z = false;
        this.f16895j0 = false;
        Q0();
        if (this.f16885Z) {
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onDestroy()");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("}");
        sb2.append(" (");
        sb2.append(this.f16912y);
        if (this.f16876Q != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f16876Q));
        }
        if (this.f16878S != null) {
            sb2.append(" tag=");
            sb2.append(this.f16878S);
        }
        sb2.append(")");
        return sb2.toString();
    }

    Q0.k u() {
        return new e();
    }

    public final boolean u0() {
        q qVar;
        return this.f16879T || ((qVar = this.f16872M) != null && qVar.L0(this.f16875P));
    }

    void u1() {
        this.f16874O.D();
        if (this.f16887b0 != null && this.f16899n0.p().getState().d(AbstractC1440j.b.CREATED)) {
            this.f16899n0.a(AbstractC1440j.a.ON_DESTROY);
        }
        this.f16902q = 1;
        this.f16885Z = false;
        S0();
        if (this.f16885Z) {
            androidx.loader.app.a.b(this).d();
            this.f16870K = false;
        } else {
            throw new H("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    public void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f16876Q));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f16877R));
        printWriter.print(" mTag=");
        printWriter.println(this.f16878S);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f16902q);
        printWriter.print(" mWho=");
        printWriter.print(this.f16912y);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f16871L);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f16864E);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f16865F);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f16867H);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f16868I);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f16879T);
        printWriter.print(" mDetached=");
        printWriter.print(this.f16880U);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f16884Y);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f16883X);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f16881V);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f16889d0);
        if (this.f16872M != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f16872M);
        }
        if (this.f16873N != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f16873N);
        }
        if (this.f16875P != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f16875P);
        }
        if (this.f16913z != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f16913z);
        }
        if (this.f16907u != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f16907u);
        }
        if (this.f16909v != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f16909v);
        }
        if (this.f16910w != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f16910w);
        }
        i iVarK0 = k0(false);
        if (iVarK0 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(iVarK0);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f16862C);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(V());
        if (G() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(G());
        }
        if (J() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(J());
        }
        if (W() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(W());
        }
        if (X() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(X());
        }
        if (this.f16886a0 != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f16886a0);
        }
        if (this.f16887b0 != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f16887b0);
        }
        if (C() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(C());
        }
        if (F() != null) {
            androidx.loader.app.a.b(this).a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f16874O + ":");
        this.f16874O.V(str + "  ", fileDescriptor, printWriter, strArr);
    }

    final boolean v0() {
        return this.f16871L > 0;
    }

    void v1() {
        this.f16902q = -1;
        this.f16885Z = false;
        T0();
        this.f16894i0 = null;
        if (this.f16885Z) {
            if (this.f16874O.H0()) {
                return;
            }
            this.f16874O.C();
            this.f16874O = new r();
            return;
        }
        throw new H("Fragment " + this + " did not call through to super.onDetach()");
    }

    public final boolean w0() {
        return this.f16868I;
    }

    LayoutInflater w1(Bundle bundle) {
        LayoutInflater layoutInflaterU0 = U0(bundle);
        this.f16894i0 = layoutInflaterU0;
        return layoutInflaterU0;
    }

    i x(String str) {
        return str.equals(this.f16912y) ? this : this.f16874O.j0(str);
    }

    public final boolean x0() {
        q qVar;
        return this.f16884Y && ((qVar = this.f16872M) == null || qVar.M0(this.f16875P));
    }

    void x1() {
        onLowMemory();
    }

    public final androidx.fragment.app.j y() {
        n<?> nVar = this.f16873N;
        if (nVar == null) {
            return null;
        }
        return (androidx.fragment.app.j) nVar.k();
    }

    boolean y0() {
        g gVar = this.f16890e0;
        if (gVar == null) {
            return false;
        }
        return gVar.f16942v;
    }

    void y1(boolean z10) {
        Y0(z10);
    }

    public boolean z() {
        Boolean bool;
        g gVar = this.f16890e0;
        if (gVar == null || (bool = gVar.f16937q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public final boolean z0() {
        return this.f16865F;
    }

    boolean z1(MenuItem menuItem) {
        if (this.f16879T) {
            return false;
        }
        if (this.f16883X && this.f16884Y && Z0(menuItem)) {
            return true;
        }
        return this.f16874O.I(menuItem);
    }

    @Deprecated
    public void R0() {
    }

    @Deprecated
    public void J0(i iVar) {
    }

    public void V0(boolean z10) {
    }

    public void Y0(boolean z10) {
    }

    @Deprecated
    public void a1(Menu menu) {
    }

    public void c1(boolean z10) {
    }

    @Deprecated
    public void d1(Menu menu) {
    }

    public void e1(boolean z10) {
    }

    public void h1(Bundle bundle) {
    }

    @Deprecated
    public void O0(Menu menu, MenuInflater menuInflater) {
    }

    public void k1(View view, Bundle bundle) {
    }

    @Deprecated
    public void f1(int i10, String[] strArr, int[] iArr) {
    }
}
