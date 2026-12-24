package C5;

import L4.k;
import android.graphics.Bitmap;
import java.util.List;

/* JADX INFO: compiled from: AnimatedImageResult.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f1291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private P4.a<Bitmap> f1294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<P4.a<Bitmap>> f1295e;

    e(f fVar) {
        this.f1291a = (c) k.g(fVar.e());
        this.f1292b = fVar.d();
        this.f1294d = fVar.f();
        this.f1295e = fVar.c();
        fVar.b();
        this.f1293c = fVar.g();
    }

    public static e b(c cVar) {
        return new e(cVar);
    }

    public static f f(c cVar) {
        return new f(cVar);
    }

    public synchronized void a() {
        P4.a.i0(this.f1294d);
        this.f1294d = null;
        P4.a.j0(this.f1295e);
        this.f1295e = null;
    }

    public X5.a c() {
        return null;
    }

    public c d() {
        return this.f1291a;
    }

    public String e() {
        return this.f1293c;
    }

    private e(c cVar) {
        this.f1291a = (c) k.g(cVar);
        this.f1292b = 0;
    }
}
