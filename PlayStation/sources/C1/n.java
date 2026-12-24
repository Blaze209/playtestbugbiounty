package C1;

import android.net.Uri;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import p037c1.C1774a;
import p037c1.S;
import p085f1.F;
import p085f1.InterfaceC2176g;
import p356x1.C3284y;

/* JADX INFO: compiled from: ParsingLoadable.java */
/* JADX INFO: loaded from: classes.dex */
public final class n<T> implements l.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p085f1.o f1245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F f1247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<? extends T> f1248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile T f1249f;

    /* JADX INFO: compiled from: ParsingLoadable.java */
    public interface a<T> {
        T a(Uri uri, InputStream inputStream);
    }

    public n(InterfaceC2176g interfaceC2176g, Uri uri, int i10, a<? extends T> aVar) {
        this(interfaceC2176g, new f1.o.b().i(uri).b(1).a(), i10, aVar);
    }

    public static <T> T g(InterfaceC2176g interfaceC2176g, a<? extends T> aVar, Uri uri, int i10) {
        n nVar = new n(interfaceC2176g, uri, i10, aVar);
        nVar.b();
        return (T) C1774a.f(nVar.e());
    }

    public long a() {
        return this.f1247d.o();
    }

    @Override // C1.l.e
    public final void b() {
        this.f1247d.r();
        p085f1.m mVar = new p085f1.m(this.f1247d, this.f1245b);
        try {
            mVar.c();
            this.f1249f = this.f1248e.a((Uri) C1774a.f(this.f1247d.m()), mVar);
        } finally {
            S.p(mVar);
        }
    }

    public Map<String, List<String>> d() {
        return this.f1247d.q();
    }

    public final T e() {
        return this.f1249f;
    }

    public Uri f() {
        return this.f1247d.p();
    }

    public n(InterfaceC2176g interfaceC2176g, p085f1.o oVar, int i10, a<? extends T> aVar) {
        this.f1247d = new F(interfaceC2176g);
        this.f1245b = oVar;
        this.f1246c = i10;
        this.f1248e = aVar;
        this.f1244a = C3284y.a();
    }

    @Override // C1.l.e
    public final void c() {
    }
}
