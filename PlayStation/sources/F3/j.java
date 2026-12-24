package F3;

import p358x3.C3296k;
import p358x3.L;
import p358x3.M;

/* JADX INFO: compiled from: MergePaths.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f2406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2407c;

    /* JADX INFO: compiled from: MergePaths.java */
    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static a d(int i10) {
            if (i10 == 1) {
                return MERGE;
            }
            if (i10 == 2) {
                return ADD;
            }
            if (i10 == 3) {
                return SUBTRACT;
            }
            if (i10 != 4) {
                return i10 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public j(String str, a aVar, boolean z10) {
        this.f2405a = str;
        this.f2406b = aVar;
        this.f2407c = z10;
    }

    @Override // F3.c
    public p388z3.c a(L l10, C3296k c3296k, G3.b bVar) {
        if (l10.g0(M.MergePathsApi19)) {
            return new p388z3.l(this);
        }
        K3.d.c("Animation contains merge paths but they are disabled.");
        return null;
    }

    public a b() {
        return this.f2406b;
    }

    public String c() {
        return this.f2405a;
    }

    public boolean d() {
        return this.f2407c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f2406b + '}';
    }
}
