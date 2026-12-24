package p108g8;

import java.util.Set;

/* JADX INFO: renamed from: g8.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2442i0 extends AbstractC2347a0 implements Set {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient AbstractC2407f0 f35038u;

    AbstractC2442i0() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return B0.b(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return B0.a(this);
    }

    public final AbstractC2407f0 o() {
        AbstractC2407f0 abstractC2407f0 = this.f35038u;
        if (abstractC2407f0 != null) {
            return abstractC2407f0;
        }
        AbstractC2407f0 abstractC2407f0P = p();
        this.f35038u = abstractC2407f0P;
        return abstractC2407f0P;
    }

    AbstractC2407f0 p() {
        Object[] array = toArray();
        int i10 = AbstractC2407f0.f34969v;
        return AbstractC2407f0.p(array, array.length);
    }
}
