package p212n7;

import p227o7.a;

/* JADX INFO: compiled from: VP8XChunk.java */
/* JADX INFO: loaded from: classes2.dex */
public class k extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f40738g = e.a("VP8X");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    byte f40739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f40741f;

    @Override // p212n7.e
    void b(a aVar) {
        this.f40739d = aVar.peek();
        aVar.skip(3L);
        this.f40740e = aVar.a();
        this.f40741f = aVar.a();
    }

    boolean d() {
        return (this.f40739d & 16) == 16;
    }

    boolean e() {
        return (this.f40739d & 2) == 2;
    }
}
