package p079eb;

import Ob.o;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import p231ob.a;

/* JADX INFO: compiled from: BrowserActivity.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends Activity {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f32042q = false;

    private void a() {
        finish();
    }

    private void b(int i10) {
        a aVarA = a.a();
        if (aVarA.e()) {
            Bundle bundle = new Bundle();
            o.f(getClass().getSimpleName(), o.l("onBrowserFailed: sResultReceiver.send(RESULT_CANCELED), reasonCode=0x%08x)", Integer.valueOf(i10)));
            bundle.putInt("pD3", i10);
            aVarA.b(bundle);
        } else {
            o.f(getClass().getSimpleName(), "onBrowserFailed: sResultReceiver is null");
        }
        finish();
    }

    private void c(Bundle bundle) {
        if (bundle != null) {
            o.f(getClass().getSimpleName(), "restoreState");
            this.f32042q = bundle.getBoolean("9Oa", this.f32042q);
        }
    }

    private void d(boolean z10) {
        a aVarA = a.a();
        if (aVarA.e()) {
            Bundle bundle = new Bundle();
            o.f(getClass().getSimpleName(), "onBrowserCanceled: sResultReceiver.send(RESULT_CANCELED)");
            aVarA.b(bundle);
        } else {
            o.f(getClass().getSimpleName(), "onBrowserCanceled: sResultReceiver is null");
        }
        if (z10) {
            finish();
        }
    }

    private void e() {
        if (this.f32042q) {
            if (!g()) {
                o.f(getClass().getSimpleName(), "onBrowserRequested: re-activation/skip cancel(already requested)");
                return;
            } else {
                o.f(getClass().getSimpleName(), "onBrowserRequested: cancel(already requested)");
                d(true);
                return;
            }
        }
        this.f32042q = true;
        if (!a.a().e()) {
            o.f(getClass().getSimpleName(), "onBrowserRequested: cancel(sResultReceiver is empty)");
            d(true);
            return;
        }
        Uri uri = Uri.parse(getIntent().getStringExtra("GnH"));
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        o.f(getClass().getSimpleName(), "onBrowserRequested: startActivity(" + uri.toString() + ")");
        try {
            startActivity(intent);
        } catch (RuntimeException unused) {
            b(-2146762751);
        }
    }

    private void f(Bundle bundle) {
        if (bundle != null) {
            o.f(getClass().getSimpleName(), "saveState");
            bundle.putBoolean("9Oa", this.f32042q);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        o.f(getClass().getSimpleName(), "finish - onBrowserCanceled by finish");
        d(false);
    }

    protected boolean g() {
        return true;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        o.f(getClass().getSimpleName(), "onCreate");
        c(bundle);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        o.f(getClass().getSimpleName(), String.format("onDestroy: isFinishing=%s", Boolean.valueOf(isFinishing())));
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        o.f(getClass().getSimpleName(), "onNewIntent");
        setIntent(intent);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        o.f(getClass().getSimpleName(), "onPause");
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        o.f(getClass().getSimpleName(), "onResume");
        Intent intent = getIntent();
        if (intent.getBooleanExtra("EGH", false)) {
            e();
        } else if (intent.getBooleanExtra("SiZ", false)) {
            a();
        } else {
            d(true);
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        o.f(getClass().getSimpleName(), "onSaveInstanceState");
        f(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        o.f(getClass().getSimpleName(), "onStart");
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        o.f(getClass().getSimpleName(), "onStop");
    }
}
