package Sc;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'w' uses external variables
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
public final class s {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final /* synthetic */ s[] f8419A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f8420B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final s f8421w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final s f8422x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final s f8423y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final s f8424z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p323ud.b f8425q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p323ud.f f8426u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p323ud.b f8427v;

    static {
        ud.b.a aVar = p323ud.b.f47541d;
        f8421w = new s("UBYTE", 0, ud.b.a.b(aVar, "kotlin/UByte", false, 2, null));
        f8422x = new s("USHORT", 1, ud.b.a.b(aVar, "kotlin/UShort", false, 2, null));
        f8423y = new s("UINT", 2, ud.b.a.b(aVar, "kotlin/UInt", false, 2, null));
        f8424z = new s("ULONG", 3, ud.b.a.b(aVar, "kotlin/ULong", false, 2, null));
        s[] sVarArrB = b();
        f8419A = sVarArrB;
        f8420B = p382yc.a.a(sVarArrB);
    }

    private s(String str, int i10, p323ud.b bVar) {
        super(str, i10);
        this.f8425q = bVar;
        p323ud.f fVarH = bVar.h();
        this.f8426u = fVarH;
        p323ud.c cVarF = bVar.f();
        p323ud.f fVarJ = p323ud.f.j(fVarH.d() + "Array");
        kotlin.jvm.internal.l.f(fVarJ, "identifier(...)");
        this.f8427v = new p323ud.b(cVarF, fVarJ);
    }

    private static final /* synthetic */ s[] b() {
        return new s[]{f8421w, f8422x, f8423y, f8424z};
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f8419A.clone();
    }

    public final p323ud.b d() {
        return this.f8427v;
    }

    public final p323ud.b e() {
        return this.f8425q;
    }

    public final p323ud.f f() {
        return this.f8426u;
    }
}
