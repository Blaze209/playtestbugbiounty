package p354x;

import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: compiled from: DynamicRange.java */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C f48429c = new C(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C f48430d = new C(1, 8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C f48431e = new C(2, 10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C f48432f = new C(3, 10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C f48433g = new C(4, 10);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C f48434h = new C(5, 10);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C f48435i = new C(6, 10);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C f48436j = new C(6, 8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48438b;

    public C(int i10, int i11) {
        this.f48437a = i10;
        this.f48438b = i11;
    }

    private static String c(int i10) {
        switch (i10) {
            case 0:
                return "UNSPECIFIED";
            case 1:
                return "SDR";
            case 2:
                return "HDR_UNSPECIFIED";
            case 3:
                return "HLG";
            case 4:
                return "HDR10";
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return "HDR10_PLUS";
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return "DOLBY_VISION";
            default:
                return "<Unknown>";
        }
    }

    public int a() {
        return this.f48438b;
    }

    public int b() {
        return this.f48437a;
    }

    public boolean d() {
        return e() && b() != 1 && a() == 10;
    }

    public boolean e() {
        return (b() == 0 || b() == 2 || a() == 0) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c10 = (C) obj;
        return this.f48437a == c10.b() && this.f48438b == c10.a();
    }

    public int hashCode() {
        return ((this.f48437a ^ 1000003) * 1000003) ^ this.f48438b;
    }

    public String toString() {
        return "DynamicRange@" + Integer.toHexString(System.identityHashCode(this)) + "{encoding=" + c(this.f48437a) + ", bitDepth=" + this.f48438b + "}";
    }
}
