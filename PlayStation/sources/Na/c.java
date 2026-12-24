package Na;

import Ca.m;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C1382f0;
import androidx.core.view.H0;
import androidx.core.view.M;
import com.facebook.react.A;
import com.facebook.react.I;
import com.facebook.react.InterfaceC2001x;
import com.facebook.react.bridge.ReactContext;
import com.playstation.branch.PSMBranchModule;
import com.playstation.systeminfo.ProcessInfoModule;
import com.sony.sie.metropolis.MainApplication;
import com.sony.sie.metropolis.deeplink.InComingDeepLinkModule;
import p002a.s;

/* JADX INFO: compiled from: MainActivity.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends com.playstation.psmobilerncontrollerfocus.b implements p395za.b {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Na.a f6288a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private Va.b f6289b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private View f6290c0;

    /* JADX INFO: compiled from: MainActivity.java */
    class a implements A {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ I f6291a;

        a(I i10) {
            this.f6291a = i10;
        }

        @Override // com.facebook.react.A
        public void a(ReactContext reactContext) {
            this.f6291a.t0(this);
            try {
                Sa.a.b().c(reactContext);
            } catch (Exception e10) {
                Log.w(c.class.getSimpleName(), "sendTelemetry failed to send", e10);
            }
        }
    }

    /* JADX INFO: compiled from: MainActivity.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f6293q;

        b(Context context) {
            this.f6293q = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Sa.a.b().d(this.f6293q, Oa.c.a(), Va.a.a(this.f6293q));
        }
    }

    private void L0() {
        View view = new View(this);
        this.f6290c0 = view;
        view.setBackgroundColor(androidx.core.content.b.c(this, La.a.f5636a));
        ((ViewGroup) findViewById(R.id.content)).addView(this.f6290c0, new ViewGroup.LayoutParams(-1, 0));
        this.f6290c0.setVisibility(8);
    }

    private void N0() {
        Intent intent = getIntent();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            ProcessInfoModule.setConfigExtra(extras.getString("config"));
            InComingDeepLinkModule.setParam(intent);
        }
    }

    private void O0() {
        p185la.b.b().d(System.currentTimeMillis());
        p185la.e.INSTANCE.m(SystemClock.elapsedRealtime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ H0 S0(boolean z10, View view, H0 h10) {
        androidx.core.graphics.d dVarF = h10.f(H0.m.g());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.leftMargin = dVarF.f16211a;
        marginLayoutParams.topMargin = 0;
        marginLayoutParams.rightMargin = dVarF.f16213c;
        marginLayoutParams.bottomMargin = (!P0(z10, dVarF) || R0()) ? dVarF.f16214d : 0;
        view.setLayoutParams(marginLayoutParams);
        if (!z10 && Q0() && !R0()) {
            W0(z10, dVarF);
        } else if (P0(z10, dVarF)) {
            if (Q0()) {
                getWindow().setNavigationBarContrastEnforced(false);
            }
            getWindow().setNavigationBarColor(0);
        } else {
            getWindow().setNavigationBarColor(androidx.core.content.b.c(this, La.a.f5636a));
        }
        return H0.f16315b;
    }

    private void T0() {
        Va.c.a().b().execute(new b(this));
    }

    private void U0() {
        finish();
        ((MainApplication) getApplication()).a().a();
        startActivity(getIntent());
    }

    private void V0() {
        I iP = ((InterfaceC2001x) getApplication()).a().p();
        iP.r(new a(iP));
    }

    private void W0(boolean z10, androidx.core.graphics.d dVar) {
        View view = this.f6290c0;
        if (view != null) {
            if (z10 || dVar.f16214d <= 0) {
                view.setVisibility(8);
                return;
            }
            view.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.f6290c0.getLayoutParams();
            layoutParams.height = dVar.f16214d;
            this.f6290c0.setLayoutParams(layoutParams);
            this.f6290c0.setTranslationY(getWindow().getDecorView().getHeight() - dVar.f16214d);
        }
    }

    @Override // com.facebook.react.ReactActivity
    protected String I0() {
        return "metropolis";
    }

    public void M0(final boolean z10) {
        if (!z10 && Q0() && !R0()) {
            L0();
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.content);
        int childCount = viewGroup.getChildCount();
        ViewGroup childAt = viewGroup;
        if (childCount > 0) {
            childAt = viewGroup.getChildAt(0);
        }
        C1382f0.B0(childAt, new M() { // from class: Na.b
            @Override // androidx.core.view.M
            public final H0 a(View view, H0 h10) {
                return this.f6286q.S0(z10, view, h10);
            }
        });
    }

    public boolean P0(boolean z10, androidx.core.graphics.d dVar) {
        return z10 && !(z10 && dVar.f16211a + dVar.f16213c > 0);
    }

    public boolean Q0() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public boolean R0() {
        return new Ca.c(this).r();
    }

    @Override // com.facebook.react.ReactActivity, p002a.ActivityC1291j, android.app.Activity
    public void onBackPressed() {
        if (this.f6288a0.a()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.facebook.react.ReactActivity, androidx.appcompat.app.c, p002a.ActivityC1291j, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f6289b0.a(configuration)) {
            U0();
        }
        Intent intent = new Intent("onConfigurationChanged");
        intent.putExtra("newConfig", configuration);
        M0(configuration.orientation == 2);
        sendBroadcast(intent);
    }

    @Override // com.facebook.react.ReactActivity, androidx.fragment.app.j, p002a.ActivityC1291j, androidx.core.app.i, android.app.Activity
    public void onCreate(Bundle bundle) {
        V0();
        T0();
        N0();
        O0();
        this.f6288a0 = new Na.a();
        this.f6289b0 = new Va.b(this);
        super.onCreate(null);
        s.a(this);
        View viewFindViewById = findViewById(R.id.content);
        getWindow().setNavigationBarColor(androidx.core.content.b.c(this, La.a.f5636a));
        M0(getResources().getConfiguration().orientation == 2);
        viewFindViewById.setSystemUiVisibility(1280);
        m.k().c(viewFindViewById, getApplicationContext());
    }

    @Override // com.facebook.react.ReactActivity, p002a.ActivityC1291j, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        PSMBranchModule.onNewIntent(intent);
    }

    @Override // com.facebook.react.ReactActivity, androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.facebook.react.ReactActivity, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.j, android.app.Activity
    protected void onStart() {
        super.onStart();
        PSMBranchModule.initSession(getIntent().getData(), this);
    }

    @Override // p395za.b
    public void v(za.b.a aVar) {
        this.f6288a0.c(aVar);
    }

    @Override // p395za.b
    public void x(za.b.a aVar) {
        this.f6288a0.b(aVar);
    }
}
