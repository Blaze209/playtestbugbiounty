package D3;

import p145j0.j;
import p358x3.C3296k;

/* JADX INFO: compiled from: LottieCompositionCache.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f1590b = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j<String, C3296k> f1591a = new j<>(20);

    g() {
    }

    public static g b() {
        return f1590b;
    }

    public C3296k a(String str) {
        if (str == null) {
            return null;
        }
        return this.f1591a.c(str);
    }

    public void c(String str, C3296k c3296k) {
        if (str == null) {
            return;
        }
        this.f1591a.d(str, c3296k);
    }
}
