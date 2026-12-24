package Fd;

import Md.U;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.a0;
import Vc.h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.D;
import p277rc.C3181o;

/* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f2588d = {D.h(new kotlin.jvm.internal.x(D.b(f.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1166e f2589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Ld.i f2590c;

    /* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
    public static final class a extends p383yd.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList<InterfaceC1174m> f2591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f2592b;

        a(ArrayList<InterfaceC1174m> arrayList, f fVar) {
            this.f2591a = arrayList;
            this.f2592b = fVar;
        }

        @Override // p383yd.n
        public void a(InterfaceC1163b fakeOverride) {
            kotlin.jvm.internal.l.g(fakeOverride, "fakeOverride");
            p383yd.o.K(fakeOverride, null);
            this.f2591a.add(fakeOverride);
        }

        @Override // p383yd.m
        protected void e(InterfaceC1163b fromSuper, InterfaceC1163b fromCurrent) {
            kotlin.jvm.internal.l.g(fromSuper, "fromSuper");
            kotlin.jvm.internal.l.g(fromCurrent, "fromCurrent");
            throw new IllegalStateException(("Conflict in scope of " + this.f2592b.m() + ": " + fromSuper + " vs " + fromCurrent).toString());
        }
    }

    public f(Ld.n storageManager, InterfaceC1166e containingClass) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(containingClass, "containingClass");
        this.f2589b = containingClass;
        this.f2590c = storageManager.f(new e(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i(f fVar) {
        List<InterfaceC1186z> listJ = fVar.j();
        return C3181o.z0(listJ, fVar.k(listJ));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<InterfaceC1174m> k(List<? extends InterfaceC1186z> list) {
        Collection<? extends InterfaceC1163b> collectionL;
        ArrayList arrayList = new ArrayList(3);
        Collection<U> collectionR = this.f2589b.l().r();
        kotlin.jvm.internal.l.f(collectionR, "getSupertypes(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = collectionR.iterator();
        while (it.hasNext()) {
            C3181o.C(arrayList2, n.a.a(((U) it.next()).r(), null, null, 3, null));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (obj instanceof InterfaceC1163b) {
                arrayList3.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList3) {
            p323ud.f name = ((InterfaceC1163b) obj2).getName();
            Object arrayList4 = linkedHashMap.get(name);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(name, arrayList4);
            }
            ((List) arrayList4).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            kotlin.jvm.internal.l.f(key, "component1(...)");
            p323ud.f fVar = (p323ud.f) key;
            List list2 = (List) entry.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj3 : list2) {
                Boolean boolValueOf = Boolean.valueOf(((InterfaceC1163b) obj3) instanceof InterfaceC1186z);
                Object arrayList5 = linkedHashMap2.get(boolValueOf);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap2.put(boolValueOf, arrayList5);
                }
                ((List) arrayList5).add(obj3);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                List list3 = (List) entry2.getValue();
                p383yd.o oVar = p383yd.o.f50089f;
                if (zBooleanValue) {
                    collectionL = new ArrayList<>();
                    for (Object obj4 : list) {
                        if (kotlin.jvm.internal.l.c(((InterfaceC1186z) obj4).getName(), fVar)) {
                            collectionL.add(obj4);
                        }
                    }
                } else {
                    collectionL = C3181o.l();
                }
                oVar.v(fVar, list3, collectionL, this.f2589b, new a(arrayList, this));
            }
        }
        return Wd.a.c(arrayList);
    }

    private final List<InterfaceC1174m> l() {
        return (List) Ld.m.a(this.f2590c, this, f2588d[0]);
    }

    @Override // Fd.l, Fd.k
    public Collection<h0> a(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        List<InterfaceC1174m> listL = l();
        if (listL.isEmpty()) {
            return C3181o.l();
        }
        Wd.k kVar = new Wd.k();
        for (Object obj : listL) {
            if ((obj instanceof h0) && kotlin.jvm.internal.l.c(((h0) obj).getName(), name)) {
                kVar.add(obj);
            }
        }
        return kVar;
    }

    @Override // Fd.l, Fd.k
    public Collection<a0> c(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        List<InterfaceC1174m> listL = l();
        if (listL.isEmpty()) {
            return C3181o.l();
        }
        Wd.k kVar = new Wd.k();
        for (Object obj : listL) {
            if ((obj instanceof a0) && kotlin.jvm.internal.l.c(((a0) obj).getName(), name)) {
                kVar.add(obj);
            }
        }
        return kVar;
    }

    @Override // Fd.l, Fd.n
    public Collection<InterfaceC1174m> e(d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        return !kindFilter.a(d.f2572p.m()) ? C3181o.l() : l();
    }

    protected abstract List<InterfaceC1186z> j();

    protected final InterfaceC1166e m() {
        return this.f2589b;
    }
}
