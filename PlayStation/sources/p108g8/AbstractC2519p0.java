package p108g8;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: renamed from: g8.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC2519p0 extends AbstractMap {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient Set f35143q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient Collection f35144u;

    AbstractC2519p0() {
    }

    abstract Set a();

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f35143q;
        if (set != null) {
            return set;
        }
        Set setA = a();
        this.f35143q = setA;
        return setA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f35144u;
        if (collection != null) {
            return collection;
        }
        C2508o0 c2508o0 = new C2508o0(this);
        this.f35144u = c2508o0;
        return c2508o0;
    }
}
