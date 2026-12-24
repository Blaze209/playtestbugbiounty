package B1;

import Z0.h0;
import p037c1.C1774a;
import p037c1.S;

/* JADX INFO: compiled from: TrackSelectorResult.java */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p146j1.u[] f731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z[] f732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h0 f733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f734e;

    public G(p146j1.u[] uVarArr, z[] zVarArr, h0 h0Var, Object obj) {
        C1774a.a(uVarArr.length == zVarArr.length);
        this.f731b = uVarArr;
        this.f732c = (z[]) zVarArr.clone();
        this.f733d = h0Var;
        this.f734e = obj;
        this.f730a = uVarArr.length;
    }

    public boolean a(G g10) {
        if (g10 == null || g10.f732c.length != this.f732c.length) {
            return false;
        }
        for (int i10 = 0; i10 < this.f732c.length; i10++) {
            if (!b(g10, i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(G g10, int i10) {
        return g10 != null && S.f(this.f731b[i10], g10.f731b[i10]) && S.f(this.f732c[i10], g10.f732c[i10]);
    }

    public boolean c(int i10) {
        return this.f731b[i10] != null;
    }
}
