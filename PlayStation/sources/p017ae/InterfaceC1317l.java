package p017ae;

import Fc.p;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p262qc.E;
import p352wc.d;
import p352wc.g;

/* JADX INFO: renamed from: ae.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\bg\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002JO\u0010\f\u001a\u0004\u0018\u00010\u0005\"\b\b\u0001\u0010\u0003*\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052 \u0010\u000b\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007H'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0005H'¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0014\u001a\u00020\n2\u0018\u0010\u0013\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\n0\u0011j\u0002`\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\n*\u00020\u00162\u0006\u0010\u0004\u001a\u00028\u0000H'¢\u0006\u0004\b\u0017\u0010\u0018JC\u0010\u0019\u001a\u00020\n\"\b\b\u0001\u0010\u0003*\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012 \u0010\u000b\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007H&¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001d¨\u0006 "}, d2 = {"Lae/l;", "T", "Lwc/d;", "R", "value", "", "idempotent", "Lkotlin/Function3;", "", "Lwc/g;", "Lqc/E;", "onCancellation", "h", "(Ljava/lang/Object;Ljava/lang/Object;LFc/p;)Ljava/lang/Object;", "token", "o", "(Ljava/lang/Object;)V", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "m", "(Lkotlin/jvm/functions/Function1;)V", "Lae/J;", "i", "(Lae/J;Ljava/lang/Object;)V", "d", "(Ljava/lang/Object;LFc/p;)V", "", "c", "()Z", "isActive", "isCancelled", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface InterfaceC1317l<T> extends d<T> {
    boolean c();

    <R extends T> void d(R value, p<? super Throwable, ? super R, ? super g, E> onCancellation);

    <R extends T> Object h(R value, Object idempotent, p<? super Throwable, ? super R, ? super g, E> onCancellation);

    void i(J j10, T t10);

    boolean isCancelled();

    void m(Function1<? super Throwable, E> handler);

    void o(Object token);
}
