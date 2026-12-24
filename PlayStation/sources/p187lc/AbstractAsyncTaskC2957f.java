package p187lc;

import android.os.AsyncTask;

/* JADX INFO: renamed from: lc.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BranchAsyncTask.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractAsyncTaskC2957f<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {
    public final AsyncTask<Params, Progress, Result> a(Params... paramsArr) {
        try {
            return executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, paramsArr);
        } catch (Exception e10) {
            C2961j.j("Caught Exception " + e10.getMessage());
            return execute(paramsArr);
        }
    }
}
