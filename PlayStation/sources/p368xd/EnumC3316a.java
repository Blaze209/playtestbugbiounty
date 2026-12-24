package p368xd;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p382yc.a;

/* JADX INFO: renamed from: xd.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC3316a {
    NO_ARGUMENTS(false, false, 3, null),
    UNLESS_EMPTY(true, false, 2, null),
    ALWAYS_PARENTHESIZED(true, true);


    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f49693z = a.a(b());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f49694q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f49695u;

    EnumC3316a(boolean z10, boolean z11) {
        this.f49694q = z10;
        this.f49695u = z11;
    }

    public final boolean d() {
        return this.f49694q;
    }

    public final boolean e() {
        return this.f49695u;
    }

    /* synthetic */ EnumC3316a(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }
}
