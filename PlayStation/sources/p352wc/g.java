package p352wc;

import Fc.o;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\bg\u0018\u00002\u00020\u0001:\u0002\u0006\u0013J*\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H¦\u0002¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00028\u00002\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\nH&¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u00002\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lwc/g;", "", "Lwc/g$b;", "E", "Lwc/g$c;", "key", "b", "(Lwc/g$c;)Lwc/g$b;", "R", "initial", "Lkotlin/Function2;", "operation", "I", "(Ljava/lang/Object;LFc/o;)Ljava/lang/Object;", "context", "j0", "(Lwc/g;)Lwc/g;", "L0", "(Lwc/g$c;)Lwc/g;", "c", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface g {

    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: wc.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CoroutineContext.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lwc/g;", "acc", "Lwc/g$b;", "element", "a", "(Lwc/g;Lwc/g$b;)Lwc/g;"}, k = 3, mv = {1, 9, 0})
        static final class C0570a extends n implements o<g, b, g> {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0570a f48252q = new C0570a();

            C0570a() {
                super(2);
            }

            @Override // Fc.o
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g invoke(g acc, b element) {
                p352wc.c cVar;
                l.g(acc, "acc");
                l.g(element, "element");
                g gVarL0 = acc.L0(element.getKey());
                h hVar = h.f48253q;
                if (gVarL0 == hVar) {
                    return element;
                }
                e.Companion bVar = e.INSTANCE;
                e eVar = (e) gVarL0.b(bVar);
                if (eVar == null) {
                    cVar = new p352wc.c(gVarL0, element);
                } else {
                    g gVarL1 = gVarL0.L0(bVar);
                    if (gVarL1 == hVar) {
                        return new p352wc.c(element, eVar);
                    }
                    cVar = new p352wc.c(new p352wc.c(gVarL1, element), eVar);
                }
                return cVar;
            }
        }

        public static g a(g gVar, g context) {
            l.g(context, "context");
            return context == h.f48253q ? gVar : (g) context.I(gVar, C0570a.f48252q);
        }
    }

    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J*\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lwc/g$b;", "Lwc/g;", "E", "Lwc/g$c;", "key", "b", "(Lwc/g$c;)Lwc/g$b;", "getKey", "()Lwc/g$c;", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface b extends g {

        /* JADX INFO: compiled from: CoroutineContext.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class a {
            public static <R> R a(b bVar, R r10, o<? super R, ? super b, ? extends R> operation) {
                l.g(operation, "operation");
                return operation.invoke(r10, bVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends b> E b(b bVar, c<E> key) {
                l.g(key, "key");
                if (!l.c(bVar.getKey(), key)) {
                    return null;
                }
                l.e(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static g c(b bVar, c<?> key) {
                l.g(key, "key");
                return l.c(bVar.getKey(), key) ? h.f48253q : bVar;
            }

            public static g d(b bVar, g context) {
                l.g(context, "context");
                return a.a(bVar, context);
            }
        }

        @Override // p352wc.g
        <E extends b> E b(c<E> key);

        c<?> getKey();
    }

    /* JADX INFO: compiled from: CoroutineContext.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lwc/g$c;", "Lwc/g$b;", "E", "", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface c<E extends b> {
    }

    <R> R I(R initial, o<? super R, ? super b, ? extends R> operation);

    g L0(c<?> key);

    <E extends b> E b(c<E> key);

    g j0(g context);
}
