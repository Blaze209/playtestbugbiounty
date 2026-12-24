package Yc;

import Vc.InterfaceC1176o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: renamed from: Yc.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyPackageViewDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public class C1255x extends AbstractC1245m implements Vc.W {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f11596A = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(C1255x.class), "fragments", "getFragments()Ljava/util/List;")), kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(C1255x.class), "empty", "getEmpty()Z"))};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final F f11597v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p323ud.c f11598w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Ld.i f11599x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Ld.i f11600y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Fd.k f11601z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1255x(F module, p323ud.c fqName, Ld.n storageManager) {
        super(Wc.h.f10353d.b(), fqName.h());
        kotlin.jvm.internal.l.g(module, "module");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        this.f11597v = module;
        this.f11598w = fqName;
        this.f11599x = storageManager.f(new C1252u(this));
        this.f11600y = storageManager.f(new C1253v(this));
        this.f11601z = new Fd.i(storageManager, new C1254w(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean L0(C1255x c1255x) {
        return Vc.U.b(c1255x.t0().M0(), c1255x.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List M0(C1255x c1255x) {
        return Vc.U.c(c1255x.t0().M0(), c1255x.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fd.k Q0(C1255x c1255x) {
        if (c1255x.isEmpty()) {
            return Fd.k.b.f2600b;
        }
        List<Vc.O> listH = c1255x.H();
        ArrayList arrayList = new ArrayList(C3181o.w(listH, 10));
        Iterator<T> it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(((Vc.O) it.next()).r());
        }
        List listA0 = C3181o.A0(arrayList, new P(c1255x.t0(), c1255x.d()));
        return Fd.b.f2553d.a("package view scope for " + c1255x.d() + " in " + c1255x.t0().getName(), listA0);
    }

    @Override // Vc.W
    public List<Vc.O> H() {
        return (List) Ld.m.a(this.f11599x, this, f11596A[0]);
    }

    @Override // Vc.InterfaceC1174m
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public Vc.W b() {
        if (d().d()) {
            return null;
        }
        F fT0 = t0();
        p323ud.c cVarE = d().e();
        kotlin.jvm.internal.l.f(cVarE, "parent(...)");
        return fT0.W(cVarE);
    }

    protected final boolean O0() {
        return ((Boolean) Ld.m.a(this.f11600y, this, f11596A[1])).booleanValue();
    }

    @Override // Vc.W
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public F t0() {
        return this.f11597v;
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> visitor, D d10) {
        kotlin.jvm.internal.l.g(visitor, "visitor");
        return visitor.a(this, d10);
    }

    @Override // Vc.W
    public p323ud.c d() {
        return this.f11598w;
    }

    public boolean equals(Object obj) {
        Vc.W w10 = obj instanceof Vc.W ? (Vc.W) obj : null;
        return w10 != null && kotlin.jvm.internal.l.c(d(), w10.d()) && kotlin.jvm.internal.l.c(t0(), w10.t0());
    }

    public int hashCode() {
        return (t0().hashCode() * 31) + d().hashCode();
    }

    @Override // Vc.W
    public boolean isEmpty() {
        return O0();
    }

    @Override // Vc.W
    public Fd.k r() {
        return this.f11601z;
    }
}
