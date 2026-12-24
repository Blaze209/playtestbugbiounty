package p356x1;

import S8.f;
import T8.AbstractC1093y;
import T8.G;
import Z0.a0;
import android.os.Bundle;
import p037c1.C1777d;
import p037c1.S;
import p037c1.r;

/* JADX INFO: compiled from: TrackGroupArray.java */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m0 f49113d = new m0(new a0[0]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f49114e = S.L0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC1093y<a0> f49116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f49117c;

    public m0(a0... a0VarArr) {
        this.f49116b = AbstractC1093y.w(a0VarArr);
        this.f49115a = a0VarArr.length;
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer e(a0 a0Var) {
        return Integer.valueOf(a0Var.f12077c);
    }

    private void g() {
        int i10 = 0;
        while (i10 < this.f49116b.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.f49116b.size(); i12++) {
                if (this.f49116b.get(i10).equals(this.f49116b.get(i12))) {
                    r.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    public a0 b(int i10) {
        return this.f49116b.get(i10);
    }

    public AbstractC1093y<Integer> c() {
        return AbstractC1093y.v(G.k(this.f49116b, new f() { // from class: x1.l0
            @Override // S8.f
            public final Object apply(Object obj) {
                return m0.e((a0) obj);
            }
        }));
    }

    public int d(a0 a0Var) {
        int iIndexOf = this.f49116b.indexOf(a0Var);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m0.class != obj.getClass()) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return this.f49115a == m0Var.f49115a && this.f49116b.equals(m0Var.f49116b);
    }

    public Bundle f() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f49114e, C1777d.h(this.f49116b, new f() { // from class: x1.k0
            @Override // S8.f
            public final Object apply(Object obj) {
                return ((a0) obj).h();
            }
        }));
        return bundle;
    }

    public int hashCode() {
        if (this.f49117c == 0) {
            this.f49117c = this.f49116b.hashCode();
        }
        return this.f49117c;
    }
}
