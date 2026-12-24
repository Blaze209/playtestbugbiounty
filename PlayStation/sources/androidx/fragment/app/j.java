package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.C1445o;
import androidx.p018lifecycle.S;
import androidx.p018lifecycle.T;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p002a.ActivityC1291j;
import p002a.I;

/* JADX INFO: compiled from: FragmentActivity.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends ActivityC1291j implements androidx.core.app.b.c {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    boolean f16945R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    boolean f16946S;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    final l f16943P = l.b(new a());

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    final C1445o f16944Q = new C1445o(this);

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    boolean f16947T = true;

    /* JADX INFO: compiled from: FragmentActivity.java */
    class a extends n<j> implements androidx.core.content.d, androidx.core.content.e, androidx.core.app.r, androidx.core.app.s, T, I, p035c.e, p342w2.f, Q0.q, androidx.core.view.B {
        public a() {
            super(j.this);
        }

        @Override // p342w2.f
        public p342w2.d A() {
            return j.this.A();
        }

        public void B() {
            j.this.Z();
        }

        @Override // androidx.fragment.app.n
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public j s() {
            return j.this;
        }

        @Override // Q0.q
        public void a(q qVar, i iVar) {
            j.this.r0(iVar);
        }

        @Override // androidx.core.app.s
        public void b(p340w0.a<androidx.core.app.u> aVar) {
            j.this.b(aVar);
        }

        @Override // androidx.core.content.d
        public void c(p340w0.a<Configuration> aVar) {
            j.this.c(aVar);
        }

        @Override // androidx.core.view.B
        public void e(androidx.core.view.F f10) {
            j.this.e(f10);
        }

        @Override // androidx.core.app.r
        public void f(p340w0.a<androidx.core.app.j> aVar) {
            j.this.f(aVar);
        }

        @Override // androidx.core.content.e
        public void g(p340w0.a<Integer> aVar) {
            j.this.g(aVar);
        }

        @Override // androidx.fragment.app.n, Q0.k
        public View h(int i10) {
            return j.this.findViewById(i10);
        }

        @Override // androidx.core.app.s
        public void i(p340w0.a<androidx.core.app.u> aVar) {
            j.this.i(aVar);
        }

        @Override // androidx.fragment.app.n, Q0.k
        public boolean j() {
            Window window = j.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // p035c.e
        /* JADX INFO: renamed from: m */
        public p035c.d getActivityResultRegistry() {
            return j.this.getActivityResultRegistry();
        }

        @Override // androidx.p018lifecycle.T
        public S o() {
            return j.this.o();
        }

        @Override // androidx.p018lifecycle.InterfaceC1444n
        public AbstractC1440j p() {
            return j.this.f16944Q;
        }

        @Override // androidx.fragment.app.n
        public void q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            j.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.core.content.d
        public void r(p340w0.a<Configuration> aVar) {
            j.this.r(aVar);
        }

        @Override // p002a.I
        /* JADX INFO: renamed from: t */
        public p002a.G getOnBackPressedDispatcher() {
            return j.this.getOnBackPressedDispatcher();
        }

        @Override // androidx.core.content.e
        public void u(p340w0.a<Integer> aVar) {
            j.this.u(aVar);
        }

        @Override // androidx.fragment.app.n
        public LayoutInflater v() {
            return j.this.getLayoutInflater().cloneInContext(j.this);
        }

        @Override // androidx.core.view.B
        public void w(androidx.core.view.F f10) {
            j.this.w(f10);
        }

        @Override // androidx.core.app.r
        public void y(p340w0.a<androidx.core.app.j> aVar) {
            j.this.y(aVar);
        }

        @Override // androidx.fragment.app.n
        public void z() {
            B();
        }
    }

    public j() {
        k0();
    }

    private void k0() {
        A().h("android:support:lifecycle", new w2.d.c() { // from class: Q0.g
            @Override // w2.d.c
            public final Bundle a() {
                return this.f7477a.l0();
            }
        });
        c(new p340w0.a() { // from class: Q0.h
            @Override // p340w0.a
            public final void accept(Object obj) {
                this.f7478a.m0((Configuration) obj);
            }
        });
        T(new p340w0.a() { // from class: Q0.i
            @Override // p340w0.a
            public final void accept(Object obj) {
                this.f7479a.n0((Intent) obj);
            }
        });
        S(new p019b.b() { // from class: Q0.j
            @Override // p019b.b
            public final void a(Context context) {
                this.f7480a.o0(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bundle l0() {
        p0();
        this.f16944Q.h(AbstractC1440j.a.ON_STOP);
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(Configuration configuration) {
        this.f16943P.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(Intent intent) {
        this.f16943P.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(Context context) {
        this.f16943P.a(null);
    }

    private static boolean q0(q qVar, AbstractC1440j.b bVar) {
        boolean zQ0 = false;
        for (i iVar : qVar.u0()) {
            if (iVar != null) {
                if (iVar.O() != null) {
                    zQ0 |= q0(iVar.E(), bVar);
                }
                B b10 = iVar.f16899n0;
                if (b10 != null && b10.p().getState().d(AbstractC1440j.b.STARTED)) {
                    iVar.f16899n0.f(bVar);
                    zQ0 = true;
                }
                if (iVar.f16898m0.getState().d(AbstractC1440j.b.STARTED)) {
                    iVar.f16898m0.m(bVar);
                    zQ0 = true;
                }
            }
        }
        return zQ0;
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (z(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.f16945R);
            printWriter.print(" mResumed=");
            printWriter.print(this.f16946S);
            printWriter.print(" mStopped=");
            printWriter.print(this.f16947T);
            if (getApplication() != null) {
                androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.f16943P.l().V(str, fileDescriptor, printWriter, strArr);
        }
    }

    final View h0(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f16943P.n(view, str, context, attributeSet);
    }

    public q i0() {
        return this.f16943P.l();
    }

    @Deprecated
    public androidx.loader.app.a j0() {
        return androidx.loader.app.a.b(this);
    }

    @Override // p002a.ActivityC1291j, android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        this.f16943P.m();
        super.onActivityResult(i10, i11, intent);
    }

    @Override // p002a.ActivityC1291j, androidx.core.app.i, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f16944Q.h(AbstractC1440j.a.ON_CREATE);
        this.f16943P.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewH0 = h0(view, str, context, attributeSet);
        return viewH0 == null ? super.onCreateView(view, str, context, attributeSet) : viewH0;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f16943P.f();
        this.f16944Q.h(AbstractC1440j.a.ON_DESTROY);
    }

    @Override // p002a.ActivityC1291j, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.f16943P.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f16946S = false;
        this.f16943P.g();
        this.f16944Q.h(AbstractC1440j.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        s0();
    }

    @Override // p002a.ActivityC1291j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        this.f16943P.m();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.f16943P.m();
        super.onResume();
        this.f16946S = true;
        this.f16943P.k();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.f16943P.m();
        super.onStart();
        this.f16947T = false;
        if (!this.f16945R) {
            this.f16945R = true;
            this.f16943P.c();
        }
        this.f16943P.k();
        this.f16944Q.h(AbstractC1440j.a.ON_START);
        this.f16943P.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f16943P.m();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.f16947T = true;
        p0();
        this.f16943P.j();
        this.f16944Q.h(AbstractC1440j.a.ON_STOP);
    }

    void p0() {
        while (q0(i0(), AbstractC1440j.b.CREATED)) {
        }
    }

    protected void s0() {
        this.f16944Q.h(AbstractC1440j.a.ON_RESUME);
        this.f16943P.h();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewH0 = h0(null, str, context, attributeSet);
        return viewH0 == null ? super.onCreateView(str, context, attributeSet) : viewH0;
    }

    @Override // androidx.core.app.b.c
    @Deprecated
    public final void a(int i10) {
    }

    @Deprecated
    public void r0(i iVar) {
    }
}
