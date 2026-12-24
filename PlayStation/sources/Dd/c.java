package Dd;

import Fd.k;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import kotlin.jvm.internal.l;
import p128hd.j;
import p188ld.D;
import p188ld.g;
import p277rc.C3181o;

/* JADX INFO: compiled from: JavaDescriptorResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f1648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p097fd.j f1649b;

    public c(j packageFragmentProvider, p097fd.j javaResolverCache) {
        l.g(packageFragmentProvider, "packageFragmentProvider");
        l.g(javaResolverCache, "javaResolverCache");
        this.f1648a = packageFragmentProvider;
        this.f1649b = javaResolverCache;
    }

    public final j a() {
        return this.f1648a;
    }

    public final InterfaceC1166e b(g javaClass) {
        l.g(javaClass, "javaClass");
        p323ud.c cVarD = javaClass.d();
        if (cVarD != null && javaClass.J() == D.SOURCE) {
            return this.f1649b.a(cVarD);
        }
        g gVarJ = javaClass.j();
        if (gVarJ != null) {
            InterfaceC1166e interfaceC1166eB = b(gVarJ);
            k kVarY0 = interfaceC1166eB != null ? interfaceC1166eB.y0() : null;
            InterfaceC1169h interfaceC1169hG = kVarY0 != null ? kVarY0.g(javaClass.getName(), p065dd.d.FROM_JAVA_LOADER) : null;
            if (interfaceC1169hG instanceof InterfaceC1166e) {
                return (InterfaceC1166e) interfaceC1169hG;
            }
            return null;
        }
        if (cVarD == null) {
            return null;
        }
        j jVar = this.f1648a;
        p323ud.c cVarE = cVarD.e();
        l.f(cVarE, "parent(...)");
        p143id.D d10 = (p143id.D) C3181o.i0(jVar.a(cVarE));
        if (d10 != null) {
            return d10.N0(javaClass);
        }
        return null;
    }
}
