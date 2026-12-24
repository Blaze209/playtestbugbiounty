package p054d2;

import G1.J;
import G1.O;
import G1.r;
import android.util.SparseArray;

/* JADX INFO: compiled from: SubtitleTranscodingExtractorOutput.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements r {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final r f30810q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final r.a f30811u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final SparseArray<v> f30812v = new SparseArray<>();

    public t(r rVar, r.a aVar) {
        this.f30810q = rVar;
        this.f30811u = aVar;
    }

    public void a() {
        for (int i10 = 0; i10 < this.f30812v.size(); i10++) {
            this.f30812v.valueAt(i10).k();
        }
    }

    @Override // G1.r
    public O e(int i10, int i11) {
        if (i11 != 3) {
            return this.f30810q.e(i10, i11);
        }
        v vVar = this.f30812v.get(i10);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(this.f30810q.e(i10, i11), this.f30811u);
        this.f30812v.put(i10, vVar2);
        return vVar2;
    }

    @Override // G1.r
    public void g() {
        this.f30810q.g();
    }

    @Override // G1.r
    public void o(J j10) {
        this.f30810q.o(j10);
    }
}
