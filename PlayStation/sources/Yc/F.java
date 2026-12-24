package Yc;

import Vc.InterfaceC1174m;
import Vc.InterfaceC1176o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3175i;
import p277rc.C3181o;

/* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class F extends AbstractC1245m implements Vc.I {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private B f11377A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Vc.P f11378B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f11379C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Ld.g<p323ud.c, Vc.W> f11380D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Lazy f11381E;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Ld.n f11382v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Sc.j f11383w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p323ud.f f11384x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Map<Vc.H<?>, Object> f11385y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final I f11386z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public F(p323ud.f moduleName, Ld.n storageManager, Sc.j builtIns, p338vd.a aVar) {
        this(moduleName, storageManager, builtIns, aVar, null, null, 48, null);
        kotlin.jvm.internal.l.g(moduleName, "moduleName");
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
    }

    private final String L0() {
        String string = getName().toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    private final C1244l N0() {
        return (C1244l) this.f11381E.getValue();
    }

    private final boolean P0() {
        return this.f11378B != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1244l R0(F f10) {
        B b10 = f10.f11377A;
        if (b10 == null) {
            throw new AssertionError("Dependencies of module " + f10.L0() + " were not set before querying module content");
        }
        List<F> listA = b10.a();
        f10.K0();
        listA.contains(f10);
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            ((F) it.next()).P0();
        }
        ArrayList arrayList = new ArrayList(C3181o.w(listA, 10));
        Iterator<T> it2 = listA.iterator();
        while (it2.hasNext()) {
            Vc.P p10 = ((F) it2.next()).f11378B;
            kotlin.jvm.internal.l.d(p10);
            arrayList.add(p10);
        }
        return new C1244l(arrayList, "CompositeProvider@ModuleDescriptor for " + f10.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Vc.W S0(F f10, p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return f10.f11386z.a(f10, fqName, f10.f11382v);
    }

    public void K0() {
        if (Q0()) {
            return;
        }
        Vc.C.a(this);
    }

    public final Vc.P M0() {
        K0();
        return N0();
    }

    public final void O0(Vc.P providerForModuleContent) {
        kotlin.jvm.internal.l.g(providerForModuleContent, "providerForModuleContent");
        P0();
        this.f11378B = providerForModuleContent;
    }

    public boolean Q0() {
        return this.f11379C;
    }

    public final void T0(B dependencies) {
        kotlin.jvm.internal.l.g(dependencies, "dependencies");
        this.f11377A = dependencies;
    }

    public final void U0(List<F> descriptors) {
        kotlin.jvm.internal.l.g(descriptors, "descriptors");
        V0(descriptors, p277rc.Q.d());
    }

    public final void V0(List<F> descriptors, Set<F> friends) {
        kotlin.jvm.internal.l.g(descriptors, "descriptors");
        kotlin.jvm.internal.l.g(friends, "friends");
        T0(new C(descriptors, friends, C3181o.l(), p277rc.Q.d()));
    }

    @Override // Vc.I
    public Vc.W W(p323ud.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        K0();
        return this.f11380D.invoke(fqName);
    }

    public final void W0(F... descriptors) {
        kotlin.jvm.internal.l.g(descriptors, "descriptors");
        U0(C3175i.q0(descriptors));
    }

    @Override // Vc.InterfaceC1174m
    public InterfaceC1174m b() {
        return Vc.I.a.b(this);
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> interfaceC1176o, D d10) {
        return (R) Vc.I.a.a(this, interfaceC1176o, d10);
    }

    @Override // Vc.I
    public Collection<p323ud.c> k(p323ud.c fqName, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        K0();
        return M0().k(fqName, nameFilter);
    }

    @Override // Vc.I
    public Sc.j q() {
        return this.f11383w;
    }

    @Override // Vc.I
    public List<Vc.I> q0() {
        B b10 = this.f11377A;
        if (b10 != null) {
            return b10.c();
        }
        throw new AssertionError("Dependencies of module " + L0() + " were not set");
    }

    @Override // Vc.I
    public <T> T r0(Vc.H<T> capability) {
        kotlin.jvm.internal.l.g(capability, "capability");
        T t10 = (T) this.f11385y.get(capability);
        if (t10 == null) {
            return null;
        }
        return t10;
    }

    @Override // Yc.AbstractC1245m
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        if (!Q0()) {
            sb2.append(" !isValid");
        }
        sb2.append(" packageFragmentProvider: ");
        Vc.P p10 = this.f11378B;
        sb2.append(p10 != null ? p10.getClass().getSimpleName() : null);
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    @Override // Vc.I
    public boolean z(Vc.I targetModule) {
        kotlin.jvm.internal.l.g(targetModule, "targetModule");
        if (kotlin.jvm.internal.l.c(this, targetModule)) {
            return true;
        }
        B b10 = this.f11377A;
        kotlin.jvm.internal.l.d(b10);
        return C3181o.Y(b10.b(), targetModule) || q0().contains(targetModule) || targetModule.q0().contains(this);
    }

    public /* synthetic */ F(p323ud.f fVar, Ld.n nVar, Sc.j jVar, p338vd.a aVar, Map map, p323ud.f fVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, nVar, jVar, (i10 & 8) != 0 ? null : aVar, (i10 & 16) != 0 ? p277rc.I.h() : map, (i10 & 32) != 0 ? null : fVar2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(p323ud.f moduleName, Ld.n storageManager, Sc.j builtIns, p338vd.a aVar, Map<Vc.H<?>, ? extends Object> capabilities, p323ud.f fVar) {
        super(Wc.h.f10353d.b(), moduleName);
        kotlin.jvm.internal.l.g(moduleName, "moduleName");
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
        kotlin.jvm.internal.l.g(capabilities, "capabilities");
        this.f11382v = storageManager;
        this.f11383w = builtIns;
        this.f11384x = fVar;
        if (moduleName.k()) {
            this.f11385y = capabilities;
            I i10 = (I) r0(I.f11397a.a());
            this.f11386z = i10 == null ? I.b.f11400b : i10;
            this.f11379C = true;
            this.f11380D = storageManager.h(new D(this));
            this.f11381E = p262qc.h.a(new E(this));
            return;
        }
        throw new IllegalArgumentException("Module name must be special: " + moduleName);
    }
}
