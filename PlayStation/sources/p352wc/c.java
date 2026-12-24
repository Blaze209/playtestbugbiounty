package p352wc;

import Fc.o;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00028\u00002\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\u00012\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\u000bJ\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lwc/c;", "Lwc/g;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "left", "Lwc/g$b;", "element", "<init>", "(Lwc/g;Lwc/g$b;)V", "", "e", "()I", "", "a", "(Lwc/g$b;)Z", "context", "d", "(Lwc/c;)Z", "E", "Lwc/g$c;", "key", "b", "(Lwc/g$c;)Lwc/g$b;", "R", "initial", "Lkotlin/Function2;", "operation", "I", "(Ljava/lang/Object;LFc/o;)Ljava/lang/Object;", "L0", "(Lwc/g$c;)Lwc/g;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "q", "Lwc/g;", "u", "Lwc/g$b;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c implements g, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final g left;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final g.b element;

    /* JADX INFO: compiled from: CoroutineContextImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "acc", "Lwc/g$b;", "element", "a", "(Ljava/lang/String;Lwc/g$b;)Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
    static final class a extends n implements o<String, g.b, String> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f48249q = new a();

        a() {
            super(2);
        }

        @Override // Fc.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String acc, g.b element) {
            l.g(acc, "acc");
            l.g(element, "element");
            if (acc.length() == 0) {
                return element.toString();
            }
            return acc + ", " + element;
        }
    }

    public c(g left, g.b element) {
        l.g(left, "left");
        l.g(element, "element");
        this.left = left;
        this.element = element;
    }

    private final boolean a(g.b element) {
        return l.c(b(element.getKey()), element);
    }

    private final boolean d(c context) {
        while (a(context.element)) {
            g gVar = context.left;
            if (!(gVar instanceof c)) {
                l.e(gVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return a((g.b) gVar);
            }
            context = (c) gVar;
        }
        return false;
    }

    private final int e() {
        int i10 = 2;
        c cVar = this;
        while (true) {
            g gVar = cVar.left;
            cVar = gVar instanceof c ? (c) gVar : null;
            if (cVar == null) {
                return i10;
            }
            i10++;
        }
    }

    @Override // p352wc.g
    public <R> R I(R initial, o<? super R, ? super g.b, ? extends R> operation) {
        l.g(operation, "operation");
        return operation.invoke((Object) this.left.I(initial, operation), this.element);
    }

    @Override // p352wc.g
    public g L0(g.c<?> key) {
        l.g(key, "key");
        if (this.element.b(key) != null) {
            return this.left;
        }
        g gVarL0 = this.left.L0(key);
        if (gVarL0 == this.left) {
            return this;
        }
        return gVarL0 == h.f48253q ? this.element : new c(gVarL0, this.element);
    }

    @Override // p352wc.g
    public <E extends g.b> E b(g.c<E> key) {
        l.g(key, "key");
        c cVar = this;
        while (true) {
            E e10 = (E) cVar.element.b(key);
            if (e10 != null) {
                return e10;
            }
            g gVar = cVar.left;
            if (!(gVar instanceof c)) {
                return (E) gVar.b(key);
            }
            cVar = (c) gVar;
        }
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof c) {
                c cVar = (c) other;
                if (cVar.e() != e() || !cVar.d(this)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.left.hashCode() + this.element.hashCode();
    }

    @Override // p352wc.g
    public g j0(g gVar) {
        return g.a.a(this, gVar);
    }

    public String toString() {
        return '[' + ((String) I("", a.f48249q)) + ']';
    }
}
