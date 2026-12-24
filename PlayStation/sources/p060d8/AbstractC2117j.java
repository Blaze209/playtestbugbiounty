package p060d8;

import java.util.Set;

/* JADX INFO: renamed from: d8.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2117j extends AbstractC2110c implements Set {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient AbstractC2113f f31063u;

    AbstractC2117j() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return r.a(this);
    }

    public final AbstractC2113f n() {
        AbstractC2113f abstractC2113f = this.f31063u;
        if (abstractC2113f != null) {
            return abstractC2113f;
        }
        AbstractC2113f abstractC2113fO = o();
        this.f31063u = abstractC2113fO;
        return abstractC2113fO;
    }

    AbstractC2113f o() {
        Object[] array = toArray();
        int i10 = AbstractC2113f.f31053v;
        return AbstractC2113f.o(array, array.length);
    }
}
