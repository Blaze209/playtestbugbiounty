package M5;

import L4.k;
import L4.n;
import O5.j;
import O5.o;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: compiled from: DefaultImageDecoder.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f5880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f5881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f5882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final S5.c f5883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n<Boolean> f5884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f5885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<B5.c, c> f5886g;

    /* JADX INFO: compiled from: DefaultImageDecoder.java */
    class a implements c {
        a() {
        }

        @Override // M5.c
        public O5.e a(j jVar, int i10, o oVar, J5.c cVar) {
            ColorSpace colorSpaceI;
            B5.c cVarT = jVar.T();
            if (((Boolean) b.this.f5884e.get()).booleanValue()) {
                colorSpaceI = cVar.f4212k;
                if (colorSpaceI == null) {
                    colorSpaceI = jVar.I();
                }
            } else {
                colorSpaceI = cVar.f4212k;
            }
            ColorSpace colorSpace = colorSpaceI;
            if (cVarT == B5.b.JPEG) {
                return b.this.f(jVar, i10, oVar, cVar, colorSpace);
            }
            if (cVarT == B5.b.GIF) {
                return b.this.e(jVar, i10, oVar, cVar);
            }
            if (cVarT == B5.b.WEBP_ANIMATED) {
                return b.this.d(jVar, i10, oVar, cVar);
            }
            if (cVarT == B5.b.BINARY_XML) {
                return b.this.h(jVar, i10, oVar, cVar);
            }
            if (cVarT != B5.c.f970d) {
                return b.this.g(jVar, cVar);
            }
            throw new M5.a("unknown image format", jVar);
        }
    }

    public b(c cVar, c cVar2, c cVar3, S5.c cVar4) {
        this(cVar, cVar2, cVar3, cVar4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public O5.e h(j jVar, int i10, o oVar, J5.c cVar) {
        c cVar2 = this.f5882c;
        if (cVar2 != null) {
            return cVar2.a(jVar, i10, oVar, cVar);
        }
        return null;
    }

    @Override // M5.c
    public O5.e a(j jVar, int i10, o oVar, J5.c cVar) {
        InputStream inputStreamB0;
        c cVar2;
        c cVar3 = cVar.f4211j;
        if (cVar3 != null) {
            return cVar3.a(jVar, i10, oVar, cVar);
        }
        B5.c cVarT = jVar.T();
        if ((cVarT == null || cVarT == B5.c.f970d) && (inputStreamB0 = jVar.b0()) != null) {
            cVarT = B5.e.d(inputStreamB0);
            jVar.K1(cVarT);
        }
        Map<B5.c, c> map = this.f5886g;
        return (map == null || (cVar2 = map.get(cVarT)) == null) ? this.f5885f.a(jVar, i10, oVar, cVar) : cVar2.a(jVar, i10, oVar, cVar);
    }

    public O5.e d(j jVar, int i10, o oVar, J5.c cVar) {
        c cVar2;
        return (cVar.f4208g || (cVar2 = this.f5881b) == null) ? g(jVar, cVar) : cVar2.a(jVar, i10, oVar, cVar);
    }

    public O5.e e(j jVar, int i10, o oVar, J5.c cVar) {
        c cVar2;
        if (jVar.getWidth() == -1 || jVar.getHeight() == -1) {
            throw new M5.a("image width or height is incorrect", jVar);
        }
        return (cVar.f4208g || (cVar2 = this.f5880a) == null) ? g(jVar, cVar) : cVar2.a(jVar, i10, oVar, cVar);
    }

    public O5.f f(j jVar, int i10, o oVar, J5.c cVar, ColorSpace colorSpace) {
        P4.a<Bitmap> aVarB = this.f5883d.b(jVar, cVar.f4209h, null, i10, colorSpace);
        try {
            X5.b.a(null, aVarB);
            k.g(aVarB);
            O5.f fVarO0 = O5.f.O0(aVarB, oVar, jVar.Z(), jVar.I1());
            fVarO0.e0("is_rounded", false);
            return fVarO0;
        } finally {
            P4.a.i0(aVarB);
        }
    }

    public O5.f g(j jVar, J5.c cVar) {
        P4.a<Bitmap> aVarA = this.f5883d.a(jVar, cVar.f4209h, null, cVar.f4212k);
        try {
            X5.b.a(null, aVarA);
            k.g(aVarA);
            O5.f fVarO0 = O5.f.O0(aVarA, O5.n.f6611d, jVar.Z(), jVar.I1());
            fVarO0.e0("is_rounded", false);
            return fVarO0;
        } finally {
            P4.a.i0(aVarA);
        }
    }

    public b(c cVar, c cVar2, c cVar3, S5.c cVar4, Map<B5.c, c> map) {
        this(cVar, cVar2, cVar3, cVar4, map, L4.o.f5599b);
    }

    public b(c cVar, c cVar2, c cVar3, S5.c cVar4, Map<B5.c, c> map, n<Boolean> nVar) {
        this.f5885f = new a();
        this.f5880a = cVar;
        this.f5881b = cVar2;
        this.f5882c = cVar3;
        this.f5883d = cVar4;
        this.f5886g = map;
        this.f5884e = nVar;
    }
}
