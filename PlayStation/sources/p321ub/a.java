package p321ub;

import Ob.h;
import android.os.Bundle;
import java.util.Map;

/* JADX INFO: compiled from: ClientCapabilityUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: ub.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClientCapabilityUtils.java */
    public static final class C0550a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f47529b;
    }

    public static C0550a a(int i10) {
        C0550a c0550a = new C0550a();
        c0550a.f47528a = i10;
        c0550a.f47529b = f(i10);
        h.b(Integer.valueOf(c0550a.f47528a));
        return c0550a;
    }

    public static C0550a b(Bundle bundle) {
        return a(d(bundle));
    }

    public static C0550a c(Map<String, String> map) {
        return a(e(map));
    }

    public static int d(Bundle bundle) {
        if (bundle == null) {
            return 1;
        }
        return bundle.getInt("Z3v", 1);
    }

    public static int e(Map<String, String> map) {
        if (map == null || !map.containsKey("Z3v")) {
            return 1;
        }
        try {
            return Integer.parseInt(map.get("Z3v"));
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    private static boolean f(int i10) {
        return i10 >= 2;
    }
}
