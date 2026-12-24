package p017ae;

import app.notifee.core.event.BlockStateEvent;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2926j;
import p262qc.E;
import p352wc.g;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\u0011\u001a\u00020\u0010*\u00020\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0013\u001a\u00020\u0010*\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0015\u001a\u00020\u0010*\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016\"\u0015\u0010\u0019\u001a\u00020\u0001*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u0015\u0010\u001c\u001a\u00020\u0000*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lae/x0;", "", "invokeImmediately", "Lae/C0;", "handler", "Lae/d0;", "g", "(Lae/x0;ZLae/C0;)Lae/d0;", "parent", "Lae/y;", "a", "(Lae/x0;)Lae/y;", "Lwc/g;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "Lqc/E;", "c", "(Lwc/g;Ljava/util/concurrent/CancellationException;)V", "d", "(Lae/x0;)V", "e", "(Lwc/g;)V", "i", "(Lwc/g;)Z", "isActive", "f", "(Lwc/g;)Lae/x0;", "job", "kotlinx-coroutines-core"}, k = BlockStateEvent.TYPE_CHANNEL_BLOCKED, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/JobKt")
final /* synthetic */ class B0 {

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends C2926j implements Function1<Throwable, E> {
        a(Object obj) {
            super(1, obj, C0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        public final void h(Throwable th) {
            ((C0) this.receiver).w(th);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ E invoke(Throwable th) {
            h(th);
            return E.f45250a;
        }
    }

    public static final InterfaceC1342y a(InterfaceC1341x0 interfaceC1341x0) {
        return new C1345z0(interfaceC1341x0);
    }

    public static /* synthetic */ InterfaceC1342y b(InterfaceC1341x0 interfaceC1341x0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC1341x0 = null;
        }
        return A0.a(interfaceC1341x0);
    }

    public static final void c(g gVar, CancellationException cancellationException) {
        InterfaceC1341x0 interfaceC1341x0 = (InterfaceC1341x0) gVar.b(InterfaceC1341x0.INSTANCE);
        if (interfaceC1341x0 != null) {
            interfaceC1341x0.w1(cancellationException);
        }
    }

    public static final void d(InterfaceC1341x0 interfaceC1341x0) {
        if (!interfaceC1341x0.c()) {
            throw interfaceC1341x0.i0();
        }
    }

    public static final void e(g gVar) {
        InterfaceC1341x0 interfaceC1341x0 = (InterfaceC1341x0) gVar.b(InterfaceC1341x0.INSTANCE);
        if (interfaceC1341x0 != null) {
            A0.d(interfaceC1341x0);
        }
    }

    public static final InterfaceC1341x0 f(g gVar) {
        InterfaceC1341x0 interfaceC1341x0 = (InterfaceC1341x0) gVar.b(InterfaceC1341x0.INSTANCE);
        if (interfaceC1341x0 != null) {
            return interfaceC1341x0;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + gVar).toString());
    }

    public static final InterfaceC1302d0 g(InterfaceC1341x0 interfaceC1341x0, boolean z10, C0 c10) {
        return interfaceC1341x0 instanceof D0 ? ((D0) interfaceC1341x0).O(z10, c10) : interfaceC1341x0.e0(c10.v(), z10, new a(c10));
    }

    public static /* synthetic */ InterfaceC1302d0 h(InterfaceC1341x0 interfaceC1341x0, boolean z10, C0 c10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return A0.g(interfaceC1341x0, z10, c10);
    }

    public static final boolean i(g gVar) {
        InterfaceC1341x0 interfaceC1341x0 = (InterfaceC1341x0) gVar.b(InterfaceC1341x0.INSTANCE);
        if (interfaceC1341x0 != null) {
            return interfaceC1341x0.c();
        }
        return true;
    }
}
