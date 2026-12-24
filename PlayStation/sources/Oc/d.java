package Oc;

import Fc.o;
import Id.K;
import Mc.f;
import Mc.g;
import Pc.C1026i0;
import Pc.C1029k;
import Pc.j1;
import Vc.h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C2925i;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;
import p248pd.i;
import p248pd.t;
import p262qc.InterfaceC3140c;
import p262qc.n;
import p308td.e;

/* JADX INFO: compiled from: reflectLambda.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"R", "Lqc/c;", "LMc/g;", "a", "(Lqc/c;)LMc/g;", "kotlin-reflection"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d {

    /* JADX INFO: compiled from: reflectLambda.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends C2925i implements o<K, i, h0> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f6691q = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c, Mc.c
        public final String getName() {
            return "loadFunction";
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final f getOwner() {
            return D.b(K.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2919c
        public final String getSignature() {
            return "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;";
        }

        @Override // Fc.o
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final h0 invoke(K p10, i p11) {
            l.g(p10, "p0");
            l.g(p11, "p1");
            return p10.s(p11);
        }
    }

    public static final <R> g<R> a(InterfaceC3140c<? extends R> interfaceC3140c) {
        l.g(interfaceC3140c, "<this>");
        Metadata metadata = (Metadata) interfaceC3140c.getClass().getAnnotation(Metadata.class);
        if (metadata == null) {
            return null;
        }
        String[] strArrD1 = metadata.d1();
        if (strArrD1.length == 0) {
            strArrD1 = null;
        }
        if (strArrD1 == null) {
            return null;
        }
        n<p308td.f, i> nVarJ = p308td.i.j(strArrD1, metadata.d2());
        p308td.f fVarA = nVarJ.a();
        i iVarB = nVarJ.b();
        e eVar = new e(metadata.mv(), (metadata.xi() & 8) != 0);
        Class<?> cls = interfaceC3140c.getClass();
        t tVarO0 = iVarB.o0();
        l.f(tVarO0, "getTypeTable(...)");
        return new C1026i0(C1029k.f7372w, (h0) j1.h(cls, iVarB, fVarA, new p278rd.g(tVarO0), eVar, a.f6691q));
    }
}
