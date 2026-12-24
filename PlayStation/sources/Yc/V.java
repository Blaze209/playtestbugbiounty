package Yc;

import Md.J0;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1176o;
import Vc.i0;
import Vc.u0;
import Vc.v0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public class V extends X implements u0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final a f11461E = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final boolean f11462A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final boolean f11463B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Md.U f11464C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final u0 f11465D;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f11466y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final boolean f11467z;

    /* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final V a(InterfaceC1162a containingDeclaration, u0 u0Var, int i10, Wc.h annotations, p323ud.f name, Md.U outType, boolean z10, boolean z11, boolean z12, Md.U u10, i0 source, Fc.a<? extends List<? extends v0>> aVar) {
            kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
            kotlin.jvm.internal.l.g(annotations, "annotations");
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(outType, "outType");
            kotlin.jvm.internal.l.g(source, "source");
            return aVar == null ? new V(containingDeclaration, u0Var, i10, annotations, name, outType, z10, z11, z12, u10, source) : new b(containingDeclaration, u0Var, i10, annotations, name, outType, z10, z11, z12, u10, source, aVar);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: ValueParameterDescriptorImpl.kt */
    public static final class b extends V {

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private final Lazy f11468F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC1162a containingDeclaration, u0 u0Var, int i10, Wc.h annotations, p323ud.f name, Md.U outType, boolean z10, boolean z11, boolean z12, Md.U u10, i0 source, Fc.a<? extends List<? extends v0>> destructuringVariables) {
            super(containingDeclaration, u0Var, i10, annotations, name, outType, z10, z11, z12, u10, source);
            kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
            kotlin.jvm.internal.l.g(annotations, "annotations");
            kotlin.jvm.internal.l.g(name, "name");
            kotlin.jvm.internal.l.g(outType, "outType");
            kotlin.jvm.internal.l.g(source, "source");
            kotlin.jvm.internal.l.g(destructuringVariables, "destructuringVariables");
            this.f11468F = p262qc.h.a(destructuringVariables);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List O0(b bVar) {
            return bVar.P0();
        }

        public final List<v0> P0() {
            return (List) this.f11468F.getValue();
        }

        @Override // Yc.V, Vc.u0
        public u0 f0(InterfaceC1162a newOwner, p323ud.f newName, int i10) {
            kotlin.jvm.internal.l.g(newOwner, "newOwner");
            kotlin.jvm.internal.l.g(newName, "newName");
            Wc.h annotations = getAnnotations();
            kotlin.jvm.internal.l.f(annotations, "<get-annotations>(...)");
            Md.U type = getType();
            kotlin.jvm.internal.l.f(type, "getType(...)");
            boolean zS0 = s0();
            boolean zX = X();
            boolean zU = U();
            Md.U uI0 = i0();
            i0 NO_SOURCE = i0.f10124a;
            kotlin.jvm.internal.l.f(NO_SOURCE, "NO_SOURCE");
            return new b(newOwner, null, i10, annotations, newName, type, zS0, zX, zU, uI0, NO_SOURCE, new W(this));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(InterfaceC1162a containingDeclaration, u0 u0Var, int i10, Wc.h annotations, p323ud.f name, Md.U outType, boolean z10, boolean z11, boolean z12, Md.U u10, i0 source) {
        super(containingDeclaration, annotations, name, outType, source);
        kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(outType, "outType");
        kotlin.jvm.internal.l.g(source, "source");
        this.f11466y = i10;
        this.f11467z = z10;
        this.f11462A = z11;
        this.f11463B = z12;
        this.f11464C = u10;
        this.f11465D = u0Var == null ? this : u0Var;
    }

    public static final V K0(InterfaceC1162a interfaceC1162a, u0 u0Var, int i10, Wc.h hVar, p323ud.f fVar, Md.U u10, boolean z10, boolean z11, boolean z12, Md.U u11, i0 i0Var, Fc.a<? extends List<? extends v0>> aVar) {
        return f11461E.a(interfaceC1162a, u0Var, i10, hVar, fVar, u10, z10, z11, z12, u11, i0Var, aVar);
    }

    public Void L0() {
        return null;
    }

    @Override // Vc.k0
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public u0 c(J0 substitutor) {
        kotlin.jvm.internal.l.g(substitutor, "substitutor");
        if (substitutor.k()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // Vc.v0
    public /* bridge */ /* synthetic */ Ad.g T() {
        return (Ad.g) L0();
    }

    @Override // Vc.u0
    public boolean U() {
        return this.f11463B;
    }

    @Override // Vc.u0
    public boolean X() {
        return this.f11462A;
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> visitor, D d10) {
        kotlin.jvm.internal.l.g(visitor, "visitor");
        return visitor.m(this, d10);
    }

    @Override // Vc.InterfaceC1162a
    public Collection<u0> e() {
        Collection<? extends InterfaceC1162a> collectionE = b().e();
        kotlin.jvm.internal.l.f(collectionE, "getOverriddenDescriptors(...)");
        ArrayList arrayList = new ArrayList(C3181o.w(collectionE, 10));
        Iterator<T> it = collectionE.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1162a) it.next()).h().get(getIndex()));
        }
        return arrayList;
    }

    @Override // Vc.u0
    public u0 f0(InterfaceC1162a newOwner, p323ud.f newName, int i10) {
        kotlin.jvm.internal.l.g(newOwner, "newOwner");
        kotlin.jvm.internal.l.g(newName, "newName");
        Wc.h annotations = getAnnotations();
        kotlin.jvm.internal.l.f(annotations, "<get-annotations>(...)");
        Md.U type = getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        boolean zS0 = s0();
        boolean zX = X();
        boolean zU = U();
        Md.U uI0 = i0();
        i0 NO_SOURCE = i0.f10124a;
        kotlin.jvm.internal.l.f(NO_SOURCE, "NO_SOURCE");
        return new V(newOwner, null, i10, annotations, newName, type, zS0, zX, zU, uI0, NO_SOURCE);
    }

    @Override // Vc.v0
    public boolean g0() {
        return false;
    }

    @Override // Vc.u0
    public int getIndex() {
        return this.f11466y;
    }

    @Override // Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        AbstractC1181u LOCAL = C1180t.f10137f;
        kotlin.jvm.internal.l.f(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // Vc.u0
    public Md.U i0() {
        return this.f11464C;
    }

    @Override // Vc.u0
    public boolean s0() {
        if (this.f11467z) {
            InterfaceC1162a interfaceC1162aB = b();
            kotlin.jvm.internal.l.e(interfaceC1162aB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
            if (((InterfaceC1163b) interfaceC1162aB).i().b()) {
                return true;
            }
        }
        return false;
    }

    @Override // Yc.AbstractC1246n, Vc.InterfaceC1174m
    public InterfaceC1162a b() {
        InterfaceC1174m interfaceC1174mB = super.b();
        kotlin.jvm.internal.l.e(interfaceC1174mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (InterfaceC1162a) interfaceC1174mB;
    }

    @Override // Yc.AbstractC1246n, Yc.AbstractC1245m, Vc.InterfaceC1174m
    public u0 a() {
        u0 u0Var = this.f11465D;
        return u0Var == this ? this : u0Var.a();
    }
}
