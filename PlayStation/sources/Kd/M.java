package Kd;

import Id.C0762n;
import Id.C0764p;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: compiled from: DeserializedPackageMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public class M extends w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Vc.O f5099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f5100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p323ud.c f5101i;

    public M(Vc.O packageDescriptor, p248pd.l proto, p278rd.c nameResolver, p278rd.a metadataVersion, InterfaceC0818s interfaceC0818s, C0762n components, String debugName, Fc.a<? extends Collection<p323ud.f>> classNames) {
        kotlin.jvm.internal.l.g(packageDescriptor, "packageDescriptor");
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.l.g(components, "components");
        kotlin.jvm.internal.l.g(debugName, "debugName");
        kotlin.jvm.internal.l.g(classNames, "classNames");
        p248pd.t tVarX = proto.X();
        kotlin.jvm.internal.l.f(tVarX, "getTypeTable(...)");
        p278rd.g gVar = new p278rd.g(tVarX);
        rd.h.a aVar = p278rd.h.f45859b;
        p248pd.w wVarY = proto.Y();
        kotlin.jvm.internal.l.f(wVarY, "getVersionRequirementTable(...)");
        C0764p c0764pA = components.a(packageDescriptor, nameResolver, gVar, aVar.a(wVarY), metadataVersion, interfaceC0818s);
        List<p248pd.i> listQ = proto.Q();
        kotlin.jvm.internal.l.f(listQ, "getFunctionList(...)");
        List<p248pd.n> listT = proto.T();
        kotlin.jvm.internal.l.f(listT, "getPropertyList(...)");
        List<p248pd.r> listW = proto.W();
        kotlin.jvm.internal.l.f(listW, "getTypeAliasList(...)");
        super(c0764pA, listQ, listT, listW, classNames);
        this.f5099g = packageDescriptor;
        this.f5100h = debugName;
        this.f5101i = packageDescriptor.d();
    }

    @Override // Fd.l, Fd.n
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public List<InterfaceC1174m> e(Fd.d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        Collection<InterfaceC1174m> collectionM = m(kindFilter, nameFilter, p065dd.d.WHEN_GET_ALL_DESCRIPTORS);
        Iterable<Xc.b> iterableL = s().c().l();
        ArrayList arrayList = new ArrayList();
        Iterator<Xc.b> it = iterableL.iterator();
        while (it.hasNext()) {
            C3181o.C(arrayList, it.next().a(this.f5101i));
        }
        return C3181o.z0(collectionM, arrayList);
    }

    public void C(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        p049cd.a.b(s().c().p(), location, this.f5099g, name);
    }

    @Override // Kd.w, Fd.l, Fd.n
    public InterfaceC1169h g(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        C(name, location);
        return super.g(name, location);
    }

    @Override // Kd.w
    protected void j(Collection<InterfaceC1174m> result, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(result, "result");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
    }

    @Override // Kd.w
    protected p323ud.b p(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        return new p323ud.b(this.f5101i, name);
    }

    public String toString() {
        return this.f5100h;
    }

    @Override // Kd.w
    protected Set<p323ud.f> v() {
        return p277rc.Q.d();
    }

    @Override // Kd.w
    protected Set<p323ud.f> w() {
        return p277rc.Q.d();
    }

    @Override // Kd.w
    protected Set<p323ud.f> x() {
        return p277rc.Q.d();
    }

    @Override // Kd.w
    protected boolean z(p323ud.f name) {
        kotlin.jvm.internal.l.g(name, "name");
        if (!super.z(name)) {
            Iterable<Xc.b> iterableL = s().c().l();
            if (!(iterableL instanceof Collection) || !((Collection) iterableL).isEmpty()) {
                Iterator<Xc.b> it = iterableL.iterator();
                while (it.hasNext()) {
                    if (it.next().c(this.f5101i, name)) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
