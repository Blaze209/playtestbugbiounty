package G9;

import M7.C0860j;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p060d8.AbstractExecutorServiceC2127u;

/* JADX INFO: renamed from: G9.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0729j extends AbstractExecutorServiceC2127u {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ThreadLocal f3358u = new ThreadLocal();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ThreadPoolExecutor f3359q;

    public C0729j() {
        final ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: G9.w
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(final Runnable runnable) {
                return threadFactoryDefaultThreadFactory.newThread(new Runnable() { // from class: G9.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0729j.A(runnable);
                    }
                });
            }
        });
        this.f3359q = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    static /* synthetic */ void A(Runnable runnable) {
        f3358u.set(new ArrayDeque());
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void D(Deque deque, Runnable runnable) {
        C0860j.l(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = (Runnable) deque.peekFirst();
            } while (runnable != null);
        }
    }

    @Override // p060d8.c0
    protected final /* synthetic */ Object b() {
        return this.f3359q;
    }

    @Override // p060d8.AbstractExecutorServiceC2127u
    protected final ExecutorService c() {
        return this.f3359q;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        Deque deque = (Deque) f3358u.get();
        if (deque == null || deque.size() > 1) {
            this.f3359q.execute(new Runnable() { // from class: G9.v
                @Override // java.lang.Runnable
                public final void run() {
                    C0729j.D((Deque) C0729j.f3358u.get(), runnable);
                }
            });
        } else {
            D(deque, runnable);
        }
    }
}
