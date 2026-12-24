package I1;

import p037c1.C;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: AviStreamHeaderChunk.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3612f;

    private d(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f3607a = i10;
        this.f3608b = i11;
        this.f3609c = i12;
        this.f3610d = i13;
        this.f3611e = i14;
        this.f3612f = i15;
    }

    public static d c(C c10) {
        int iU = c10.u();
        c10.V(12);
        int iU2 = c10.u();
        int iU3 = c10.u();
        int iU4 = c10.u();
        c10.V(4);
        int iU5 = c10.u();
        int iU6 = c10.u();
        c10.V(8);
        return new d(iU, iU2, iU3, iU4, iU5, iU6);
    }

    public long a() {
        return S.r1(this.f3611e, ((long) this.f3609c) * 1000000, this.f3610d);
    }

    public int b() {
        int i10 = this.f3607a;
        if (i10 == 1935960438) {
            return 2;
        }
        if (i10 == 1935963489) {
            return 1;
        }
        if (i10 == 1937012852) {
            return 3;
        }
        r.i("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f3607a));
        return -1;
    }

    @Override // I1.a
    public int getType() {
        return 1752331379;
    }
}
