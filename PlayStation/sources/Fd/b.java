package Fd;

import Vc.E;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1170i;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.h0;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3175i;
import p277rc.C3181o;
import p277rc.Q;

/* JADX INFO: compiled from: ChainedMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f2553d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k[] f2555c;

    /* JADX INFO: compiled from: ChainedMemberScope.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(String debugName, Iterable<? extends k> scopes) {
            kotlin.jvm.internal.l.g(debugName, "debugName");
            kotlin.jvm.internal.l.g(scopes, "scopes");
            Wd.k kVar = new Wd.k();
            for (k kVar2 : scopes) {
                if (kVar2 != k.b.f2600b) {
                    if (kVar2 instanceof b) {
                        C3181o.D(kVar, ((b) kVar2).f2555c);
                    } else {
                        kVar.add(kVar2);
                    }
                }
            }
            return b(debugName, kVar);
        }

        public final k b(String debugName, List<? extends k> scopes) {
            kotlin.jvm.internal.l.g(debugName, "debugName");
            kotlin.jvm.internal.l.g(scopes, "scopes");
            int size = scopes.size();
            if (size != 0) {
                return size != 1 ? new b(debugName, (k[]) scopes.toArray(new k[0]), null) : scopes.get(0);
            }
            return k.b.f2600b;
        }

        private a() {
        }
    }

    public /* synthetic */ b(String str, k[] kVarArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, kVarArr);
    }

    @Override // Fd.k
    public Collection<h0> a(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        k[] kVarArr = this.f2555c;
        int length = kVarArr.length;
        if (length == 0) {
            return C3181o.l();
        }
        if (length == 1) {
            return kVarArr[0].a(name, location);
        }
        Collection<h0> collectionA = null;
        for (k kVar : kVarArr) {
            collectionA = Vd.a.a(collectionA, kVar.a(name, location));
        }
        return collectionA == null ? Q.d() : collectionA;
    }

    @Override // Fd.k
    public Set<p323ud.f> b() {
        k[] kVarArr = this.f2555c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (k kVar : kVarArr) {
            C3181o.C(linkedHashSet, kVar.b());
        }
        return linkedHashSet;
    }

    @Override // Fd.k
    public Collection<a0> c(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        k[] kVarArr = this.f2555c;
        int length = kVarArr.length;
        if (length == 0) {
            return C3181o.l();
        }
        if (length == 1) {
            return kVarArr[0].c(name, location);
        }
        Collection<a0> collectionA = null;
        for (k kVar : kVarArr) {
            collectionA = Vd.a.a(collectionA, kVar.c(name, location));
        }
        return collectionA == null ? Q.d() : collectionA;
    }

    @Override // Fd.k
    public Set<p323ud.f> d() {
        k[] kVarArr = this.f2555c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (k kVar : kVarArr) {
            C3181o.C(linkedHashSet, kVar.d());
        }
        return linkedHashSet;
    }

    @Override // Fd.n
    public Collection<InterfaceC1174m> e(d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        k[] kVarArr = this.f2555c;
        int length = kVarArr.length;
        if (length == 0) {
            return C3181o.l();
        }
        if (length == 1) {
            return kVarArr[0].e(kindFilter, nameFilter);
        }
        Collection<InterfaceC1174m> collectionA = null;
        for (k kVar : kVarArr) {
            collectionA = Vd.a.a(collectionA, kVar.e(kindFilter, nameFilter));
        }
        return collectionA == null ? Q.d() : collectionA;
    }

    @Override // Fd.k
    public Set<p323ud.f> f() {
        return m.a(C3175i.t(this.f2555c));
    }

    @Override // Fd.n
    public InterfaceC1169h g(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        InterfaceC1169h interfaceC1169h = null;
        for (k kVar : this.f2555c) {
            InterfaceC1169h interfaceC1169hG = kVar.g(name, location);
            if (interfaceC1169hG != null) {
                if (!(interfaceC1169hG instanceof InterfaceC1170i) || !((E) interfaceC1169hG).J()) {
                    return interfaceC1169hG;
                }
                if (interfaceC1169h == null) {
                    interfaceC1169h = interfaceC1169hG;
                }
            }
        }
        return interfaceC1169h;
    }

    public String toString() {
        return this.f2554b;
    }

    private b(String str, k[] kVarArr) {
        this.f2554b = str;
        this.f2555c = kVarArr;
    }
}
