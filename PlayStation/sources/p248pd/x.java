package p248pd;

import p353wd.j;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public enum x implements j.a {
    INTERNAL(0, 0),
    PRIVATE(1, 1),
    PROTECTED(2, 2),
    PUBLIC(3, 3),
    PRIVATE_TO_THIS(4, 4),
    LOCAL(5, 5);


    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static j.b<x> f43829A = new j.b<x>() { // from class: pd.x.a
        @Override // wd.j.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public x a(int i10) {
            return x.b(i10);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f43837q;

    x(int i10, int i11) {
        this.f43837q = i11;
    }

    public static x b(int i10) {
        if (i10 == 0) {
            return INTERNAL;
        }
        if (i10 == 1) {
            return PRIVATE;
        }
        if (i10 == 2) {
            return PROTECTED;
        }
        if (i10 == 3) {
            return PUBLIC;
        }
        if (i10 == 4) {
            return PRIVATE_TO_THIS;
        }
        if (i10 != 5) {
            return null;
        }
        return LOCAL;
    }

    @Override // wd.j.a
    public final int a() {
        return this.f43837q;
    }
}
