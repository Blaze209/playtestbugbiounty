package Td;

/* JADX INFO: compiled from: AttributeArrayOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e<K, T> extends AbstractC1095a<K, T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c<T> f8867q;

    protected e(c<T> arrayMap) {
        kotlin.jvm.internal.l.g(arrayMap, "arrayMap");
        this.f8867q = arrayMap;
    }

    @Override // Td.AbstractC1095a
    protected final c<T> b() {
        return this.f8867q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Td.AbstractC1095a
    protected final void n(String keyQualifiedName, T value) {
        kotlin.jvm.internal.l.g(keyQualifiedName, "keyQualifiedName");
        kotlin.jvm.internal.l.g(value, "value");
        int iE = c().e(keyQualifiedName);
        int iB = this.f8867q.b();
        if (iB == 0) {
            this.f8867q = new o(value, iE);
            return;
        }
        if (iB == 1) {
            c<T> cVar = this.f8867q;
            kotlin.jvm.internal.l.e(cVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
            o oVar = (o) cVar;
            if (oVar.m() == iE) {
                this.f8867q = new o(value, iE);
                return;
            } else {
                d dVar = new d();
                this.f8867q = dVar;
                dVar.c(oVar.m(), oVar.n());
            }
        }
        this.f8867q.c(iE, value);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e() {
        i iVar = i.f8880q;
        kotlin.jvm.internal.l.e(iVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(iVar);
    }
}
