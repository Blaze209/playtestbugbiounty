package p047cb;

import java.util.Map;
import p031bb.d;
import p031bb.e;

/* JADX INFO: compiled from: AbstractRequestTask.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class a implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private e f22766q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f22767u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private e.a f22768v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f22769w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p031bb.a f22770x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f22771y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f22772z;

    protected a(d dVar, c cVar) {
        e eVarC = dVar.c();
        this.f22766q = eVarC;
        this.f22767u = eVarC.c();
        this.f22768v = this.f22766q.e();
        this.f22769w = cVar;
        this.f22770x = dVar.a();
        this.f22771y = this.f22766q.a();
        this.f22772z = this.f22766q.d();
    }

    public p031bb.a a() {
        return this.f22770x;
    }

    public int b() {
        return this.f22771y;
    }

    public Map<String, String> c() {
        return this.f22766q.b();
    }

    public c d() {
        return this.f22769w;
    }

    public int e() {
        return this.f22772z;
    }

    public e.a f() {
        return this.f22768v;
    }
}
