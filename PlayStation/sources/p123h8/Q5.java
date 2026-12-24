package p123h8;

import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Q5 extends M4 implements Set {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient N5 f35986u;

    Q5() {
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
        return C2645b.a(this);
    }

    public final N5 n() {
        N5 n10 = this.f35986u;
        if (n10 != null) {
            return n10;
        }
        N5 n5O = o();
        this.f35986u = n5O;
        return n5O;
    }

    N5 o() {
        return N5.o(toArray());
    }
}
