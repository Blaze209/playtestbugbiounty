package p017ae;

import kotlin.Metadata;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lae/J0;", "Lae/d0;", "Lae/s;", "<init>", "()V", "Lqc/E;", "dispose", "", "cause", "", "b", "(Ljava/lang/Throwable;)Z", "", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class J0 implements InterfaceC1302d0, InterfaceC1330s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final J0 f13440q = new J0();

    private J0() {
    }

    @Override // p017ae.InterfaceC1330s
    public boolean b(Throwable cause) {
        return false;
    }

    public String toString() {
        return "NonDisposableHandle";
    }

    @Override // p017ae.InterfaceC1302d0
    public void dispose() {
    }
}
