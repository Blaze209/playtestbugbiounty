package Wa;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import p079eb.l;
import p079eb.m;
import p079eb.o;
import p079eb.p;

/* JADX INFO: compiled from: LandspeederSsoClientManagerInstance.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static m f10330a;

    private static List<o> a(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.trim().isEmpty()) {
            for (String str2 : str.split(",")) {
                String strTrim = str2.trim();
                if (!strTrim.isEmpty()) {
                    if ("SSO_SERVICE".equalsIgnoreCase(strTrim)) {
                        arrayList.add(new o(p.SSO_SERVICE));
                    } else if ("INAPP_WEBVIEW".equalsIgnoreCase(strTrim)) {
                        arrayList.add(new o(p.INAPP_WEBVIEW));
                    }
                }
            }
        }
        return arrayList;
    }

    public static synchronized void b() {
        m mVar = f10330a;
        if (mVar != null) {
            mVar.h();
            f10330a = null;
        }
    }

    public static synchronized m c(Context context, Xa.a aVar) {
        try {
            if (f10330a == null) {
                aVar.b();
                m.w(null);
                l.a(aVar.d());
                m mVarI = m.i(context, aVar.a(), aVar, null);
                f10330a = mVarI;
                mVarI.u(aVar.c());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f10330a;
    }

    public static synchronized m d(Context context, Xa.a aVar, String str) {
        try {
            if (f10330a == null) {
                aVar.b();
                m.w(null);
                l.a(aVar.d());
                m mVarI = m.i(context, a(str), aVar, null);
                f10330a = mVarI;
                mVarI.u(aVar.c());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f10330a;
    }
}
