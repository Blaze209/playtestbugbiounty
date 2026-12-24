package p017ae;

import Fc.o;
import app.notifee.core.event.BlockStateEvent;
import kotlin.Metadata;
import p352wc.d;
import p352wc.e;
import p352wc.g;

/* JADX INFO: renamed from: ae.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aN\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Lwc/g;", "context", "Lkotlin/Function2;", "Lae/M;", "Lwc/d;", "", "block", "a", "(Lwc/g;LFc/o;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = BlockStateEvent.TYPE_CHANNEL_BLOCKED, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/BuildersKt")
final /* synthetic */ class C1309h {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    public static final <T> T a(g gVar, o<? super M, ? super d<? super T>, ? extends Object> oVar) {
        AbstractC1308g0 abstractC1308g0A;
        g gVarJ;
        Thread threadCurrentThread = Thread.currentThread();
        e eVar = (e) gVar.b(e.INSTANCE);
        if (eVar == null) {
            abstractC1308g0A = T0.f13457a.b();
            gVarJ = H.j(C1328q0.f13505q, gVar.j0(abstractC1308g0A));
        } else {
            AbstractC1308g0 abstractC1308g0 = eVar instanceof AbstractC1308g0 ? (AbstractC1308g0) eVar : null;
            if (abstractC1308g0 == null) {
                abstractC1308g0A = T0.f13457a.a();
            } else {
                AbstractC1308g0 abstractC1308g1 = abstractC1308g0.Y1() ? abstractC1308g0 : null;
                if (abstractC1308g1 == null) {
                    abstractC1308g0A = T0.f13457a.a();
                } else {
                    abstractC1308g0A = abstractC1308g1;
                }
            }
            gVarJ = H.j(C1328q0.f13505q, gVar);
        }
        C1303e c1303e = new C1303e(gVarJ, threadCurrentThread, abstractC1308g0A);
        c1303e.y0(O.DEFAULT, c1303e, oVar);
        return (T) c1303e.z0();
    }
}
