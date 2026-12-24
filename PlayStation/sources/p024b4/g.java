package p024b4;

import X3.f;
import Z3.v;
import android.annotation.SuppressLint;

/* JADX INFO: compiled from: LruResourceCache.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends p284s4.g<f, v<?>> implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.a f21881e;

    public g(long j10) {
        super(j10);
    }

    @Override // p024b4.h
    @SuppressLint({"InlinedApi"})
    public void a(int i10) {
        if (i10 >= 40) {
            b();
        } else if (i10 >= 20 || i10 == 15) {
            m(h() / 2);
        }
    }

    @Override // p024b4.h
    public /* bridge */ /* synthetic */ v c(f fVar, v vVar) {
        return (v) super.k(fVar, vVar);
    }

    @Override // p024b4.h
    public void d(h.a aVar) {
        this.f21881e = aVar;
    }

    @Override // p024b4.h
    public /* bridge */ /* synthetic */ v e(f fVar) {
        return (v) super.l(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p284s4.g
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(v<?> vVar) {
        return vVar == null ? super.i(null) : vVar.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p284s4.g
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(f fVar, v<?> vVar) {
        h.a aVar = this.f21881e;
        if (aVar == null || vVar == null) {
            return;
        }
        aVar.c(vVar);
    }
}
