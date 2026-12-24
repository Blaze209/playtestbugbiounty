package Sc;

import java.util.Set;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.Q;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v0 Sc.m, still in use, count: 1, list:
  (r4v0 Sc.m) from 0x0074: FILLED_NEW_ARRAY (r4v0 Sc.m), (r5v0 Sc.m), (r6v0 Sc.m), (r7v0 Sc.m), (r8v0 Sc.m), (r9v0 Sc.m), (r10v0 Sc.m) A[WRAPPED] (LINE:117) elemType: Sc.m
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: PrimitiveType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");


    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f8261I = p382yc.a.a(b());

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f8262x = new a(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Set<m> f8263y = Q.h(new m("Char"), new m("Byte"), new m("Short"), new m("Int"), new m("Float"), new m("Long"), new m("Double"));

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p323ud.f f8265q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p323ud.f f8266u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Lazy f8267v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Lazy f8268w;

    /* JADX INFO: compiled from: PrimitiveType.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
    }

    private m(String str) {
        super(str, i);
        p323ud.f fVarJ = p323ud.f.j(str);
        kotlin.jvm.internal.l.f(fVarJ, "identifier(...)");
        this.f8265q = fVarJ;
        p323ud.f fVarJ2 = p323ud.f.j(str + "Array");
        kotlin.jvm.internal.l.f(fVarJ2, "identifier(...)");
        this.f8266u = fVarJ2;
        p262qc.k kVar = p262qc.k.PUBLICATION;
        this.f8267v = p262qc.h.b(kVar, new k(this));
        this.f8268w = p262qc.h.b(kVar, new l(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p323ud.c f(m mVar) {
        p323ud.c cVarC = p.f8283A.c(mVar.f8266u);
        kotlin.jvm.internal.l.f(cVarC, "child(...)");
        return cVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p323ud.c m(m mVar) {
        p323ud.c cVarC = p.f8283A.c(mVar.f8265q);
        kotlin.jvm.internal.l.f(cVarC, "child(...)");
        return cVarC;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f8260H.clone();
    }

    public final p323ud.c h() {
        return (p323ud.c) this.f8268w.getValue();
    }

    public final p323ud.f j() {
        return this.f8266u;
    }

    public final p323ud.c k() {
        return (p323ud.c) this.f8267v.getValue();
    }

    public final p323ud.f l() {
        return this.f8265q;
    }
}
