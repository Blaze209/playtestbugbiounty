package C5;

import android.graphics.Bitmap;
import java.util.List;

/* JADX INFO: compiled from: AnimatedImageResultBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f1296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private P4.a<Bitmap> f1297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<P4.a<Bitmap>> f1298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1300e;

    f(c cVar) {
        this.f1296a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e a() {
        try {
            return new e(this);
        } finally {
            P4.a.i0(this.f1297b);
            this.f1297b = null;
            P4.a.j0(this.f1298c);
            this.f1298c = null;
        }
    }

    public X5.a b() {
        return null;
    }

    public List<P4.a<Bitmap>> c() {
        return P4.a.e0(this.f1298c);
    }

    public int d() {
        return this.f1299d;
    }

    public c e() {
        return this.f1296a;
    }

    public P4.a<Bitmap> f() {
        return P4.a.b0(this.f1297b);
    }

    public String g() {
        return this.f1300e;
    }

    public f i(List<P4.a<Bitmap>> list) {
        this.f1298c = P4.a.e0(list);
        return this;
    }

    public f j(int i10) {
        this.f1299d = i10;
        return this;
    }

    public f k(P4.a<Bitmap> aVar) {
        this.f1297b = P4.a.b0(aVar);
        return this;
    }

    public f l(String str) {
        this.f1300e = str;
        return this;
    }

    public f h(X5.a aVar) {
        return this;
    }
}
