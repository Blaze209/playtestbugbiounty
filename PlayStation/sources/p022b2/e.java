package p022b2;

import G1.C0717s;
import G1.InterfaceC0716q;
import java.util.Arrays;
import p037c1.C;
import p037c1.C1774a;

/* JADX INFO: compiled from: OggPacket.java */
/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f21823a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f21824b = new C(new byte[65025], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21825c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f21827e;

    e() {
    }

    private int a(int i10) {
        int i11;
        int i12 = 0;
        this.f21826d = 0;
        do {
            int i13 = this.f21826d;
            int i14 = i10 + i13;
            f fVar = this.f21823a;
            if (i14 >= fVar.f21834g) {
                break;
            }
            int[] iArr = fVar.f21837j;
            this.f21826d = i13 + 1;
            i11 = iArr[i13 + i10];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    public f b() {
        return this.f21823a;
    }

    public C c() {
        return this.f21824b;
    }

    public boolean d(InterfaceC0716q interfaceC0716q) {
        int i10;
        C1774a.h(interfaceC0716q != null);
        if (this.f21827e) {
            this.f21827e = false;
            this.f21824b.Q(0);
        }
        while (!this.f21827e) {
            if (this.f21825c < 0) {
                if (!this.f21823a.c(interfaceC0716q) || !this.f21823a.a(interfaceC0716q, true)) {
                    return false;
                }
                f fVar = this.f21823a;
                int iA = fVar.f21835h;
                if ((fVar.f21829b & 1) == 1 && this.f21824b.g() == 0) {
                    iA += a(0);
                    i10 = this.f21826d;
                } else {
                    i10 = 0;
                }
                if (!C0717s.e(interfaceC0716q, iA)) {
                    return false;
                }
                this.f21825c = i10;
            }
            int iA2 = a(this.f21825c);
            int i11 = this.f21825c + this.f21826d;
            if (iA2 > 0) {
                C c10 = this.f21824b;
                c10.c(c10.g() + iA2);
                if (!C0717s.d(interfaceC0716q, this.f21824b.e(), this.f21824b.g(), iA2)) {
                    return false;
                }
                C c11 = this.f21824b;
                c11.T(c11.g() + iA2);
                this.f21827e = this.f21823a.f21837j[i11 + (-1)] != 255;
            }
            if (i11 == this.f21823a.f21834g) {
                i11 = -1;
            }
            this.f21825c = i11;
        }
        return true;
    }

    public void e() {
        this.f21823a.b();
        this.f21824b.Q(0);
        this.f21825c = -1;
        this.f21827e = false;
    }

    public void f() {
        if (this.f21824b.e().length == 65025) {
            return;
        }
        C c10 = this.f21824b;
        c10.S(Arrays.copyOf(c10.e(), Math.max(65025, this.f21824b.g())), this.f21824b.g());
    }
}
