package Id;

import Kd.InterfaceC0818s;
import Vc.InterfaceC1174m;
import java.util.List;

/* JADX INFO: renamed from: Id.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0764p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0762n f4061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p278rd.c f4062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1174m f4063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p278rd.g f4064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p278rd.h f4065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p278rd.a f4066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InterfaceC0818s f4067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final X f4068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final K f4069i;

    public C0764p(C0762n components, p278rd.c nameResolver, InterfaceC1174m containingDeclaration, p278rd.g typeTable, p278rd.h versionRequirementTable, p278rd.a metadataVersion, InterfaceC0818s interfaceC0818s, X x10, List<p248pd.s> typeParameters) {
        String strC;
        kotlin.jvm.internal.l.g(components, "components");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.g(typeTable, "typeTable");
        kotlin.jvm.internal.l.g(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.l.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.l.g(typeParameters, "typeParameters");
        this.f4061a = components;
        this.f4062b = nameResolver;
        this.f4063c = containingDeclaration;
        this.f4064d = typeTable;
        this.f4065e = versionRequirementTable;
        this.f4066f = metadataVersion;
        this.f4067g = interfaceC0818s;
        this.f4068h = new X(this, x10, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (interfaceC0818s == null || (strC = interfaceC0818s.c()) == null) ? "[container not found]" : strC);
        this.f4069i = new K(this);
    }

    public static /* synthetic */ C0764p b(C0764p c0764p, InterfaceC1174m interfaceC1174m, List list, p278rd.c cVar, p278rd.g gVar, p278rd.h hVar, p278rd.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            cVar = c0764p.f4062b;
        }
        p278rd.c cVar2 = cVar;
        if ((i10 & 8) != 0) {
            gVar = c0764p.f4064d;
        }
        p278rd.g gVar2 = gVar;
        if ((i10 & 16) != 0) {
            hVar = c0764p.f4065e;
        }
        p278rd.h hVar2 = hVar;
        if ((i10 & 32) != 0) {
            aVar = c0764p.f4066f;
        }
        return c0764p.a(interfaceC1174m, list, cVar2, gVar2, hVar2, aVar);
    }

    public final C0764p a(InterfaceC1174m descriptor, List<p248pd.s> typeParameterProtos, p278rd.c nameResolver, p278rd.g typeTable, p278rd.h hVar, p278rd.a metadataVersion) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        kotlin.jvm.internal.l.g(typeParameterProtos, "typeParameterProtos");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.g(typeTable, "typeTable");
        p278rd.h versionRequirementTable = hVar;
        kotlin.jvm.internal.l.g(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.l.g(metadataVersion, "metadataVersion");
        C0762n c0762n = this.f4061a;
        if (!p278rd.i.b(metadataVersion)) {
            versionRequirementTable = this.f4065e;
        }
        return new C0764p(c0762n, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, this.f4067g, this.f4068h, typeParameterProtos);
    }

    public final C0762n c() {
        return this.f4061a;
    }

    public final InterfaceC0818s d() {
        return this.f4067g;
    }

    public final InterfaceC1174m e() {
        return this.f4063c;
    }

    public final K f() {
        return this.f4069i;
    }

    public final p278rd.c g() {
        return this.f4062b;
    }

    public final Ld.n h() {
        return this.f4061a.u();
    }

    public final X i() {
        return this.f4068h;
    }

    public final p278rd.g j() {
        return this.f4064d;
    }

    public final p278rd.h k() {
        return this.f4065e;
    }
}
