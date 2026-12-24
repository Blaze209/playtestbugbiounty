package Nb;

import Ob.o;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;

/* JADX INFO: compiled from: AaStateEvent.java */
/* JADX INFO: loaded from: classes2.dex */
class i extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f6328g = i.class.getCanonicalName() + "@Jnv";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f6329h = i.class.getCanonicalName() + "@S5b";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f6331f;

    public i(Context context, String str, String str2, String str3, String str4) {
        this.f6330e = j.d(str, str2, str3);
        Bundle bundle = new Bundle();
        f(bundle, context, str, str2, str3, str4);
        this.f6331f = bundle;
    }

    @SuppressLint({"MissingPermission"})
    private static a.b e(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (activeNetwork == null || networkCapabilities == null) {
                return a.b.DISCONNECTED;
            }
            if (networkCapabilities.hasTransport(1)) {
                return a.b.WIFI;
            }
            if (networkCapabilities.hasTransport(0)) {
                return a.b.MOBILE;
            }
            return networkCapabilities.hasTransport(3) ? a.b.ETHERNET : a.b.UNKNOWN;
        } catch (SecurityException unused) {
            o.o("AA(core)", "ACCESS_NETWORK_STATE permission is undefined.", new Object[0]);
            return a.b.UNKNOWN;
        }
    }

    private static void f(Bundle bundle, Context context, String str, String str2, String str3, String str4) {
        bundle.putString("page.server", "mobile app");
        String str5 = a.f6296a;
        bundle.putString("page.storefront", str5);
        String strE = j.e(str5, str);
        bundle.putString("page.channel", strE);
        String strE2 = j.e(strE, str2);
        bundle.putString("page.contentlevel1", strE2);
        bundle.putString("page.contentlevel2", j.e(strE2, str3));
        bundle.putString("device_locale", context.getResources().getConfiguration().getLocales().get(0).toString());
        bundle.putString("network_type", e(context).d());
        bundle.putString("caller_app", str4);
    }

    @Override // Nb.e
    protected void b(c cVar) {
        cVar.b(g(), j.f(this.f6331f));
    }

    @Override // Nb.e
    void c(Bundle bundle) {
        super.c(bundle);
        bundle.putString(f6328g, this.f6330e);
        bundle.putBundle(f6329h, this.f6331f);
    }

    public String g() {
        return this.f6330e;
    }

    public String h() {
        return this.f6331f.getString("page.storefront");
    }

    public String toString() {
        return String.format("State [name=%s, contextData=%s]", this.f6330e, this.f6331f);
    }

    public i(Bundle bundle) {
        super(bundle);
        this.f6330e = bundle.getString(f6328g);
        this.f6331f = bundle.getBundle(f6329h);
    }
}
