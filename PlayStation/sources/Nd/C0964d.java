package Nd;

import Md.AbstractC0880f0;
import Md.G;
import Md.K;
import Md.N;
import Md.P0;
import Md.X;
import Md.Y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p277rc.C3181o;

/* JADX INFO: renamed from: Nd.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: IntersectionType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0964d {
    public static final P0 a(Collection<? extends P0> types) {
        AbstractC0880f0 abstractC0880f0V0;
        kotlin.jvm.internal.l.g(types, "types");
        int size = types.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (P0) C3181o.C0(types);
        }
        ArrayList arrayList = new ArrayList(C3181o.w(types, 10));
        boolean z10 = false;
        boolean z11 = false;
        for (P0 p10 : types) {
            z10 = z10 || Y.a(p10);
            if (p10 instanceof AbstractC0880f0) {
                abstractC0880f0V0 = (AbstractC0880f0) p10;
            } else {
                if (!(p10 instanceof K)) {
                    throw new p262qc.l();
                }
                if (G.a(p10)) {
                    return p10;
                }
                abstractC0880f0V0 = ((K) p10).V0();
                z11 = true;
            }
            arrayList.add(abstractC0880f0V0);
        }
        if (z10) {
            return Od.l.d(Od.k.f6765O0, types.toString());
        }
        if (!z11) {
            return B.f6335a.d(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(C3181o.w(types, 10));
        Iterator<T> it = types.iterator();
        while (it.hasNext()) {
            arrayList2.add(N.d((P0) it.next()));
        }
        B b10 = B.f6335a;
        return X.e(b10.d(arrayList), b10.d(arrayList2));
    }
}
