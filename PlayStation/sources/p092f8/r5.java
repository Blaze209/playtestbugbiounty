package p092f8;

import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r5 extends k5 implements Set {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private transient o5 f33534u;

    r5() {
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
        return C2209f.a(this);
    }

    public final o5 n() {
        o5 o5Var = this.f33534u;
        if (o5Var != null) {
            return o5Var;
        }
        o5 o5VarO = o();
        this.f33534u = o5VarO;
        return o5VarO;
    }

    o5 o() {
        return o5.o(toArray());
    }
}
