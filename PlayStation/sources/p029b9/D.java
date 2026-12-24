package p029b9;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: Qualified.java */
/* JADX INFO: loaded from: classes2.dex */
public final class D<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<? extends Annotation> f21960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<T> f21961b;

    /* JADX INFO: compiled from: Qualified.java */
    private @interface a {
    }

    public D(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f21960a = cls;
        this.f21961b = cls2;
    }

    public static <T> D<T> a(Class<? extends Annotation> cls, Class<T> cls2) {
        return new D<>(cls, cls2);
    }

    public static <T> D<T> b(Class<T> cls) {
        return new D<>(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || D.class != obj.getClass()) {
            return false;
        }
        D d10 = (D) obj;
        if (this.f21961b.equals(d10.f21961b)) {
            return this.f21960a.equals(d10.f21960a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f21961b.hashCode() * 31) + this.f21960a.hashCode();
    }

    public String toString() {
        if (this.f21960a == a.class) {
            return this.f21961b.getName();
        }
        return "@" + this.f21960a.getName() + " " + this.f21961b.getName();
    }
}
