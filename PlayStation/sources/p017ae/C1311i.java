package p017ae;

import Fc.o;
import app.notifee.core.event.BlockStateEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p082ee.H;
import p082ee.x;
import p098fe.a;
import p098fe.b;
import p262qc.E;
import p352wc.d;
import p352wc.e;
import p352wc.g;
import p352wc.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: ae.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aI\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\u000b\u0010\f\u001aU\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\r*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\u000f\u0010\u0010\u001aO\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lae/M;", "Lwc/g;", "context", "Lae/O;", "start", "Lkotlin/Function2;", "Lwc/d;", "Lqc/E;", "", "block", "Lae/x0;", "c", "(Lae/M;Lwc/g;Lae/O;LFc/o;)Lae/x0;", "T", "Lae/U;", "a", "(Lae/M;Lwc/g;Lae/O;LFc/o;)Lae/U;", "e", "(Lwc/g;LFc/o;Lwc/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = BlockStateEvent.TYPE_CHANNEL_BLOCKED, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/BuildersKt")
public final /* synthetic */ class C1311i {
    public static final <T> U<T> a(M m10, g gVar, O o10, o<? super M, ? super d<? super T>, ? extends Object> oVar) {
        g gVarJ = H.j(m10, gVar);
        V f10 = o10.e() ? new F0(gVarJ, oVar) : new V(gVarJ, true);
        ((AbstractC1295a) f10).y0(o10, f10, oVar);
        return (U<T>) f10;
    }

    public static /* synthetic */ U b(M m10, g gVar, O o10, o oVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = h.f48253q;
        }
        if ((i10 & 2) != 0) {
            o10 = O.DEFAULT;
        }
        return C1307g.a(m10, gVar, o10, oVar);
    }

    public static final InterfaceC1341x0 c(M m10, g gVar, O o10, o<? super M, ? super d<? super E>, ? extends Object> oVar) {
        g gVarJ = H.j(m10, gVar);
        AbstractC1295a g10 = o10.e() ? new G0(gVarJ, oVar) : new O0(gVarJ, true);
        g10.y0(o10, g10, oVar);
        return g10;
    }

    public static /* synthetic */ InterfaceC1341x0 d(M m10, g gVar, O o10, o oVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = h.f48253q;
        }
        if ((i10 & 2) != 0) {
            o10 = O.DEFAULT;
        }
        return C1307g.c(m10, gVar, o10, oVar);
    }

    public static final <T> Object e(g gVar, o<? super M, ? super d<? super T>, ? extends Object> oVar, d<? super T> dVar) {
        Object objZ0;
        g context = dVar.getContext();
        g gVarK = H.k(context, gVar);
        A0.e(gVarK);
        if (gVarK == context) {
            x xVar = new x(gVarK, dVar);
            objZ0 = b.b(xVar, xVar, oVar);
        } else {
            e.Companion companion = e.INSTANCE;
            if (l.c(gVarK.b(companion), context.b(companion))) {
                W0 w10 = new W0(gVarK, dVar);
                g context2 = w10.getContext();
                Object objI = H.i(context2, null);
                try {
                    Object objB = b.b(w10, w10, oVar);
                    H.f(context2, objI);
                    objZ0 = objB;
                } catch (Throwable th) {
                    H.f(context2, objI);
                    throw th;
                }
            } else {
                Y y10 = new Y(gVarK, dVar);
                a.b(oVar, y10, y10);
                objZ0 = y10.z0();
            }
        }
        if (objZ0 == p367xc.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objZ0;
    }
}
