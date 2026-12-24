package p054d2;

import G1.O;
import Z0.C1276u;
import Z0.I;
import Z0.InterfaceC1267k;
import java.io.EOFException;
import p037c1.C;
import p037c1.C1774a;
import p037c1.InterfaceC1782i;
import p037c1.S;

/* JADX INFO: compiled from: SubtitleTranscodingTrackOutput.java */
/* JADX INFO: loaded from: classes.dex */
final class v implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f30816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r.a f30817b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f30823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C1276u f30824i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f30818c = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30820e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30821f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f30822g = S.f22452f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C f30819d = new C();

    public v(O o10, r.a aVar) {
        this.f30816a = o10;
        this.f30817b = aVar;
    }

    private void h(int i10) {
        int length = this.f30822g.length;
        int i11 = this.f30821f;
        if (length - i11 >= i10) {
            return;
        }
        int i12 = i11 - this.f30820e;
        int iMax = Math.max(i12 * 2, i10 + i12);
        byte[] bArr = this.f30822g;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f30820e, bArr2, 0, i12);
        this.f30820e = 0;
        this.f30821f = i12;
        this.f30822g = bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void i(d dVar, long j10, int i10) {
        C1774a.j(this.f30824i);
        byte[] bArrA = this.f30818c.a(dVar.f30776a, dVar.f30778c);
        this.f30819d.R(bArrA);
        this.f30816a.b(this.f30819d, bArrA.length);
        long j11 = dVar.f30777b;
        if (j11 == -9223372036854775807L) {
            C1774a.h(this.f30824i.f12342s == Long.MAX_VALUE);
        } else {
            long j12 = this.f30824i.f12342s;
            j10 = j12 == Long.MAX_VALUE ? j10 + j11 : j11 + j12;
        }
        this.f30816a.a(j10, i10, bArrA.length, 0, null);
    }

    @Override // G1.O
    public void a(final long j10, final int i10, int i11, int i12, O.a aVar) {
        if (this.f30823h == null) {
            this.f30816a.a(j10, i10, i11, i12, aVar);
            return;
        }
        C1774a.b(aVar == null, "DRM on subtitles is not supported");
        int i13 = (this.f30821f - i12) - i11;
        this.f30823h.b(this.f30822g, i13, i11, r.b.b(), new InterfaceC1782i() { // from class: d2.u
            @Override // p037c1.InterfaceC1782i
            public final void accept(Object obj) {
                this.f30813a.i(j10, i10, (d) obj);
            }
        });
        int i14 = i13 + i11;
        this.f30820e = i14;
        if (i14 == this.f30821f) {
            this.f30820e = 0;
            this.f30821f = 0;
        }
    }

    @Override // G1.O
    public void c(C c10, int i10, int i11) {
        if (this.f30823h == null) {
            this.f30816a.c(c10, i10, i11);
            return;
        }
        h(i10);
        c10.l(this.f30822g, this.f30821f, i10);
        this.f30821f += i10;
    }

    @Override // G1.O
    public int e(InterfaceC1267k interfaceC1267k, int i10, boolean z10, int i11) throws EOFException {
        if (this.f30823h == null) {
            return this.f30816a.e(interfaceC1267k, i10, z10, i11);
        }
        h(i10);
        int i12 = interfaceC1267k.read(this.f30822g, this.f30821f, i10);
        if (i12 != -1) {
            this.f30821f += i12;
            return i12;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // G1.O
    public void f(C1276u c1276u) {
        C1774a.f(c1276u.f12337n);
        C1774a.a(I.k(c1276u.f12337n) == 3);
        if (!c1276u.equals(this.f30824i)) {
            this.f30824i = c1276u;
            this.f30823h = this.f30817b.b(c1276u) ? this.f30817b.a(c1276u) : null;
        }
        if (this.f30823h == null) {
            this.f30816a.f(c1276u);
        } else {
            this.f30816a.f(c1276u.a().o0("application/x-media3-cues").O(c1276u.f12337n).s0(Long.MAX_VALUE).S(this.f30817b.c(c1276u)).K());
        }
    }

    public void k() {
        r rVar = this.f30823h;
        if (rVar != null) {
            rVar.reset();
        }
    }
}
