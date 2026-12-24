package Nd;

import Md.AbstractC0880f0;
import Md.E0;
import Md.K;
import Md.M0;
import Md.O0;
import Md.P0;
import Md.Q0;
import Md.T;
import Md.U;
import Md.X;
import Md.y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C2925i;
import p277rc.C3181o;

/* JADX INFO: compiled from: KotlinTypePreparator.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends Md.r {

    /* JADX INFO: compiled from: KotlinTypePreparator.kt */
    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f6347a = new a();

        private a() {
        }
    }

    /* JADX INFO: compiled from: KotlinTypePreparator.kt */
    /* synthetic */ class b extends C2925i implements Function1<Qd.i, P0> {
        b(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "prepareType";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final Mc.f getOwner() {
            return kotlin.jvm.internal.D.b(f.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final P0 invoke(Qd.i p10) {
            kotlin.jvm.internal.l.g(p10, "p0");
            return ((f) this.receiver).a(p10);
        }
    }

    private final AbstractC0880f0 c(AbstractC0880f0 abstractC0880f0) {
        U type;
        y0 y0VarN0 = abstractC0880f0.N0();
        T tO = null;
        p0Q0 = null;
        P0 p0Q0 = null;
        if (y0VarN0 instanceof p398zd.c) {
            p398zd.c cVar = (p398zd.c) y0VarN0;
            E0 e0B = cVar.b();
            if (e0B.a() != Q0.IN_VARIANCE) {
                e0B = null;
            }
            if (e0B != null && (type = e0B.getType()) != null) {
                p0Q0 = type.Q0();
            }
            P0 p10 = p0Q0;
            if (cVar.d() == null) {
                E0 e0B2 = cVar.b();
                Collection<U> collectionR = cVar.r();
                ArrayList arrayList = new ArrayList(C3181o.w(collectionR, 10));
                Iterator<T> it = collectionR.iterator();
                while (it.hasNext()) {
                    arrayList.add(((U) it.next()).Q0());
                }
                cVar.f(new n(e0B2, arrayList, null, 4, null));
            }
            Qd.b bVar = Qd.b.FOR_SUBTYPING;
            n nVarD = cVar.d();
            kotlin.jvm.internal.l.d(nVarD);
            return new i(bVar, nVarD, p10, abstractC0880f0.M0(), abstractC0880f0.O0(), false, 32, null);
        }
        boolean z10 = false;
        if (y0VarN0 instanceof Ad.s) {
            Collection<U> collectionR2 = ((Ad.s) y0VarN0).r();
            ArrayList arrayList2 = new ArrayList(C3181o.w(collectionR2, 10));
            Iterator<T> it2 = collectionR2.iterator();
            while (it2.hasNext()) {
                U uP = M0.p((U) it2.next(), abstractC0880f0.O0());
                kotlin.jvm.internal.l.f(uP, "makeNullableAsSpecified(...)");
                arrayList2.add(uP);
            }
            return X.m(abstractC0880f0.M0(), new T(arrayList2), C3181o.l(), false, abstractC0880f0.r());
        }
        if (!(y0VarN0 instanceof T) || !abstractC0880f0.O0()) {
            return abstractC0880f0;
        }
        T t10 = (T) y0VarN0;
        Collection<U> collectionR3 = t10.r();
        ArrayList arrayList3 = new ArrayList(C3181o.w(collectionR3, 10));
        Iterator<T> it3 = collectionR3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Rd.d.B((U) it3.next()));
            z10 = true;
        }
        if (z10) {
            U uI = t10.i();
            tO = new T(arrayList3).o(uI != null ? Rd.d.B(uI) : null);
        }
        if (tO != null) {
            t10 = tO;
        }
        return t10.g();
    }

    @Override // Md.r
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public P0 a(Qd.i type) {
        P0 p0E;
        kotlin.jvm.internal.l.g(type, "type");
        if (!(type instanceof U)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        P0 p0Q0 = ((U) type).Q0();
        if (p0Q0 instanceof AbstractC0880f0) {
            p0E = c((AbstractC0880f0) p0Q0);
        } else {
            if (!(p0Q0 instanceof K)) {
                throw new p262qc.l();
            }
            K k10 = (K) p0Q0;
            AbstractC0880f0 abstractC0880f0C = c(k10.V0());
            AbstractC0880f0 abstractC0880f0C2 = c(k10.W0());
            p0E = (abstractC0880f0C == k10.V0() && abstractC0880f0C2 == k10.W0()) ? p0Q0 : X.e(abstractC0880f0C, abstractC0880f0C2);
        }
        return O0.c(p0E, p0Q0, new b(this));
    }
}
