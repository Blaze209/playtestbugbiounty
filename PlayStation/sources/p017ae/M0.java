package p017ae;

import kotlin.Metadata;
import p262qc.o;
import p262qc.p;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lae/M0;", "T", "Lae/C0;", "Lae/n;", "continuation", "<init>", "(Lae/n;)V", "", "cause", "Lqc/E;", "w", "(Ljava/lang/Throwable;)V", "x", "Lae/n;", "", "v", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class M0<T> extends C0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final C1321n<T> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public M0(C1321n<? super T> c1321n) {
        this.continuation = c1321n;
    }

    @Override // p017ae.C0
    public boolean v() {
        return false;
    }

    @Override // p017ae.C0
    public void w(Throwable cause) {
        Object objH = u().H();
        if (objH instanceof A) {
            C1321n<T> c1321n = this.continuation;
            o.Companion companion = o.INSTANCE;
            c1321n.resumeWith(o.b(p.a(((A) objH).cause)));
        } else {
            C1321n<T> c1321n2 = this.continuation;
            o.Companion companion2 = o.INSTANCE;
            c1321n2.resumeWith(o.b(E0.h(objH)));
        }
    }
}
