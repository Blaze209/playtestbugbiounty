package p143id;

import Fd.d;
import Fd.k;
import Ld.i;
import Ld.m;
import Mc.l;
import Vc.E;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1170i;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.h0;
import Vd.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.x;
import p065dd.b;
import p188ld.u;
import p277rc.C3175i;
import p277rc.C3181o;
import p277rc.Q;
import p323ud.f;

/* JADX INFO: renamed from: id.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JvmPackageScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2822f implements k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f37194f = {D.h(new x(D.b(C2822f.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p128hd.k f37195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D f37196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final G f37197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f37198e;

    public C2822f(p128hd.k c10, u jPackage, D packageFragment) {
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(jPackage, "jPackage");
        kotlin.jvm.internal.l.g(packageFragment, "packageFragment");
        this.f37195b = c10;
        this.f37196c = packageFragment;
        this.f37197d = new G(c10, jPackage, packageFragment);
        this.f37198e = c10.e().f(new C2821e(this));
    }

    private final k[] j() {
        return (k[]) m.a(this.f37198e, this, f37194f[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k[] k(C2822f c2822f) {
        Collection<p218nd.x> collectionValues = c2822f.f37196c.O0().values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            k kVarC = c2822f.f37195b.a().b().c(c2822f.f37196c, (p218nd.x) it.next());
            if (kVarC != null) {
                arrayList.add(kVarC);
            }
        }
        return (k[]) a.b(arrayList).toArray(new k[0]);
    }

    @Override // Fd.k
    public Collection<h0> a(f name, b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        l(name, location);
        G g10 = this.f37197d;
        k[] kVarArrJ = j();
        Collection<? extends h0> collectionA = g10.a(name, location);
        int length = kVarArrJ.length;
        int i10 = 0;
        Collection collection = collectionA;
        while (i10 < length) {
            Collection collectionA2 = a.a(collection, kVarArrJ[i10].a(name, location));
            i10++;
            collection = collectionA2;
        }
        return collection == null ? Q.d() : collection;
    }

    @Override // Fd.k
    public Set<f> b() {
        k[] kVarArrJ = j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (k kVar : kVarArrJ) {
            C3181o.C(linkedHashSet, kVar.b());
        }
        linkedHashSet.addAll(this.f37197d.b());
        return linkedHashSet;
    }

    @Override // Fd.k
    public Collection<a0> c(f name, b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        l(name, location);
        G g10 = this.f37197d;
        k[] kVarArrJ = j();
        Collection<? extends a0> collectionC = g10.c(name, location);
        int length = kVarArrJ.length;
        int i10 = 0;
        Collection collection = collectionC;
        while (i10 < length) {
            Collection collectionA = a.a(collection, kVarArrJ[i10].c(name, location));
            i10++;
            collection = collectionA;
        }
        return collection == null ? Q.d() : collection;
    }

    @Override // Fd.k
    public Set<f> d() {
        k[] kVarArrJ = j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (k kVar : kVarArrJ) {
            C3181o.C(linkedHashSet, kVar.d());
        }
        linkedHashSet.addAll(this.f37197d.d());
        return linkedHashSet;
    }

    @Override // Fd.n
    public Collection<InterfaceC1174m> e(d kindFilter, Function1<? super f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        G g10 = this.f37197d;
        k[] kVarArrJ = j();
        Collection<InterfaceC1174m> collectionE = g10.e(kindFilter, nameFilter);
        for (k kVar : kVarArrJ) {
            collectionE = a.a(collectionE, kVar.e(kindFilter, nameFilter));
        }
        return collectionE == null ? Q.d() : collectionE;
    }

    @Override // Fd.k
    public Set<f> f() {
        Set<f> setA = Fd.m.a(C3175i.t(j()));
        if (setA == null) {
            return null;
        }
        setA.addAll(this.f37197d.f());
        return setA;
    }

    @Override // Fd.n
    public InterfaceC1169h g(f name, b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        l(name, location);
        InterfaceC1166e interfaceC1166eG = this.f37197d.g(name, location);
        if (interfaceC1166eG != null) {
            return interfaceC1166eG;
        }
        InterfaceC1169h interfaceC1169h = null;
        for (k kVar : j()) {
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

    public final G i() {
        return this.f37197d;
    }

    public void l(f name, b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        p049cd.a.b(this.f37195b.a().l(), location, this.f37196c, name);
    }

    public String toString() {
        return "scope for " + this.f37196c;
    }
}
