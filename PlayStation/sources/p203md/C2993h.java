package p203md;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: md.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: typeQualifiers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2993h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f40366e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C2993h f40367f = new C2993h(null, null, false, false, 8, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC2996k f40368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EnumC2994i f40369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f40370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f40371d;

    /* JADX INFO: renamed from: md.h$a */
    /* JADX INFO: compiled from: typeQualifiers.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C2993h a() {
            return C2993h.f40367f;
        }

        private a() {
        }
    }

    public C2993h(EnumC2996k enumC2996k, EnumC2994i enumC2994i, boolean z10, boolean z11) {
        this.f40368a = enumC2996k;
        this.f40369b = enumC2994i;
        this.f40370c = z10;
        this.f40371d = z11;
    }

    public static /* synthetic */ C2993h c(C2993h c2993h, EnumC2996k enumC2996k, EnumC2994i enumC2994i, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC2996k = c2993h.f40368a;
        }
        if ((i10 & 2) != 0) {
            enumC2994i = c2993h.f40369b;
        }
        if ((i10 & 4) != 0) {
            z10 = c2993h.f40370c;
        }
        if ((i10 & 8) != 0) {
            z11 = c2993h.f40371d;
        }
        return c2993h.b(enumC2996k, enumC2994i, z10, z11);
    }

    public final C2993h b(EnumC2996k enumC2996k, EnumC2994i enumC2994i, boolean z10, boolean z11) {
        return new C2993h(enumC2996k, enumC2994i, z10, z11);
    }

    public final boolean d() {
        return this.f40370c;
    }

    public final EnumC2994i e() {
        return this.f40369b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2993h)) {
            return false;
        }
        C2993h c2993h = (C2993h) obj;
        return this.f40368a == c2993h.f40368a && this.f40369b == c2993h.f40369b && this.f40370c == c2993h.f40370c && this.f40371d == c2993h.f40371d;
    }

    public final EnumC2996k f() {
        return this.f40368a;
    }

    public final boolean g() {
        return this.f40371d;
    }

    public int hashCode() {
        EnumC2996k enumC2996k = this.f40368a;
        int iHashCode = (enumC2996k == null ? 0 : enumC2996k.hashCode()) * 31;
        EnumC2994i enumC2994i = this.f40369b;
        return ((((iHashCode + (enumC2994i != null ? enumC2994i.hashCode() : 0)) * 31) + Boolean.hashCode(this.f40370c)) * 31) + Boolean.hashCode(this.f40371d);
    }

    public String toString() {
        return "JavaTypeQualifiers(nullability=" + this.f40368a + ", mutability=" + this.f40369b + ", definitelyNotNull=" + this.f40370c + ", isNullabilityQualifierForWarning=" + this.f40371d + ')';
    }

    public /* synthetic */ C2993h(EnumC2996k enumC2996k, EnumC2994i enumC2994i, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC2996k, enumC2994i, z10, (i10 & 8) != 0 ? false : z11);
    }
}
