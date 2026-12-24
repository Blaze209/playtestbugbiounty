package p352wc;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ContinuationInterceptor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u00052\u00020\u0001:\u0001\nJ)\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lwc/e;", "Lwc/g$b;", "T", "Lwc/d;", "continuation", "t", "(Lwc/d;)Lwc/d;", "Lqc/E;", "A", "(Lwc/d;)V", "b", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface e extends g.b {

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f48251q;

    /* JADX INFO: compiled from: ContinuationInterceptor.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        public static <E extends g.b> E a(e eVar, g.c<E> key) {
            E e10;
            l.g(key, "key");
            if (!(key instanceof b)) {
                if (e.INSTANCE != key) {
                    return null;
                }
                l.e(eVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return eVar;
            }
            b bVar = (b) key;
            if (!bVar.a(eVar.getKey()) || (e10 = (E) bVar.b(eVar)) == null) {
                return null;
            }
            return e10;
        }

        public static g b(e eVar, g.c<?> key) {
            l.g(key, "key");
            if (!(key instanceof b)) {
                return e.INSTANCE == key ? h.f48253q : eVar;
            }
            b bVar = (b) key;
            return (!bVar.a(eVar.getKey()) || bVar.b(eVar) == null) ? eVar : h.f48253q;
        }
    }

    /* JADX INFO: renamed from: wc.e$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ContinuationInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lwc/e$b;", "Lwc/g$c;", "Lwc/e;", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements g.c<e> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final /* synthetic */ Companion f48251q = new Companion();

        private Companion() {
        }
    }

    void A(d<?> continuation);

    <T> d<T> t(d<? super T> continuation);
}
