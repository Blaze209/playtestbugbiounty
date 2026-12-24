package Id;

import Kd.InterfaceC0818s;
import Vc.i0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p277rc.C3181o;

/* JADX INFO: renamed from: Id.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeserializedPackageFragmentImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0768u extends r {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final p278rd.a f4074A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final InterfaceC0818s f4075B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final p278rd.d f4076C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final M f4077D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private p248pd.m f4078E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Fd.k f4079F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0768u(p323ud.c fqName, Ld.n storageManager, Vc.I module, p248pd.m proto, p278rd.a metadataVersion, InterfaceC0818s interfaceC0818s) {
        super(fqName, storageManager, module);
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(module, "module");
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(metadataVersion, "metadataVersion");
        this.f4074A = metadataVersion;
        this.f4075B = interfaceC0818s;
        p248pd.p pVarQ = proto.Q();
        kotlin.jvm.internal.l.f(pVarQ, "getStrings(...)");
        p248pd.o oVarP = proto.P();
        kotlin.jvm.internal.l.f(oVarP, "getQualifiedNames(...)");
        p278rd.d dVar = new p278rd.d(pVarQ, oVarP);
        this.f4076C = dVar;
        this.f4077D = new M(proto, dVar, metadataVersion, new C0766s(this));
        this.f4078E = proto;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 O0(AbstractC0768u abstractC0768u, p323ud.b it) {
        kotlin.jvm.internal.l.g(it, "it");
        InterfaceC0818s interfaceC0818s = abstractC0768u.f4075B;
        if (interfaceC0818s != null) {
            return interfaceC0818s;
        }
        i0 NO_SOURCE = i0.f10124a;
        kotlin.jvm.internal.l.f(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection Q0(AbstractC0768u abstractC0768u) {
        Collection<p323ud.b> collectionB = abstractC0768u.F0().b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionB) {
            p323ud.b bVar = (p323ud.b) obj;
            if (!bVar.j() && !C0760l.f4030c.a().contains(bVar)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C3181o.w(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((p323ud.b) it.next()).h());
        }
        return arrayList2;
    }

    @Override // Id.r
    public void L0(C0762n components) {
        kotlin.jvm.internal.l.g(components, "components");
        p248pd.m mVar = this.f4078E;
        if (mVar == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f4078E = null;
        p248pd.l lVarO = mVar.O();
        kotlin.jvm.internal.l.f(lVarO, "getPackage(...)");
        this.f4079F = new Kd.M(this, lVarO, this.f4076C, this.f4074A, this.f4075B, components, "scope of " + this, new C0767t(this));
    }

    @Override // Id.r
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public M F0() {
        return this.f4077D;
    }

    @Override // Vc.O
    public Fd.k r() {
        Fd.k kVar = this.f4079F;
        if (kVar != null) {
            return kVar;
        }
        kotlin.jvm.internal.l.u("_memberScope");
        return null;
    }
}
