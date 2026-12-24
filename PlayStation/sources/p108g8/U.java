package p108g8;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class U extends AbstractCollection {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ V f34459q;

    U(V v10) {
        this.f34459q = v10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f34459q.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        V v10 = this.f34459q;
        Map mapP = v10.p();
        return mapP != null ? mapP.values().iterator() : new N(v10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f34459q.size();
    }
}
