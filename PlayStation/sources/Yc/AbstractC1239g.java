package Yc;

import Md.AbstractC0880f0;
import Md.M0;
import Md.P0;
import Md.y0;
import Vc.AbstractC1181u;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1176o;
import Vc.InterfaceC1177p;
import Vc.i0;
import Vc.m0;
import Vc.n0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p277rc.C3181o;

/* JADX INFO: renamed from: Yc.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1239g extends AbstractC1246n implements m0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f11485C = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(AbstractC1239g.class), "constructors", "getConstructors()Ljava/util/Collection;"))};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private List<? extends n0> f11486A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final a f11487B;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Ld.n f11488x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AbstractC1181u f11489y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Ld.i f11490z;

    /* JADX INFO: renamed from: Yc.g$a */
    /* JADX INFO: compiled from: AbstractTypeAliasDescriptor.kt */
    public static final class a implements y0 {
        a() {
        }

        @Override // Md.y0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public m0 t() {
            return AbstractC1239g.this;
        }

        @Override // Md.y0
        public List<n0> getParameters() {
            return AbstractC1239g.this.R0();
        }

        @Override // Md.y0
        public Sc.j q() {
            return Cd.e.m(t());
        }

        @Override // Md.y0
        public Collection<Md.U> r() {
            Collection<Md.U> collectionR = t().d0().N0().r();
            kotlin.jvm.internal.l.f(collectionR, "getSupertypes(...)");
            return collectionR;
        }

        @Override // Md.y0
        public y0 s(Nd.g kotlinTypeRefiner) {
            kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this;
        }

        public String toString() {
            return "[typealias " + t().getName().d() + ']';
        }

        @Override // Md.y0
        public boolean u() {
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1239g(Ld.n storageManager, InterfaceC1174m containingDeclaration, Wc.h annotations, p323ud.f name, i0 sourceElement, AbstractC1181u visibilityImpl) {
        super(containingDeclaration, annotations, name, sourceElement);
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(sourceElement, "sourceElement");
        kotlin.jvm.internal.l.g(visibilityImpl, "visibilityImpl");
        this.f11488x = storageManager;
        this.f11489y = visibilityImpl;
        this.f11490z = storageManager.f(new C1236d(this));
        this.f11487B = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC0880f0 N0(AbstractC1239g abstractC1239g, Nd.g gVar) {
        InterfaceC1169h interfaceC1169hF = gVar.f(abstractC1239g);
        if (interfaceC1169hF != null) {
            return interfaceC1169hF.t();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection O0(AbstractC1239g abstractC1239g) {
        return abstractC1239g.Q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public static final Boolean T0(AbstractC1239g abstractC1239g, P0 p10) {
        boolean z10;
        kotlin.jvm.internal.l.d(p10);
        if (Md.Y.a(p10)) {
            z10 = false;
        } else {
            InterfaceC1169h interfaceC1169hT = p10.N0().t();
            if (!(interfaceC1169hT instanceof n0) || kotlin.jvm.internal.l.c(((n0) interfaceC1169hT).b(), abstractC1239g)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return Boolean.valueOf(z10);
    }

    @Override // Vc.E
    public boolean E0() {
        return false;
    }

    @Override // Vc.E
    public boolean J() {
        return false;
    }

    @Override // Vc.InterfaceC1170i
    public boolean K() {
        return M0.c(d0(), new C1237e(this));
    }

    protected final AbstractC0880f0 M0() {
        Fd.k kVarD0;
        InterfaceC1166e interfaceC1166eS = s();
        if (interfaceC1166eS == null || (kVarD0 = interfaceC1166eS.D0()) == null) {
            kVarD0 = Fd.k.b.f2600b;
        }
        AbstractC0880f0 abstractC0880f0V = M0.v(this, kVarD0, new C1238f(this));
        kotlin.jvm.internal.l.f(abstractC0880f0V, "makeUnsubstitutedType(...)");
        return abstractC0880f0V;
    }

    @Override // Yc.AbstractC1246n, Yc.AbstractC1245m, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public m0 a() {
        InterfaceC1177p interfaceC1177pA = super.a();
        kotlin.jvm.internal.l.e(interfaceC1177pA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeAliasDescriptor");
        return (m0) interfaceC1177pA;
    }

    public final Collection<Q> Q0() {
        InterfaceC1166e interfaceC1166eS = s();
        if (interfaceC1166eS == null) {
            return C3181o.l();
        }
        Collection<InterfaceC1165d> collectionN = interfaceC1166eS.n();
        kotlin.jvm.internal.l.f(collectionN, "getConstructors(...)");
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1165d interfaceC1165d : collectionN) {
            T.a aVar = T.f11452b0;
            Ld.n nVar = this.f11488x;
            kotlin.jvm.internal.l.d(interfaceC1165d);
            Q qB = aVar.b(nVar, this, interfaceC1165d);
            if (qB != null) {
                arrayList.add(qB);
            }
        }
        return arrayList;
    }

    protected abstract List<n0> R0();

    public final void S0(List<? extends n0> declaredTypeParameters) {
        kotlin.jvm.internal.l.g(declaredTypeParameters, "declaredTypeParameters");
        this.f11486A = declaredTypeParameters;
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> visitor, D d10) {
        kotlin.jvm.internal.l.g(visitor, "visitor");
        return visitor.j(this, d10);
    }

    protected final Ld.n e0() {
        return this.f11488x;
    }

    @Override // Vc.E, Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        return this.f11489y;
    }

    @Override // Vc.E
    public boolean isExternal() {
        return false;
    }

    @Override // Vc.InterfaceC1169h
    public y0 l() {
        return this.f11487B;
    }

    @Override // Yc.AbstractC1245m
    public String toString() {
        return "typealias " + getName().d();
    }

    @Override // Vc.InterfaceC1170i
    public List<n0> v() {
        List list = this.f11486A;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.l.u("declaredTypeParametersImpl");
        return null;
    }
}
