package p356x1;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import p037c1.C;
import p037c1.C1774a;
import p085f1.H;
import p085f1.InterfaceC2176g;
import p085f1.o;

/* JADX INFO: renamed from: x1.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IcyDataSource.java */
/* JADX INFO: loaded from: classes.dex */
final class C3283x implements InterfaceC2176g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2176g f49170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f49171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f49172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f49173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f49174e;

    /* JADX INFO: renamed from: x1.x$a */
    /* JADX INFO: compiled from: IcyDataSource.java */
    public interface a {
        void a(C c10);
    }

    public C3283x(InterfaceC2176g interfaceC2176g, int i10, a aVar) {
        C1774a.a(i10 > 0);
        this.f49170a = interfaceC2176g;
        this.f49171b = i10;
        this.f49172c = aVar;
        this.f49173d = new byte[1];
        this.f49174e = i10;
    }

    private boolean o() {
        if (this.f49170a.read(this.f49173d, 0, 1) == -1) {
            return false;
        }
        int i10 = (this.f49173d[0] & 255) << 4;
        if (i10 == 0) {
            return true;
        }
        byte[] bArr = new byte[i10];
        int i11 = i10;
        int i12 = 0;
        while (i11 > 0) {
            int i13 = this.f49170a.read(bArr, i12, i11);
            if (i13 == -1) {
                return false;
            }
            i12 += i13;
            i11 -= i13;
        }
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        if (i10 > 0) {
            this.f49172c.a(new C(bArr, i10));
        }
        return true;
    }

    @Override // p085f1.InterfaceC2176g
    public long a(o oVar) {
        throw new UnsupportedOperationException();
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // p085f1.InterfaceC2176g
    public Map<String, List<String>> h() {
        return this.f49170a.h();
    }

    @Override // p085f1.InterfaceC2176g
    public void k(H h10) {
        C1774a.f(h10);
        this.f49170a.k(h10);
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        return this.f49170a.m();
    }

    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) {
        if (this.f49174e == 0) {
            if (!o()) {
                return -1;
            }
            this.f49174e = this.f49171b;
        }
        int i12 = this.f49170a.read(bArr, i10, Math.min(this.f49174e, i11));
        if (i12 != -1) {
            this.f49174e -= i12;
        }
        return i12;
    }
}
