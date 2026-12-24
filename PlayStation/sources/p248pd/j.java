package p248pd;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public enum j implements wd.j.a {
    DECLARATION(0, 0),
    FAKE_OVERRIDE(1, 1),
    DELEGATION(2, 2),
    SYNTHESIZED(3, 3);


    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static wd.j.b<j> f43541y = new wd.j.b<j>() { // from class: pd.j.a
        @Override // wd.j.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(int i10) {
            return j.b(i10);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f43543q;

    j(int i10, int i11) {
        this.f43543q = i11;
    }

    public static j b(int i10) {
        if (i10 == 0) {
            return DECLARATION;
        }
        if (i10 == 1) {
            return FAKE_OVERRIDE;
        }
        if (i10 == 2) {
            return DELEGATION;
        }
        if (i10 != 3) {
            return null;
        }
        return SYNTHESIZED;
    }

    @Override // wd.j.a
    public final int a() {
        return this.f43543q;
    }
}
