package Od;

import Md.AbstractC0880f0;
import Md.E0;
import Md.u0;
import Md.y0;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.H;
import p277rc.C3181o;

/* JADX INFO: compiled from: ErrorType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends AbstractC0880f0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final String f6726A;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final y0 f6727u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Fd.k f6728v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final k f6729w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final List<E0> f6730x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f6731y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final String[] f6732z;

    public /* synthetic */ i(y0 y0Var, Fd.k kVar, k kVar2, List list, boolean z10, String[] strArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(y0Var, kVar, kVar2, (i10 & 8) != 0 ? C3181o.l() : list, (i10 & 16) != 0 ? false : z10, strArr);
    }

    @Override // Md.U
    public List<E0> L0() {
        return this.f6730x;
    }

    @Override // Md.U
    public u0 M0() {
        return u0.f6192u.j();
    }

    @Override // Md.U
    public y0 N0() {
        return this.f6727u;
    }

    @Override // Md.U
    public boolean O0() {
        return this.f6731y;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: U0 */
    public AbstractC0880f0 R0(boolean z10) {
        y0 y0VarN0 = N0();
        Fd.k kVarR = r();
        k kVar = this.f6729w;
        List<E0> listL0 = L0();
        String[] strArr = this.f6732z;
        return new i(y0VarN0, kVarR, kVar, listL0, z10, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: V0 */
    public AbstractC0880f0 T0(u0 newAttributes) {
        kotlin.jvm.internal.l.g(newAttributes, "newAttributes");
        return this;
    }

    public final String W0() {
        return this.f6726A;
    }

    public final k X0() {
        return this.f6729w;
    }

    @Override // Md.P0
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public i X0(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    public final i Z0(List<? extends E0> newArguments) {
        kotlin.jvm.internal.l.g(newArguments, "newArguments");
        y0 y0VarN0 = N0();
        Fd.k kVarR = r();
        k kVar = this.f6729w;
        boolean zO0 = O0();
        String[] strArr = this.f6732z;
        return new i(y0VarN0, kVarR, kVar, newArguments, zO0, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // Md.U
    public Fd.k r() {
        return this.f6728v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i(y0 constructor, Fd.k memberScope, k kind, List<? extends E0> arguments, boolean z10, String... formatParams) {
        kotlin.jvm.internal.l.g(constructor, "constructor");
        kotlin.jvm.internal.l.g(memberScope, "memberScope");
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(arguments, "arguments");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        this.f6727u = constructor;
        this.f6728v = memberScope;
        this.f6729w = kind;
        this.f6730x = arguments;
        this.f6731y = z10;
        this.f6732z = formatParams;
        H h10 = H.f38645a;
        String strD = kind.d();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strD, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        kotlin.jvm.internal.l.f(str, "format(...)");
        this.f6726A = str;
    }
}
