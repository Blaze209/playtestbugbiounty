package com.facebook.react.devsupport;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.C1382f0;
import androidx.core.view.H0;
import com.facebook.fbreact.specs.NativeRedBoxSpec;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;
import java.util.Objects;

/* JADX INFO: compiled from: RedBoxDialogSurfaceDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
class V implements p058d6.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f24609a = new C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p151j6.d f24610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Dialog f24611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Q f24612d;

    /* JADX INFO: compiled from: RedBoxDialogSurfaceDelegate.java */
    class a extends Dialog {
        a(Context context, int i10) {
            super(context, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ H0 b(int i10, View view, H0 h10) {
            androidx.core.graphics.d dVarF = h10.f(i10);
            ((FrameLayout.LayoutParams) view.getLayoutParams()).setMargins(dVarF.f16211a, dVarF.f16212b, dVarF.f16213c, dVarF.f16214d);
            return H0.f16315b;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            Objects.requireNonNull(getWindow());
            getWindow().setBackgroundDrawable(new ColorDrawable(-16777216));
            final int iG = H0.m.g() | H0.m.a();
            C1382f0.B0(V.this.f24612d, new androidx.core.view.M() { // from class: com.facebook.react.devsupport.U
                @Override // androidx.core.view.M
                public final H0 a(View view, H0 h10) {
                    return V.a.b(iG, view, h10);
                }
            });
        }

        @Override // android.app.Dialog, android.view.KeyEvent.Callback
        public boolean onKeyUp(int i10, KeyEvent keyEvent) {
            if (i10 == 82) {
                V.this.f24610b.D();
                return true;
            }
            if (V.this.f24609a.b(i10, getCurrentFocus())) {
                V.this.f24610b.s();
            }
            return super.onKeyUp(i10, keyEvent);
        }
    }

    public V(p151j6.d dVar) {
        this.f24610b = dVar;
    }

    private static void j(ReactContext reactContext, Runnable runnable) {
        reactContext.addLifecycleEventListener(new b(runnable, reactContext));
    }

    @Override // p058d6.g
    public boolean a() {
        Dialog dialog = this.f24611c;
        return dialog != null && dialog.isShowing();
    }

    @Override // p058d6.g
    public void b() {
        String strM = this.f24610b.m();
        Activity activityK = this.f24610b.k();
        if (activityK == null || activityK.isFinishing()) {
            ReactContext reactContextJ = this.f24610b.j();
            if (reactContextJ != null) {
                j(reactContextJ, new Runnable() { // from class: com.facebook.react.devsupport.T
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24607q.b();
                    }
                });
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Unable to launch redbox because react activity and react context is not available, here is the error that redbox would've displayed: ");
            if (strM == null) {
                strM = "N/A";
            }
            sb2.append(strM);
            M4.a.m("ReactNative", sb2.toString());
            return;
        }
        Q q10 = this.f24612d;
        if (q10 == null || q10.getContext() != activityK) {
            f(NativeRedBoxSpec.NAME);
        }
        this.f24612d.k();
        if (this.f24611c == null) {
            a aVar = new a(activityK, com.facebook.react.r.f25019b);
            this.f24611c = aVar;
            aVar.requestWindowFeature(1);
            this.f24611c.setContentView(this.f24612d);
        }
        this.f24611c.show();
    }

    @Override // p058d6.g
    public void c() {
        Dialog dialog = this.f24611c;
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (IllegalArgumentException e10) {
                M4.a.n("ReactNative", "RedBoxDialogSurfaceDelegate: error while dismissing dialog: ", e10);
            }
            e();
            this.f24611c = null;
        }
    }

    @Override // p058d6.g
    public boolean d() {
        return this.f24612d != null;
    }

    @Override // p058d6.g
    public void e() {
        this.f24612d = null;
    }

    @Override // p058d6.g
    public void f(String str) {
        p151j6.i iVarZ = this.f24610b.z();
        Activity activityK = this.f24610b.k();
        if (activityK != null && !activityK.isFinishing()) {
            Q q10 = new Q(activityK);
            this.f24612d = q10;
            q10.m(this.f24610b).o(iVarZ).j();
            return;
        }
        String strM = this.f24610b.m();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unable to launch redbox because react activity are not available, here is the error that redbox would've displayed: ");
        if (strM == null) {
            strM = "N/A";
        }
        sb2.append(strM);
        M4.a.m("ReactNative", sb2.toString());
    }

    /* JADX INFO: compiled from: RedBoxDialogSurfaceDelegate.java */
    class b implements LifecycleEventListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Runnable f24614q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ ReactContext f24615u;

        b(Runnable runnable, ReactContext reactContext) {
            this.f24614q = runnable;
            this.f24615u = reactContext;
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostResume() {
            this.f24614q.run();
            this.f24615u.removeLifecycleEventListener(this);
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostDestroy() {
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostPause() {
        }
    }
}
