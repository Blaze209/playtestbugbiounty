package p221o1;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p085f1.o;

/* JADX INFO: compiled from: MediaDrmCallbackException.java */
/* JADX INFO: loaded from: classes.dex */
public final class M extends IOException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final o f41526q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Uri f41527u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Map<String, List<String>> f41528v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f41529w;

    public M(o oVar, Uri uri, Map<String, List<String>> map, long j10, Throwable th) {
        super(th);
        this.f41526q = oVar;
        this.f41527u = uri;
        this.f41528v = map;
        this.f41529w = j10;
    }
}
