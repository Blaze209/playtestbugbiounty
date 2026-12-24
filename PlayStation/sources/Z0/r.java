package Z0;

import android.util.SparseBooleanArray;
import p037c1.C1774a;

/* JADX INFO: compiled from: FlagSet.java */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseBooleanArray f12275a;

    /* JADX INFO: compiled from: FlagSet.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseBooleanArray f12276a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f12277b;

        public b a(int i10) {
            C1774a.h(!this.f12277b);
            this.f12276a.append(i10, true);
            return this;
        }

        public b b(r rVar) {
            for (int i10 = 0; i10 < rVar.d(); i10++) {
                a(rVar.c(i10));
            }
            return this;
        }

        public b c(int... iArr) {
            for (int i10 : iArr) {
                a(i10);
            }
            return this;
        }

        public b d(int i10, boolean z10) {
            return z10 ? a(i10) : this;
        }

        public r e() {
            C1774a.h(!this.f12277b);
            this.f12277b = true;
            return new r(this.f12276a);
        }
    }

    public boolean a(int i10) {
        return this.f12275a.get(i10);
    }

    public boolean b(int... iArr) {
        for (int i10 : iArr) {
            if (a(i10)) {
                return true;
            }
        }
        return false;
    }

    public int c(int i10) {
        C1774a.c(i10, 0, d());
        return this.f12275a.keyAt(i10);
    }

    public int d() {
        return this.f12275a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (p037c1.S.f22447a >= 24) {
            return this.f12275a.equals(rVar.f12275a);
        }
        if (d() != rVar.d()) {
            return false;
        }
        for (int i10 = 0; i10 < d(); i10++) {
            if (c(i10) != rVar.c(i10)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (p037c1.S.f22447a >= 24) {
            return this.f12275a.hashCode();
        }
        int iD = d();
        for (int i10 = 0; i10 < d(); i10++) {
            iD = (iD * 31) + c(i10);
        }
        return iD;
    }

    private r(SparseBooleanArray sparseBooleanArray) {
        this.f12275a = sparseBooleanArray;
    }
}
