package p079eb;

import Ob.o;
import Pb.d;
import Pb.f;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;

/* JADX INFO: compiled from: WebViewActivity.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends Activity {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f32076A = r.class.getCanonicalName().concat(".xkm");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String f32077B = r.class.getCanonicalName().concat(".y8K");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f32078C = r.class.getCanonicalName().concat(".iN3");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Uri f32079q = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Uri f32080u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private WebView f32081v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Bundle f32082w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private a f32083x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f32084y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private f f32085z = null;

    /* JADX INFO: compiled from: WebViewActivity.java */
    private class a extends d {
        public a(Uri uri, Uri uri2) {
            super(uri, uri2);
        }

        @Override // Pb.d
        protected boolean A(WebView webView, Uri uri) {
            return r.this.q(webView, uri);
        }

        @Override // Pb.d
        protected void B(WebView webView, Uri uri) {
            r.this.k(uri.toString());
        }

        @Override // Pb.d
        protected void x(WebView webView, Uri uri, int i10) {
            r.this.j(i10, uri);
        }

        @Override // Pb.d
        protected void y(WebView webView, Uri uri) {
            r.this.s(webView, uri);
        }
    }

    private Bundle a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("MPc", str);
        o.o("WebView", "newAuthorizationResponse, redirectUri=%s", str);
        return bundle;
    }

    private void b(int i10) {
        c(i10, null);
    }

    private void c(int i10, Uri uri) {
        if (this.f32084y) {
            return;
        }
        this.f32084y = true;
        Bundle bundleI = i(i10);
        if (uri != null) {
            bundleI.putString("mzX", uri.getQuery());
        }
        n(bundleI);
    }

    private void d(Uri uri) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            startActivity(intent);
        } catch (ActivityNotFoundException e10) {
            o.i("WebView", "%s: %s", e10.getClass().getSimpleName(), e10.getMessage());
        }
    }

    private void e(Bundle bundle) {
        if (this.f32084y) {
            return;
        }
        this.f32084y = true;
        if (bundle == null) {
            bundle = i(-1895825153);
        }
        n(bundle);
    }

    private int h(Bundle bundle) {
        this.f32084y = false;
        if (p()) {
            getWindow().addFlags(8192);
        }
        return 0;
    }

    private Bundle i(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("pD3", i10);
        o.o("WebView", "newErrorResponse, reasonCode=0x%08x)", Integer.valueOf(i10));
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i10, Uri uri) {
        c(i10, uri);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(String str) {
        e(a(str));
        finish();
    }

    private int l(Bundle bundle) {
        String string;
        String string2;
        Bundle bundle2;
        if (bundle != null) {
            bundle2 = bundle.getBundle(f32076A);
            string = bundle.getString(f32077B);
            string2 = bundle.getString(f32078C);
        } else {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                o.i("WebView", "Extras bundle is null.", new Object[0]);
                return -1895825153;
            }
            o(extras);
            string = extras.getString("GnH");
            string2 = extras.getString("jYf");
            bundle2 = null;
        }
        if (TextUtils.isEmpty(string)) {
            o.i("WebView", "requestUriString is null.", new Object[0]);
            return -1895825153;
        }
        Uri uri = Uri.parse(string);
        this.f32079q = uri;
        if (uri == null) {
            o.i("WebView", "Failed to parse. requestUriString=%s", string);
            return -1895825153;
        }
        if (TextUtils.isEmpty(string2)) {
            o.i("WebView", "redirectUriString is null.", new Object[0]);
            return -1895825153;
        }
        Uri uri2 = Uri.parse(string2);
        this.f32080u = uri2;
        if (uri2 == null) {
            o.i("WebView", "Failed to parse. redirectUriString=%s", string2);
            return -1895825153;
        }
        this.f32082w = bundle2;
        this.f32083x = new a(this.f32079q, this.f32080u);
        return 0;
    }

    private void m(int i10) {
        b(i10);
        finish();
    }

    private void n(Bundle bundle) {
        p231ob.a aVarA = p231ob.a.a();
        if (!aVarA.e()) {
            o.i("WebView", "LibraryGlobal is null)", new Object[0]);
            return;
        }
        if (bundle.getInt("pD3", 0) == 0) {
            aVarA.d(bundle);
        } else {
            aVarA.b(bundle);
        }
        this.f32084y = true;
    }

    private void o(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString("GnH", bundle.getString("GnH"));
        bundle2.putString("jYf", bundle.getString("jYf"));
        r(bundle2);
        bundle.putString("GnH", bundle2.getString("GnH"));
    }

    @Override // android.app.Activity
    public void finish() {
        b(-2146500607);
        f fVar = this.f32085z;
        if (fVar != null) {
            fVar.h();
        }
        super.finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int iH = h(bundle);
        if (iH != 0) {
            m(iH);
            return;
        }
        int iL = l(bundle);
        if (iL != 0) {
            m(iL);
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        if (isFinishing()) {
            b(-2146500607);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Uri uri = this.f32079q;
        if (uri != null) {
            bundle.putString(f32077B, uri.toString());
        }
        Uri uri2 = this.f32080u;
        if (uri2 != null) {
            bundle.putString(f32078C, uri2.toString());
        }
        if (this.f32081v != null) {
            Bundle bundle2 = new Bundle();
            this.f32081v.saveState(bundle2);
            bundle.putBundle(f32076A, bundle2);
        }
    }

    protected boolean p() {
        return true;
    }

    protected boolean q(WebView webView, Uri uri) {
        return true;
    }

    protected void s(WebView webView, Uri uri) {
        d(uri);
    }

    protected void r(Bundle bundle) {
    }
}
