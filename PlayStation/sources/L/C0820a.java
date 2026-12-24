package L;

/* JADX INFO: renamed from: L.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_DefaultSurfaceProcessor_PendingSnapshot.java */
/* JADX INFO: loaded from: classes.dex */
final class C0820a extends C0838t.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.concurrent.futures.c.a<Void> f5297c;

    C0820a(int i10, int i11, androidx.concurrent.futures.c.a<Void> aVar) {
        this.f5295a = i10;
        this.f5296b = i11;
        if (aVar == null) {
            throw new NullPointerException("Null completer");
        }
        this.f5297c = aVar;
    }

    @Override // L.C0838t.b
    androidx.concurrent.futures.c.a<Void> a() {
        return this.f5297c;
    }

    @Override // L.C0838t.b
    int b() {
        return this.f5295a;
    }

    @Override // L.C0838t.b
    int c() {
        return this.f5296b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0838t.b)) {
            return false;
        }
        C0838t.b bVar = (C0838t.b) obj;
        return this.f5295a == bVar.b() && this.f5296b == bVar.c() && this.f5297c.equals(bVar.a());
    }

    public int hashCode() {
        return ((((this.f5295a ^ 1000003) * 1000003) ^ this.f5296b) * 1000003) ^ this.f5297c.hashCode();
    }

    public String toString() {
        return "PendingSnapshot{jpegQuality=" + this.f5295a + ", rotationDegrees=" + this.f5296b + ", completer=" + this.f5297c + "}";
    }
}
