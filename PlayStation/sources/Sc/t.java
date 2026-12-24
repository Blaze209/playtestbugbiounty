package Sc;

import Md.M0;
import Md.U;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.O;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import p277rc.C3181o;
import p277rc.I;

/* JADX INFO: compiled from: UnsignedType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f8428a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<p323ud.f> f8429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<p323ud.f> f8430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HashMap<p323ud.b, p323ud.b> f8431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HashMap<p323ud.b, p323ud.b> f8432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap<r, p323ud.f> f8433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set<p323ud.f> f8434g;

    static {
        s[] sVarArrValues = s.values();
        ArrayList arrayList = new ArrayList(sVarArrValues.length);
        for (s sVar : sVarArrValues) {
            arrayList.add(sVar.f());
        }
        f8429b = C3181o.T0(arrayList);
        r[] rVarArrValues = r.values();
        ArrayList arrayList2 = new ArrayList(rVarArrValues.length);
        for (r rVar : rVarArrValues) {
            arrayList2.add(rVar.d());
        }
        f8430c = C3181o.T0(arrayList2);
        f8431d = new HashMap<>();
        f8432e = new HashMap<>();
        f8433f = I.j(p262qc.t.a(r.f8412v, p323ud.f.j("ubyteArrayOf")), p262qc.t.a(r.f8413w, p323ud.f.j("ushortArrayOf")), p262qc.t.a(r.f8414x, p323ud.f.j("uintArrayOf")), p262qc.t.a(r.f8415y, p323ud.f.j("ulongArrayOf")));
        s[] sVarArrValues2 = s.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (s sVar2 : sVarArrValues2) {
            linkedHashSet.add(sVar2.d().h());
        }
        f8434g = linkedHashSet;
        for (s sVar3 : s.values()) {
            f8431d.put(sVar3.d(), sVar3.e());
            f8432e.put(sVar3.e(), sVar3.d());
        }
    }

    private t() {
    }

    public static final boolean d(U type) {
        InterfaceC1169h interfaceC1169hT;
        kotlin.jvm.internal.l.g(type, "type");
        if (M0.w(type) || (interfaceC1169hT = type.N0().t()) == null) {
            return false;
        }
        return f8428a.c(interfaceC1169hT);
    }

    public final p323ud.b a(p323ud.b arrayClassId) {
        kotlin.jvm.internal.l.g(arrayClassId, "arrayClassId");
        return f8431d.get(arrayClassId);
    }

    public final boolean b(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        return f8434g.contains(name);
    }

    public final boolean c(InterfaceC1174m descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        InterfaceC1174m interfaceC1174mB = descriptor.b();
        return (interfaceC1174mB instanceof O) && kotlin.jvm.internal.l.c(((O) interfaceC1174mB).d(), p.f8283A) && f8429b.contains(descriptor.getName());
    }
}
