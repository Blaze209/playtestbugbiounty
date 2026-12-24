package Y1;

import G1.InterfaceC0716q;
import p037c1.C;

/* JADX INFO: compiled from: Sniffer.java */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f11056a = new C(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11057b;

    private long a(InterfaceC0716q interfaceC0716q) {
        int i10 = 0;
        interfaceC0716q.n(this.f11056a.e(), 0, 1);
        int i11 = this.f11056a.e()[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = 128;
        int i13 = 0;
        while ((i11 & i12) == 0) {
            i12 >>= 1;
            i13++;
        }
        int i14 = i11 & (~i12);
        interfaceC0716q.n(this.f11056a.e(), 1, i13);
        while (i10 < i13) {
            i10++;
            i14 = (this.f11056a.e()[i10] & 255) + (i14 << 8);
        }
        this.f11057b += i13 + 1;
        return i14;
    }

    public boolean b(InterfaceC0716q interfaceC0716q) {
        long length = interfaceC0716q.getLength();
        long j10 = 1024;
        if (length != -1 && length <= 1024) {
            j10 = length;
        }
        int i10 = (int) j10;
        interfaceC0716q.n(this.f11056a.e(), 0, 4);
        long J10 = this.f11056a.J();
        this.f11057b = 4;
        while (J10 != 440786851) {
            int i11 = this.f11057b + 1;
            this.f11057b = i11;
            if (i11 == i10) {
                return false;
            }
            interfaceC0716q.n(this.f11056a.e(), 0, 1);
            J10 = ((J10 << 8) & (-256)) | ((long) (this.f11056a.e()[0] & 255));
        }
        long jA = a(interfaceC0716q);
        long j11 = this.f11057b;
        if (jA == Long.MIN_VALUE) {
            return false;
        }
        if (length != -1 && j11 + jA >= length) {
            return false;
        }
        while (true) {
            int i12 = this.f11057b;
            long j12 = j11 + jA;
            if (i12 >= j12) {
                return ((long) i12) == j12;
            }
            if (a(interfaceC0716q) == Long.MIN_VALUE) {
                return false;
            }
            long jA2 = a(interfaceC0716q);
            if (jA2 < 0 || jA2 > 2147483647L) {
                return false;
            }
            if (jA2 != 0) {
                int i13 = (int) jA2;
                interfaceC0716q.f(i13);
                this.f11057b += i13;
            }
        }
    }
}
