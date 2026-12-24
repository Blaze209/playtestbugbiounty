package Z3;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: ResourceCacheKey.java */
/* JADX INFO: loaded from: classes.dex */
final class x implements X3.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final p284s4.g<Class<?>, byte[]> f12699j = new p284s4.g<>(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p007a4.b f12700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X3.f f12701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final X3.f f12702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f12703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f12704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class<?> f12705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final X3.i f12706h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final X3.m<?> f12707i;

    x(p007a4.b bVar, X3.f fVar, X3.f fVar2, int i10, int i11, X3.m<?> mVar, Class<?> cls, X3.i iVar) {
        this.f12700b = bVar;
        this.f12701c = fVar;
        this.f12702d = fVar2;
        this.f12703e = i10;
        this.f12704f = i11;
        this.f12707i = mVar;
        this.f12705g = cls;
        this.f12706h = iVar;
    }

    private byte[] c() {
        p284s4.g<Class<?>, byte[]> gVar = f12699j;
        byte[] bArrG = gVar.g(this.f12705g);
        if (bArrG != null) {
            return bArrG;
        }
        byte[] bytes = this.f12705g.getName().getBytes(X3.f.f10682a);
        gVar.k(this.f12705g, bytes);
        return bytes;
    }

    @Override // X3.f
    public void a(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f12700b.d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f12703e).putInt(this.f12704f).array();
        this.f12702d.a(messageDigest);
        this.f12701c.a(messageDigest);
        messageDigest.update(bArr);
        X3.m<?> mVar = this.f12707i;
        if (mVar != null) {
            mVar.a(messageDigest);
        }
        this.f12706h.a(messageDigest);
        messageDigest.update(c());
        this.f12700b.c(bArr);
    }

    @Override // X3.f
    public boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f12704f == xVar.f12704f && this.f12703e == xVar.f12703e && p284s4.k.d(this.f12707i, xVar.f12707i) && this.f12705g.equals(xVar.f12705g) && this.f12701c.equals(xVar.f12701c) && this.f12702d.equals(xVar.f12702d) && this.f12706h.equals(xVar.f12706h);
    }

    @Override // X3.f
    public int hashCode() {
        int iHashCode = (((((this.f12701c.hashCode() * 31) + this.f12702d.hashCode()) * 31) + this.f12703e) * 31) + this.f12704f;
        X3.m<?> mVar = this.f12707i;
        if (mVar != null) {
            iHashCode = (iHashCode * 31) + mVar.hashCode();
        }
        return (((iHashCode * 31) + this.f12705g.hashCode()) * 31) + this.f12706h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f12701c + ", signature=" + this.f12702d + ", width=" + this.f12703e + ", height=" + this.f12704f + ", decodedResourceClass=" + this.f12705g + ", transformation='" + this.f12707i + "', options=" + this.f12706h + '}';
    }
}
