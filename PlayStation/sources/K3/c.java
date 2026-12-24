package K3;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;
import p358x3.C3290e;
import p358x3.Q;

/* JADX INFO: compiled from: LogcatLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f4546a = new HashSet();

    @Override // p358x3.Q
    public void a(String str, Throwable th) {
        if (C3290e.f49387a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // p358x3.Q
    public void b(String str) {
        e(str, null);
    }

    @Override // p358x3.Q
    public void c(String str, Throwable th) {
        Set<String> set = f4546a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        set.add(str);
    }

    @Override // p358x3.Q
    public void d(String str) {
        c(str, null);
    }

    public void e(String str, Throwable th) {
        if (C3290e.f49387a) {
            Log.d("LOTTIE", str, th);
        }
    }
}
