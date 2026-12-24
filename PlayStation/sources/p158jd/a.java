package p158jd;

import Md.AbstractC0880f0;
import Md.I;
import Md.L0;
import Vc.n0;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p277rc.Q;

/* JADX INFO: compiled from: JavaTypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends I {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L0 f37710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f37711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f37712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f37713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set<n0> f37714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AbstractC0880f0 f37715i;

    public /* synthetic */ a(L0 l10, c cVar, boolean z10, boolean z11, Set set, AbstractC0880f0 abstractC0880f0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(l10, (i10 & 2) != 0 ? c.INFLEXIBLE : cVar, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? null : set, (i10 & 32) != 0 ? null : abstractC0880f0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a f(a aVar, L0 l10, c cVar, boolean z10, boolean z11, Set set, AbstractC0880f0 abstractC0880f0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = aVar.f37710d;
        }
        if ((i10 & 2) != 0) {
            cVar = aVar.f37711e;
        }
        c cVar2 = cVar;
        if ((i10 & 4) != 0) {
            z10 = aVar.f37712f;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            z11 = aVar.f37713g;
        }
        boolean z13 = z11;
        if ((i10 & 16) != 0) {
            set = aVar.f37714h;
        }
        Set set2 = set;
        if ((i10 & 32) != 0) {
            abstractC0880f0 = aVar.f37715i;
        }
        return aVar.e(l10, cVar2, z12, z13, set2, abstractC0880f0);
    }

    @Override // Md.I
    public AbstractC0880f0 a() {
        return this.f37715i;
    }

    @Override // Md.I
    public L0 b() {
        return this.f37710d;
    }

    @Override // Md.I
    public Set<n0> c() {
        return this.f37714h;
    }

    public final a e(L0 howThisTypeIsUsed, c flexibility, boolean z10, boolean z11, Set<? extends n0> set, AbstractC0880f0 abstractC0880f0) {
        l.g(howThisTypeIsUsed, "howThisTypeIsUsed");
        l.g(flexibility, "flexibility");
        return new a(howThisTypeIsUsed, flexibility, z10, z11, set, abstractC0880f0);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(aVar.a(), a()) && aVar.b() == b() && aVar.f37711e == this.f37711e && aVar.f37712f == this.f37712f && aVar.f37713g == this.f37713g;
    }

    public final c g() {
        return this.f37711e;
    }

    public final boolean h() {
        return this.f37713g;
    }

    @Override // Md.I
    public int hashCode() {
        AbstractC0880f0 abstractC0880f0A = a();
        int iHashCode = abstractC0880f0A != null ? abstractC0880f0A.hashCode() : 0;
        int iHashCode2 = iHashCode + (iHashCode * 31) + b().hashCode();
        int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.f37711e.hashCode();
        int i10 = iHashCode3 + (iHashCode3 * 31) + (this.f37712f ? 1 : 0);
        return i10 + (i10 * 31) + (this.f37713g ? 1 : 0);
    }

    public final boolean i() {
        return this.f37712f;
    }

    public final a j(boolean z10) {
        return f(this, null, null, z10, false, null, null, 59, null);
    }

    public a k(AbstractC0880f0 abstractC0880f0) {
        return f(this, null, null, false, false, null, abstractC0880f0, 31, null);
    }

    public final a l(c flexibility) {
        l.g(flexibility, "flexibility");
        return f(this, null, flexibility, false, false, null, null, 61, null);
    }

    @Override // Md.I
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a d(n0 typeParameter) {
        l.g(typeParameter, "typeParameter");
        return f(this, null, null, false, false, c() != null ? Q.l(c(), typeParameter) : Q.c(typeParameter), null, 47, null);
    }

    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f37710d + ", flexibility=" + this.f37711e + ", isRaw=" + this.f37712f + ", isForAnnotationParameter=" + this.f37713g + ", visitedTypeParameters=" + this.f37714h + ", defaultType=" + this.f37715i + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(L0 howThisTypeIsUsed, c flexibility, boolean z10, boolean z11, Set<? extends n0> set, AbstractC0880f0 abstractC0880f0) {
        super(howThisTypeIsUsed, set, abstractC0880f0);
        l.g(howThisTypeIsUsed, "howThisTypeIsUsed");
        l.g(flexibility, "flexibility");
        this.f37710d = howThisTypeIsUsed;
        this.f37711e = flexibility;
        this.f37712f = z10;
        this.f37713g = z11;
        this.f37714h = set;
        this.f37715i = abstractC0880f0;
    }
}
