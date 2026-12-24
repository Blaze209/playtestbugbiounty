package X3;

import java.security.MessageDigest;

/* JADX INFO: compiled from: Options.java */
/* JADX INFO: loaded from: classes.dex */
public final class i implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p145j0.a<h<?>, Object> f10689b = new p284s4.b();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void f(h<T> hVar, Object obj, MessageDigest messageDigest) {
        hVar.g(obj, messageDigest);
    }

    @Override // X3.f
    public void a(MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.f10689b.getSize(); i10++) {
            f(this.f10689b.g(i10), this.f10689b.k(i10), messageDigest);
        }
    }

    public <T> T c(h<T> hVar) {
        return this.f10689b.containsKey(hVar) ? (T) this.f10689b.get(hVar) : hVar.c();
    }

    public void d(i iVar) {
        this.f10689b.h(iVar.f10689b);
    }

    public <T> i e(h<T> hVar, T t10) {
        this.f10689b.put(hVar, t10);
        return this;
    }

    @Override // X3.f
    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f10689b.equals(((i) obj).f10689b);
        }
        return false;
    }

    @Override // X3.f
    public int hashCode() {
        return this.f10689b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f10689b + '}';
    }
}
