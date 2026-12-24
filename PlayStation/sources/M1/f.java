package M1;

import G1.C0703d;
import G1.O;
import Z0.C1276u;
import Z0.J;
import p037c1.C;

/* JADX INFO: compiled from: VideoTagPayloadReader.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f5793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f5794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5798g;

    public f(O o10) {
        super(o10);
        this.f5793b = new C(p053d1.d.f30728a);
        this.f5794c = new C(4);
    }

    @Override // M1.e
    protected boolean b(C c10) throws e.a {
        int iH = c10.H();
        int i10 = (iH >> 4) & 15;
        int i11 = iH & 15;
        if (i11 == 7) {
            this.f5798g = i10;
            return i10 != 5;
        }
        throw new e.a("Video format not supported: " + i11);
    }

    @Override // M1.e
    protected boolean c(C c10, long j10) throws J {
        int iH = c10.H();
        long jR = j10 + (((long) c10.r()) * 1000);
        if (iH == 0 && !this.f5796e) {
            C c11 = new C(new byte[c10.a()]);
            c10.l(c11.e(), 0, c10.a());
            C0703d c0703dB = C0703d.b(c11);
            this.f5795d = c0703dB.f2796b;
            this.f5792a.f(new C1276u.b().o0("video/avc").O(c0703dB.f2806l).v0(c0703dB.f2797c).Y(c0703dB.f2798d).k0(c0703dB.f2805k).b0(c0703dB.f2795a).K());
            this.f5796e = true;
            return false;
        }
        if (iH != 1 || !this.f5796e) {
            return false;
        }
        int i10 = this.f5798g == 1 ? 1 : 0;
        if (!this.f5797f && i10 == 0) {
            return false;
        }
        byte[] bArrE = this.f5794c.e();
        bArrE[0] = 0;
        bArrE[1] = 0;
        bArrE[2] = 0;
        int i11 = 4 - this.f5795d;
        int i12 = 0;
        while (c10.a() > 0) {
            c10.l(this.f5794c.e(), i11, this.f5795d);
            this.f5794c.U(0);
            int iL = this.f5794c.L();
            this.f5793b.U(0);
            this.f5792a.b(this.f5793b, 4);
            this.f5792a.b(c10, iL);
            i12 = i12 + 4 + iL;
        }
        this.f5792a.a(jR, i10, i12, 0, null);
        this.f5797f = true;
        return true;
    }
}
