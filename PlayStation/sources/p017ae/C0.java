package p017ae;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p082ee.n;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lae/C0;", "Lee/n;", "Lae/d0;", "Lae/s0;", "<init>", "()V", "Lqc/E;", "dispose", "", "toString", "()Ljava/lang/String;", "", "cause", "w", "(Ljava/lang/Throwable;)V", "Lae/D0;", "Lae/D0;", "u", "()Lae/D0;", "x", "(Lae/D0;)V", "job", "", "v", "()Z", "onCancelling", "c", "isActive", "Lae/I0;", "a", "()Lae/I0;", "list", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class C0 extends n implements InterfaceC1302d0, InterfaceC1331s0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public D0 job;

    @Override // p017ae.InterfaceC1331s0
    /* JADX INFO: renamed from: a */
    public I0 getList() {
        return null;
    }

    @Override // p017ae.InterfaceC1331s0
    /* JADX INFO: renamed from: c */
    public boolean getIsActive() {
        return true;
    }

    @Override // p017ae.InterfaceC1302d0
    public void dispose() {
        u().g0(this);
    }

    @Override // p082ee.n
    public String toString() {
        return Q.a(this) + '@' + Q.b(this) + "[job@" + Q.b(u()) + ']';
    }

    public final D0 u() {
        D0 d10 = this.job;
        if (d10 != null) {
            return d10;
        }
        l.u("job");
        return null;
    }

    public abstract boolean v();

    public abstract void w(Throwable cause);

    public final void x(D0 d10) {
        this.job = d10;
    }
}
