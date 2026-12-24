package p143id;

import Yd.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p188ld.g;
import p188ld.n;
import p188ld.p;
import p188ld.q;
import p188ld.r;
import p188ld.w;
import p277rc.C3181o;
import p277rc.I;
import p323ud.f;

/* JADX INFO: renamed from: id.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeclaredMemberIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
public class C2818b implements InterfaceC2819c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f37184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1<q, Boolean> f37185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1<r, Boolean> f37186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<f, List<r>> f37187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<f, n> f37188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<f, w> f37189f;

    /* JADX WARN: Multi-variable type inference failed */
    public C2818b(g jClass, Function1<? super q, Boolean> memberFilter) {
        l.g(jClass, "jClass");
        l.g(memberFilter, "memberFilter");
        this.f37184a = jClass;
        this.f37185b = memberFilter;
        C2817a c2817a = new C2817a(this);
        this.f37186c = c2817a;
        i iVarQ = Yd.l.q(C3181o.W(jClass.N()), c2817a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : iVarQ) {
            f name = ((r) obj).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f37187d = linkedHashMap;
        i iVarQ2 = Yd.l.q(C3181o.W(this.f37184a.D()), this.f37185b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : iVarQ2) {
            linkedHashMap2.put(((n) obj2).getName(), obj2);
        }
        this.f37188e = linkedHashMap2;
        Collection<w> collectionK = this.f37184a.k();
        Function1<q, Boolean> function1 = this.f37185b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectionK) {
            if (function1.invoke((q) obj3).booleanValue()) {
                arrayList2.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(Lc.g.d(I.d(C3181o.w(arrayList2, 10)), 16));
        for (Object obj4 : arrayList2) {
            linkedHashMap3.put(((w) obj4).getName(), obj4);
        }
        this.f37189f = linkedHashMap3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(C2818b c2818b, r m10) {
        l.g(m10, "m");
        return c2818b.f37185b.invoke(m10).booleanValue() && !p.c(m10);
    }

    @Override // p143id.InterfaceC2819c
    public Set<f> a() {
        i iVarQ = Yd.l.q(C3181o.W(this.f37184a.N()), this.f37186c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = iVarQ.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((r) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // p143id.InterfaceC2819c
    public n b(f name) {
        l.g(name, "name");
        return this.f37188e.get(name);
    }

    @Override // p143id.InterfaceC2819c
    public Collection<r> c(f name) {
        l.g(name, "name");
        List<r> list = this.f37187d.get(name);
        return list != null ? list : C3181o.l();
    }

    @Override // p143id.InterfaceC2819c
    public Set<f> d() {
        return this.f37189f.keySet();
    }

    @Override // p143id.InterfaceC2819c
    public w e(f name) {
        l.g(name, "name");
        return this.f37189f.get(name);
    }

    @Override // p143id.InterfaceC2819c
    public Set<f> f() {
        i iVarQ = Yd.l.q(C3181o.W(this.f37184a.D()), this.f37185b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = iVarQ.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((n) it.next()).getName());
        }
        return linkedHashSet;
    }
}
