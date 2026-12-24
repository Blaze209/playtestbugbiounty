package androidx.work;

import G2.i;
import G2.t;
import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements A2.a<t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f21141a = i.i("WrkMgrInitializer");

    @Override // A2.a
    public List<Class<? extends A2.a<?>>> b() {
        return Collections.emptyList();
    }

    @Override // A2.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public t a(Context context) {
        i.e().a(f21141a, "Initializing WorkManager with default configuration.");
        t.i(context, new a.b().a());
        return t.h(context);
    }
}
