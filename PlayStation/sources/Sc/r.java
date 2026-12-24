package Sc;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'v' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: UnsignedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f8411A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final r f8412v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final r f8413w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final r f8414x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final r f8415y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ r[] f8416z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p323ud.b f8417q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p323ud.f f8418u;

    static {
        ud.b.a aVar = p323ud.b.f47541d;
        f8412v = new r("UBYTEARRAY", 0, ud.b.a.b(aVar, "kotlin/UByteArray", false, 2, null));
        f8413w = new r("USHORTARRAY", 1, ud.b.a.b(aVar, "kotlin/UShortArray", false, 2, null));
        f8414x = new r("UINTARRAY", 2, ud.b.a.b(aVar, "kotlin/UIntArray", false, 2, null));
        f8415y = new r("ULONGARRAY", 3, ud.b.a.b(aVar, "kotlin/ULongArray", false, 2, null));
        r[] rVarArrB = b();
        f8416z = rVarArrB;
        f8411A = p382yc.a.a(rVarArrB);
    }

    private r(String str, int i10, p323ud.b bVar) {
        super(str, i10);
        this.f8417q = bVar;
        this.f8418u = bVar.h();
    }

    private static final /* synthetic */ r[] b() {
        return new r[]{f8412v, f8413w, f8414x, f8415y};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f8416z.clone();
    }

    public final p323ud.f d() {
        return this.f8418u;
    }
}
