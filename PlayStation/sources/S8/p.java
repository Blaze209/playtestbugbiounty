package S8;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Predicates.java */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: compiled from: Predicates.java */
    private static class b<T> implements o<T>, Serializable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final List<? extends o<? super T>> f7965q;

        @Override // S8.o
        public boolean apply(T t10) {
            for (int i10 = 0; i10 < this.f7965q.size(); i10++) {
                if (!this.f7965q.get(i10).apply(t10)) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f7965q.equals(((b) obj).f7965q);
            }
            return false;
        }

        public int hashCode() {
            return this.f7965q.hashCode() + 306654252;
        }

        public String toString() {
            return p.d("and", this.f7965q);
        }

        private b(List<? extends o<? super T>> list) {
            this.f7965q = list;
        }
    }

    public static <T> o<T> b(o<? super T> oVar, o<? super T> oVar2) {
        return new b(c((o) n.j(oVar), (o) n.j(oVar2)));
    }

    private static <T> List<o<? super T>> c(o<? super T> oVar, o<? super T> oVar2) {
        return Arrays.asList(oVar, oVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(String str, Iterable<?> iterable) {
        StringBuilder sb2 = new StringBuilder("Predicates.");
        sb2.append(str);
        sb2.append('(');
        boolean z10 = true;
        for (Object obj : iterable) {
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(obj);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }
}
