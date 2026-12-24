package P4;

import L4.k;

/* JADX INFO: compiled from: DefaultCloseableReference.java */
/* JADX INFO: loaded from: classes.dex */
public class b<T> extends a<T> {
    private b(i<T> iVar, a.c cVar, Throwable th) {
        super(iVar, cVar, th);
    }

    @Override // P4.a
    /* JADX INFO: renamed from: S */
    public a<T> clone() {
        k.i(B0());
        return new b(this.f7115u, this.f7116v, this.f7117w != null ? new Throwable() : null);
    }

    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f7114q) {
                    super.finalize();
                    return;
                }
                T tF = this.f7115u.f();
                M4.a.L("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f7115u)), tF == null ? null : tF.getClass().getName());
                a.c cVar = this.f7116v;
                if (cVar != null) {
                    cVar.a(this.f7115u, this.f7117w);
                }
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    b(T t10, h<T> hVar, a.c cVar, Throwable th) {
        super(t10, hVar, cVar, th, true);
    }
}
