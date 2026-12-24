package p133i3;

import V2.r;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1434d;
import androidx.p018lifecycle.InterfaceC1443m;
import androidx.p018lifecycle.InterfaceC1444n;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import p017ae.InterfaceC1341x0;
import p193m3.b;
import p238p3.q;
import p262qc.E;
import p352wc.d;

/* JADX INFO: compiled from: RequestDelegate.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Li3/t;", "Li3/o;", "Landroidx/lifecycle/d;", "LV2/r;", "imageLoader", "Li3/f;", "initialRequest", "Lm3/b;", "target", "Landroidx/lifecycle/j;", "lifecycle", "Lae/x0;", "job", "<init>", "(LV2/r;Li3/f;Lm3/b;Landroidx/lifecycle/j;Lae/x0;)V", "Lqc/E;", "g", "()V", "d", "start", "a", "(Lwc/d;)Ljava/lang/Object;", "f", "Landroidx/lifecycle/n;", "owner", "onDestroy", "(Landroidx/lifecycle/n;)V", "q", "LV2/r;", "u", "Li3/f;", "v", "Lm3/b;", "w", "Landroidx/lifecycle/j;", "x", "Lae/x0;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t implements o, InterfaceC1434d {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final r imageLoader;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final ImageRequest initialRequest;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final b<?> target;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final AbstractC1440j lifecycle;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1341x0 job;

    public t(r rVar, ImageRequest imageRequest, b<?> bVar, AbstractC1440j abstractC1440j, InterfaceC1341x0 interfaceC1341x0) {
        this.imageLoader = rVar;
        this.initialRequest = imageRequest;
        this.target = bVar;
        this.lifecycle = abstractC1440j;
        this.job = interfaceC1341x0;
    }

    @Override // p133i3.o
    public Object a(d<? super E> dVar) {
        AbstractC1440j abstractC1440j = this.lifecycle;
        if (abstractC1440j == null) {
            return E.f45250a;
        }
        Object objA = q.a(abstractC1440j, dVar);
        return objA == p367xc.b.e() ? objA : E.f45250a;
    }

    @Override // p133i3.o
    public void d() {
        if (this.target.b().isAttachedToWindow()) {
            return;
        }
        v.a(this.target.b()).c(this);
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    public void f() {
        AbstractC1440j abstractC1440j;
        InterfaceC1341x0.a.a(this.job, null, 1, null);
        b<?> bVar = this.target;
        if ((bVar instanceof InterfaceC1443m) && (abstractC1440j = this.lifecycle) != null) {
            abstractC1440j.c((InterfaceC1443m) bVar);
        }
        AbstractC1440j abstractC1440j2 = this.lifecycle;
        if (abstractC1440j2 != null) {
            abstractC1440j2.c(this);
        }
    }

    public final void g() {
        this.imageLoader.b(this.initialRequest);
    }

    @Override // androidx.p018lifecycle.InterfaceC1434d
    public void onDestroy(InterfaceC1444n owner) {
        v.a(this.target.b()).a();
    }

    @Override // p133i3.o
    public void start() {
        AbstractC1440j abstractC1440j;
        AbstractC1440j abstractC1440j2 = this.lifecycle;
        if (abstractC1440j2 != null) {
            abstractC1440j2.a(this);
        }
        b<?> bVar = this.target;
        if ((bVar instanceof InterfaceC1443m) && (abstractC1440j = this.lifecycle) != null) {
            q.b(abstractC1440j, (InterfaceC1443m) bVar);
        }
        v.a(this.target.b()).c(this);
    }
}
