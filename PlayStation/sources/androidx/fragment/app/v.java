package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.C1382f0;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.T;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.dylanvann.fastimage.FastImageErrorConstants;

/* JADX INFO: compiled from: FragmentStateManager.java */
/* JADX INFO: loaded from: classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f17061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f17062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f17063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17064d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17065e = -1;

    /* JADX INFO: compiled from: FragmentStateManager.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17068a;

        static {
            int[] iArr = new int[AbstractC1440j.b.values().length];
            f17068a = iArr;
            try {
                iArr[AbstractC1440j.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17068a[AbstractC1440j.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17068a[AbstractC1440j.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17068a[AbstractC1440j.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    v(p pVar, w wVar, i iVar) {
        this.f17061a = pVar;
        this.f17062b = wVar;
        this.f17063c = iVar;
    }

    private boolean l(View view) {
        if (view == this.f17063c.f16887b0) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f17063c.f16887b0) {
                return true;
            }
        }
        return false;
    }

    void a() {
        if (q.I0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f17063c);
        }
        Bundle bundle = this.f17063c.f16907u;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f17063c.m1(bundle2);
        this.f17061a.a(this.f17063c, bundle2, false);
    }

    void b() {
        i iVarL0 = q.l0(this.f17063c.f16886a0);
        i iVarT = this.f17063c.T();
        if (iVarL0 != null && !iVarL0.equals(iVarT)) {
            i iVar = this.f17063c;
            R0.c.n(iVar, iVarL0, iVar.f16877R);
        }
        int iJ = this.f17062b.j(this.f17063c);
        i iVar2 = this.f17063c;
        iVar2.f16886a0.addView(iVar2.f16887b0, iJ);
    }

    void c() {
        if (q.I0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f17063c);
        }
        i iVar = this.f17063c;
        i iVar2 = iVar.f16860A;
        v vVarN = null;
        if (iVar2 != null) {
            v vVarN2 = this.f17062b.n(iVar2.f16912y);
            if (vVarN2 == null) {
                throw new IllegalStateException("Fragment " + this.f17063c + " declared target fragment " + this.f17063c.f16860A + " that does not belong to this FragmentManager!");
            }
            i iVar3 = this.f17063c;
            iVar3.f16861B = iVar3.f16860A.f16912y;
            iVar3.f16860A = null;
            vVarN = vVarN2;
        } else {
            String str = iVar.f16861B;
            if (str != null && (vVarN = this.f17062b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f17063c + " declared target fragment " + this.f17063c.f16861B + " that does not belong to this FragmentManager!");
            }
        }
        if (vVarN != null) {
            vVarN.m();
        }
        i iVar4 = this.f17063c;
        iVar4.f16873N = iVar4.f16872M.v0();
        i iVar5 = this.f17063c;
        iVar5.f16875P = iVar5.f16872M.y0();
        this.f17061a.g(this.f17063c, false);
        this.f17063c.n1();
        this.f17061a.b(this.f17063c, false);
    }

    int d() {
        i iVar = this.f17063c;
        if (iVar.f16872M == null) {
            return iVar.f16902q;
        }
        int iMin = this.f17065e;
        int i10 = b.f17068a[iVar.f16897l0.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        i iVar2 = this.f17063c;
        if (iVar2.f16867H) {
            if (iVar2.f16868I) {
                iMin = Math.max(this.f17065e, 2);
                View view = this.f17063c.f16887b0;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f17065e < 4 ? Math.min(iMin, iVar2.f16902q) : Math.min(iMin, 1);
            }
        }
        if (!this.f17063c.f16864E) {
            iMin = Math.min(iMin, 1);
        }
        i iVar3 = this.f17063c;
        ViewGroup viewGroup = iVar3.f16886a0;
        F.c.a aVarP = viewGroup != null ? F.r(viewGroup, iVar3.U()).p(this) : null;
        if (aVarP == F.c.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarP == F.c.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            i iVar4 = this.f17063c;
            if (iVar4.f16865F) {
                iMin = iVar4.v0() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        i iVar5 = this.f17063c;
        if (iVar5.f16888c0 && iVar5.f16902q < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (q.I0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f17063c);
        }
        return iMin;
    }

    void e() {
        if (q.I0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f17063c);
        }
        Bundle bundle = this.f17063c.f16907u;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        i iVar = this.f17063c;
        if (iVar.f16895j0) {
            iVar.f16902q = 1;
            iVar.R1();
        } else {
            this.f17061a.h(iVar, bundle2, false);
            this.f17063c.q1(bundle2);
            this.f17061a.c(this.f17063c, bundle2, false);
        }
    }

    void f() {
        String resourceName;
        if (this.f17063c.f16867H) {
            return;
        }
        if (q.I0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f17063c);
        }
        Bundle bundle = this.f17063c.f16907u;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterW1 = this.f17063c.w1(bundle2);
        i iVar = this.f17063c;
        ViewGroup viewGroup2 = iVar.f16886a0;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = iVar.f16877R;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f17063c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) iVar.f16872M.r0().h(this.f17063c.f16877R);
                if (viewGroup == null) {
                    i iVar2 = this.f17063c;
                    if (!iVar2.f16869J) {
                        try {
                            resourceName = iVar2.a0().getResourceName(this.f17063c.f16877R);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f17063c.f16877R) + " (" + resourceName + ") for fragment " + this.f17063c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    R0.c.m(this.f17063c, viewGroup);
                }
            }
        }
        i iVar3 = this.f17063c;
        iVar3.f16886a0 = viewGroup;
        iVar3.s1(layoutInflaterW1, viewGroup, bundle2);
        if (this.f17063c.f16887b0 != null) {
            if (q.I0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f17063c);
            }
            this.f17063c.f16887b0.setSaveFromParentEnabled(false);
            i iVar4 = this.f17063c;
            iVar4.f16887b0.setTag(P0.b.f6898a, iVar4);
            if (viewGroup != null) {
                b();
            }
            i iVar5 = this.f17063c;
            if (iVar5.f16879T) {
                iVar5.f16887b0.setVisibility(8);
            }
            if (C1382f0.Q(this.f17063c.f16887b0)) {
                C1382f0.k0(this.f17063c.f16887b0);
            } else {
                View view = this.f17063c.f16887b0;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f17063c.J1();
            p pVar = this.f17061a;
            i iVar6 = this.f17063c;
            pVar.m(iVar6, iVar6.f16887b0, bundle2, false);
            int visibility = this.f17063c.f16887b0.getVisibility();
            this.f17063c.b2(this.f17063c.f16887b0.getAlpha());
            i iVar7 = this.f17063c;
            if (iVar7.f16886a0 != null && visibility == 0) {
                View viewFindFocus = iVar7.f16887b0.findFocus();
                if (viewFindFocus != null) {
                    this.f17063c.W1(viewFindFocus);
                    if (q.I0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f17063c);
                    }
                }
                this.f17063c.f16887b0.setAlpha(0.0f);
            }
        }
        this.f17063c.f16902q = 2;
    }

    void g() {
        i iVarF;
        if (q.I0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f17063c);
        }
        i iVar = this.f17063c;
        boolean zIsChangingConfigurations = true;
        boolean z10 = iVar.f16865F && !iVar.v0();
        if (z10) {
            i iVar2 = this.f17063c;
            if (!iVar2.f16866G) {
                this.f17062b.B(iVar2.f16912y, null);
            }
        }
        if (!z10 && !this.f17062b.p().q(this.f17063c)) {
            String str = this.f17063c.f16861B;
            if (str != null && (iVarF = this.f17062b.f(str)) != null && iVarF.f16881V) {
                this.f17063c.f16860A = iVarF;
            }
            this.f17063c.f16902q = 0;
            return;
        }
        n<?> nVar = this.f17063c.f16873N;
        if (nVar instanceof T) {
            zIsChangingConfigurations = this.f17062b.p().n();
        } else if (nVar.l() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) nVar.l()).isChangingConfigurations();
        }
        if ((z10 && !this.f17063c.f16866G) || zIsChangingConfigurations) {
            this.f17062b.p().f(this.f17063c);
        }
        this.f17063c.t1();
        this.f17061a.d(this.f17063c, false);
        for (v vVar : this.f17062b.k()) {
            if (vVar != null) {
                i iVarK = vVar.k();
                if (this.f17063c.f16912y.equals(iVarK.f16861B)) {
                    iVarK.f16860A = this.f17063c;
                    iVarK.f16861B = null;
                }
            }
        }
        i iVar3 = this.f17063c;
        String str2 = iVar3.f16861B;
        if (str2 != null) {
            iVar3.f16860A = this.f17062b.f(str2);
        }
        this.f17062b.s(this);
    }

    void h() {
        View view;
        if (q.I0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f17063c);
        }
        i iVar = this.f17063c;
        ViewGroup viewGroup = iVar.f16886a0;
        if (viewGroup != null && (view = iVar.f16887b0) != null) {
            viewGroup.removeView(view);
        }
        this.f17063c.u1();
        this.f17061a.n(this.f17063c, false);
        i iVar2 = this.f17063c;
        iVar2.f16886a0 = null;
        iVar2.f16887b0 = null;
        iVar2.f16899n0 = null;
        iVar2.f16900o0.o(null);
        this.f17063c.f16868I = false;
    }

    void i() {
        if (q.I0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f17063c);
        }
        this.f17063c.v1();
        this.f17061a.e(this.f17063c, false);
        i iVar = this.f17063c;
        iVar.f16902q = -1;
        iVar.f16873N = null;
        iVar.f16875P = null;
        iVar.f16872M = null;
        if ((!iVar.f16865F || iVar.v0()) && !this.f17062b.p().q(this.f17063c)) {
            return;
        }
        if (q.I0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f17063c);
        }
        this.f17063c.q0();
    }

    void j() {
        i iVar = this.f17063c;
        if (iVar.f16867H && iVar.f16868I && !iVar.f16870K) {
            if (q.I0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f17063c);
            }
            Bundle bundle = this.f17063c.f16907u;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            i iVar2 = this.f17063c;
            iVar2.s1(iVar2.w1(bundle2), null, bundle2);
            View view = this.f17063c.f16887b0;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                i iVar3 = this.f17063c;
                iVar3.f16887b0.setTag(P0.b.f6898a, iVar3);
                i iVar4 = this.f17063c;
                if (iVar4.f16879T) {
                    iVar4.f16887b0.setVisibility(8);
                }
                this.f17063c.J1();
                p pVar = this.f17061a;
                i iVar5 = this.f17063c;
                pVar.m(iVar5, iVar5.f16887b0, bundle2, false);
                this.f17063c.f16902q = 2;
            }
        }
    }

    i k() {
        return this.f17063c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f17064d) {
            if (q.I0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f17064d = true;
            boolean z10 = false;
            while (true) {
                int iD = d();
                i iVar = this.f17063c;
                int i10 = iVar.f16902q;
                if (iD == i10) {
                    if (!z10 && i10 == -1 && iVar.f16865F && !iVar.v0() && !this.f17063c.f16866G) {
                        if (q.I0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f17063c);
                        }
                        this.f17062b.p().f(this.f17063c);
                        this.f17062b.s(this);
                        if (q.I0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f17063c);
                        }
                        this.f17063c.q0();
                    }
                    i iVar2 = this.f17063c;
                    if (iVar2.f16893h0) {
                        if (iVar2.f16887b0 != null && (viewGroup = iVar2.f16886a0) != null) {
                            F fR = F.r(viewGroup, iVar2.U());
                            if (this.f17063c.f16879T) {
                                fR.g(this);
                            } else {
                                fR.i(this);
                            }
                        }
                        i iVar3 = this.f17063c;
                        q qVar = iVar3.f16872M;
                        if (qVar != null) {
                            qVar.G0(iVar3);
                        }
                        i iVar4 = this.f17063c;
                        iVar4.f16893h0 = false;
                        iVar4.V0(iVar4.f16879T);
                        this.f17063c.f16874O.H();
                    }
                    return;
                }
                if (iD <= i10) {
                    switch (i10 - 1) {
                        case FastImageErrorConstants.FAST_IMAGE_VIEW_MODULE_ERROR /* -1 */:
                            i();
                            break;
                        case 0:
                            if (iVar.f16866G && this.f17062b.q(iVar.f16912y) == null) {
                                this.f17062b.B(this.f17063c.f16912y, q());
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f17063c.f16902q = 1;
                            break;
                        case 2:
                            iVar.f16868I = false;
                            iVar.f16902q = 2;
                            break;
                        case 3:
                            if (q.I0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f17063c);
                            }
                            i iVar5 = this.f17063c;
                            if (iVar5.f16866G) {
                                this.f17062b.B(iVar5.f16912y, q());
                            } else if (iVar5.f16887b0 != null && iVar5.f16909v == null) {
                                r();
                            }
                            i iVar6 = this.f17063c;
                            if (iVar6.f16887b0 != null && (viewGroup2 = iVar6.f16886a0) != null) {
                                F.r(viewGroup2, iVar6.U()).h(this);
                            }
                            this.f17063c.f16902q = 3;
                            break;
                        case 4:
                            u();
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                            iVar.f16902q = 5;
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                            n();
                            break;
                    }
                } else {
                    switch (i10 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (iVar.f16887b0 != null && (viewGroup3 = iVar.f16886a0) != null) {
                                F.r(viewGroup3, iVar.U()).f(F.c.b.e(this.f17063c.f16887b0.getVisibility()), this);
                            }
                            this.f17063c.f16902q = 4;
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                            t();
                            break;
                        case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                            iVar.f16902q = 6;
                            break;
                        case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                            p();
                            break;
                    }
                }
                z10 = true;
            }
        } finally {
            this.f17064d = false;
        }
    }

    void n() {
        if (q.I0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f17063c);
        }
        this.f17063c.B1();
        this.f17061a.f(this.f17063c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f17063c.f16907u;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f17063c.f16907u.getBundle("savedInstanceState") == null) {
            this.f17063c.f16907u.putBundle("savedInstanceState", new Bundle());
        }
        i iVar = this.f17063c;
        iVar.f16909v = iVar.f16907u.getSparseParcelableArray("viewState");
        i iVar2 = this.f17063c;
        iVar2.f16910w = iVar2.f16907u.getBundle("viewRegistryState");
        u uVar = (u) this.f17063c.f16907u.getParcelable("state");
        if (uVar != null) {
            i iVar3 = this.f17063c;
            iVar3.f16861B = uVar.f17051E;
            iVar3.f16862C = uVar.f17052F;
            Boolean bool = iVar3.f16911x;
            if (bool != null) {
                iVar3.f16889d0 = bool.booleanValue();
                this.f17063c.f16911x = null;
            } else {
                iVar3.f16889d0 = uVar.f17053G;
            }
        }
        i iVar4 = this.f17063c;
        if (iVar4.f16889d0) {
            return;
        }
        iVar4.f16888c0 = true;
    }

    void p() {
        if (q.I0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f17063c);
        }
        View viewM = this.f17063c.M();
        if (viewM != null && l(viewM)) {
            boolean zRequestFocus = viewM.requestFocus();
            if (q.I0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("requestFocus: Restoring focused view ");
                sb2.append(viewM);
                sb2.append(" ");
                sb2.append(zRequestFocus ? "succeeded" : "failed");
                sb2.append(" on Fragment ");
                sb2.append(this.f17063c);
                sb2.append(" resulting in focused view ");
                sb2.append(this.f17063c.f16887b0.findFocus());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        this.f17063c.W1(null);
        this.f17063c.F1();
        this.f17061a.i(this.f17063c, false);
        this.f17062b.B(this.f17063c.f16912y, null);
        i iVar = this.f17063c;
        iVar.f16907u = null;
        iVar.f16909v = null;
        iVar.f16910w = null;
    }

    Bundle q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        i iVar = this.f17063c;
        if (iVar.f16902q == -1 && (bundle = iVar.f16907u) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new u(this.f17063c));
        if (this.f17063c.f16902q > -1) {
            Bundle bundle3 = new Bundle();
            this.f17063c.G1(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f17061a.j(this.f17063c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f17063c.f16903q0.e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleQ0 = this.f17063c.f16874O.Q0();
            if (!bundleQ0.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleQ0);
            }
            if (this.f17063c.f16887b0 != null) {
                r();
            }
            SparseArray<Parcelable> sparseArray = this.f17063c.f16909v;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f17063c.f16910w;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f17063c.f16913z;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    void r() {
        if (this.f17063c.f16887b0 == null) {
            return;
        }
        if (q.I0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f17063c + " with view " + this.f17063c.f16887b0);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f17063c.f16887b0.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f17063c.f16909v = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f17063c.f16899n0.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f17063c.f16910w = bundle;
    }

    void s(int i10) {
        this.f17065e = i10;
    }

    void t() {
        if (q.I0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f17063c);
        }
        this.f17063c.H1();
        this.f17061a.k(this.f17063c, false);
    }

    void u() {
        if (q.I0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f17063c);
        }
        this.f17063c.I1();
        this.f17061a.l(this.f17063c, false);
    }

    v(p pVar, w wVar, ClassLoader classLoader, m mVar, Bundle bundle) {
        this.f17061a = pVar;
        this.f17062b = wVar;
        i iVarA = ((u) bundle.getParcelable("state")).a(mVar, classLoader);
        this.f17063c = iVarA;
        iVarA.f16907u = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        iVarA.V1(bundle2);
        if (q.I0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + iVarA);
        }
    }

    /* JADX INFO: compiled from: FragmentStateManager.java */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f17066q;

        a(View view) {
            this.f17066q = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f17066q.removeOnAttachStateChangeListener(this);
            C1382f0.k0(this.f17066q);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    v(p pVar, w wVar, i iVar, Bundle bundle) {
        this.f17061a = pVar;
        this.f17062b = wVar;
        this.f17063c = iVar;
        iVar.f16909v = null;
        iVar.f16910w = null;
        iVar.f16871L = 0;
        iVar.f16868I = false;
        iVar.f16864E = false;
        i iVar2 = iVar.f16860A;
        iVar.f16861B = iVar2 != null ? iVar2.f16912y : null;
        iVar.f16860A = null;
        iVar.f16907u = bundle;
        iVar.f16913z = bundle.getBundle("arguments");
    }
}
