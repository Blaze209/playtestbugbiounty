package p017ae;

import java.util.concurrent.Executor;
import kotlin.Metadata;
import p352wc.h;

/* JADX INFO: renamed from: ae.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lae/b0;", "Ljava/util/concurrent/Executor;", "Lae/J;", "dispatcher", "<init>", "(Lae/J;)V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lqc/E;", "execute", "(Ljava/lang/Runnable;)V", "", "toString", "()Ljava/lang/String;", "q", "Lae/J;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ExecutorC1298b0 implements Executor {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final J dispatcher;

    public ExecutorC1298b0(J j10) {
        this.dispatcher = j10;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable block) {
        J j10 = this.dispatcher;
        h hVar = h.f48253q;
        if (j10.K1(hVar)) {
            this.dispatcher.J1(hVar, block);
        } else {
            block.run();
        }
    }

    public String toString() {
        return this.dispatcher.getName();
    }
}
