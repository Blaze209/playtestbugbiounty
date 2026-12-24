package Oa;

import android.content.Context;
import p079eb.k;
import p079eb.l;
import p079eb.m;

/* JADX INFO: compiled from: SsoClientContextHolder.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Xa.a f6672a;

    public static Xa.a a() {
        return f6672a;
    }

    public static void b(Context context, String str) {
        c(context, str);
    }

    private static void c(Context context, String str) {
        a aVar = new a(context, str);
        f6672a = aVar;
        aVar.b();
        m.w(null);
        k kVarD = f6672a.d();
        if (kVarD != null) {
            l.a(kVarD);
        }
        f6672a.f(str);
    }
}
