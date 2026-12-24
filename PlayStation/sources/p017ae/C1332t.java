package p017ae;

import kotlin.Metadata;

/* JADX INFO: renamed from: ae.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lae/t;", "Lae/C0;", "Lae/s;", "Lae/u;", "childJob", "<init>", "(Lae/u;)V", "", "cause", "Lqc/E;", "w", "(Ljava/lang/Throwable;)V", "", "b", "(Ljava/lang/Throwable;)Z", "x", "Lae/u;", "v", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C1332t extends C0 implements InterfaceC1330s {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public final InterfaceC1334u childJob;

    public C1332t(InterfaceC1334u interfaceC1334u) {
        this.childJob = interfaceC1334u;
    }

    @Override // p017ae.InterfaceC1330s
    public boolean b(Throwable cause) {
        return u().u(cause);
    }

    @Override // p017ae.C0
    public boolean v() {
        return true;
    }

    @Override // p017ae.C0
    public void w(Throwable cause) {
        this.childJob.m0(u());
    }
}
