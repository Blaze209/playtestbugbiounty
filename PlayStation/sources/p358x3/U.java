package p358x3;

import java.util.Arrays;

/* JADX INFO: compiled from: LottieResult.java */
/* JADX INFO: loaded from: classes.dex */
public final class U<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f49336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f49337b;

    public U(V v10) {
        this.f49336a = v10;
        this.f49337b = null;
    }

    public Throwable a() {
        return this.f49337b;
    }

    public V b() {
        return this.f49336a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u10 = (U) obj;
        if (b() != null && b().equals(u10.b())) {
            return true;
        }
        if (a() == null || u10.a() == null) {
            return false;
        }
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }

    public U(Throwable th) {
        this.f49337b = th;
        this.f49336a = null;
    }
}
