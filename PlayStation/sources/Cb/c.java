package Cb;

import B0.AbstractC0661b;
import B0.AbstractC0662c;
import B0.C0666g;
import B0.C0667h;
import B0.InterfaceC0669j;
import B0.InterfaceC0670k;
import B0.Y;
import B0.Z;
import B0.b0;
import B0.e0;
import C0.m;
import E2.e;
import android.app.Activity;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: PasskeyWebListener.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1414a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1415b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0021c f1416c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Activity f1417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InterfaceC0669j f1418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Cb.a f1419f;

    /* JADX INFO: compiled from: PasskeyWebListener.java */
    class a implements InterfaceC0670k<Z, m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0021c f1420a;

        a(C0021c c0021c) {
            this.f1420a = c0021c;
        }

        @Override // B0.InterfaceC0670k
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(m mVar) {
            Log.e("PasskeyWebListener", "Sign in failed with exception", mVar);
            c.this.i(mVar.getMessage(), mVar.toString(), "get");
        }

        @Override // B0.InterfaceC0670k
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onResult(Z z10) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String("success"));
                arrayList.add(new JSONObject(((e0) z10.getCredential()).getAuthenticationResponseJson()));
                arrayList.add(new String("get"));
                this.f1420a.b(new JSONArray((Collection) arrayList).toString());
                c.this.f1416c = null;
            } catch (Throwable th) {
                c.this.i(th.getMessage(), th.toString(), "get");
            }
        }
    }

    /* JADX INFO: compiled from: PasskeyWebListener.java */
    class b implements InterfaceC0670k<AbstractC0662c, C0.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0021c f1422a;

        b(C0021c c0021c) {
            this.f1422a = c0021c;
        }

        @Override // B0.InterfaceC0670k
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(C0.e eVar) {
            Log.e("PasskeyWebListener", "Sign in failed with exception", eVar);
            c.this.i(eVar.getMessage(), eVar.toString(), "create");
        }

        @Override // B0.InterfaceC0670k
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onResult(AbstractC0662c abstractC0662c) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String("success"));
                arrayList.add(new JSONObject(((C0667h) abstractC0662c).getRegistrationResponseJson()));
                arrayList.add(new String("create"));
                this.f1422a.b(new JSONArray((Collection) arrayList).toString());
                c.this.f1416c = null;
            } catch (Throwable th) {
                c.this.i(th.getMessage(), th.toString(), "create");
            }
        }
    }

    /* JADX INFO: renamed from: Cb.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PasskeyWebListener.java */
    class C0021c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private E2.a f1424a;

        public C0021c(E2.a aVar) {
            this.f1424a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String str) {
            try {
                this.f1424a.a(str);
            } catch (Throwable th) {
                Log.i("PasskeyWebListener", "Reply failure due to: " + th);
            }
        }
    }

    public c(Activity activity, InterfaceC0669j interfaceC0669j, Cb.a aVar) {
        this.f1417d = activity;
        this.f1418e = interfaceC0669j;
        this.f1419f = aVar;
    }

    private void d(InterfaceC0669j interfaceC0669j, String str, C0021c c0021c) {
        this.f1414a = false;
        this.f1415b = false;
        AbstractC0661b c0666g = new C0666g(str);
        CancellationSignal cancellationSignal = new CancellationSignal();
        Activity activity = this.f1417d;
        interfaceC0669j.c(activity, c0666g, cancellationSignal, activity.getMainExecutor(), new b(c0021c));
    }

    private void e(InterfaceC0669j interfaceC0669j, String str, C0021c c0021c) {
        this.f1414a = false;
        this.f1415b = false;
        Y yB = new Y.a().a(new b0(str)).b();
        CancellationSignal cancellationSignal = new CancellationSignal();
        Activity activity = this.f1417d;
        interfaceC0669j.b(activity, yB, cancellationSignal, activity.getMainExecutor(), new a(c0021c));
    }

    private void g(String str, Uri uri, boolean z10, C0021c c0021c) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            String string2 = jSONObject.getString("request");
            Log.i("PasskeyWebListener", "In request Message : $type: " + string);
            Log.i("PasskeyWebListener", "In request Message : $message: " + string2);
            boolean zEquals = string.equals("create");
            boolean zEquals2 = string.equals("get");
            Log.i("PasskeyWebListener", "requestType: $isCreate: " + zEquals);
            Log.i("PasskeyWebListener", "requestType: $isGet: " + zEquals2);
            if (this.f1414a) {
                h(c0021c, "request already in progress", "already call API", string);
                return;
            }
            this.f1416c = c0021c;
            if (!z10) {
                i("requests from subframes are not supported", "not call API", string);
                return;
            }
            String scheme = uri.getScheme();
            Log.i("PasskeyWebListener", "In Post Message source: $sourceOrigin: " + scheme);
            if (scheme == null && scheme.equals("https")) {
                i("WebAuthn not permitted for current URL: %s", "not call API", string);
                return;
            }
            this.f1414a = true;
            this.f1415b = false;
            C0021c c0021c2 = this.f1416c;
            if (c0021c2 == null) {
                Log.i("PasskeyWebListener", "reply channel was null, cannot continue");
                return;
            }
            if (zEquals) {
                d(this.f1418e, string2, c0021c2);
            } else if (zEquals2) {
                e(this.f1418e, string2, c0021c2);
            } else {
                Log.i("PasskeyWebListener", "Incorrect request json");
            }
        } catch (Throwable th) {
            Log.d("PasskeyWebListener", "new creation failure for JSON Object", th);
        }
    }

    private void h(C0021c c0021c, String str, String str2, String str3) {
        Log.i("PasskeyWebListener", "Sending error message back to the page via replyChannel $errorMessage");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new String("error"));
        arrayList.add(new String(str));
        arrayList.add(new String(str3));
        c0021c.b(new JSONArray((Collection) arrayList).toString());
        if (this.f1419f != null) {
            this.f1419f.a(-2146172927, str, str2 + "; " + str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(String str, String str2, String str3) {
        this.f1414a = false;
        this.f1415b = false;
        C0021c c0021c = this.f1416c;
        this.f1416c = null;
        h(c0021c, str, str2, str3);
    }

    @Override // E2.e.a
    public void a(WebView webView, E2.b bVar, Uri uri, boolean z10, E2.a aVar) {
        Log.i("PasskeyWebListener", "In Post Message : $message: " + bVar + " source: $sourceOrigin: " + uri);
        g(bVar.b(), uri, z10, new C0021c(aVar));
    }

    public void f() {
        if (this.f1414a) {
            this.f1415b = true;
        }
    }
}
