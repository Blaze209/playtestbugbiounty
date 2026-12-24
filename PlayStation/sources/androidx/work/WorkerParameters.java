package androidx.work;

import G2.f;
import G2.o;
import G2.v;
import android.net.Network;
import android.net.Uri;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f21146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f21147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f21148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f21149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Executor f21151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private N2.b f21152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private v f21153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private o f21154i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private f f21155j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f21156k;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<String> f21157a = Collections.emptyList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<Uri> f21158b = Collections.emptyList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Network f21159c;
    }

    public WorkerParameters(UUID uuid, b bVar, Collection<String> collection, a aVar, int i10, int i11, Executor executor, N2.b bVar2, v vVar, o oVar, f fVar) {
        this.f21146a = uuid;
        this.f21147b = bVar;
        this.f21148c = new HashSet(collection);
        this.f21149d = aVar;
        this.f21150e = i10;
        this.f21156k = i11;
        this.f21151f = executor;
        this.f21152g = bVar2;
        this.f21153h = vVar;
        this.f21154i = oVar;
        this.f21155j = fVar;
    }

    public Executor a() {
        return this.f21151f;
    }

    public f b() {
        return this.f21155j;
    }

    public UUID c() {
        return this.f21146a;
    }

    public b d() {
        return this.f21147b;
    }

    public v e() {
        return this.f21153h;
    }
}
