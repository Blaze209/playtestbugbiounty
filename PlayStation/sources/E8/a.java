package E8;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: MaterialBackAnimationHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<V extends View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeInterpolator f2073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final V f2074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f2075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f2076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f2077e;

    public a(V v10) {
        this.f2074b = v10;
        Context context = v10.getContext();
        this.f2073a = e.g(context, p243p8.b.f42491S, androidx.core.view.animation.a.a(0.0f, 0.0f, 0.0f, 1.0f));
        this.f2075c = e.f(context, p243p8.b.f42481I, 300);
        this.f2076d = e.f(context, p243p8.b.f42484L, 150);
        this.f2077e = e.f(context, p243p8.b.f42483K, 100);
    }
}
