package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.p018lifecycle.C1430V;
import androidx.p018lifecycle.InterfaceC1444n;

/* JADX INFO: renamed from: androidx.fragment.app.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC1429h extends i implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private boolean f16842F0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private Dialog f16844H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    private boolean f16845I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    private boolean f16846J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private boolean f16847K0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private Handler f16849w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private Runnable f16850x0 = new a();

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private DialogInterface.OnCancelListener f16851y0 = new b();

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private DialogInterface.OnDismissListener f16852z0 = new c();

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f16837A0 = 0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private int f16838B0 = 0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private boolean f16839C0 = true;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private boolean f16840D0 = true;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private int f16841E0 = -1;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private androidx.p018lifecycle.x<InterfaceC1444n> f16843G0 = new d();

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    private boolean f16848L0 = false;

    /* JADX INFO: renamed from: androidx.fragment.app.h$a */
    /* JADX INFO: compiled from: DialogFragment.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            DialogInterfaceOnCancelListenerC1429h.this.f16852z0.onDismiss(DialogInterfaceOnCancelListenerC1429h.this.f16844H0);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.h$b */
    /* JADX INFO: compiled from: DialogFragment.java */
    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC1429h.this.f16844H0 != null) {
                DialogInterfaceOnCancelListenerC1429h dialogInterfaceOnCancelListenerC1429h = DialogInterfaceOnCancelListenerC1429h.this;
                dialogInterfaceOnCancelListenerC1429h.onCancel(dialogInterfaceOnCancelListenerC1429h.f16844H0);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.h$c */
    /* JADX INFO: compiled from: DialogFragment.java */
    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC1429h.this.f16844H0 != null) {
                DialogInterfaceOnCancelListenerC1429h dialogInterfaceOnCancelListenerC1429h = DialogInterfaceOnCancelListenerC1429h.this;
                dialogInterfaceOnCancelListenerC1429h.onDismiss(dialogInterfaceOnCancelListenerC1429h.f16844H0);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.h$d */
    /* JADX INFO: compiled from: DialogFragment.java */
    class d implements androidx.p018lifecycle.x<InterfaceC1444n> {
        d() {
        }

        @Override // androidx.p018lifecycle.x
        @SuppressLint({"SyntheticAccessor"})
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(InterfaceC1444n interfaceC1444n) {
            if (interfaceC1444n == null || !DialogInterfaceOnCancelListenerC1429h.this.f16840D0) {
                return;
            }
            View viewQ1 = DialogInterfaceOnCancelListenerC1429h.this.Q1();
            if (viewQ1.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (DialogInterfaceOnCancelListenerC1429h.this.f16844H0 != null) {
                if (q.I0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + DialogInterfaceOnCancelListenerC1429h.this.f16844H0);
                }
                DialogInterfaceOnCancelListenerC1429h.this.f16844H0.setContentView(viewQ1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.h$e */
    /* JADX INFO: compiled from: DialogFragment.java */
    class e extends Q0.k {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Q0.k f16857q;

        e(Q0.k kVar) {
            this.f16857q = kVar;
        }

        @Override // Q0.k
        public View h(int i10) {
            return this.f16857q.j() ? this.f16857q.h(i10) : DialogInterfaceOnCancelListenerC1429h.this.s2(i10);
        }

        @Override // Q0.k
        public boolean j() {
            return this.f16857q.j() || DialogInterfaceOnCancelListenerC1429h.this.t2();
        }
    }

    private void o2(boolean z10, boolean z11, boolean z12) {
        if (this.f16846J0) {
            return;
        }
        this.f16846J0 = true;
        this.f16847K0 = false;
        Dialog dialog = this.f16844H0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f16844H0.dismiss();
            if (!z11) {
                if (Looper.myLooper() == this.f16849w0.getLooper()) {
                    onDismiss(this.f16844H0);
                } else {
                    this.f16849w0.post(this.f16850x0);
                }
            }
        }
        this.f16845I0 = true;
        if (this.f16841E0 >= 0) {
            if (z12) {
                U().c1(this.f16841E0, 1);
            } else {
                U().a1(this.f16841E0, 1, z10);
            }
            this.f16841E0 = -1;
            return;
        }
        x xVarN = U().n();
        xVarN.s(true);
        xVarN.m(this);
        if (z12) {
            xVarN.i();
        } else if (z10) {
            xVarN.h();
        } else {
            xVarN.g();
        }
    }

    private void u2(Bundle bundle) {
        if (this.f16840D0 && !this.f16848L0) {
            try {
                this.f16842F0 = true;
                Dialog dialogR2 = r2(bundle);
                this.f16844H0 = dialogR2;
                if (this.f16840D0) {
                    y2(dialogR2, this.f16837A0);
                    Context contextF = F();
                    if (contextF instanceof Activity) {
                        this.f16844H0.setOwnerActivity((Activity) contextF);
                    }
                    this.f16844H0.setCancelable(this.f16839C0);
                    this.f16844H0.setOnCancelListener(this.f16851y0);
                    this.f16844H0.setOnDismissListener(this.f16852z0);
                    this.f16848L0 = true;
                } else {
                    this.f16844H0 = null;
                }
            } finally {
                this.f16842F0 = false;
            }
        }
    }

    @Override // androidx.fragment.app.i
    @Deprecated
    public void F0(Bundle bundle) {
        super.F0(bundle);
    }

    @Override // androidx.fragment.app.i
    public void I0(Context context) {
        super.I0(context);
        o0().j(this.f16843G0);
        if (this.f16847K0) {
            return;
        }
        this.f16846J0 = false;
    }

    @Override // androidx.fragment.app.i
    public void L0(Bundle bundle) {
        super.L0(bundle);
        this.f16849w0 = new Handler();
        this.f16840D0 = this.f16877R == 0;
        if (bundle != null) {
            this.f16837A0 = bundle.getInt("android:style", 0);
            this.f16838B0 = bundle.getInt("android:theme", 0);
            this.f16839C0 = bundle.getBoolean("android:cancelable", true);
            this.f16840D0 = bundle.getBoolean("android:showsDialog", this.f16840D0);
            this.f16841E0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.i
    public void S0() {
        super.S0();
        Dialog dialog = this.f16844H0;
        if (dialog != null) {
            this.f16845I0 = true;
            dialog.setOnDismissListener(null);
            this.f16844H0.dismiss();
            if (!this.f16846J0) {
                onDismiss(this.f16844H0);
            }
            this.f16844H0 = null;
            this.f16848L0 = false;
        }
    }

    @Override // androidx.fragment.app.i
    public void T0() {
        super.T0();
        if (!this.f16847K0 && !this.f16846J0) {
            this.f16846J0 = true;
        }
        o0().n(this.f16843G0);
    }

    @Override // androidx.fragment.app.i
    public LayoutInflater U0(Bundle bundle) {
        LayoutInflater layoutInflaterU0 = super.U0(bundle);
        if (this.f16840D0 && !this.f16842F0) {
            u2(bundle);
            if (q.I0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f16844H0;
            return dialog != null ? layoutInflaterU0.cloneInContext(dialog.getContext()) : layoutInflaterU0;
        }
        if (q.I0(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (this.f16840D0) {
                Log.d("FragmentManager", "mCreatingDialog = true: " + str);
            } else {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
            }
        }
        return layoutInflaterU0;
    }

    @Override // androidx.fragment.app.i
    public void h1(Bundle bundle) {
        super.h1(bundle);
        Dialog dialog = this.f16844H0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i10 = this.f16837A0;
        if (i10 != 0) {
            bundle.putInt("android:style", i10);
        }
        int i11 = this.f16838B0;
        if (i11 != 0) {
            bundle.putInt("android:theme", i11);
        }
        boolean z10 = this.f16839C0;
        if (!z10) {
            bundle.putBoolean("android:cancelable", z10);
        }
        boolean z11 = this.f16840D0;
        if (!z11) {
            bundle.putBoolean("android:showsDialog", z11);
        }
        int i12 = this.f16841E0;
        if (i12 != -1) {
            bundle.putInt("android:backStackId", i12);
        }
    }

    @Override // androidx.fragment.app.i
    public void i1() {
        super.i1();
        Dialog dialog = this.f16844H0;
        if (dialog != null) {
            this.f16845I0 = false;
            dialog.show();
            View decorView = this.f16844H0.getWindow().getDecorView();
            androidx.p018lifecycle.View.a(decorView, this);
            C1430V.a(decorView, this);
            p342w2.g.a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.i
    public void j1() {
        super.j1();
        Dialog dialog = this.f16844H0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.i
    public void l1(Bundle bundle) {
        Bundle bundle2;
        super.l1(bundle);
        if (this.f16844H0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f16844H0.onRestoreInstanceState(bundle2);
    }

    public void n2() {
        o2(false, false, false);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f16845I0) {
            return;
        }
        if (q.I0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        o2(true, true, false);
    }

    public Dialog p2() {
        return this.f16844H0;
    }

    public int q2() {
        return this.f16838B0;
    }

    public Dialog r2(Bundle bundle) {
        if (q.I0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new p002a.r(P1(), q2());
    }

    @Override // androidx.fragment.app.i
    void s1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.s1(layoutInflater, viewGroup, bundle);
        if (this.f16887b0 != null || this.f16844H0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f16844H0.onRestoreInstanceState(bundle2);
    }

    View s2(int i10) {
        Dialog dialog = this.f16844H0;
        if (dialog != null) {
            return dialog.findViewById(i10);
        }
        return null;
    }

    boolean t2() {
        return this.f16848L0;
    }

    @Override // androidx.fragment.app.i
    Q0.k u() {
        return new e(super.u());
    }

    public final Dialog v2() {
        Dialog dialogP2 = p2();
        if (dialogP2 != null) {
            return dialogP2;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void w2(boolean z10) {
        this.f16839C0 = z10;
        Dialog dialog = this.f16844H0;
        if (dialog != null) {
            dialog.setCancelable(z10);
        }
    }

    public void x2(boolean z10) {
        this.f16840D0 = z10;
    }

    public void y2(Dialog dialog, int i10) {
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void z2(q qVar, String str) {
        this.f16846J0 = false;
        this.f16847K0 = true;
        x xVarN = qVar.n();
        xVarN.s(true);
        xVarN.e(this, str);
        xVarN.g();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }
}
