package P4;

import L4.k;

/* JADX INFO: compiled from: RefCountCloseableReference.java */
/* JADX INFO: loaded from: classes.dex */
public class g<T> extends a<T> {
    private g(i<T> iVar, a.c cVar, Throwable th) {
        super(iVar, cVar, th);
    }

    @Override // P4.a
    /* JADX INFO: renamed from: S */
    public a<T> clone() {
        k.i(B0());
        return new g(this.f7115u, this.f7116v, this.f7117w);
    }

    g(T t10, h<T> hVar, a.c cVar, Throwable th) {
        super(t10, hVar, cVar, th, false);
    }
}
