package p027b7;

import p043c7.a;

/* JADX INFO: compiled from: IHDRChunk.java */
/* JADX INFO: loaded from: classes2.dex */
class j extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f21946h = e.a("IHDR");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f21947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f21948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    byte[] f21949g = new byte[5];

    j() {
    }

    @Override // p027b7.e
    void b(a aVar) {
        this.f21947e = aVar.c();
        this.f21948f = aVar.c();
        byte[] bArr = this.f21949g;
        aVar.read(bArr, 0, bArr.length);
    }
}
