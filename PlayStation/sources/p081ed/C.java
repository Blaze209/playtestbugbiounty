package p081ed;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p262qc.C3143f;

/* JADX INFO: compiled from: JavaNullabilityAnnotationsStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f32104d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C f32105e = new C(O.STRICT, null, null, 6, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f32106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C3143f f32107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O f32108c;

    /* JADX INFO: compiled from: JavaNullabilityAnnotationsStatus.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C a() {
            return C.f32105e;
        }

        private a() {
        }
    }

    public C(O reportLevelBefore, C3143f c3143f, O reportLevelAfter) {
        l.g(reportLevelBefore, "reportLevelBefore");
        l.g(reportLevelAfter, "reportLevelAfter");
        this.f32106a = reportLevelBefore;
        this.f32107b = c3143f;
        this.f32108c = reportLevelAfter;
    }

    public final O b() {
        return this.f32108c;
    }

    public final O c() {
        return this.f32106a;
    }

    public final C3143f d() {
        return this.f32107b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c10 = (C) obj;
        return this.f32106a == c10.f32106a && l.c(this.f32107b, c10.f32107b) && this.f32108c == c10.f32108c;
    }

    public int hashCode() {
        int iHashCode = this.f32106a.hashCode() * 31;
        C3143f c3143f = this.f32107b;
        return ((iHashCode + (c3143f == null ? 0 : c3143f.getVersion())) * 31) + this.f32108c.hashCode();
    }

    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f32106a + ", sinceVersion=" + this.f32107b + ", reportLevelAfter=" + this.f32108c + ')';
    }

    public /* synthetic */ C(O o10, C3143f c3143f, O o11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(o10, (i10 & 2) != 0 ? new C3143f(1, 0) : c3143f, (i10 & 4) != 0 ? o10 : o11);
    }
}
