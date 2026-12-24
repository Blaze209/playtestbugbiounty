package Od;

import Md.U;
import Md.y0;
import Vc.InterfaceC1169h;
import Vc.n0;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: compiled from: ErrorTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f6733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f6734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6735c;

    public j(k kind, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        this.f6733a = kind;
        this.f6734b = formatParams;
        String strD = b.ERROR_TYPE.d();
        String strD2 = kind.d();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strD2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        kotlin.jvm.internal.l.f(str, "format(...)");
        String str2 = String.format(strD, Arrays.copyOf(new Object[]{str}, 1));
        kotlin.jvm.internal.l.f(str2, "format(...)");
        this.f6735c = str2;
    }

    public final k c() {
        return this.f6733a;
    }

    public final String d(int i10) {
        return this.f6734b[i10];
    }

    @Override // Md.y0
    public List<n0> getParameters() {
        return C3181o.l();
    }

    @Override // Md.y0
    public Sc.j q() {
        return Sc.g.f8234h.a();
    }

    @Override // Md.y0
    public Collection<U> r() {
        return C3181o.l();
    }

    @Override // Md.y0
    public y0 s(Nd.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // Md.y0
    public InterfaceC1169h t() {
        return l.f6824a.h();
    }

    public String toString() {
        return this.f6735c;
    }

    @Override // Md.y0
    public boolean u() {
        return false;
    }
}
