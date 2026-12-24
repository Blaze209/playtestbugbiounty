package p203md;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: md.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NullabilityQualifierWithMigrationStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2997l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC2996k f40391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f40392b;

    public C2997l(EnumC2996k qualifier, boolean z10) {
        l.g(qualifier, "qualifier");
        this.f40391a = qualifier;
        this.f40392b = z10;
    }

    public static /* synthetic */ C2997l b(C2997l c2997l, EnumC2996k enumC2996k, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC2996k = c2997l.f40391a;
        }
        if ((i10 & 2) != 0) {
            z10 = c2997l.f40392b;
        }
        return c2997l.a(enumC2996k, z10);
    }

    public final C2997l a(EnumC2996k qualifier, boolean z10) {
        l.g(qualifier, "qualifier");
        return new C2997l(qualifier, z10);
    }

    public final EnumC2996k c() {
        return this.f40391a;
    }

    public final boolean d() {
        return this.f40392b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2997l)) {
            return false;
        }
        C2997l c2997l = (C2997l) obj;
        return this.f40391a == c2997l.f40391a && this.f40392b == c2997l.f40392b;
    }

    public int hashCode() {
        return (this.f40391a.hashCode() * 31) + Boolean.hashCode(this.f40392b);
    }

    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f40391a + ", isForWarningOnly=" + this.f40392b + ')';
    }

    public /* synthetic */ C2997l(EnumC2996k enumC2996k, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC2996k, (i10 & 2) != 0 ? false : z10);
    }
}
