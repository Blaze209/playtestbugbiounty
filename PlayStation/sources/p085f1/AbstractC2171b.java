package p085f1;

import java.util.ArrayList;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: renamed from: f1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2171b implements InterfaceC2176g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f32379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<H> f32380b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f32381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o f32382d;

    protected AbstractC2171b(boolean z10) {
        this.f32379a = z10;
    }

    @Override // p085f1.InterfaceC2176g
    public final void k(H h10) {
        C1774a.f(h10);
        if (this.f32380b.contains(h10)) {
            return;
        }
        this.f32380b.add(h10);
        this.f32381c++;
    }

    protected final void o(int i10) {
        o oVar = (o) S.l(this.f32382d);
        for (int i11 = 0; i11 < this.f32381c; i11++) {
            this.f32380b.get(i11).i(this, oVar, this.f32379a, i10);
        }
    }

    protected final void p() {
        o oVar = (o) S.l(this.f32382d);
        for (int i10 = 0; i10 < this.f32381c; i10++) {
            this.f32380b.get(i10).h(this, oVar, this.f32379a);
        }
        this.f32382d = null;
    }

    protected final void q(o oVar) {
        for (int i10 = 0; i10 < this.f32381c; i10++) {
            this.f32380b.get(i10).f(this, oVar, this.f32379a);
        }
    }

    protected final void r(o oVar) {
        this.f32382d = oVar;
        for (int i10 = 0; i10 < this.f32381c; i10++) {
            this.f32380b.get(i10).e(this, oVar, this.f32379a);
        }
    }
}
