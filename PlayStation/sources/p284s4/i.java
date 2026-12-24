package p284s4;

/* JADX INFO: compiled from: MultiClassKey.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<?> f46127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class<?> f46128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class<?> f46129c;

    public i() {
    }

    public void a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        this.f46127a = cls;
        this.f46128b = cls2;
        this.f46129c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f46127a.equals(iVar.f46127a) && this.f46128b.equals(iVar.f46128b) && k.d(this.f46129c, iVar.f46129c);
    }

    public int hashCode() {
        int iHashCode = ((this.f46127a.hashCode() * 31) + this.f46128b.hashCode()) * 31;
        Class<?> cls = this.f46129c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f46127a + ", second=" + this.f46128b + '}';
    }

    public i(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        a(cls, cls2, cls3);
    }
}
