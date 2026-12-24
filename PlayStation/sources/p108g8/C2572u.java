package p108g8;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: g8.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
final class C2572u extends AbstractC2486m0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ C2594w f35204q;

    C2572u(C2594w c2594w) {
        this.f35204q = c2594w;
    }

    @Override // p108g8.AbstractC2486m0
    final Map b() {
        return this.f35204q;
    }

    @Override // p108g8.AbstractC2486m0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Set setEntrySet = this.f35204q.f35258v.entrySet();
        setEntrySet.getClass();
        try {
            return setEntrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C2583v(this.f35204q);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        C2594w c2594w = this.f35204q;
        E.l(c2594w.f35259w, entry.getKey());
        return true;
    }
}
