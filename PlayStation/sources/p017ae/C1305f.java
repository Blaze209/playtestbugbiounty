package p017ae;

import kotlin.Metadata;

/* JADX INFO: renamed from: ae.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lae/f;", "Lae/h0;", "Ljava/lang/Thread;", "thread", "<init>", "(Ljava/lang/Thread;)V", "B", "Ljava/lang/Thread;", "Z1", "()Ljava/lang/Thread;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1305f extends AbstractC1310h0 {

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final Thread thread;

    public C1305f(Thread thread) {
        this.thread = thread;
    }

    @Override // p017ae.AbstractC1312i0
    /* JADX INFO: renamed from: Z1, reason: from getter */
    protected Thread getThread() {
        return this.thread;
    }
}
