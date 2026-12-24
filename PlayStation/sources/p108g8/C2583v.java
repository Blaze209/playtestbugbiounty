package p108g8;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: g8.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2583v implements Iterator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Iterator f35218q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Collection f35219u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ C2594w f35220v;

    C2583v(C2594w c2594w) {
        this.f35220v = c2594w;
        this.f35218q = c2594w.f35258v.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f35218q.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f35218q.next();
        this.f35219u = (Collection) entry.getValue();
        Object key = entry.getKey();
        return new C2359b0(key, this.f35220v.f35259w.f(key, (Collection) entry.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        C2529q.e(this.f35219u != null, "no calls to next() since the last call to remove()");
        this.f35218q.remove();
        this.f35220v.f35259w.f34121w -= this.f35219u.size();
        this.f35219u.clear();
        this.f35219u = null;
    }
}
