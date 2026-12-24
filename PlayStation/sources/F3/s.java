package F3;

import android.graphics.Paint;
import java.util.List;
import p358x3.C3296k;
import p358x3.L;

/* JADX INFO: compiled from: ShapeStroke.java */
/* JADX INFO: loaded from: classes.dex */
public class s implements F3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E3.b f2458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<E3.b> f2459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E3.a f2460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final E3.d f2461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final E3.b f2462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f2463g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f2464h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f2465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f2466j;

    /* JADX INFO: compiled from: ShapeStroke.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2468b;

        static {
            int[] iArr = new int[c.values().length];
            f2468b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2468b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2468b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f2467a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2467a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2467a[b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: ShapeStroke.java */
    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap d() {
            int i10 = a.f2467a[ordinal()];
            if (i10 != 1) {
                return i10 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* JADX INFO: compiled from: ShapeStroke.java */
    public enum c {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join d() {
            int i10 = a.f2468b[ordinal()];
            if (i10 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i10 == 2) {
                return Paint.Join.MITER;
            }
            if (i10 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public s(String str, E3.b bVar, List<E3.b> list, E3.a aVar, E3.d dVar, E3.b bVar2, b bVar3, c cVar, float f10, boolean z10) {
        this.f2457a = str;
        this.f2458b = bVar;
        this.f2459c = list;
        this.f2460d = aVar;
        this.f2461e = dVar;
        this.f2462f = bVar2;
        this.f2463g = bVar3;
        this.f2464h = cVar;
        this.f2465i = f10;
        this.f2466j = z10;
    }

    @Override // F3.c
    public p388z3.c a(L l10, C3296k c3296k, G3.b bVar) {
        return new p388z3.t(l10, bVar, this);
    }

    public b b() {
        return this.f2463g;
    }

    public E3.a c() {
        return this.f2460d;
    }

    public E3.b d() {
        return this.f2458b;
    }

    public c e() {
        return this.f2464h;
    }

    public List<E3.b> f() {
        return this.f2459c;
    }

    public float g() {
        return this.f2465i;
    }

    public String h() {
        return this.f2457a;
    }

    public E3.d i() {
        return this.f2461e;
    }

    public E3.b j() {
        return this.f2462f;
    }

    public boolean k() {
        return this.f2466j;
    }
}
