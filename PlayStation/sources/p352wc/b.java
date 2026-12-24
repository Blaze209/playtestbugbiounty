package p352wc;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import wc.g.b;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00028\u00002\b\u0012\u0004\u0012\u00028\u00010\u0004B+\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u000e2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lwc/b;", "Lwc/g$b;", "B", "E", "Lwc/g$c;", "baseKey", "Lkotlin/Function1;", "safeCast", "<init>", "(Lwc/g$c;Lkotlin/jvm/functions/Function1;)V", "element", "b", "(Lwc/g$b;)Lwc/g$b;", "key", "", "a", "(Lwc/g$c;)Z", "q", "Lkotlin/jvm/functions/Function1;", "u", "Lwc/g$c;", "topmostKey", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class b<B extends g.b, E extends B> implements g.c<E> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final Function1<g.b, E> safeCast;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final g.c<?> topmostKey;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [wc.g$c<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.jvm.functions.Function1<? super wc.g$b, ? extends E extends B>, kotlin.jvm.functions.Function1<wc.g$b, E extends B>] */
    public b(g.c<B> baseKey, Function1<? super g.b, ? extends E> safeCast) {
        l.g(baseKey, "baseKey");
        l.g(safeCast, "safeCast");
        this.safeCast = safeCast;
        this.topmostKey = baseKey instanceof b ? (g.c<B>) ((b) baseKey).topmostKey : baseKey;
    }

    public final boolean a(g.c<?> key) {
        l.g(key, "key");
        return key == this || this.topmostKey == key;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lwc/g$b;)TE; */
    public final g.b b(g.b element) {
        l.g(element, "element");
        return (g.b) this.safeCast.invoke(element);
    }
}
