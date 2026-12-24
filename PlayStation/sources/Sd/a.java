package Sd;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f8435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f8436b;

    public a(T t10, T t11) {
        this.f8435a = t10;
        this.f8436b = t11;
    }

    public final T a() {
        return this.f8435a;
    }

    public final T b() {
        return this.f8436b;
    }

    public final T c() {
        return this.f8435a;
    }

    public final T d() {
        return this.f8436b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(this.f8435a, aVar.f8435a) && l.c(this.f8436b, aVar.f8436b);
    }

    public int hashCode() {
        T t10 = this.f8435a;
        int iHashCode = (t10 == null ? 0 : t10.hashCode()) * 31;
        T t11 = this.f8436b;
        return iHashCode + (t11 != null ? t11.hashCode() : 0);
    }

    public String toString() {
        return "ApproximationBounds(lower=" + this.f8435a + ", upper=" + this.f8436b + ')';
    }
}
