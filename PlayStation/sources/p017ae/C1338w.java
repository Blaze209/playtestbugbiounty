package p017ae;

import kotlin.Metadata;
import p352wc.d;
import p367xc.b;

/* JADX INFO: renamed from: ae.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompletableDeferred.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0001\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0001\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\n8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lae/w;", "T", "Lae/D0;", "Lae/v;", "Lae/x0;", "parent", "<init>", "(Lae/x0;)V", "(Lwc/d;)Ljava/lang/Object;", "value", "", "d1", "(Ljava/lang/Object;)Z", "", "exception", "b1", "(Ljava/lang/Throwable;)Z", "E", "()Z", "onCancelComplete", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C1338w<T> extends D0 implements InterfaceC1336v<T> {
    public C1338w(InterfaceC1341x0 interfaceC1341x0) {
        super(true);
        N(interfaceC1341x0);
    }

    @Override // p017ae.D0
    public boolean E() {
        return true;
    }

    @Override // p017ae.U
    public Object T(d<? super T> dVar) throws Throwable {
        Object objJ = j(dVar);
        b.e();
        return objJ;
    }

    @Override // p017ae.InterfaceC1336v
    public boolean b1(Throwable exception) {
        return R(new A(exception, false, 2, null));
    }

    @Override // p017ae.InterfaceC1336v
    public boolean d1(T value) {
        return R(value);
    }
}
