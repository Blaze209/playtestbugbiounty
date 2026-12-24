package p085f1;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p037c1.C1774a;

/* JADX INFO: compiled from: StatsDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class F implements InterfaceC2176g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2176g f32357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f32358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f32359c = Uri.EMPTY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, List<String>> f32360d = Collections.emptyMap();

    public F(InterfaceC2176g interfaceC2176g) {
        this.f32357a = (InterfaceC2176g) C1774a.f(interfaceC2176g);
    }

    @Override // p085f1.InterfaceC2176g
    public long a(o oVar) {
        this.f32359c = oVar.f32408a;
        this.f32360d = Collections.emptyMap();
        long jA = this.f32357a.a(oVar);
        this.f32359c = (Uri) C1774a.f(m());
        this.f32360d = h();
        return jA;
    }

    @Override // p085f1.InterfaceC2176g
    public void close() {
        this.f32357a.close();
    }

    @Override // p085f1.InterfaceC2176g
    public Map<String, List<String>> h() {
        return this.f32357a.h();
    }

    @Override // p085f1.InterfaceC2176g
    public void k(H h10) {
        C1774a.f(h10);
        this.f32357a.k(h10);
    }

    @Override // p085f1.InterfaceC2176g
    public Uri m() {
        return this.f32357a.m();
    }

    public long o() {
        return this.f32358b;
    }

    public Uri p() {
        return this.f32359c;
    }

    public Map<String, List<String>> q() {
        return this.f32360d;
    }

    public void r() {
        this.f32358b = 0L;
    }

    @Override // Z0.InterfaceC1267k
    public int read(byte[] bArr, int i10, int i11) {
        int i12 = this.f32357a.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f32358b += (long) i12;
        }
        return i12;
    }
}
