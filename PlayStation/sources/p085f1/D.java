package p085f1;

import Z0.P;
import android.net.Uri;
import java.util.List;
import java.util.Map;
import p037c1.C1774a;

/* JADX INFO: compiled from: PriorityDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class D implements InterfaceC2176g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2176g f32348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final P f32349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32350c;

    public D(InterfaceC2176g interfaceC2176g, P p10, int i10) {
        this.f32348a = (InterfaceC2176g) C1774a.f(interfaceC2176g);
        this.f32349b = (P) C1774a.f(p10);
        this.f32350c = i10;
    }

    @Override // p085f1.InterfaceC2176g
    public long a(o oVar) {
        this.f32349b.b(this.f32350c);
        return this.f32348a.a(oVar);
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
        this.f32348a.close();
    }

    @Override // p085f1.InterfaceC2176g
    public Map<String, List<String>> h() {
        return this.f32348a.h();
    }

    @Override // p085f1.InterfaceC2176g
    public void k(H h10) {
        C1774a.f(h10);
        this.f32348a.k(h10);
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        return this.f32348a.m();
    }

    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) {
        this.f32349b.b(this.f32350c);
        return this.f32348a.read(bArr, i10, i11);
    }
}
