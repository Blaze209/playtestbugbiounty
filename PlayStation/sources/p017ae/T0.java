package p017ae;

import kotlin.Metadata;
import p082ee.A;
import p082ee.I;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0010\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\fj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\t\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0011"}, d2 = {"Lae/T0;", "", "<init>", "()V", "Lae/g0;", "a", "()Lae/g0;", "Lqc/E;", "c", "eventLoop", "d", "(Lae/g0;)V", "Ljava/lang/ThreadLocal;", "Lkotlinx/coroutines/internal/CommonThreadLocal;", "b", "Ljava/lang/ThreadLocal;", "ref", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T0 f13457a = new T0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final ThreadLocal<AbstractC1308g0> ref = I.a(new A("ThreadLocalEventLoop"));

    private T0() {
    }

    public final AbstractC1308g0 a() {
        return ref.get();
    }

    public final AbstractC1308g0 b() {
        ThreadLocal<AbstractC1308g0> threadLocal = ref;
        AbstractC1308g0 abstractC1308g0 = threadLocal.get();
        if (abstractC1308g0 != null) {
            return abstractC1308g0;
        }
        AbstractC1308g0 abstractC1308g0A = C1314j0.a();
        threadLocal.set(abstractC1308g0A);
        return abstractC1308g0A;
    }

    public final void c() {
        ref.set(null);
    }

    public final void d(AbstractC1308g0 eventLoop) {
        ref.set(eventLoop);
    }
}
