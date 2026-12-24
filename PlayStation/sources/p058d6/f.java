package p058d6;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p009a6.a;

/* JADX INFO: compiled from: SingleThreadAsserter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"Ld6/f;", "", "<init>", "()V", "Lqc/E;", "a", "Ljava/lang/Thread;", "Ljava/lang/Thread;", "thread", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Thread thread;

    public final void a() {
        Thread threadCurrentThread = Thread.currentThread();
        if (this.thread == null) {
            this.thread = threadCurrentThread;
        }
        a.a(l.c(this.thread, threadCurrentThread));
    }
}
