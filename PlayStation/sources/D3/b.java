package D3;

import android.graphics.PointF;

/* JADX INFO: compiled from: DocumentData.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f1562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PointF f1570l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f1571m;

    /* JADX INFO: compiled from: DocumentData.java */
    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public b(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        a(str, str2, f10, aVar, i10, f11, f12, i11, i12, f13, z10, pointF, pointF2);
    }

    public void a(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        this.f1559a = str;
        this.f1560b = str2;
        this.f1561c = f10;
        this.f1562d = aVar;
        this.f1563e = i10;
        this.f1564f = f11;
        this.f1565g = f12;
        this.f1566h = i11;
        this.f1567i = i12;
        this.f1568j = f13;
        this.f1569k = z10;
        this.f1570l = pointF;
        this.f1571m = pointF2;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f1559a.hashCode() * 31) + this.f1560b.hashCode()) * 31) + this.f1561c)) * 31) + this.f1562d.ordinal()) * 31) + this.f1563e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f1564f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f1566h;
    }

    public b() {
    }
}
