package p108g8;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes2.dex */
abstract class E extends G implements Serializable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient Map f34120v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private transient int f34121w;

    protected E(Map map) {
        C2529q.c(map.isEmpty());
        this.f34120v = map;
    }

    static /* bridge */ /* synthetic */ void l(E e10, Object obj) {
        Object objRemove;
        try {
            objRemove = e10.f34120v.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            e10.f34121w -= size;
        }
    }

    @Override // p108g8.InterfaceC2540r0
    public final boolean a(Object obj, Object obj2) {
        Collection collection = (Collection) this.f34120v.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f34121w++;
            return true;
        }
        Collection collectionE = e();
        if (!collectionE.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f34121w++;
        this.f34120v.put(obj, collectionE);
        return true;
    }

    @Override // p108g8.G
    final Map c() {
        return new C2594w(this, this.f34120v);
    }

    @Override // p108g8.G
    final Set d() {
        return new C2616y(this, this.f34120v);
    }

    abstract Collection e();

    abstract Collection f(Object obj, Collection collection);

    public final Collection h(Object obj) {
        Collection collectionE = (Collection) this.f34120v.get(obj);
        if (collectionE == null) {
            collectionE = e();
        }
        return f(obj, collectionE);
    }

    final List i(Object obj, List list, B b10) {
        return list instanceof RandomAccess ? new C2627z(this, obj, list, b10) : new D(this, obj, list, b10);
    }

    public final void m() {
        Iterator it = this.f34120v.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f34120v.clear();
        this.f34121w = 0;
    }
}
