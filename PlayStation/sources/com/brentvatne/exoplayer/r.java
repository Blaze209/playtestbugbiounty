package com.brentvatne.exoplayer;

import android.content.Context;
import java.io.File;
import kotlin.Metadata;
import p085f1.InterfaceC2176g;

/* JADX INFO: compiled from: ReactExoplayerSimpleCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/brentvatne/exoplayer/r;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "cacheSize", "Lqc/E;", "b", "(Landroid/content/Context;I)V", "Lf1/v;", "factory", "Lf1/g$a;", "a", "(Lf1/v;)Lf1/g$a;", "Lg1/r;", "Lg1/r;", "simpleCache", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f23204a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static p101g1.r simpleCache;

    private r() {
    }

    public final InterfaceC2176g.a a(p085f1.v factory) {
        kotlin.jvm.internal.l.g(factory, "factory");
        if (simpleCache == null) {
            return factory;
        }
        p101g1.c.C0402c c0402c = new p101g1.c.C0402c();
        p101g1.r rVar = simpleCache;
        kotlin.jvm.internal.l.d(rVar);
        p101g1.c.C0402c c0402cE = c0402c.d(rVar).e(factory);
        kotlin.jvm.internal.l.f(c0402cE, "setUpstreamDataSourceFactory(...)");
        return c0402cE;
    }

    public final void b(Context context, int cacheSize) {
        kotlin.jvm.internal.l.g(context, "context");
        if (simpleCache != null || cacheSize <= 0) {
            return;
        }
        long j10 = 1024;
        simpleCache = new p101g1.r(new File(context.getCacheDir(), "RNVCache"), new p101g1.p(((long) cacheSize) * j10 * j10), new p069e1.c(context));
    }
}
