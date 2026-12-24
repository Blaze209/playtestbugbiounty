package P;

import A.F0;
import A.G0;
import A.L0;
import A.q1;
import A.r1;
import java.util.UUID;

/* JADX INFO: compiled from: StreamSharingBuilder.java */
/* JADX INFO: loaded from: classes.dex */
class i implements q1.b<h, j, i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G0 f6862a;

    i() {
        this(G0.f0());
    }

    @Override // A.q1.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public j c() {
        return new j(L0.d0(this.f6862a));
    }

    @Override // p354x.E
    public F0 b() {
        return this.f6862a;
    }

    public i d(r1.b bVar) {
        b().W(q1.f312C, bVar);
        return this;
    }

    public i e(Class<h> cls) {
        b().W(G.m.f2671I, cls);
        if (b().h(G.m.f2670H, null) == null) {
            f(cls.getCanonicalName() + "-" + UUID.randomUUID());
        }
        return this;
    }

    public i f(String str) {
        b().W(G.m.f2670H, str);
        return this;
    }

    i(G0 g10) {
        this.f6862a = g10;
        Class cls = (Class) g10.h(G.m.f2671I, null);
        if (cls == null || cls.equals(h.class)) {
            d(r1.b.STREAM_SHARING);
            e(h.class);
            return;
        }
        throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
    }
}
