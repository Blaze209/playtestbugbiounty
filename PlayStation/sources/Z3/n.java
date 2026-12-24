package Z3;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: EngineKey.java */
/* JADX INFO: loaded from: classes.dex */
class n implements X3.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f12653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f12654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class<?> f12656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f12657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final X3.f f12658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<Class<?>, X3.m<?>> f12659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final X3.i f12660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12661j;

    n(Object obj, X3.f fVar, int i10, int i11, Map<Class<?>, X3.m<?>> map, Class<?> cls, Class<?> cls2, X3.i iVar) {
        this.f12653b = p284s4.j.d(obj);
        this.f12658g = (X3.f) p284s4.j.e(fVar, "Signature must not be null");
        this.f12654c = i10;
        this.f12655d = i11;
        this.f12659h = (Map) p284s4.j.d(map);
        this.f12656e = (Class) p284s4.j.e(cls, "Resource class must not be null");
        this.f12657f = (Class) p284s4.j.e(cls2, "Transcode class must not be null");
        this.f12660i = (X3.i) p284s4.j.d(iVar);
    }

    @Override // X3.f
    public void a(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // X3.f
    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f12653b.equals(nVar.f12653b) && this.f12658g.equals(nVar.f12658g) && this.f12655d == nVar.f12655d && this.f12654c == nVar.f12654c && this.f12659h.equals(nVar.f12659h) && this.f12656e.equals(nVar.f12656e) && this.f12657f.equals(nVar.f12657f) && this.f12660i.equals(nVar.f12660i);
    }

    @Override // X3.f
    public int hashCode() {
        if (this.f12661j == 0) {
            int iHashCode = this.f12653b.hashCode();
            this.f12661j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f12658g.hashCode()) * 31) + this.f12654c) * 31) + this.f12655d;
            this.f12661j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f12659h.hashCode();
            this.f12661j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f12656e.hashCode();
            this.f12661j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f12657f.hashCode();
            this.f12661j = iHashCode5;
            this.f12661j = (iHashCode5 * 31) + this.f12660i.hashCode();
        }
        return this.f12661j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f12653b + ", width=" + this.f12654c + ", height=" + this.f12655d + ", resourceClass=" + this.f12656e + ", transcodeClass=" + this.f12657f + ", signature=" + this.f12658g + ", hashCode=" + this.f12661j + ", transformations=" + this.f12659h + ", options=" + this.f12660i + '}';
    }
}
