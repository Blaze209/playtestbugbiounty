package E3;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: BaseAnimatableValue.java */
/* JADX INFO: loaded from: classes.dex */
abstract class p<V, O> implements o<V, O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<L3.a<V>> f2037a;

    p(List<L3.a<V>> list) {
        this.f2037a = list;
    }

    @Override // E3.o
    public boolean i() {
        if (this.f2037a.isEmpty()) {
            return true;
        }
        return this.f2037a.size() == 1 && this.f2037a.get(0).i();
    }

    @Override // E3.o
    public List<L3.a<V>> k() {
        return this.f2037a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f2037a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f2037a.toArray()));
        }
        return sb2.toString();
    }
}
