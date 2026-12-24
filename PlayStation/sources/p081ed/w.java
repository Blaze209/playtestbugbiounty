package p081ed;

import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p203md.C2997l;
import p203md.EnumC2996k;

/* JADX INFO: compiled from: JavaDefaultQualifiers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2997l f32262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection<EnumC2139c> f32263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f32264c;

    /* JADX WARN: Multi-variable type inference failed */
    public w(C2997l nullabilityQualifier, Collection<? extends EnumC2139c> qualifierApplicabilityTypes, boolean z10) {
        l.g(nullabilityQualifier, "nullabilityQualifier");
        l.g(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f32262a = nullabilityQualifier;
        this.f32263b = qualifierApplicabilityTypes;
        this.f32264c = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ w b(w wVar, C2997l c2997l, Collection collection, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c2997l = wVar.f32262a;
        }
        if ((i10 & 2) != 0) {
            collection = wVar.f32263b;
        }
        if ((i10 & 4) != 0) {
            z10 = wVar.f32264c;
        }
        return wVar.a(c2997l, collection, z10);
    }

    public final w a(C2997l nullabilityQualifier, Collection<? extends EnumC2139c> qualifierApplicabilityTypes, boolean z10) {
        l.g(nullabilityQualifier, "nullabilityQualifier");
        l.g(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        return new w(nullabilityQualifier, qualifierApplicabilityTypes, z10);
    }

    public final boolean c() {
        return this.f32264c;
    }

    public final C2997l d() {
        return this.f32262a;
    }

    public final Collection<EnumC2139c> e() {
        return this.f32263b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return l.c(this.f32262a, wVar.f32262a) && l.c(this.f32263b, wVar.f32263b) && this.f32264c == wVar.f32264c;
    }

    public int hashCode() {
        return (((this.f32262a.hashCode() * 31) + this.f32263b.hashCode()) * 31) + Boolean.hashCode(this.f32264c);
    }

    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f32262a + ", qualifierApplicabilityTypes=" + this.f32263b + ", definitelyNotNull=" + this.f32264c + ')';
    }

    public /* synthetic */ w(C2997l c2997l, Collection collection, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2997l, collection, (i10 & 4) != 0 ? c2997l.c() == EnumC2996k.NOT_NULL : z10);
    }
}
