package p248pd;

import p353wd.j;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public enum k implements j.a {
    FINAL(0, 0),
    OPEN(1, 1),
    ABSTRACT(2, 2),
    SEALED(3, 3);


    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static j.b<k> f43548y = new j.b<k>() { // from class: pd.k.a
        @Override // wd.j.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k a(int i10) {
            return k.b(i10);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f43550q;

    k(int i10, int i11) {
        this.f43550q = i11;
    }

    public static k b(int i10) {
        if (i10 == 0) {
            return FINAL;
        }
        if (i10 == 1) {
            return OPEN;
        }
        if (i10 == 2) {
            return ABSTRACT;
        }
        if (i10 != 3) {
            return null;
        }
        return SEALED;
    }

    @Override // wd.j.a
    public final int a() {
        return this.f43550q;
    }
}
