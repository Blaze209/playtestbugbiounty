package p133i3;

import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1434d;
import androidx.p018lifecycle.InterfaceC1444n;
import kotlin.Metadata;
import p017ae.InterfaceC1341x0;
import p238p3.q;
import p262qc.E;
import p352wc.d;
import p367xc.b;

/* JADX INFO: compiled from: RequestDelegate.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Li3/j;", "Li3/o;", "Landroidx/lifecycle/d;", "Landroidx/lifecycle/j;", "lifecycle", "Lae/x0;", "job", "<init>", "(Landroidx/lifecycle/j;Lae/x0;)V", "Lqc/E;", "start", "()V", "a", "(Lwc/d;)Ljava/lang/Object;", "e", "f", "Landroidx/lifecycle/n;", "owner", "onDestroy", "(Landroidx/lifecycle/n;)V", "q", "Landroidx/lifecycle/j;", "u", "Lae/x0;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j implements o, InterfaceC1434d {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final AbstractC1440j lifecycle;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1341x0 job;

    public j(AbstractC1440j abstractC1440j, InterfaceC1341x0 interfaceC1341x0) {
        this.lifecycle = abstractC1440j;
        this.job = interfaceC1341x0;
    }

    @Override // p133i3.o
    public Object a(d<? super E> dVar) {
        Object objA = q.a(this.lifecycle, dVar);
        return objA == b.e() ? objA : E.f45250a;
    }

    @Override // p133i3.o
    public void e() {
        this.lifecycle.c(this);
    }

    public void f() {
        InterfaceC1341x0.a.a(this.job, null, 1, null);
    }

    @Override // androidx.p018lifecycle.InterfaceC1434d
    public void onDestroy(InterfaceC1444n owner) {
        f();
    }

    @Override // p133i3.o
    public void start() {
        this.lifecycle.a(this);
    }
}
