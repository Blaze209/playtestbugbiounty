package p218nd;

import kotlin.jvm.internal.l;
import p248pd.n;
import p278rd.c;
import p278rd.e;
import p278rd.g;
import p293sd.a;
import p308td.d;
import p353wd.i;

/* JADX INFO: renamed from: nd.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3035f {
    public static final A a(n proto, c nameResolver, g typeTable, boolean z10, boolean z11, boolean z12) {
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        l.g(typeTable, "typeTable");
        i.f<n, a.d> propertySignature = a.f46287d;
        l.f(propertySignature, "propertySignature");
        a.d dVar = (a.d) e.a(proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        if (z10) {
            d.a aVarC = p308td.i.f46878a.c(proto, nameResolver, typeTable, z12);
            if (aVarC == null) {
                return null;
            }
            return A.f40916b.b(aVarC);
        }
        if (!z11 || !dVar.K()) {
            return null;
        }
        A.a aVar = A.f40916b;
        a.c cVarF = dVar.F();
        l.f(cVarF, "getSyntheticMethod(...)");
        return aVar.c(nameResolver, cVarF);
    }

    public static /* synthetic */ A b(n nVar, c cVar, g gVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        boolean z13 = (i10 & 8) != 0 ? false : z10;
        boolean z14 = (i10 & 16) != 0 ? false : z11;
        if ((i10 & 32) != 0) {
            z12 = true;
        }
        return a(nVar, cVar, gVar, z13, z14, z12);
    }
}
