package p085f1;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import p037c1.C1774a;

/* JADX INFO: compiled from: TeeDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class G implements InterfaceC2176g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2176g f32361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2175f f32362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f32363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f32364d;

    public G(InterfaceC2176g interfaceC2176g, InterfaceC2175f interfaceC2175f) {
        this.f32361a = (InterfaceC2176g) C1774a.f(interfaceC2176g);
        this.f32362b = (InterfaceC2175f) C1774a.f(interfaceC2175f);
    }

    @Override // p085f1.InterfaceC2176g
    public long a(o oVar) {
        long jA = this.f32361a.a(oVar);
        this.f32364d = jA;
        if (jA == 0) {
            return 0L;
        }
        if (oVar.f32415h == -1 && jA != -1) {
            oVar = oVar.f(0L, jA);
        }
        this.f32363c = true;
        this.f32362b.a(oVar);
        return this.f32364d;
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
        try {
            this.f32361a.close();
        } finally {
            if (this.f32363c) {
                this.f32363c = false;
                this.f32362b.close();
            }
        }
    }

    @Override // p085f1.InterfaceC2176g
    public Map<String, List<String>> h() {
        return this.f32361a.h();
    }

    @Override // p085f1.InterfaceC2176g
    public void k(H h10) {
        C1774a.f(h10);
        this.f32361a.k(h10);
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        return this.f32361a.m();
    }

    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) {
        if (this.f32364d == 0) {
            return -1;
        }
        int i12 = this.f32361a.read(bArr, i10, i11);
        if (i12 > 0) {
            this.f32362b.j(bArr, i10, i12);
            long j10 = this.f32364d;
            if (j10 != -1) {
                this.f32364d = j10 - ((long) i12);
            }
        }
        return i12;
    }
}
