package androidx.browser.customtabs;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.support.customtabs.ICustomTabsCallback;

/* JADX INFO: loaded from: classes.dex */
class CustomTabsClient$2 extends ICustomTabsCallback.Stub {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Handler f14939q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ androidx.browser.customtabs.c f14940u;

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Bundle f14941q;

        a(Bundle bundle) {
            this.f14941q = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomTabsClient$2.this.f14940u.j(this.f14941q);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f14943q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Bundle f14944u;

        b(int i10, Bundle bundle) {
            this.f14943q = i10;
            this.f14944u = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomTabsClient$2.this.f14940u.g(this.f14943q, this.f14944u);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f14946q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Bundle f14947u;

        c(String str, Bundle bundle) {
            this.f14946q = str;
            this.f14947u = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomTabsClient$2.this.f14940u.a(this.f14946q, this.f14947u);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Bundle f14949q;

        d(Bundle bundle) {
            this.f14949q = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomTabsClient$2.this.f14940u.e(this.f14949q);
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f14951q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Bundle f14952u;

        e(String str, Bundle bundle) {
            this.f14951q = str;
            this.f14952u = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomTabsClient$2.this.f14940u.h(this.f14951q, this.f14952u);
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f14954q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Uri f14955u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ boolean f14956v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Bundle f14957w;

        f(int i10, Uri uri, boolean z10, Bundle bundle) {
            this.f14954q = i10;
            this.f14955u = uri;
            this.f14956v = z10;
            this.f14957w = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomTabsClient$2.this.f14940u.i(this.f14954q, this.f14955u, this.f14956v, this.f14957w);
        }
    }

    class g implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f14959q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f14960u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Bundle f14961v;

        g(int i10, int i11, Bundle bundle) {
            this.f14959q = i10;
            this.f14960u = i11;
            this.f14961v = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomTabsClient$2.this.f14940u.d(this.f14959q, this.f14960u, this.f14961v);
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Bundle f14963q;

        h(Bundle bundle) {
            this.f14963q = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomTabsClient$2.this.f14940u.k(this.f14963q);
        }
    }

    class i implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f14965q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f14966u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f14967v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f14968w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f14969x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Bundle f14970y;

        i(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
            this.f14965q = i10;
            this.f14966u = i11;
            this.f14967v = i12;
            this.f14968w = i13;
            this.f14969x = i14;
            this.f14970y = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomTabsClient$2.this.f14940u.c(this.f14965q, this.f14966u, this.f14967v, this.f14968w, this.f14969x, this.f14970y);
        }
    }

    class j implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Bundle f14972q;

        j(Bundle bundle) {
            this.f14972q = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            CustomTabsClient$2.this.f14940u.f(this.f14972q);
        }
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public void R3(String str, Bundle bundle) {
        if (this.f14940u == null) {
            return;
        }
        this.f14939q.post(new e(str, bundle));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public void X1(Bundle bundle) {
        if (this.f14940u == null) {
            return;
        }
        this.f14939q.post(new j(bundle));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public void Y2(String str, Bundle bundle) {
        if (this.f14940u == null) {
            return;
        }
        this.f14939q.post(new c(str, bundle));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public void a1(int i10, int i11, int i12, int i13, int i14, Bundle bundle) {
        if (this.f14940u == null) {
            return;
        }
        this.f14939q.post(new i(i10, i11, i12, i13, i14, bundle));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public void c4(Bundle bundle) {
        if (this.f14940u == null) {
            return;
        }
        this.f14939q.post(new d(bundle));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public void f4(int i10, Uri uri, boolean z10, Bundle bundle) {
        if (this.f14940u == null) {
            return;
        }
        this.f14939q.post(new f(i10, uri, z10, bundle));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public void h3(Bundle bundle) {
        if (this.f14940u == null) {
            return;
        }
        this.f14939q.post(new h(bundle));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public void i2(Bundle bundle) {
        if (this.f14940u == null) {
            return;
        }
        this.f14939q.post(new a(bundle));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public void m3(int i10, Bundle bundle) {
        if (this.f14940u == null) {
            return;
        }
        this.f14939q.post(new b(i10, bundle));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public void v2(int i10, int i11, Bundle bundle) {
        if (this.f14940u == null) {
            return;
        }
        this.f14939q.post(new g(i10, i11, bundle));
    }

    @Override // android.support.customtabs.ICustomTabsCallback
    public Bundle z1(String str, Bundle bundle) {
        androidx.browser.customtabs.c cVar = this.f14940u;
        if (cVar == null) {
            return null;
        }
        return cVar.b(str, bundle);
    }
}
