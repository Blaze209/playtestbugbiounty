package J5;

import L4.i;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;

/* JADX INFO: compiled from: ImageDecodeOptions.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final c f4201m = b().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bitmap.Config f4209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bitmap.Config f4210i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final M5.c f4211j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ColorSpace f4212k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f4213l;

    public c(d dVar) {
        this.f4202a = dVar.l();
        this.f4203b = dVar.k();
        this.f4204c = dVar.h();
        this.f4205d = dVar.n();
        this.f4206e = dVar.m();
        this.f4207f = dVar.g();
        this.f4208g = dVar.j();
        this.f4209h = dVar.c();
        this.f4210i = dVar.b();
        this.f4211j = dVar.f();
        dVar.d();
        this.f4212k = dVar.e();
        this.f4213l = dVar.i();
    }

    public static c a() {
        return f4201m;
    }

    public static d b() {
        return new d();
    }

    protected i.a c() {
        return i.b(this).a("minDecodeIntervalMs", this.f4202a).a("maxDimensionPx", this.f4203b).c("decodePreviewFrame", this.f4204c).c("useLastFrameForPreview", this.f4205d).c("useEncodedImageForPreview", this.f4206e).c("decodeAllFrames", this.f4207f).c("forceStaticImage", this.f4208g).b("bitmapConfigName", this.f4209h.name()).b("animatedBitmapConfigName", this.f4210i.name()).b("customImageDecoder", this.f4211j).b("bitmapTransformation", null).b("colorSpace", this.f4212k);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f4202a != cVar.f4202a || this.f4203b != cVar.f4203b || this.f4204c != cVar.f4204c || this.f4205d != cVar.f4205d || this.f4206e != cVar.f4206e || this.f4207f != cVar.f4207f || this.f4208g != cVar.f4208g) {
            return false;
        }
        boolean z10 = this.f4213l;
        if (z10 || this.f4209h == cVar.f4209h) {
            return (z10 || this.f4210i == cVar.f4210i) && this.f4211j == cVar.f4211j && this.f4212k == cVar.f4212k;
        }
        return false;
    }

    public int hashCode() {
        int iOrdinal = (((((((((((this.f4202a * 31) + this.f4203b) * 31) + (this.f4204c ? 1 : 0)) * 31) + (this.f4205d ? 1 : 0)) * 31) + (this.f4206e ? 1 : 0)) * 31) + (this.f4207f ? 1 : 0)) * 31) + (this.f4208g ? 1 : 0);
        if (!this.f4213l) {
            iOrdinal = (iOrdinal * 31) + this.f4209h.ordinal();
        }
        if (!this.f4213l) {
            int i10 = iOrdinal * 31;
            Bitmap.Config config = this.f4210i;
            iOrdinal = i10 + (config != null ? config.ordinal() : 0);
        }
        int i11 = iOrdinal * 31;
        M5.c cVar = this.f4211j;
        int iHashCode = (i11 + (cVar != null ? cVar.hashCode() : 0)) * 961;
        ColorSpace colorSpace = this.f4212k;
        return iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0);
    }

    public String toString() {
        return "ImageDecodeOptions{" + c().toString() + "}";
    }
}
