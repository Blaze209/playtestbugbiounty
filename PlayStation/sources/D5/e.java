package D5;

import L4.k;
import O4.h;
import O5.f;
import O5.j;
import O5.n;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AnimatedImageFactoryImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static c f1600e = g("com.facebook.animated.gif.GifImage");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static c f1601f = g("com.facebook.animated.webp.WebPImage");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E5.b f1602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final H5.d f1603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f1605d;

    public e(E5.b bVar, H5.d dVar, boolean z10) {
        this(bVar, dVar, z10, true);
    }

    @SuppressLint({"NewApi"})
    private P4.a<Bitmap> c(int i10, int i11, Bitmap.Config config) {
        P4.a<Bitmap> aVarD = this.f1603b.d(i10, i11, config);
        aVarD.m0().eraseColor(0);
        aVarD.m0().setHasAlpha(true);
        return aVarD;
    }

    private P4.a<Bitmap> d(C5.c cVar, Bitmap.Config config, int i10) {
        P4.a<Bitmap> aVarC = c(cVar.getWidth(), cVar.getHeight(), config);
        new E5.d(this.f1602a.a(C5.e.b(cVar), null), this.f1604c, new a()).h(i10, aVarC.m0());
        return aVarC;
    }

    private List<P4.a<Bitmap>> e(C5.c cVar, Bitmap.Config config) {
        C5.a aVarA = this.f1602a.a(C5.e.b(cVar), null);
        ArrayList arrayList = new ArrayList(aVarA.a());
        E5.d dVar = new E5.d(aVarA, this.f1604c, new b(arrayList));
        for (int i10 = 0; i10 < aVarA.a(); i10++) {
            P4.a<Bitmap> aVarC = c(aVarA.getWidth(), aVarA.getHeight(), config);
            dVar.h(i10, aVarC.m0());
            arrayList.add(aVarC);
        }
        return arrayList;
    }

    private O5.e f(String str, J5.c cVar, C5.c cVar2, Bitmap.Config config) throws Throwable {
        List<P4.a<Bitmap>> listE;
        P4.a<Bitmap> aVarD;
        P4.a<Bitmap> aVar = null;
        try {
            int iA = cVar.f4205d ? cVar2.a() - 1 : 0;
            if (cVar.f4208g) {
                f fVarX0 = f.X0(d(cVar2, config, iA), n.f6611d, 0);
                P4.a.i0(null);
                P4.a.j0(null);
                return fVarX0;
            }
            if (cVar.f4207f) {
                listE = e(cVar2, config);
                try {
                    aVarD = P4.a.b0(listE.get(iA));
                } catch (Throwable th) {
                    th = th;
                    P4.a.i0(aVar);
                    P4.a.j0(listE);
                    throw th;
                }
            } else {
                listE = null;
                aVarD = null;
            }
            try {
                if (cVar.f4204c && aVarD == null) {
                    aVarD = d(cVar2, config, iA);
                }
                O5.c cVar3 = new O5.c(C5.e.f(cVar2).k(aVarD).j(iA).i(listE).h(null).l(str).a(), this.f1605d);
                P4.a.i0(aVarD);
                P4.a.j0(listE);
                return cVar3;
            } catch (Throwable th2) {
                th = th2;
                aVar = aVarD;
                P4.a.i0(aVar);
                P4.a.j0(listE);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            listE = null;
        }
    }

    private static c g(String str) {
        try {
            return (c) Class.forName(str).newInstance();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // D5.d
    public O5.e a(j jVar, J5.c cVar, Bitmap.Config config) {
        if (f1601f == null) {
            throw new UnsupportedOperationException("To encode animated webp please add the dependency to the animated-webp module");
        }
        P4.a<h> aVarA = jVar.A();
        k.g(aVarA);
        try {
            h hVarM0 = aVarA.m0();
            return f(jVar.m0(), cVar, hVarM0.d() != null ? f1601f.d(hVarM0.d(), cVar) : f1601f.e(hVarM0.o(), hVarM0.size(), cVar), config);
        } finally {
            P4.a.i0(aVarA);
        }
    }

    @Override // D5.d
    public O5.e b(j jVar, J5.c cVar, Bitmap.Config config) {
        if (f1600e == null) {
            throw new UnsupportedOperationException("To encode animated gif please add the dependency to the animated-gif module");
        }
        P4.a<h> aVarA = jVar.A();
        k.g(aVarA);
        try {
            h hVarM0 = aVarA.m0();
            return f(jVar.m0(), cVar, hVarM0.d() != null ? f1600e.d(hVarM0.d(), cVar) : f1600e.e(hVarM0.o(), hVarM0.size(), cVar), config);
        } finally {
            P4.a.i0(aVarA);
        }
    }

    public e(E5.b bVar, H5.d dVar, boolean z10, boolean z11) {
        this.f1602a = bVar;
        this.f1603b = dVar;
        this.f1604c = z10;
        this.f1605d = z11;
    }

    /* JADX INFO: compiled from: AnimatedImageFactoryImpl.java */
    class a implements E5.d.b {
        a() {
        }

        @Override // E5.d.b
        public P4.a<Bitmap> b(int i10) {
            return null;
        }

        @Override // E5.d.b
        public void a(int i10, Bitmap bitmap) {
        }
    }

    /* JADX INFO: compiled from: AnimatedImageFactoryImpl.java */
    class b implements E5.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f1607a;

        b(List list) {
            this.f1607a = list;
        }

        @Override // E5.d.b
        public P4.a<Bitmap> b(int i10) {
            return P4.a.b0((P4.a) this.f1607a.get(i10));
        }

        @Override // E5.d.b
        public void a(int i10, Bitmap bitmap) {
        }
    }
}
