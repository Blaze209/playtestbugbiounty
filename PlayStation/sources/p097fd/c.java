package p097fd;

import Ld.i;
import Ld.m;
import Mc.l;
import Md.AbstractC0880f0;
import Vc.i0;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.x;
import p113gd.g;
import p128hd.k;
import p188ld.InterfaceC2969a;
import p188ld.InterfaceC2970b;
import p277rc.C3181o;
import p277rc.I;
import p323ud.f;

/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public class c implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f33637f = {D.h(new x(D.b(c.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p323ud.c f33638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i0 f33639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f33640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC2970b f33641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f33642e;

    public c(k c10, InterfaceC2969a interfaceC2969a, p323ud.c fqName) {
        i0 NO_SOURCE;
        Collection<InterfaceC2970b> collectionB;
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        this.f33638a = fqName;
        if (interfaceC2969a == null || (NO_SOURCE = c10.a().t().a(interfaceC2969a)) == null) {
            NO_SOURCE = i0.f10124a;
            kotlin.jvm.internal.l.f(NO_SOURCE, "NO_SOURCE");
        }
        this.f33639b = NO_SOURCE;
        this.f33640c = c10.e().f(new b(c10, this));
        this.f33641d = (interfaceC2969a == null || (collectionB = interfaceC2969a.b()) == null) ? null : (InterfaceC2970b) C3181o.h0(collectionB);
        boolean z10 = false;
        if (interfaceC2969a != null && interfaceC2969a.g()) {
            z10 = true;
        }
        this.f33642e = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC0880f0 f(k kVar, c cVar) {
        AbstractC0880f0 abstractC0880f0T = kVar.d().q().o(cVar.d()).t();
        kotlin.jvm.internal.l.f(abstractC0880f0T, "getDefaultType(...)");
        return abstractC0880f0T;
    }

    @Override // Wc.c
    public Map<f, Ad.g<?>> a() {
        return I.h();
    }

    protected final InterfaceC2970b c() {
        return this.f33641d;
    }

    @Override // Wc.c
    public p323ud.c d() {
        return this.f33638a;
    }

    @Override // Wc.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC0880f0 getType() {
        return (AbstractC0880f0) m.a(this.f33640c, this, f33637f[0]);
    }

    @Override // p113gd.g
    public boolean g() {
        return this.f33642e;
    }

    @Override // Wc.c
    public i0 j() {
        return this.f33639b;
    }
}
