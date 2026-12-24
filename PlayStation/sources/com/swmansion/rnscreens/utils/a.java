package com.swmansion.rnscreens.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: ScreenDummyLayoutHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\f\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swmansion/rnscreens/utils/a;", "", "Lcom/swmansion/rnscreens/utils/b;", "cacheKey", "", "headerHeight", "<init>", "(Lcom/swmansion/rnscreens/utils/b;F)V", "key", "", "b", "(Lcom/swmansion/rnscreens/utils/b;)Z", "a", "Lcom/swmansion/rnscreens/utils/b;", "getCacheKey", "()Lcom/swmansion/rnscreens/utils/b;", "F", "()F", "c", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f30583d = new a(new CacheKey(Integer.MIN_VALUE, false), 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final CacheKey cacheKey;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float headerHeight;

    public a(CacheKey cacheKey, float f10) {
        l.g(cacheKey, "cacheKey");
        this.cacheKey = cacheKey;
        this.headerHeight = f10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getHeaderHeight() {
        return this.headerHeight;
    }

    public final boolean b(CacheKey key) {
        l.g(key, "key");
        return this.cacheKey.getFontSize() != Integer.MIN_VALUE && l.c(this.cacheKey, key);
    }
}
