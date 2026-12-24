package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.u;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1444n;
import androidx.p018lifecycle.S;
import androidx.p018lifecycle.T;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p002a.I;

/* JADX INFO: compiled from: FragmentManager.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static boolean f16970S = false;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private p035c.c<Intent> f16974D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private p035c.c<p035c.f> f16975E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private p035c.c<String[]> f16976F;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f16978H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f16979I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f16980J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f16981K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f16982L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private ArrayList<C1422a> f16983M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private ArrayList<Boolean> f16984N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private ArrayList<androidx.fragment.app.i> f16985O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private t f16986P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private R0.c.C0106c f16987Q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16990b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<C1422a> f16992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<androidx.fragment.app.i> f16993e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p002a.G f16995g;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList<m> f17001m;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private androidx.fragment.app.n<?> f17010v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Q0.k f17011w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private androidx.fragment.app.i f17012x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    androidx.fragment.app.i f17013y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<n> f16989a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w f16991c = new w();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.fragment.app.o f16994f = new androidx.fragment.app.o(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p002a.F f16996h = new b(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicInteger f16997i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map<String, C1424c> f16998j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map<String, Bundle> f16999k = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map<String, Object> f17000l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p f17002n = new p(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final CopyOnWriteArrayList<Q0.q> f17003o = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p340w0.a<Configuration> f17004p = new p340w0.a() { // from class: Q0.l
        @Override // p340w0.a
        public final void accept(Object obj) {
            this.f7481a.R0((Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p340w0.a<Integer> f17005q = new p340w0.a() { // from class: Q0.m
        @Override // p340w0.a
        public final void accept(Object obj) {
            this.f7482a.S0((Integer) obj);
        }
    };

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p340w0.a<androidx.core.app.j> f17006r = new p340w0.a() { // from class: Q0.n
        @Override // p340w0.a
        public final void accept(Object obj) {
            this.f7483a.T0((androidx.core.app.j) obj);
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p340w0.a<androidx.core.app.u> f17007s = new p340w0.a() { // from class: Q0.o
        @Override // p340w0.a
        public final void accept(Object obj) {
            this.f7484a.U0((u) obj);
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final androidx.core.view.F f17008t = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f17009u = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private androidx.fragment.app.m f17014z = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private androidx.fragment.app.m f16971A = new d();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private G f16972B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private G f16973C = new e();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    ArrayDeque<l> f16977G = new ArrayDeque<>();

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private Runnable f16988R = new f();

    /* JADX INFO: compiled from: FragmentManager.java */
    class a implements p035c.b<Map<String, Boolean>> {
        a() {
        }

        @Override // p035c.b
        @SuppressLint({"SyntheticAccessor"})
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map<String, Boolean> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            l lVarPollFirst = q.this.f16977G.pollFirst();
            if (lVarPollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = lVarPollFirst.f17025q;
            int i11 = lVarPollFirst.f17026u;
            androidx.fragment.app.i iVarI = q.this.f16991c.i(str);
            if (iVarI != null) {
                iVarI.f1(i11, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    class b extends p002a.F {
        b(boolean z10) {
            super(z10);
        }

        @Override // p002a.F
        public void d() {
            q.this.E0();
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    class c implements androidx.core.view.F {
        c() {
        }

        @Override // androidx.core.view.F
        public boolean a(MenuItem menuItem) {
            return q.this.I(menuItem);
        }

        @Override // androidx.core.view.F
        public void b(Menu menu) {
            q.this.J(menu);
        }

        @Override // androidx.core.view.F
        public void c(Menu menu, MenuInflater menuInflater) {
            q.this.B(menu, menuInflater);
        }

        @Override // androidx.core.view.F
        public void d(Menu menu) {
            q.this.N(menu);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    class d extends androidx.fragment.app.m {
        d() {
        }

        @Override // androidx.fragment.app.m
        public androidx.fragment.app.i a(ClassLoader classLoader, String str) {
            return q.this.v0().d(q.this.v0().l(), str, null);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    class e implements G {
        e() {
        }

        @Override // androidx.fragment.app.G
        public F a(ViewGroup viewGroup) {
            return new C1427f(viewGroup);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q.this.Z(true);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    class g implements Q0.q {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.i f17021q;

        g(androidx.fragment.app.i iVar) {
            this.f17021q = iVar;
        }

        @Override // Q0.q
        public void a(q qVar, androidx.fragment.app.i iVar) {
            this.f17021q.J0(iVar);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    class h implements p035c.b<p035c.a> {
        h() {
        }

        @Override // p035c.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p035c.a aVar) {
            l lVarPollLast = q.this.f16977G.pollLast();
            if (lVarPollLast == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = lVarPollLast.f17025q;
            int i10 = lVarPollLast.f17026u;
            androidx.fragment.app.i iVarI = q.this.f16991c.i(str);
            if (iVarI != null) {
                iVarI.G0(i10, aVar.getResultCode(), aVar.getData());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    class i implements p035c.b<p035c.a> {
        i() {
        }

        @Override // p035c.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p035c.a aVar) {
            l lVarPollFirst = q.this.f16977G.pollFirst();
            if (lVarPollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = lVarPollFirst.f17025q;
            int i10 = lVarPollFirst.f17026u;
            androidx.fragment.app.i iVarI = q.this.f16991c.i(str);
            if (iVarI != null) {
                iVarI.G0(i10, aVar.getResultCode(), aVar.getData());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    static class j extends p051d.a<p035c.f, p035c.a> {
        j() {
        }

        @Override // p051d.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, p035c.f fVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent fillInIntent = fVar.getFillInIntent();
            if (fillInIntent != null && (bundleExtra = fillInIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                fillInIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (fillInIntent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    fVar = new c.f.a(fVar.getIntentSender()).b(null).c(fVar.getFlagsValues(), fVar.getFlagsMask()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", fVar);
            if (q.I0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // p051d.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p035c.a c(int i10, Intent intent) {
            return new p035c.a(i10, intent);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    interface n {
        boolean a(ArrayList<C1422a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    private class o implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f17027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f17028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f17029c;

        o(String str, int i10, int i11) {
            this.f17027a = str;
            this.f17028b = i10;
            this.f17029c = i11;
        }

        @Override // androidx.fragment.app.q.n
        public boolean a(ArrayList<C1422a> arrayList, ArrayList<Boolean> arrayList2) {
            androidx.fragment.app.i iVar = q.this.f17013y;
            if (iVar == null || this.f17028b >= 0 || this.f17027a != null || !iVar.E().b1()) {
                return q.this.e1(arrayList, arrayList2, this.f17027a, this.f17028b, this.f17029c);
            }
            return false;
        }
    }

    static androidx.fragment.app.i C0(View view) {
        Object tag = view.getTag(P0.b.f6898a);
        if (tag instanceof androidx.fragment.app.i) {
            return (androidx.fragment.app.i) tag;
        }
        return null;
    }

    public static boolean I0(int i10) {
        return f16970S || Log.isLoggable("FragmentManager", i10);
    }

    private boolean J0(androidx.fragment.app.i iVar) {
        return (iVar.f16883X && iVar.f16884Y) || iVar.f16874O.o();
    }

    private void K(androidx.fragment.app.i iVar) {
        if (iVar == null || !iVar.equals(e0(iVar.f16912y))) {
            return;
        }
        iVar.E1();
    }

    private boolean K0() {
        androidx.fragment.app.i iVar = this.f17012x;
        if (iVar == null) {
            return true;
        }
        return iVar.s0() && this.f17012x.U().K0();
    }

    private void R(int i10) {
        try {
            this.f16990b = true;
            this.f16991c.d(i10);
            W0(i10, false);
            Iterator<F> it = s().iterator();
            while (it.hasNext()) {
                it.next().n();
            }
            this.f16990b = false;
            Z(true);
        } catch (Throwable th) {
            this.f16990b = false;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R0(Configuration configuration) {
        if (K0()) {
            y(configuration, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S0(Integer num) {
        if (K0() && num.intValue() == 80) {
            E(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0(androidx.core.app.j jVar) {
        if (K0()) {
            F(jVar.getIsInMultiWindowMode(), false);
        }
    }

    private void U() {
        if (this.f16982L) {
            this.f16982L = false;
            t1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0(androidx.core.app.u uVar) {
        if (K0()) {
            M(uVar.getIsInPictureInPictureMode(), false);
        }
    }

    private void W() {
        Iterator<F> it = s().iterator();
        while (it.hasNext()) {
            it.next().n();
        }
    }

    private void Y(boolean z10) {
        if (this.f16990b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f17010v == null) {
            if (!this.f16981K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f17010v.n().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10) {
            p();
        }
        if (this.f16983M == null) {
            this.f16983M = new ArrayList<>();
            this.f16984N = new ArrayList<>();
        }
    }

    private static void b0(ArrayList<C1422a> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11) {
        while (i10 < i11) {
            C1422a c1422a = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue()) {
                c1422a.t(-1);
                c1422a.y();
            } else {
                c1422a.t(1);
                c1422a.x();
            }
            i10++;
        }
    }

    private void c0(ArrayList<C1422a> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11) {
        ArrayList<m> arrayList3;
        boolean z10 = arrayList.get(i10).f17090r;
        ArrayList<androidx.fragment.app.i> arrayList4 = this.f16985O;
        if (arrayList4 == null) {
            this.f16985O = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        this.f16985O.addAll(this.f16991c.o());
        androidx.fragment.app.i iVarZ0 = z0();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            C1422a c1422a = arrayList.get(i12);
            iVarZ0 = !arrayList2.get(i12).booleanValue() ? c1422a.z(this.f16985O, iVarZ0) : c1422a.C(this.f16985O, iVarZ0);
            z11 = z11 || c1422a.f17081i;
        }
        this.f16985O.clear();
        if (!z10 && this.f17009u >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                Iterator<x.a> it = arrayList.get(i13).f17075c.iterator();
                while (it.hasNext()) {
                    androidx.fragment.app.i iVar = it.next().f17093b;
                    if (iVar != null && iVar.f16872M != null) {
                        this.f16991c.r(u(iVar));
                    }
                }
            }
        }
        b0(arrayList, arrayList2, i10, i11);
        boolean zBooleanValue = arrayList2.get(i11 - 1).booleanValue();
        if (z11 && (arrayList3 = this.f17001m) != null && !arrayList3.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<C1422a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(n0(it2.next()));
            }
            for (m mVar : this.f17001m) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    mVar.b((androidx.fragment.app.i) it3.next(), zBooleanValue);
                }
            }
            for (m mVar2 : this.f17001m) {
                Iterator it4 = linkedHashSet.iterator();
                while (it4.hasNext()) {
                    mVar2.a((androidx.fragment.app.i) it4.next(), zBooleanValue);
                }
            }
        }
        for (int i14 = i10; i14 < i11; i14++) {
            C1422a c1422a2 = arrayList.get(i14);
            if (zBooleanValue) {
                for (int size = c1422a2.f17075c.size() - 1; size >= 0; size--) {
                    androidx.fragment.app.i iVar2 = c1422a2.f17075c.get(size).f17093b;
                    if (iVar2 != null) {
                        u(iVar2).m();
                    }
                }
            } else {
                Iterator<x.a> it5 = c1422a2.f17075c.iterator();
                while (it5.hasNext()) {
                    androidx.fragment.app.i iVar3 = it5.next().f17093b;
                    if (iVar3 != null) {
                        u(iVar3).m();
                    }
                }
            }
        }
        W0(this.f17009u, true);
        for (F f10 : t(arrayList, i10, i11)) {
            f10.v(zBooleanValue);
            f10.t();
            f10.k();
        }
        while (i10 < i11) {
            C1422a c1422a3 = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue() && c1422a3.f16792v >= 0) {
                c1422a3.f16792v = -1;
            }
            c1422a3.B();
            i10++;
        }
        if (z11) {
            j1();
        }
    }

    private boolean d1(String str, int i10, int i11) {
        Z(false);
        Y(true);
        androidx.fragment.app.i iVar = this.f17013y;
        if (iVar != null && i10 < 0 && str == null && iVar.E().b1()) {
            return true;
        }
        boolean zE1 = e1(this.f16983M, this.f16984N, str, i10, i11);
        if (zE1) {
            this.f16990b = true;
            try {
                h1(this.f16983M, this.f16984N);
                q();
            } catch (Throwable th) {
                q();
                throw th;
            }
        }
        v1();
        U();
        this.f16991c.b();
        return zE1;
    }

    private int f0(String str, int i10, boolean z10) {
        ArrayList<C1422a> arrayList = this.f16992d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.f16992d.size() - 1;
        }
        int size = this.f16992d.size() - 1;
        while (size >= 0) {
            C1422a c1422a = this.f16992d.get(size);
            if ((str != null && str.equals(c1422a.A())) || (i10 >= 0 && i10 == c1422a.f16792v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z10) {
            if (size == this.f16992d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C1422a c1422a2 = this.f16992d.get(size - 1);
            if ((str == null || !str.equals(c1422a2.A())) && (i10 < 0 || i10 != c1422a2.f16792v)) {
                return size;
            }
            size--;
        }
        return size;
    }

    public static <F extends androidx.fragment.app.i> F g0(View view) {
        F f10 = (F) l0(view);
        if (f10 != null) {
            return f10;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    private void h1(ArrayList<C1422a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!arrayList.get(i10).f17090r) {
                if (i11 != i10) {
                    c0(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (arrayList2.get(i10).booleanValue()) {
                    while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f17090r) {
                        i11++;
                    }
                }
                c0(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            c0(arrayList, arrayList2, i11, size);
        }
    }

    private void j1() {
        if (this.f17001m != null) {
            for (int i10 = 0; i10 < this.f17001m.size(); i10++) {
                this.f17001m.get(i10).c();
            }
        }
    }

    static q k0(View view) {
        androidx.fragment.app.j jVar;
        androidx.fragment.app.i iVarL0 = l0(view);
        if (iVarL0 != null) {
            if (iVarL0.s0()) {
                return iVarL0.E();
            }
            throw new IllegalStateException("The Fragment " + iVarL0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                jVar = null;
                break;
            }
            if (context instanceof androidx.fragment.app.j) {
                jVar = (androidx.fragment.app.j) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (jVar != null) {
            return jVar.i0();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    static androidx.fragment.app.i l0(View view) {
        while (view != null) {
            androidx.fragment.app.i iVarC0 = C0(view);
            if (iVarC0 != null) {
                return iVarC0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    static int l1(int i10) {
        int i11 = 4097;
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 != 8194) {
            i11 = 8197;
            if (i10 == 8197) {
                return 4100;
            }
            if (i10 == 4099) {
                return 4099;
            }
            if (i10 != 4100) {
                return 0;
            }
        }
        return i11;
    }

    private void m0() {
        Iterator<F> it = s().iterator();
        while (it.hasNext()) {
            it.next().o();
        }
    }

    private Set<androidx.fragment.app.i> n0(C1422a c1422a) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < c1422a.f17075c.size(); i10++) {
            androidx.fragment.app.i iVar = c1422a.f17075c.get(i10).f17093b;
            if (iVar != null && c1422a.f17081i) {
                hashSet.add(iVar);
            }
        }
        return hashSet;
    }

    private boolean o0(ArrayList<C1422a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f16989a) {
            if (this.f16989a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f16989a.size();
                boolean zA = false;
                for (int i10 = 0; i10 < size; i10++) {
                    zA |= this.f16989a.get(i10).a(arrayList, arrayList2);
                }
                this.f16989a.clear();
                this.f17010v.n().removeCallbacks(this.f16988R);
                return zA;
            } catch (Throwable th) {
                this.f16989a.clear();
                this.f17010v.n().removeCallbacks(this.f16988R);
                throw th;
            }
        }
    }

    private void p() {
        if (P0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void q() {
        this.f16990b = false;
        this.f16984N.clear();
        this.f16983M.clear();
    }

    private t q0(androidx.fragment.app.i iVar) {
        return this.f16986P.j(iVar);
    }

    private void r() {
        boolean zN;
        androidx.fragment.app.n<?> nVar = this.f17010v;
        if (nVar instanceof T) {
            zN = this.f16991c.p().n();
        } else {
            zN = nVar.l() instanceof Activity ? !((Activity) this.f17010v.l()).isChangingConfigurations() : true;
        }
        if (zN) {
            Iterator<C1424c> it = this.f16998j.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().f16808q.iterator();
                while (it2.hasNext()) {
                    this.f16991c.p().g(it2.next());
                }
            }
        }
    }

    private void r1(androidx.fragment.app.i iVar) {
        ViewGroup viewGroupS0 = s0(iVar);
        if (viewGroupS0 == null || iVar.G() + iVar.J() + iVar.W() + iVar.X() <= 0) {
            return;
        }
        if (viewGroupS0.getTag(P0.b.f6900c) == null) {
            viewGroupS0.setTag(P0.b.f6900c, iVar);
        }
        ((androidx.fragment.app.i) viewGroupS0.getTag(P0.b.f6900c)).a2(iVar.V());
    }

    private Set<F> s() {
        HashSet hashSet = new HashSet();
        Iterator<v> it = this.f16991c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().k().f16886a0;
            if (viewGroup != null) {
                hashSet.add(F.s(viewGroup, A0()));
            }
        }
        return hashSet;
    }

    private ViewGroup s0(androidx.fragment.app.i iVar) {
        ViewGroup viewGroup = iVar.f16886a0;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (iVar.f16877R > 0 && this.f17011w.j()) {
            View viewH = this.f17011w.h(iVar.f16877R);
            if (viewH instanceof ViewGroup) {
                return (ViewGroup) viewH;
            }
        }
        return null;
    }

    private Set<F> t(ArrayList<C1422a> arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator<x.a> it = arrayList.get(i10).f17075c.iterator();
            while (it.hasNext()) {
                androidx.fragment.app.i iVar = it.next().f17093b;
                if (iVar != null && (viewGroup = iVar.f16886a0) != null) {
                    hashSet.add(F.r(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    private void t1() {
        Iterator<v> it = this.f16991c.k().iterator();
        while (it.hasNext()) {
            Z0(it.next());
        }
    }

    private void u1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C("FragmentManager"));
        androidx.fragment.app.n<?> nVar = this.f17010v;
        if (nVar != null) {
            try {
                nVar.q("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw runtimeException;
            }
        }
        try {
            V("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw runtimeException;
        }
    }

    private void v1() {
        synchronized (this.f16989a) {
            try {
                if (this.f16989a.isEmpty()) {
                    this.f16996h.j(p0() > 0 && N0(this.f17012x));
                } else {
                    this.f16996h.j(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void A() {
        this.f16979I = false;
        this.f16980J = false;
        this.f16986P.p(false);
        R(1);
    }

    G A0() {
        G g10 = this.f16972B;
        if (g10 != null) {
            return g10;
        }
        androidx.fragment.app.i iVar = this.f17012x;
        return iVar != null ? iVar.f16872M.A0() : this.f16973C;
    }

    boolean B(Menu menu, MenuInflater menuInflater) {
        if (this.f17009u < 1) {
            return false;
        }
        ArrayList<androidx.fragment.app.i> arrayList = null;
        boolean z10 = false;
        for (androidx.fragment.app.i iVar : this.f16991c.o()) {
            if (iVar != null && M0(iVar) && iVar.r1(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(iVar);
                z10 = true;
            }
        }
        if (this.f16993e != null) {
            for (int i10 = 0; i10 < this.f16993e.size(); i10++) {
                androidx.fragment.app.i iVar2 = this.f16993e.get(i10);
                if (arrayList == null || !arrayList.contains(iVar2)) {
                    iVar2.R0();
                }
            }
        }
        this.f16993e = arrayList;
        return z10;
    }

    public R0.c.C0106c B0() {
        return this.f16987Q;
    }

    void C() {
        this.f16981K = true;
        Z(true);
        W();
        r();
        R(-1);
        Object obj = this.f17010v;
        if (obj instanceof androidx.core.content.e) {
            ((androidx.core.content.e) obj).u(this.f17005q);
        }
        Object obj2 = this.f17010v;
        if (obj2 instanceof androidx.core.content.d) {
            ((androidx.core.content.d) obj2).r(this.f17004p);
        }
        Object obj3 = this.f17010v;
        if (obj3 instanceof androidx.core.app.r) {
            ((androidx.core.app.r) obj3).y(this.f17006r);
        }
        Object obj4 = this.f17010v;
        if (obj4 instanceof androidx.core.app.s) {
            ((androidx.core.app.s) obj4).b(this.f17007s);
        }
        Object obj5 = this.f17010v;
        if ((obj5 instanceof androidx.core.view.B) && this.f17012x == null) {
            ((androidx.core.view.B) obj5).e(this.f17008t);
        }
        this.f17010v = null;
        this.f17011w = null;
        this.f17012x = null;
        if (this.f16995g != null) {
            this.f16996h.h();
            this.f16995g = null;
        }
        p035c.c<Intent> cVar = this.f16974D;
        if (cVar != null) {
            cVar.c();
            this.f16975E.c();
            this.f16976F.c();
        }
    }

    void D() {
        R(1);
    }

    S D0(androidx.fragment.app.i iVar) {
        return this.f16986P.m(iVar);
    }

    void E(boolean z10) {
        if (z10 && (this.f17010v instanceof androidx.core.content.e)) {
            u1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (androidx.fragment.app.i iVar : this.f16991c.o()) {
            if (iVar != null) {
                iVar.x1();
                if (z10) {
                    iVar.f16874O.E(true);
                }
            }
        }
    }

    void E0() {
        Z(true);
        if (this.f16996h.getIsEnabled()) {
            b1();
        } else {
            this.f16995g.k();
        }
    }

    void F(boolean z10, boolean z11) {
        if (z11 && (this.f17010v instanceof androidx.core.app.r)) {
            u1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (androidx.fragment.app.i iVar : this.f16991c.o()) {
            if (iVar != null) {
                iVar.y1(z10);
                if (z11) {
                    iVar.f16874O.F(z10, true);
                }
            }
        }
    }

    void F0(androidx.fragment.app.i iVar) {
        if (I0(2)) {
            Log.v("FragmentManager", "hide: " + iVar);
        }
        if (iVar.f16879T) {
            return;
        }
        iVar.f16879T = true;
        iVar.f16893h0 = true ^ iVar.f16893h0;
        r1(iVar);
    }

    void G(androidx.fragment.app.i iVar) {
        Iterator<Q0.q> it = this.f17003o.iterator();
        while (it.hasNext()) {
            it.next().a(this, iVar);
        }
    }

    void G0(androidx.fragment.app.i iVar) {
        if (iVar.f16864E && J0(iVar)) {
            this.f16978H = true;
        }
    }

    void H() {
        for (androidx.fragment.app.i iVar : this.f16991c.l()) {
            if (iVar != null) {
                iVar.V0(iVar.u0());
                iVar.f16874O.H();
            }
        }
    }

    public boolean H0() {
        return this.f16981K;
    }

    boolean I(MenuItem menuItem) {
        if (this.f17009u < 1) {
            return false;
        }
        for (androidx.fragment.app.i iVar : this.f16991c.o()) {
            if (iVar != null && iVar.z1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void J(Menu menu) {
        if (this.f17009u < 1) {
            return;
        }
        for (androidx.fragment.app.i iVar : this.f16991c.o()) {
            if (iVar != null) {
                iVar.A1(menu);
            }
        }
    }

    void L() {
        R(5);
    }

    boolean L0(androidx.fragment.app.i iVar) {
        if (iVar == null) {
            return false;
        }
        return iVar.u0();
    }

    void M(boolean z10, boolean z11) {
        if (z11 && (this.f17010v instanceof androidx.core.app.s)) {
            u1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (androidx.fragment.app.i iVar : this.f16991c.o()) {
            if (iVar != null) {
                iVar.C1(z10);
                if (z11) {
                    iVar.f16874O.M(z10, true);
                }
            }
        }
    }

    boolean M0(androidx.fragment.app.i iVar) {
        if (iVar == null) {
            return true;
        }
        return iVar.x0();
    }

    boolean N(Menu menu) {
        boolean z10 = false;
        if (this.f17009u < 1) {
            return false;
        }
        for (androidx.fragment.app.i iVar : this.f16991c.o()) {
            if (iVar != null && M0(iVar) && iVar.D1(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    boolean N0(androidx.fragment.app.i iVar) {
        if (iVar == null) {
            return true;
        }
        q qVar = iVar.f16872M;
        return iVar.equals(qVar.z0()) && N0(qVar.f17012x);
    }

    void O() {
        v1();
        K(this.f17013y);
    }

    boolean O0(int i10) {
        return this.f17009u >= i10;
    }

    void P() {
        this.f16979I = false;
        this.f16980J = false;
        this.f16986P.p(false);
        R(7);
    }

    public boolean P0() {
        return this.f16979I || this.f16980J;
    }

    void Q() {
        this.f16979I = false;
        this.f16980J = false;
        this.f16986P.p(false);
        R(5);
    }

    void S() {
        this.f16980J = true;
        this.f16986P.p(true);
        R(4);
    }

    void T() {
        R(2);
    }

    public void V(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f16991c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<androidx.fragment.app.i> arrayList = this.f16993e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                androidx.fragment.app.i iVar = this.f16993e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(iVar.toString());
            }
        }
        ArrayList<C1422a> arrayList2 = this.f16992d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size; i11++) {
                C1422a c1422a = this.f16992d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(c1422a.toString());
                c1422a.v(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f16997i.get());
        synchronized (this.f16989a) {
            try {
                int size3 = this.f16989a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size3; i12++) {
                        n nVar = this.f16989a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(nVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f17010v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f17011w);
        if (this.f17012x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f17012x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f17009u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f16979I);
        printWriter.print(" mStopped=");
        printWriter.print(this.f16980J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f16981K);
        if (this.f16978H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f16978H);
        }
    }

    void V0(androidx.fragment.app.i iVar, Intent intent, int i10, Bundle bundle) {
        if (this.f16974D == null) {
            this.f17010v.x(iVar, intent, i10, bundle);
            return;
        }
        this.f16977G.addLast(new l(iVar.f16912y, i10));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f16974D.a(intent);
    }

    void W0(int i10, boolean z10) {
        androidx.fragment.app.n<?> nVar;
        if (this.f17010v == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f17009u) {
            this.f17009u = i10;
            this.f16991c.t();
            t1();
            if (this.f16978H && (nVar = this.f17010v) != null && this.f17009u == 7) {
                nVar.z();
                this.f16978H = false;
            }
        }
    }

    void X(n nVar, boolean z10) {
        if (!z10) {
            if (this.f17010v == null) {
                if (!this.f16981K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            p();
        }
        synchronized (this.f16989a) {
            try {
                if (this.f17010v == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f16989a.add(nVar);
                    n1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void X0() {
        if (this.f17010v == null) {
            return;
        }
        this.f16979I = false;
        this.f16980J = false;
        this.f16986P.p(false);
        for (androidx.fragment.app.i iVar : this.f16991c.o()) {
            if (iVar != null) {
                iVar.E0();
            }
        }
    }

    void Y0(FragmentContainerView fragmentContainerView) {
        View view;
        for (v vVar : this.f16991c.k()) {
            androidx.fragment.app.i iVarK = vVar.k();
            if (iVarK.f16877R == fragmentContainerView.getId() && (view = iVarK.f16887b0) != null && view.getParent() == null) {
                iVarK.f16886a0 = fragmentContainerView;
                vVar.b();
            }
        }
    }

    boolean Z(boolean z10) {
        Y(z10);
        boolean z11 = false;
        while (o0(this.f16983M, this.f16984N)) {
            z11 = true;
            this.f16990b = true;
            try {
                h1(this.f16983M, this.f16984N);
                q();
            } catch (Throwable th) {
                q();
                throw th;
            }
        }
        v1();
        U();
        this.f16991c.b();
        return z11;
    }

    void Z0(v vVar) {
        androidx.fragment.app.i iVarK = vVar.k();
        if (iVarK.f16888c0) {
            if (this.f16990b) {
                this.f16982L = true;
            } else {
                iVarK.f16888c0 = false;
                vVar.m();
            }
        }
    }

    void a0(n nVar, boolean z10) {
        if (z10 && (this.f17010v == null || this.f16981K)) {
            return;
        }
        Y(z10);
        if (nVar.a(this.f16983M, this.f16984N)) {
            this.f16990b = true;
            try {
                h1(this.f16983M, this.f16984N);
                q();
            } catch (Throwable th) {
                q();
                throw th;
            }
        }
        v1();
        U();
        this.f16991c.b();
    }

    void a1(int i10, int i11, boolean z10) {
        if (i10 >= 0) {
            X(new o(null, i10, i11), z10);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    public boolean b1() {
        return d1(null, -1, 0);
    }

    public boolean c1(int i10, int i11) {
        if (i10 >= 0) {
            return d1(null, i10, i11);
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    public boolean d0() {
        boolean Z10 = Z(true);
        m0();
        return Z10;
    }

    androidx.fragment.app.i e0(String str) {
        return this.f16991c.f(str);
    }

    boolean e1(ArrayList<C1422a> arrayList, ArrayList<Boolean> arrayList2, String str, int i10, int i11) {
        int iF0 = f0(str, i10, (i11 & 1) != 0);
        if (iF0 < 0) {
            return false;
        }
        for (int size = this.f16992d.size() - 1; size >= iF0; size--) {
            arrayList.add(this.f16992d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public void f1(k kVar, boolean z10) {
        this.f17002n.o(kVar, z10);
    }

    void g(C1422a c1422a) {
        if (this.f16992d == null) {
            this.f16992d = new ArrayList<>();
        }
        this.f16992d.add(c1422a);
    }

    void g1(androidx.fragment.app.i iVar) {
        if (I0(2)) {
            Log.v("FragmentManager", "remove: " + iVar + " nesting=" + iVar.f16871L);
        }
        boolean zV0 = iVar.v0();
        if (iVar.f16880U && zV0) {
            return;
        }
        this.f16991c.u(iVar);
        if (J0(iVar)) {
            this.f16978H = true;
        }
        iVar.f16865F = true;
        r1(iVar);
    }

    v h(androidx.fragment.app.i iVar) {
        String str = iVar.f16896k0;
        if (str != null) {
            R0.c.f(iVar, str);
        }
        if (I0(2)) {
            Log.v("FragmentManager", "add: " + iVar);
        }
        v vVarU = u(iVar);
        iVar.f16872M = this;
        this.f16991c.r(vVarU);
        if (!iVar.f16880U) {
            this.f16991c.a(iVar);
            iVar.f16865F = false;
            if (iVar.f16887b0 == null) {
                iVar.f16893h0 = false;
            }
            if (J0(iVar)) {
                this.f16978H = true;
            }
        }
        return vVarU;
    }

    public androidx.fragment.app.i h0(int i10) {
        return this.f16991c.g(i10);
    }

    public void i(Q0.q qVar) {
        this.f17003o.add(qVar);
    }

    public androidx.fragment.app.i i0(String str) {
        return this.f16991c.h(str);
    }

    void i1(androidx.fragment.app.i iVar) {
        this.f16986P.o(iVar);
    }

    void j(androidx.fragment.app.i iVar) {
        this.f16986P.e(iVar);
    }

    androidx.fragment.app.i j0(String str) {
        return this.f16991c.i(str);
    }

    int k() {
        return this.f16997i.getAndIncrement();
    }

    void k1(Parcelable parcelable) {
        v vVar;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f17010v.l().getClassLoader());
                this.f16999k.put(str.substring(7), bundle2);
            }
        }
        HashMap<String, Bundle> map = new HashMap<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f17010v.l().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f16991c.x(map);
        s sVar = (s) bundle3.getParcelable("state");
        if (sVar == null) {
            return;
        }
        this.f16991c.v();
        Iterator<String> it = sVar.f17032q.iterator();
        while (it.hasNext()) {
            Bundle bundleB = this.f16991c.B(it.next(), null);
            if (bundleB != null) {
                androidx.fragment.app.i iVarI = this.f16986P.i(((u) bundleB.getParcelable("state")).f17055u);
                if (iVarI != null) {
                    if (I0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + iVarI);
                    }
                    vVar = new v(this.f17002n, this.f16991c, iVarI, bundleB);
                } else {
                    vVar = new v(this.f17002n, this.f16991c, this.f17010v.l().getClassLoader(), t0(), bundleB);
                }
                androidx.fragment.app.i iVarK = vVar.k();
                iVarK.f16907u = bundleB;
                iVarK.f16872M = this;
                if (I0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + iVarK.f16912y + "): " + iVarK);
                }
                vVar.o(this.f17010v.l().getClassLoader());
                this.f16991c.r(vVar);
                vVar.s(this.f17009u);
            }
        }
        for (androidx.fragment.app.i iVar : this.f16986P.l()) {
            if (!this.f16991c.c(iVar.f16912y)) {
                if (I0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + iVar + " that was not found in the set of active Fragments " + sVar.f17032q);
                }
                this.f16986P.o(iVar);
                iVar.f16872M = this;
                v vVar2 = new v(this.f17002n, this.f16991c, iVar);
                vVar2.s(1);
                vVar2.m();
                iVar.f16865F = true;
                vVar2.m();
            }
        }
        this.f16991c.w(sVar.f17033u);
        if (sVar.f17034v != null) {
            this.f16992d = new ArrayList<>(sVar.f17034v.length);
            int i10 = 0;
            while (true) {
                C1423b[] c1423bArr = sVar.f17034v;
                if (i10 >= c1423bArr.length) {
                    break;
                }
                C1422a c1422aB = c1423bArr[i10].b(this);
                if (I0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i10 + " (index " + c1422aB.f16792v + "): " + c1422aB);
                    PrintWriter printWriter = new PrintWriter(new C("FragmentManager"));
                    c1422aB.w("  ", printWriter, false);
                    printWriter.close();
                }
                this.f16992d.add(c1422aB);
                i10++;
            }
        } else {
            this.f16992d = null;
        }
        this.f16997i.set(sVar.f17035w);
        String str3 = sVar.f17036x;
        if (str3 != null) {
            androidx.fragment.app.i iVarE0 = e0(str3);
            this.f17013y = iVarE0;
            K(iVarE0);
        }
        ArrayList<String> arrayList = sVar.f17037y;
        if (arrayList != null) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                this.f16998j.put(arrayList.get(i11), sVar.f17038z.get(i11));
            }
        }
        this.f16977G = new ArrayDeque<>(sVar.f17031A);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SyntheticAccessor"})
    void l(androidx.fragment.app.n<?> nVar, Q0.k kVar, androidx.fragment.app.i iVar) {
        String str;
        InterfaceC1444n interfaceC1444n;
        if (this.f17010v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f17010v = nVar;
        this.f17011w = kVar;
        this.f17012x = iVar;
        if (iVar != null) {
            i(new g(iVar));
        } else if (nVar instanceof Q0.q) {
            i((Q0.q) nVar);
        }
        if (this.f17012x != null) {
            v1();
        }
        if (nVar instanceof I) {
            I i10 = (I) nVar;
            p002a.G gT = i10.getOnBackPressedDispatcher();
            this.f16995g = gT;
            if (iVar != null) {
                interfaceC1444n = i10;
                interfaceC1444n = iVar;
            }
            interfaceC1444n = i10;
            gT.h(interfaceC1444n, this.f16996h);
        }
        if (iVar != null) {
            this.f16986P = iVar.f16872M.q0(iVar);
        } else if (nVar instanceof T) {
            this.f16986P = t.k(((T) nVar).o());
        } else {
            this.f16986P = new t(false);
        }
        this.f16986P.p(P0());
        this.f16991c.A(this.f16986P);
        Object obj = this.f17010v;
        if ((obj instanceof p342w2.f) && iVar == null) {
            p342w2.d dVarA = ((p342w2.f) obj).A();
            dVarA.h("android:support:fragments", new w2.d.c() { // from class: Q0.p
                @Override // w2.d.c
                public final Bundle a() {
                    return this.f7485a.Q0();
                }
            });
            Bundle bundleB = dVarA.b("android:support:fragments");
            if (bundleB != null) {
                k1(bundleB);
            }
        }
        Object obj2 = this.f17010v;
        if (obj2 instanceof p035c.e) {
            p035c.d dVarM = ((p035c.e) obj2).getActivityResultRegistry();
            if (iVar != null) {
                str = iVar.f16912y + ":";
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.f16974D = dVarM.k(str2 + "StartActivityForResult", new p051d.h(), new h());
            this.f16975E = dVarM.k(str2 + "StartIntentSenderForResult", new j(), new i());
            this.f16976F = dVarM.k(str2 + "RequestPermissions", new p051d.g(), new a());
        }
        Object obj3 = this.f17010v;
        if (obj3 instanceof androidx.core.content.d) {
            ((androidx.core.content.d) obj3).c(this.f17004p);
        }
        Object obj4 = this.f17010v;
        if (obj4 instanceof androidx.core.content.e) {
            ((androidx.core.content.e) obj4).g(this.f17005q);
        }
        Object obj5 = this.f17010v;
        if (obj5 instanceof androidx.core.app.r) {
            ((androidx.core.app.r) obj5).f(this.f17006r);
        }
        Object obj6 = this.f17010v;
        if (obj6 instanceof androidx.core.app.s) {
            ((androidx.core.app.s) obj6).i(this.f17007s);
        }
        Object obj7 = this.f17010v;
        if ((obj7 instanceof androidx.core.view.B) && iVar == null) {
            ((androidx.core.view.B) obj7).w(this.f17008t);
        }
    }

    void m(androidx.fragment.app.i iVar) {
        if (I0(2)) {
            Log.v("FragmentManager", "attach: " + iVar);
        }
        if (iVar.f16880U) {
            iVar.f16880U = false;
            if (iVar.f16864E) {
                return;
            }
            this.f16991c.a(iVar);
            if (I0(2)) {
                Log.v("FragmentManager", "add from attach: " + iVar);
            }
            if (J0(iVar)) {
                this.f16978H = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public Bundle Q0() {
        C1423b[] c1423bArr;
        int size;
        Bundle bundle = new Bundle();
        m0();
        W();
        Z(true);
        this.f16979I = true;
        this.f16986P.p(true);
        ArrayList<String> arrayListY = this.f16991c.y();
        HashMap<String, Bundle> mapM = this.f16991c.m();
        if (!mapM.isEmpty()) {
            ArrayList<String> arrayListZ = this.f16991c.z();
            ArrayList<C1422a> arrayList = this.f16992d;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                c1423bArr = null;
            } else {
                c1423bArr = new C1423b[size];
                for (int i10 = 0; i10 < size; i10++) {
                    c1423bArr[i10] = new C1423b(this.f16992d.get(i10));
                    if (I0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i10 + ": " + this.f16992d.get(i10));
                    }
                }
            }
            s sVar = new s();
            sVar.f17032q = arrayListY;
            sVar.f17033u = arrayListZ;
            sVar.f17034v = c1423bArr;
            sVar.f17035w = this.f16997i.get();
            androidx.fragment.app.i iVar = this.f17013y;
            if (iVar != null) {
                sVar.f17036x = iVar.f16912y;
            }
            sVar.f17037y.addAll(this.f16998j.keySet());
            sVar.f17038z.addAll(this.f16998j.values());
            sVar.f17031A = new ArrayList<>(this.f16977G);
            bundle.putParcelable("state", sVar);
            for (String str : this.f16999k.keySet()) {
                bundle.putBundle("result_" + str, this.f16999k.get(str));
            }
            for (String str2 : mapM.keySet()) {
                bundle.putBundle("fragment_" + str2, mapM.get(str2));
            }
        } else if (I0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
        }
        return bundle;
    }

    public x n() {
        return new C1422a(this);
    }

    void n1() {
        synchronized (this.f16989a) {
            try {
                if (this.f16989a.size() == 1) {
                    this.f17010v.n().removeCallbacks(this.f16988R);
                    this.f17010v.n().post(this.f16988R);
                    v1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean o() {
        boolean zJ0 = false;
        for (androidx.fragment.app.i iVar : this.f16991c.l()) {
            if (iVar != null) {
                zJ0 = J0(iVar);
            }
            if (zJ0) {
                return true;
            }
        }
        return false;
    }

    void o1(androidx.fragment.app.i iVar, boolean z10) {
        ViewGroup viewGroupS0 = s0(iVar);
        if (viewGroupS0 == null || !(viewGroupS0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupS0).setDrawDisappearingViewsLast(!z10);
    }

    public int p0() {
        ArrayList<C1422a> arrayList = this.f16992d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    void p1(androidx.fragment.app.i iVar, AbstractC1440j.b bVar) {
        if (iVar.equals(e0(iVar.f16912y)) && (iVar.f16873N == null || iVar.f16872M == this)) {
            iVar.f16897l0 = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + iVar + " is not an active fragment of FragmentManager " + this);
    }

    void q1(androidx.fragment.app.i iVar) {
        if (iVar == null || (iVar.equals(e0(iVar.f16912y)) && (iVar.f16873N == null || iVar.f16872M == this))) {
            androidx.fragment.app.i iVar2 = this.f17013y;
            this.f17013y = iVar;
            K(iVar2);
            K(this.f17013y);
            return;
        }
        throw new IllegalArgumentException("Fragment " + iVar + " is not an active fragment of FragmentManager " + this);
    }

    Q0.k r0() {
        return this.f17011w;
    }

    void s1(androidx.fragment.app.i iVar) {
        if (I0(2)) {
            Log.v("FragmentManager", "show: " + iVar);
        }
        if (iVar.f16879T) {
            iVar.f16879T = false;
            iVar.f16893h0 = !iVar.f16893h0;
        }
    }

    public androidx.fragment.app.m t0() {
        androidx.fragment.app.m mVar = this.f17014z;
        if (mVar != null) {
            return mVar;
        }
        androidx.fragment.app.i iVar = this.f17012x;
        return iVar != null ? iVar.f16872M.t0() : this.f16971A;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        androidx.fragment.app.i iVar = this.f17012x;
        if (iVar != null) {
            sb2.append(iVar.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f17012x)));
            sb2.append("}");
        } else {
            androidx.fragment.app.n<?> nVar = this.f17010v;
            if (nVar != null) {
                sb2.append(nVar.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f17010v)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    v u(androidx.fragment.app.i iVar) {
        v vVarN = this.f16991c.n(iVar.f16912y);
        if (vVarN != null) {
            return vVarN;
        }
        v vVar = new v(this.f17002n, this.f16991c, iVar);
        vVar.o(this.f17010v.l().getClassLoader());
        vVar.s(this.f17009u);
        return vVar;
    }

    public List<androidx.fragment.app.i> u0() {
        return this.f16991c.o();
    }

    void v(androidx.fragment.app.i iVar) {
        if (I0(2)) {
            Log.v("FragmentManager", "detach: " + iVar);
        }
        if (iVar.f16880U) {
            return;
        }
        iVar.f16880U = true;
        if (iVar.f16864E) {
            if (I0(2)) {
                Log.v("FragmentManager", "remove from detach: " + iVar);
            }
            this.f16991c.u(iVar);
            if (J0(iVar)) {
                this.f16978H = true;
            }
            r1(iVar);
        }
    }

    public androidx.fragment.app.n<?> v0() {
        return this.f17010v;
    }

    void w() {
        this.f16979I = false;
        this.f16980J = false;
        this.f16986P.p(false);
        R(4);
    }

    LayoutInflater.Factory2 w0() {
        return this.f16994f;
    }

    void x() {
        this.f16979I = false;
        this.f16980J = false;
        this.f16986P.p(false);
        R(0);
    }

    p x0() {
        return this.f17002n;
    }

    void y(Configuration configuration, boolean z10) {
        if (z10 && (this.f17010v instanceof androidx.core.content.d)) {
            u1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (androidx.fragment.app.i iVar : this.f16991c.o()) {
            if (iVar != null) {
                iVar.o1(configuration);
                if (z10) {
                    iVar.f16874O.y(configuration, true);
                }
            }
        }
    }

    androidx.fragment.app.i y0() {
        return this.f17012x;
    }

    boolean z(MenuItem menuItem) {
        if (this.f17009u < 1) {
            return false;
        }
        for (androidx.fragment.app.i iVar : this.f16991c.o()) {
            if (iVar != null && iVar.p1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public androidx.fragment.app.i z0() {
        return this.f17013y;
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    @SuppressLint({"BanParcelableUsage"})
    static class l implements Parcelable {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        String f17025q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f17026u;

        /* JADX INFO: compiled from: FragmentManager.java */
        class a implements Parcelable.Creator<l> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l createFromParcel(Parcel parcel) {
                return new l(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public l[] newArray(int i10) {
                return new l[i10];
            }
        }

        l(String str, int i10) {
            this.f17025q = str;
            this.f17026u = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f17025q);
            parcel.writeInt(this.f17026u);
        }

        l(Parcel parcel) {
            this.f17025q = parcel.readString();
            this.f17026u = parcel.readInt();
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public static abstract class k {
        public void onFragmentDestroyed(q qVar, androidx.fragment.app.i iVar) {
        }

        public void onFragmentDetached(q qVar, androidx.fragment.app.i iVar) {
        }

        public void onFragmentPaused(q qVar, androidx.fragment.app.i iVar) {
        }

        public void onFragmentResumed(q qVar, androidx.fragment.app.i iVar) {
        }

        public void onFragmentStarted(q qVar, androidx.fragment.app.i iVar) {
        }

        public void onFragmentStopped(q qVar, androidx.fragment.app.i iVar) {
        }

        public void onFragmentViewDestroyed(q qVar, androidx.fragment.app.i iVar) {
        }

        @Deprecated
        public void onFragmentActivityCreated(q qVar, androidx.fragment.app.i iVar, Bundle bundle) {
        }

        public void onFragmentAttached(q qVar, androidx.fragment.app.i iVar, Context context) {
        }

        public void onFragmentCreated(q qVar, androidx.fragment.app.i iVar, Bundle bundle) {
        }

        public void onFragmentPreAttached(q qVar, androidx.fragment.app.i iVar, Context context) {
        }

        public void onFragmentPreCreated(q qVar, androidx.fragment.app.i iVar, Bundle bundle) {
        }

        public void onFragmentSaveInstanceState(q qVar, androidx.fragment.app.i iVar, Bundle bundle) {
        }

        public void onFragmentViewCreated(q qVar, androidx.fragment.app.i iVar, View view, Bundle bundle) {
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public interface m {
        void c();

        default void a(androidx.fragment.app.i iVar, boolean z10) {
        }

        default void b(androidx.fragment.app.i iVar, boolean z10) {
        }
    }
}
