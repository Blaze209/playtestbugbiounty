package p356x1;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import p085f1.o;

/* JADX INFO: renamed from: x1.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LoadEventInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3284y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicLong f49175h = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f49176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f49177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f49178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, List<String>> f49179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f49180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f49181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f49182g;

    public C3284y(long j10, o oVar, long j11) {
        this(j10, oVar, oVar.f32408a, Collections.emptyMap(), j11, 0L, 0L);
    }

    public static long a() {
        return f49175h.getAndIncrement();
    }

    public C3284y(long j10, o oVar, Uri uri, Map<String, List<String>> map, long j11, long j12, long j13) {
        this.f49176a = j10;
        this.f49177b = oVar;
        this.f49178c = uri;
        this.f49179d = map;
        this.f49180e = j11;
        this.f49181f = j12;
        this.f49182g = j13;
    }
}
