package p128hd;

import Vc.InterfaceC1168g;
import Vc.InterfaceC1174m;
import kotlin.Lazy;
import kotlin.jvm.internal.l;
import p081ed.E;
import p188ld.z;
import p262qc.h;
import p262qc.k;

/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private static final k c(k kVar, InterfaceC1174m interfaceC1174m, z zVar, int i10, Lazy<E> lazy) {
        return new k(kVar.a(), zVar != null ? new m(kVar, interfaceC1174m, zVar, i10) : kVar.f(), lazy);
    }

    public static final k d(k kVar, p typeParameterResolver) {
        l.g(kVar, "<this>");
        l.g(typeParameterResolver, "typeParameterResolver");
        return new k(kVar.a(), typeParameterResolver, kVar.c());
    }

    public static final k e(k kVar, InterfaceC1168g containingDeclaration, z zVar, int i10) {
        l.g(kVar, "<this>");
        l.g(containingDeclaration, "containingDeclaration");
        return c(kVar, containingDeclaration, zVar, i10, h.b(k.NONE, new a(kVar, containingDeclaration)));
    }

    public static /* synthetic */ k f(k kVar, InterfaceC1168g interfaceC1168g, z zVar, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            zVar = null;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return e(kVar, interfaceC1168g, zVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E g(k kVar, InterfaceC1168g interfaceC1168g) {
        return j(kVar, interfaceC1168g.getAnnotations());
    }

    public static final k h(k kVar, InterfaceC1174m containingDeclaration, z typeParameterOwner, int i10) {
        l.g(kVar, "<this>");
        l.g(containingDeclaration, "containingDeclaration");
        l.g(typeParameterOwner, "typeParameterOwner");
        return c(kVar, containingDeclaration, typeParameterOwner, i10, kVar.c());
    }

    public static /* synthetic */ k i(k kVar, InterfaceC1174m interfaceC1174m, z zVar, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return h(kVar, interfaceC1174m, zVar, i10);
    }

    public static final E j(k kVar, Wc.h additionalAnnotations) {
        l.g(kVar, "<this>");
        l.g(additionalAnnotations, "additionalAnnotations");
        return kVar.a().a().d(kVar.b(), additionalAnnotations);
    }

    public static final k k(k kVar, Wc.h additionalAnnotations) {
        l.g(kVar, "<this>");
        l.g(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? kVar : new k(kVar.a(), kVar.f(), h.b(k.NONE, new b(kVar, additionalAnnotations)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E l(k kVar, Wc.h hVar) {
        return j(kVar, hVar);
    }

    public static final k m(k kVar, d components) {
        l.g(kVar, "<this>");
        l.g(components, "components");
        return new k(components, kVar.f(), kVar.c());
    }
}
