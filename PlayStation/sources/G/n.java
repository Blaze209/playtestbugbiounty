package G;

import A.U0;
import A.Z;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ThreadConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface n extends U0 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final Z.a<Executor> f2672J = Z.a.a("camerax.core.thread.backgroundExecutor", Executor.class);

    default Executor X(Executor executor) {
        return (Executor) h(f2672J, executor);
    }
}
