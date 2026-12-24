package Fd;

import Md.U;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: TypeIntersectionScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class x extends Fd.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f2618d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f2620c;

    /* JADX INFO: compiled from: TypeIntersectionScope.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(String message, Collection<? extends U> types) {
            kotlin.jvm.internal.l.g(message, "message");
            kotlin.jvm.internal.l.g(types, "types");
            ArrayList arrayList = new ArrayList(C3181o.w(types, 10));
            Iterator<T> it = types.iterator();
            while (it.hasNext()) {
                arrayList.add(((U) it.next()).r());
            }
            Wd.k<k> kVarB = Vd.a.b(arrayList);
            k kVarB2 = b.f2553d.b(message, kVarB);
            return kVarB.size() <= 1 ? kVarB2 : new x(message, kVarB2, null);
        }

        private a() {
        }
    }

    public /* synthetic */ x(String str, k kVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, kVar);
    }

    public static final k m(String str, Collection<? extends U> collection) {
        return f2618d.a(str, collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1162a n(InterfaceC1162a selectMostSpecificInEachOverridableGroup) {
        kotlin.jvm.internal.l.g(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1162a o(h0 selectMostSpecificInEachOverridableGroup) {
        kotlin.jvm.internal.l.g(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC1162a p(a0 selectMostSpecificInEachOverridableGroup) {
        kotlin.jvm.internal.l.g(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    @Override // Fd.a, Fd.k
    public Collection<h0> a(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return p383yd.r.b(super.a(name, location), u.f2615q);
    }

    @Override // Fd.a, Fd.k
    public Collection<a0> c(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return p383yd.r.b(super.c(name, location), v.f2616q);
    }

    @Override // Fd.a, Fd.n
    public Collection<InterfaceC1174m> e(d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        Collection<InterfaceC1174m> collectionE = super.e(kindFilter, nameFilter);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionE) {
            if (((InterfaceC1174m) obj) instanceof InterfaceC1162a) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        p262qc.n nVar = new p262qc.n(arrayList, arrayList2);
        List list = (List) nVar.a();
        List list2 = (List) nVar.b();
        kotlin.jvm.internal.l.e(list, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        return C3181o.z0(p383yd.r.b(list, w.f2617q), list2);
    }

    @Override // Fd.a
    protected k i() {
        return this.f2620c;
    }

    private x(String str, k kVar) {
        this.f2619b = str;
        this.f2620c = kVar;
    }
}
