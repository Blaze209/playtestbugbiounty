package F3;

/* JADX INFO: compiled from: Mask.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f2396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E3.h f2397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E3.d f2398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f2399d;

    /* JADX INFO: compiled from: Mask.java */
    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public i(a aVar, E3.h hVar, E3.d dVar, boolean z10) {
        this.f2396a = aVar;
        this.f2397b = hVar;
        this.f2398c = dVar;
        this.f2399d = z10;
    }

    public a a() {
        return this.f2396a;
    }

    public E3.h b() {
        return this.f2397b;
    }

    public E3.d c() {
        return this.f2398c;
    }

    public boolean d() {
        return this.f2399d;
    }
}
