package p120h5;

import java.util.Arrays;

/* JADX INFO: compiled from: RoundingParams.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f35514a = a.BITMAP_ONLY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f35515b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f35516c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f35517d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f35518e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f35519f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f35520g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f35521h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f35522i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f35523j = false;

    /* JADX INFO: compiled from: RoundingParams.java */
    public enum a {
        OVERLAY_COLOR,
        BITMAP_ONLY
    }

    public static d a(float f10) {
        return new d().m(f10);
    }

    private float[] e() {
        if (this.f35516c == null) {
            this.f35516c = new float[8];
        }
        return this.f35516c;
    }

    public int b() {
        return this.f35519f;
    }

    public float c() {
        return this.f35518e;
    }

    public float[] d() {
        return this.f35516c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f35515b == dVar.f35515b && this.f35517d == dVar.f35517d && Float.compare(dVar.f35518e, this.f35518e) == 0 && this.f35519f == dVar.f35519f && Float.compare(dVar.f35520g, this.f35520g) == 0 && this.f35514a == dVar.f35514a && this.f35521h == dVar.f35521h && this.f35522i == dVar.f35522i) {
            return Arrays.equals(this.f35516c, dVar.f35516c);
        }
        return false;
    }

    public int f() {
        return this.f35517d;
    }

    public float g() {
        return this.f35520g;
    }

    public boolean h() {
        return this.f35522i;
    }

    public int hashCode() {
        a aVar = this.f35514a;
        int iHashCode = (((aVar != null ? aVar.hashCode() : 0) * 31) + (this.f35515b ? 1 : 0)) * 31;
        float[] fArr = this.f35516c;
        int iHashCode2 = (((iHashCode + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.f35517d) * 31;
        float f10 = this.f35518e;
        int iFloatToIntBits = (((iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + this.f35519f) * 31;
        float f11 = this.f35520g;
        return ((((iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31) + (this.f35521h ? 1 : 0)) * 31) + (this.f35522i ? 1 : 0);
    }

    public boolean i() {
        return this.f35523j;
    }

    public boolean j() {
        return this.f35515b;
    }

    public a k() {
        return this.f35514a;
    }

    public boolean l() {
        return this.f35521h;
    }

    public d m(float f10) {
        Arrays.fill(e(), f10);
        return this;
    }

    public d n(int i10) {
        this.f35517d = i10;
        this.f35514a = a.OVERLAY_COLOR;
        return this;
    }

    public d o(boolean z10) {
        this.f35522i = z10;
        return this;
    }

    public d p(a aVar) {
        this.f35514a = aVar;
        return this;
    }
}
