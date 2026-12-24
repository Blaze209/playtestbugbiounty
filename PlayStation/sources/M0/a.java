package M0;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Executor {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Handler f5756q;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f5756q.post(runnable);
    }
}
