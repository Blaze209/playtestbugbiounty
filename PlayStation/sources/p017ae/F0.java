package p017ae;

import Fc.o;
import kotlin.Metadata;
import p098fe.a;
import p262qc.E;
import p352wc.d;
import p352wc.g;
import p367xc.b;

/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lae/F0;", "T", "Lae/V;", "Lwc/g;", "parentContext", "Lkotlin/Function2;", "Lae/M;", "Lwc/d;", "", "block", "<init>", "(Lwc/g;LFc/o;)V", "Lqc/E;", "c0", "()V", "w", "Lwc/d;", "continuation", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class F0<T> extends V<T> {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final d<E> continuation;

    public F0(g gVar, o<? super M, ? super d<? super T>, ? extends Object> oVar) {
        super(gVar, false);
        this.continuation = b.a(oVar, this, this);
    }

    @Override // p017ae.D0
    protected void c0() throws Throwable {
        a.c(this.continuation, this);
    }
}
