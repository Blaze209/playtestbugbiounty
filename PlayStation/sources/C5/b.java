package C5;

/* JADX INFO: compiled from: AnimatedDrawableFrameInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f1282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final EnumC0019b f1283g;

    /* JADX INFO: compiled from: AnimatedDrawableFrameInfo.java */
    public enum a {
        BLEND_WITH_PREVIOUS,
        NO_BLEND
    }

    /* JADX INFO: renamed from: C5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimatedDrawableFrameInfo.java */
    public enum EnumC0019b {
        DISPOSE_DO_NOT,
        DISPOSE_TO_BACKGROUND,
        DISPOSE_TO_PREVIOUS
    }

    public b(int i10, int i11, int i12, int i13, int i14, a aVar, EnumC0019b enumC0019b) {
        this.f1277a = i10;
        this.f1278b = i11;
        this.f1279c = i12;
        this.f1280d = i13;
        this.f1281e = i14;
        this.f1282f = aVar;
        this.f1283g = enumC0019b;
    }
}
