package p017ae;

import Fc.o;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.h;
import p098fe.b;
import p352wc.d;

/* JADX INFO: compiled from: Supervisor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aG\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lae/x0;", "parent", "Lae/y;", "a", "(Lae/x0;)Lae/y;", "R", "Lkotlin/Function2;", "Lae/M;", "Lwc/d;", "", "block", "c", "(LFc/o;Lwc/d;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class R0 {
    public static final InterfaceC1342y a(InterfaceC1341x0 interfaceC1341x0) {
        return new Q0(interfaceC1341x0);
    }

    public static /* synthetic */ InterfaceC1342y b(InterfaceC1341x0 interfaceC1341x0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC1341x0 = null;
        }
        return a(interfaceC1341x0);
    }

    public static final <R> Object c(o<? super M, ? super d<? super R>, ? extends Object> oVar, d<? super R> dVar) {
        P0 p10 = new P0(dVar.getContext(), dVar);
        Object objB = b.b(p10, p10, oVar);
        if (objB == p367xc.b.e()) {
            h.c(dVar);
        }
        return objB;
    }
}
