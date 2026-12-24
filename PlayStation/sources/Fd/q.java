package Fd;

import Vc.EnumC1167f;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.a0;
import Vc.h0;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.D;
import p277rc.C3181o;

/* JADX INFO: compiled from: StaticScopeForKotlinEnum.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f2603f = {D.h(new kotlin.jvm.internal.x(D.b(q.class), "functions", "getFunctions()Ljava/util/List;")), D.h(new kotlin.jvm.internal.x(D.b(q.class), "properties", "getProperties()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1166e f2604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Ld.i f2606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Ld.i f2607e;

    public q(Ld.n storageManager, InterfaceC1166e containingClass, boolean z10) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(containingClass, "containingClass");
        this.f2604b = containingClass;
        this.f2605c = z10;
        containingClass.i();
        EnumC1167f enumC1167f = EnumC1167f.CLASS;
        this.f2606d = storageManager.f(new o(this));
        this.f2607e = storageManager.f(new p(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j(q qVar) {
        return C3181o.o(p383yd.h.g(qVar.f2604b), p383yd.h.h(qVar.f2604b));
    }

    private final List<h0> n() {
        return (List) Ld.m.a(this.f2606d, this, f2603f[0]);
    }

    private final List<a0> o() {
        return (List) Ld.m.a(this.f2607e, this, f2603f[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p(q qVar) {
        return qVar.f2605c ? C3181o.p(p383yd.h.f(qVar.f2604b)) : C3181o.l();
    }

    @Override // Fd.l, Fd.k
    public Collection<a0> c(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        List<a0> listO = o();
        Wd.k kVar = new Wd.k();
        for (Object obj : listO) {
            if (kotlin.jvm.internal.l.c(((a0) obj).getName(), name)) {
                kVar.add(obj);
            }
        }
        return kVar;
    }

    @Override // Fd.l, Fd.n
    public /* bridge */ /* synthetic */ InterfaceC1169h g(p323ud.f fVar, p065dd.b bVar) {
        return (InterfaceC1169h) k(fVar, bVar);
    }

    public Void k(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        return null;
    }

    @Override // Fd.l, Fd.n
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public List<InterfaceC1163b> e(d kindFilter, Function1<? super p323ud.f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.g(nameFilter, "nameFilter");
        return C3181o.z0(n(), o());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Fd.l, Fd.k
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Wd.k<h0> a(p323ud.f name, p065dd.b location) {
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(location, "location");
        List<h0> listN = n();
        Wd.k<h0> kVar = new Wd.k<>();
        for (Object obj : listN) {
            if (kotlin.jvm.internal.l.c(((h0) obj).getName(), name)) {
                kVar.add(obj);
            }
        }
        return kVar;
    }
}
