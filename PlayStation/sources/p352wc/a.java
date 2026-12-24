package p352wc;

import Fc.o;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lwc/a;", "Lwc/g$b;", "Lwc/g$c;", "key", "<init>", "(Lwc/g$c;)V", "q", "Lwc/g$c;", "getKey", "()Lwc/g$c;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class a implements g.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final g.c<?> key;

    public a(g.c<?> key) {
        l.g(key, "key");
        this.key = key;
    }

    @Override // p352wc.g
    public <R> R I(R r10, o<? super R, ? super g.b, ? extends R> oVar) {
        return (R) g.b.a.a(this, r10, oVar);
    }

    @Override // p352wc.g
    public g L0(g.c<?> cVar) {
        return g.b.a.c(this, cVar);
    }

    @Override // wc.g.b, p352wc.g
    public <E extends g.b> E b(g.c<E> cVar) {
        return (E) g.b.a.b(this, cVar);
    }

    @Override // wc.g.b
    public g.c<?> getKey() {
        return this.key;
    }

    @Override // p352wc.g
    public g j0(g gVar) {
        return g.b.a.d(this, gVar);
    }
}
