package p079eb;

import Ob.o;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import p231ob.a;
import p291sb.c;

/* JADX INFO: compiled from: BrowserRedirectReceiverActivity.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends Activity {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f32043q = "BrowserRedirectReceiverActivity";

    private void a() {
        Class<? extends Activity> clsA = new c(getApplicationContext()).a(c.class);
        if (clsA == null) {
            o.i(f32043q, "BrowserActivity is not found.", new Object[0]);
            return;
        }
        Intent intent = new Intent(this, clsA);
        intent.putExtra("SiZ", true);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.addFlags(336609280);
        try {
            startActivity(intent);
        } catch (RuntimeException e10) {
            o.o(f32043q, "Caught the exception. %s: %s", e10.getClass().getSimpleName(), e10.getMessage());
        }
    }

    private void b() {
        a aVarA = a.a();
        if (!aVarA.e()) {
            o.f(getClass().getSimpleName(), "sendBrowserReceiverEvent: sResultReceiver is null");
            return;
        }
        Bundle bundle = new Bundle();
        String dataString = getIntent().getDataString();
        bundle.putString("MPc", dataString);
        o.f(getClass().getSimpleName(), "sendBrowserReceiverEvent: sResultReceiver.send(" + dataString + ")");
        aVarA.d(bundle);
    }

    @Override // android.app.Activity
    public void finish() {
        o.f(f32043q, "finish");
        b();
        a();
        super.finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        o.f(f32043q, "onCreate");
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        o.f(f32043q, "onNewIntent");
        setIntent(intent);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        o.f(f32043q, "onResume");
        finish();
    }
}
