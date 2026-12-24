package p017ae;

import Fc.o;
import kotlin.Metadata;
import kotlin.jvm.internal.C;
import p352wc.d;
import p352wc.e;
import p352wc.g;
import p352wc.h;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001a\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013*\u00020\u0016H\u0080\u0010¢\u0006\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u0019*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lae/M;", "Lwc/g;", "context", "j", "(Lae/M;Lwc/g;)Lwc/g;", "addedContext", "k", "(Lwc/g;Lwc/g;)Lwc/g;", "", "h", "(Lwc/g;)Z", "originalContext", "appendContext", "isNewCoroutine", "d", "(Lwc/g;Lwc/g;Z)Lwc/g;", "Lwc/d;", "", "oldValue", "Lae/W0;", "m", "(Lwc/d;Lwc/g;Ljava/lang/Object;)Lae/W0;", "Lkotlin/coroutines/jvm/internal/e;", "l", "(Lkotlin/coroutines/jvm/internal/e;)Lae/W0;", "", "g", "(Lwc/g;)Ljava/lang/String;", "coroutineName", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class H {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    private static final g d(g gVar, g gVar2, final boolean z10) {
        boolean zH = h(gVar);
        boolean zH2 = h(gVar2);
        if (!zH && !zH2) {
            return gVar.j0(gVar2);
        }
        final C c10 = new C();
        c10.f38641q = gVar2;
        h hVar = h.f48253q;
        g gVar3 = (g) gVar.I(hVar, new o() { // from class: ae.F
            @Override // Fc.o
            public final Object invoke(Object obj, Object obj2) {
                return H.e(c10, z10, (g) obj, (g.b) obj2);
            }
        });
        if (zH2) {
            c10.f38641q = ((g) c10.f38641q).I(hVar, new o() { // from class: ae.G
                @Override // Fc.o
                public final Object invoke(Object obj, Object obj2) {
                    return H.f((g) obj, (g.b) obj2);
                }
            });
        }
        return gVar3.j0((g) c10.f38641q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, wc.g] */
    public static final g e(C c10, boolean z10, g gVar, g.b bVar) {
        if (!(bVar instanceof D)) {
            return gVar.j0(bVar);
        }
        g.b bVarB = ((g) c10.f38641q).b(bVar.getKey());
        if (bVarB == null) {
            return gVar.j0(z10 ? ((D) bVar).T0() : (D) bVar);
        }
        c10.f38641q = ((g) c10.f38641q).L0(bVar.getKey());
        return gVar.j0(((D) bVar).D(bVarB));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g f(g gVar, g.b bVar) {
        return bVar instanceof D ? gVar.j0(((D) bVar).T0()) : gVar.j0(bVar);
    }

    public static final String g(g gVar) {
        return null;
    }

    private static final boolean h(g gVar) {
        return ((Boolean) gVar.I(Boolean.FALSE, new o() { // from class: ae.E
            @Override // Fc.o
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(H.i(((Boolean) obj).booleanValue(), (g.b) obj2));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(boolean z10, g.b bVar) {
        return z10 || (bVar instanceof D);
    }

    public static final g j(M m10, g gVar) {
        g gVarD = d(m10.getCoroutineContext(), gVar, true);
        return (gVarD == C1300c0.a() || gVarD.b(e.INSTANCE) != null) ? gVarD : gVarD.j0(C1300c0.a());
    }

    public static final g k(g gVar, g gVar2) {
        return !h(gVar2) ? gVar.j0(gVar2) : d(gVar, gVar2, false);
    }

    public static final W0<?> l(kotlin.coroutines.jvm.internal.e eVar) {
        while (!(eVar instanceof Y) && (eVar = eVar.getCallerFrame()) != null) {
            if (eVar instanceof W0) {
                return (W0) eVar;
            }
        }
        return null;
    }

    public static final W0<?> m(d<?> dVar, g gVar, Object obj) {
        if (!(dVar instanceof kotlin.coroutines.jvm.internal.e) || gVar.b(X0.f13464q) == null) {
            return null;
        }
        W0<?> w0L = l((kotlin.coroutines.jvm.internal.e) dVar);
        if (w0L != null) {
            w0L.A0(gVar, obj);
        }
        return w0L;
    }
}
