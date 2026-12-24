package p081ed;

import Mc.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2925i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p323ud.c;

/* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class D {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f32109d = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final D f32110e = new D(B.b(null, 1, null), a.f32114q);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G f32111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1<c, O> f32112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f32113c;

    /* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
    /* synthetic */ class a extends C2925i implements Function1<c, O> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f32114q = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "getDefaultReportLevelForAnnotation";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final f getOwner() {
            return kotlin.jvm.internal.D.d(B.class, "compiler.common.jvm");
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final O invoke(c p10) {
            l.g(p10, "p0");
            return B.d(p10);
        }
    }

    /* JADX INFO: compiled from: JavaTypeEnhancementState.kt */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final D a() {
            return D.f32110e;
        }

        private b() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public D(G jsr305, Function1<? super c, ? extends O> getReportLevelForAnnotation) {
        l.g(jsr305, "jsr305");
        l.g(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f32111a = jsr305;
        this.f32112b = getReportLevelForAnnotation;
        this.f32113c = jsr305.f() || getReportLevelForAnnotation.invoke(B.e()) == O.IGNORE;
    }

    public final boolean b() {
        return this.f32113c;
    }

    public final Function1<c, O> c() {
        return this.f32112b;
    }

    public final G d() {
        return this.f32111a;
    }

    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f32111a + ", getReportLevelForAnnotation=" + this.f32112b + ')';
    }
}
