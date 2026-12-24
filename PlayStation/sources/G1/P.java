package G1;

import p037c1.C1774a;

/* JADX INFO: compiled from: TrueHdSampleRechunker.java */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f2743a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f2746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2749g;

    public void a(O o10, O.a aVar) {
        if (this.f2745c > 0) {
            o10.a(this.f2746d, this.f2747e, this.f2748f, this.f2749g, aVar);
            this.f2745c = 0;
        }
    }

    public void b() {
        this.f2744b = false;
        this.f2745c = 0;
    }

    public void c(O o10, long j10, int i10, int i11, int i12, O.a aVar) {
        C1774a.i(this.f2749g <= i11 + i12, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f2744b) {
            int i13 = this.f2745c;
            int i14 = i13 + 1;
            this.f2745c = i14;
            if (i13 == 0) {
                this.f2746d = j10;
                this.f2747e = i10;
                this.f2748f = 0;
            }
            this.f2748f += i11;
            this.f2749g = i12;
            if (i14 >= 16) {
                a(o10, aVar);
            }
        }
    }

    public void d(InterfaceC0716q interfaceC0716q) {
        if (this.f2744b) {
            return;
        }
        interfaceC0716q.n(this.f2743a, 0, 10);
        interfaceC0716q.i();
        if (C0701b.j(this.f2743a) == 0) {
            return;
        }
        this.f2744b = true;
    }
}
