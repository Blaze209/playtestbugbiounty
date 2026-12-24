package Wc;

import Md.AbstractC0880f0;
import Md.U;
import Vc.i0;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BuiltInAnnotationDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Sc.j f10358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p323ud.c f10359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<p323ud.f, Ad.g<?>> f10360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f10361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f10362e;

    /* JADX WARN: Multi-variable type inference failed */
    public l(Sc.j builtIns, p323ud.c fqName, Map<p323ud.f, ? extends Ad.g<?>> allValueArguments, boolean z10) {
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(allValueArguments, "allValueArguments");
        this.f10358a = builtIns;
        this.f10359b = fqName;
        this.f10360c = allValueArguments;
        this.f10361d = z10;
        this.f10362e = p262qc.h.b(p262qc.k.PUBLICATION, new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC0880f0 c(l lVar) {
        return lVar.f10358a.o(lVar.d()).t();
    }

    @Override // Wc.c
    public Map<p323ud.f, Ad.g<?>> a() {
        return this.f10360c;
    }

    @Override // Wc.c
    public p323ud.c d() {
        return this.f10359b;
    }

    @Override // Wc.c
    public U getType() {
        Object value = this.f10362e.getValue();
        kotlin.jvm.internal.l.f(value, "getValue(...)");
        return (U) value;
    }

    @Override // Wc.c
    public i0 j() {
        i0 NO_SOURCE = i0.f10124a;
        kotlin.jvm.internal.l.f(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    public /* synthetic */ l(Sc.j jVar, p323ud.c cVar, Map map, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, cVar, map, (i10 & 8) != 0 ? false : z10);
    }
}
