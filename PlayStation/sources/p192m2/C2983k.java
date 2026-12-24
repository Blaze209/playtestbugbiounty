package p192m2;

import G1.C0714o;
import G1.O;
import G1.r;
import W8.f;
import Z0.C1276u;
import Z0.J;
import app.notifee.core.event.BlockStateEvent;
import java.util.concurrent.atomic.AtomicInteger;
import p037c1.C;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: renamed from: m2.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DtsReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2983k implements InterfaceC2985m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f39954a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f39957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f39958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private O f39959f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f39961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f39962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f39963j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C1276u f39964k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f39965l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f39966m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f39960g = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f39969p = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f39955b = new AtomicInteger();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f39967n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f39968o = -1;

    public C2983k(String str, int i10, int i11) {
        this.f39954a = new C(new byte[i11]);
        this.f39956c = str;
        this.f39957d = i10;
    }

    private boolean a(C c10, byte[] bArr, int i10) {
        int iMin = Math.min(c10.a(), i10 - this.f39961h);
        c10.l(bArr, this.f39961h, iMin);
        int i11 = this.f39961h + iMin;
        this.f39961h = i11;
        return i11 == i10;
    }

    private void g() {
        byte[] bArrE = this.f39954a.e();
        if (this.f39964k == null) {
            C1276u c1276uH = C0714o.h(bArrE, this.f39958e, this.f39956c, this.f39957d, null);
            this.f39964k = c1276uH;
            this.f39959f.f(c1276uH);
        }
        this.f39965l = C0714o.b(bArrE);
        this.f39963j = f.d(S.q1(C0714o.g(bArrE), this.f39964k.f12314C));
    }

    private void h() throws J {
        C0714o.b bVarI = C0714o.i(this.f39954a.e());
        k(bVarI);
        this.f39965l = bVarI.f2888d;
        long j10 = bVarI.f2889e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f39963j = j10;
    }

    private void i() throws J {
        C0714o.b bVarK = C0714o.k(this.f39954a.e(), this.f39955b);
        if (this.f39966m == 3) {
            k(bVarK);
        }
        this.f39965l = bVarK.f2888d;
        long j10 = bVarK.f2889e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f39963j = j10;
    }

    private boolean j(C c10) {
        while (c10.a() > 0) {
            int i10 = this.f39962i << 8;
            this.f39962i = i10;
            int iH = i10 | c10.H();
            this.f39962i = iH;
            int iC = C0714o.c(iH);
            this.f39966m = iC;
            if (iC != 0) {
                byte[] bArrE = this.f39954a.e();
                int i11 = this.f39962i;
                bArrE[0] = (byte) ((i11 >> 24) & 255);
                bArrE[1] = (byte) ((i11 >> 16) & 255);
                bArrE[2] = (byte) ((i11 >> 8) & 255);
                bArrE[3] = (byte) (i11 & 255);
                this.f39961h = 4;
                this.f39962i = 0;
                return true;
            }
        }
        return false;
    }

    private void k(C0714o.b bVar) {
        int i10;
        int i11 = bVar.f2886b;
        if (i11 == -2147483647 || (i10 = bVar.f2887c) == -1) {
            return;
        }
        C1276u c1276u = this.f39964k;
        if (c1276u != null && i10 == c1276u.f12313B && i11 == c1276u.f12314C && S.f(bVar.f2885a, c1276u.f12337n)) {
            return;
        }
        C1276u c1276u2 = this.f39964k;
        C1276u c1276uK = (c1276u2 == null ? new C1276u.b() : c1276u2.a()).a0(this.f39958e).o0(bVar.f2885a).N(bVar.f2887c).p0(bVar.f2886b).e0(this.f39956c).m0(this.f39957d).K();
        this.f39964k = c1276uK;
        this.f39959f.f(c1276uK);
    }

    @Override // p192m2.InterfaceC2985m
    public void b(C c10) throws J {
        C1774a.j(this.f39959f);
        while (c10.a() > 0) {
            switch (this.f39960g) {
                case 0:
                    if (j(c10)) {
                        int i10 = this.f39966m;
                        if (i10 == 3 || i10 == 4) {
                            this.f39960g = 4;
                        } else if (i10 != 1) {
                            this.f39960g = 2;
                        } else {
                            this.f39960g = 1;
                        }
                    }
                    break;
                case 1:
                    if (a(c10, this.f39954a.e(), 18)) {
                        g();
                        this.f39954a.U(0);
                        this.f39959f.b(this.f39954a, 18);
                        this.f39960g = 6;
                    }
                    break;
                case 2:
                    if (a(c10, this.f39954a.e(), 7)) {
                        this.f39967n = C0714o.j(this.f39954a.e());
                        this.f39960g = 3;
                    }
                    break;
                case 3:
                    if (a(c10, this.f39954a.e(), this.f39967n)) {
                        h();
                        this.f39954a.U(0);
                        this.f39959f.b(this.f39954a, this.f39967n);
                        this.f39960g = 6;
                    }
                    break;
                case 4:
                    if (a(c10, this.f39954a.e(), 6)) {
                        int iL = C0714o.l(this.f39954a.e());
                        this.f39968o = iL;
                        int i11 = this.f39961h;
                        if (i11 > iL) {
                            int i12 = i11 - iL;
                            this.f39961h = i11 - i12;
                            c10.U(c10.f() - i12);
                        }
                        this.f39960g = 5;
                    }
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    if (a(c10, this.f39954a.e(), this.f39968o)) {
                        i();
                        this.f39954a.U(0);
                        this.f39959f.b(this.f39954a, this.f39968o);
                        this.f39960g = 6;
                    }
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    int iMin = Math.min(c10.a(), this.f39965l - this.f39961h);
                    this.f39959f.b(c10, iMin);
                    int i13 = this.f39961h + iMin;
                    this.f39961h = i13;
                    if (i13 == this.f39965l) {
                        C1774a.h(this.f39969p != -9223372036854775807L);
                        this.f39959f.a(this.f39969p, this.f39966m == 4 ? 0 : 1, this.f39965l, 0, null);
                        this.f39969p += this.f39963j;
                        this.f39960g = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // p192m2.InterfaceC2985m
    public void c() {
        this.f39960g = 0;
        this.f39961h = 0;
        this.f39962i = 0;
        this.f39969p = -9223372036854775807L;
        this.f39955b.set(0);
    }

    @Override // p192m2.InterfaceC2985m
    public void d(r rVar, K.d dVar) {
        dVar.a();
        this.f39958e = dVar.b();
        this.f39959f = rVar.e(dVar.c(), 1);
    }

    @Override // p192m2.InterfaceC2985m
    public void f(long j10, int i10) {
        this.f39969p = j10;
    }

    @Override // p192m2.InterfaceC2985m
    public void e(boolean z10) {
    }
}
