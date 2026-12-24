package p386z1;

import C1.l;
import Z0.C1276u;
import android.net.Uri;
import java.util.List;
import java.util.Map;
import p037c1.C1774a;
import p085f1.F;
import p085f1.InterfaceC2176g;
import p085f1.o;
import p356x1.C3284y;

/* JADX INFO: compiled from: Chunk.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements l.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f50404a = C3284y.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f50405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f50406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1276u f50407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f50408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f50409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f50410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f50411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final F f50412i;

    public e(InterfaceC2176g interfaceC2176g, o oVar, int i10, C1276u c1276u, int i11, Object obj, long j10, long j11) {
        this.f50412i = new F(interfaceC2176g);
        this.f50405b = (o) C1774a.f(oVar);
        this.f50406c = i10;
        this.f50407d = c1276u;
        this.f50408e = i11;
        this.f50409f = obj;
        this.f50410g = j10;
        this.f50411h = j11;
    }

    public final long a() {
        return this.f50412i.o();
    }

    public final long d() {
        return this.f50411h - this.f50410g;
    }

    public final Map<String, List<String>> e() {
        return this.f50412i.q();
    }

    public final Uri f() {
        return this.f50412i.p();
    }
}
