package com.brentvatne.exoplayer;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactExoplayerLoadErrorHandlingPolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/brentvatne/exoplayer/t;", "LC1/j;", "", "minLoadRetryCount", "<init>", "(I)V", "LC1/k$c;", "loadErrorInfo", "", "a", "(LC1/k$c;)J", "dataType", "d", "(I)I", "b", "I", "react-native-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1863t extends C1.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int minLoadRetryCount;

    public C1863t(int i10) {
        super(i10);
        this.minLoadRetryCount = i10;
    }

    @Override // C1.j, C1.k
    public long a(C1.k.c loadErrorInfo) {
        kotlin.jvm.internal.l.g(loadErrorInfo, "loadErrorInfo");
        String message = loadErrorInfo.f1222c.getMessage();
        if ((loadErrorInfo.f1222c instanceof p085f1.w) && message != null && (kotlin.jvm.internal.l.c(message, "Unable to connect") || kotlin.jvm.internal.l.c(message, "Software caused connection abort"))) {
            return 1000L;
        }
        int i10 = loadErrorInfo.f1223d;
        if (i10 < this.minLoadRetryCount) {
            return Math.min(((long) (i10 - 1)) * 1000, 5000L);
        }
        return -9223372036854775807L;
    }

    @Override // C1.j, C1.k
    public int d(int dataType) {
        return Integer.MAX_VALUE;
    }
}
