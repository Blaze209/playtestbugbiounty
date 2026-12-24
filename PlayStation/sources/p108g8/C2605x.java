package p108g8;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: g8.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2605x implements Iterator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    Map.Entry f35277q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final /* synthetic */ Iterator f35278u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ C2616y f35279v;

    C2605x(C2616y c2616y, Iterator it) {
        this.f35278u = it;
        this.f35279v = c2616y;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f35278u.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f35278u.next();
        this.f35277q = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        C2529q.e(this.f35277q != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.f35277q.getValue();
        this.f35278u.remove();
        this.f35279v.f35289u.f34121w -= collection.size();
        collection.clear();
        this.f35277q = null;
    }
}
