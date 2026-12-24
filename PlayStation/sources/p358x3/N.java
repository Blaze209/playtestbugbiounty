package p358x3;

import K3.d;
import android.annotation.SuppressLint;
import android.os.Build;
import java.util.HashSet;

/* JADX INFO: compiled from: LottieFeatureFlags.java */
/* JADX INFO: loaded from: classes.dex */
class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashSet<M> f49287a = new HashSet<>();

    N() {
    }

    @SuppressLint({"DefaultLocale"})
    public boolean a(M m10, boolean z10) {
        if (!z10) {
            return this.f49287a.remove(m10);
        }
        if (Build.VERSION.SDK_INT >= m10.f49286q) {
            return this.f49287a.add(m10);
        }
        d.c(String.format("%s is not supported pre SDK %d", m10.name(), Integer.valueOf(m10.f49286q)));
        return false;
    }

    public boolean b(M m10) {
        return this.f49287a.contains(m10);
    }
}
