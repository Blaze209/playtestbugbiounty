package p212n7;

import p227o7.a;

/* JADX INFO: compiled from: ANMFChunk.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f40714m = e.a("ANMF");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f40715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f40716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f40717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f40718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f40719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    byte f40720i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f40721j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    i f40722k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    j f40723l;

    @Override // p212n7.e
    void b(a aVar) {
        int iAvailable = aVar.available();
        this.f40715d = aVar.d();
        this.f40716e = aVar.d();
        this.f40717f = aVar.a();
        this.f40718g = aVar.a();
        this.f40719h = aVar.d();
        this.f40720i = aVar.peek();
        long j10 = iAvailable - this.f40732b;
        while (aVar.available() > j10) {
            e eVarC = m.c(aVar);
            if (eVarC instanceof a) {
                this.f40721j = (a) eVarC;
            } else if (eVarC instanceof i) {
                this.f40722k = (i) eVarC;
            } else if (eVarC instanceof j) {
                this.f40723l = (j) eVarC;
            }
        }
    }

    boolean d() {
        return (this.f40720i & 2) == 2;
    }

    boolean e() {
        return (this.f40720i & 1) == 1;
    }
}
