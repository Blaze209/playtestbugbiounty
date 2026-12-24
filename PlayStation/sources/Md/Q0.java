package Md;

import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: Variance.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum Q0 {
    INVARIANT("", true, true, 0),
    IN_VARIANCE("in", true, false, -1),
    OUT_VARIANCE("out", false, true, 1);


    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f6095B = p382yc.a.a(b());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f6099q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f6100u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f6101v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f6102w;

    Q0(String str, boolean z10, boolean z11, int i10) {
        this.f6099q = str;
        this.f6100u = z10;
        this.f6101v = z11;
        this.f6102w = i10;
    }

    public final boolean d() {
        return this.f6101v;
    }

    public final String e() {
        return this.f6099q;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f6099q;
    }
}
