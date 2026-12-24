package P7;

import M7.C0860j;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f7139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final P7.a f7140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f7141c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f7142a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private P7.a f7143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Executor f7144c;

        public a a(L7.h hVar) {
            this.f7142a.add(hVar);
            return this;
        }

        public f b() {
            return new f(this.f7142a, this.f7143b, this.f7144c, true, null);
        }
    }

    /* synthetic */ f(List list, P7.a aVar, Executor executor, boolean z10, k kVar) {
        C0860j.m(list, "APIs must not be null.");
        C0860j.b(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            C0860j.m(aVar, "Listener must not be null when listener executor is set.");
        }
        this.f7139a = list;
        this.f7140b = aVar;
        this.f7141c = executor;
    }

    public static a d() {
        return new a();
    }

    public List<L7.h> a() {
        return this.f7139a;
    }

    public P7.a b() {
        return this.f7140b;
    }

    public Executor c() {
        return this.f7141c;
    }
}
