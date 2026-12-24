package Kd;

import Id.C0764p;
import Id.X;
import Md.U;
import Vc.InterfaceC1174m;
import Vc.i0;
import Vc.l0;
import Yc.AbstractC1234b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: compiled from: DeserializedTypeParameterDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class S extends AbstractC1234b {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final C0764p f5122D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final p248pd.s f5123E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C0801a f5124F;

    /* JADX WARN: Illegal instructions before constructor call */
    public S(C0764p c10, p248pd.s proto, int i10) {
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(proto, "proto");
        Ld.n nVarH = c10.h();
        InterfaceC1174m interfaceC1174mE = c10.e();
        Wc.h hVarB = Wc.h.f10353d.b();
        p323ud.f fVarB = Id.L.b(c10.g(), proto.P());
        Id.O o10 = Id.O.f3979a;
        pd.s.c cVarV = proto.V();
        kotlin.jvm.internal.l.f(cVarV, "getVariance(...)");
        super(nVarH, interfaceC1174mE, hVarB, fVarB, o10.d(cVarV), proto.Q(), i10, i0.f10124a, l0.a.f10127a);
        this.f5122D = c10;
        this.f5123E = proto;
        this.f5124F = new C0801a(c10.h(), new Q(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List N0(S s10) {
        return C3181o.P0(s10.f5122D.c().d().a(s10.f5123E, s10.f5122D.g()));
    }

    @Override // Yc.AbstractC1240h
    protected List<U> L0() {
        List<p248pd.q> listS = p278rd.f.s(this.f5123E, this.f5122D.j());
        if (listS.isEmpty()) {
            return C3181o.e(Cd.e.m(this).y());
        }
        X xI = this.f5122D.i();
        ArrayList arrayList = new ArrayList(C3181o.w(listS, 10));
        Iterator<T> it = listS.iterator();
        while (it.hasNext()) {
            arrayList.add(xI.u((p248pd.q) it.next()));
        }
        return arrayList;
    }

    @Override // Wc.b, Wc.a
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public C0801a getAnnotations() {
        return this.f5124F;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Yc.AbstractC1240h
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public Void K0(U type) {
        kotlin.jvm.internal.l.g(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
}
