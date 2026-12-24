package p352wc;

import Fc.o;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.E;
import p367xc.b;

/* JADX INFO: compiled from: Continuation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"R", "T", "Lkotlin/Function2;", "Lwc/d;", "", "receiver", "completion", "Lqc/E;", "a", "(LFc/o;Ljava/lang/Object;Lwc/d;)V", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class f {
    public static final <R, T> void a(o<? super R, ? super d<? super T>, ? extends Object> oVar, R r10, d<? super T> completion) {
        l.g(oVar, "<this>");
        l.g(completion, "completion");
        d dVarC = b.c(b.a(oVar, r10, completion));
        p262qc.o.Companion companion = p262qc.o.INSTANCE;
        dVarC.resumeWith(p262qc.o.b(E.f45250a));
    }
}
