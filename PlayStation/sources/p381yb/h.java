package p381yb;

import android.annotation.SuppressLint;
import android.os.Bundle;
import java.security.SecureRandom;
import java.util.HashMap;

/* JADX INFO: compiled from: RequestFactory.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"UseSparseArrays"})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap<Integer, g.a<? extends g>> f50063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SecureRandom f50064b;

    static {
        HashMap<Integer, g.a<? extends g>> map = new HashMap<>();
        f50063a = map;
        map.put(2, b.f50060b);
        map.put(1, f.f50061b);
        f50064b = new SecureRandom();
    }

    @SuppressLint({"TrulyRandom"})
    private static int a() {
        int iNextInt;
        do {
            iNextInt = f50064b.nextInt();
        } while (iNextInt == 0);
        return iNextInt;
    }

    private static <T extends g> T b(int i10, Bundle bundle) {
        HashMap<Integer, g.a<? extends g>> map = f50063a;
        if (map.containsKey(Integer.valueOf(i10))) {
            return (T) map.get(Integer.valueOf(i10)).a(bundle);
        }
        return null;
    }

    public static <T extends g> T c(int i10, Bundle bundle) {
        T t10 = (T) b(i10, bundle);
        t10.c(a());
        return t10;
    }
}
