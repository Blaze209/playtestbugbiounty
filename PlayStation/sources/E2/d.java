package E2;

import F2.o;
import F2.p;
import F2.q;
import F2.r;
import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;

/* JADX INFO: compiled from: WebSettingsCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private static o a(WebSettings webSettings) {
        try {
            return r.c().a(webSettings);
        } catch (ClassCastException e10) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e10;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e10);
            return new p();
        }
    }

    @Deprecated
    public static void b(WebSettings webSettings, int i10) {
        F2.a.h hVar = q.f2282T;
        if (hVar.c()) {
            F2.f.a(webSettings, i10);
        } else {
            if (!hVar.d()) {
                throw q.a();
            }
            a(webSettings).a(i10);
        }
    }

    @Deprecated
    public static void c(WebSettings webSettings, int i10) {
        if (!q.f2283U.d()) {
            throw q.a();
        }
        a(webSettings).b(i10);
    }

    public static void d(WebSettings webSettings, boolean z10) {
        if (!q.f2328t0.d()) {
            throw q.a();
        }
        a(webSettings).c(z10);
    }
}
