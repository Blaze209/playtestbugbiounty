package G2;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.impl.E;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: WorkManager.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AddedAbstractMethod"})
public abstract class t {

    /* JADX INFO: compiled from: WorkManager.java */
    public enum a {
        NOT_APPLIED,
        APPLIED_IMMEDIATELY,
        APPLIED_FOR_NEXT_RUN
    }

    protected t() {
    }

    public static t h(Context context) {
        return E.q(context);
    }

    public static void i(Context context, androidx.work.a aVar) {
        E.i(context, aVar);
    }

    public abstract l a(String str);

    public abstract l b(String str);

    public final l c(u uVar) {
        return d(Collections.singletonList(uVar));
    }

    public abstract l d(List<? extends u> list);

    public abstract l e(String str, c cVar, n nVar);

    public l f(String str, d dVar, k kVar) {
        return g(str, dVar, Collections.singletonList(kVar));
    }

    public abstract l g(String str, d dVar, List<k> list);

    public abstract l j();
}
