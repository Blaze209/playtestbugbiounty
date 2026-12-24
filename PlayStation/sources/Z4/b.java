package Z4;

import L4.n;
import L4.o;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DraweeConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L4.f<N5.a> f12721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f12722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n<Boolean> f12723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p345w5.g f12724d;

    /* JADX INFO: compiled from: DraweeConfig.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<N5.a> f12725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n<Boolean> f12726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f12727c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private p345w5.g f12728d;

        public a e(N5.a aVar) {
            if (this.f12725a == null) {
                this.f12725a = new ArrayList();
            }
            this.f12725a.add(aVar);
            return this;
        }

        public b f() {
            return new b(this);
        }
    }

    public static a e() {
        return new a();
    }

    public L4.f<N5.a> a() {
        return this.f12721a;
    }

    public n<Boolean> b() {
        return this.f12723c;
    }

    public p345w5.g c() {
        return this.f12724d;
    }

    public h d() {
        return this.f12722b;
    }

    private b(a aVar) {
        this.f12721a = aVar.f12725a != null ? L4.f.f(aVar.f12725a) : null;
        this.f12723c = aVar.f12726b != null ? aVar.f12726b : o.a(Boolean.FALSE);
        this.f12722b = aVar.f12727c;
        this.f12724d = aVar.f12728d;
    }
}
