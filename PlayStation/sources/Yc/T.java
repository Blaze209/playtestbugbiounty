package Yc;

import Md.AbstractC0880f0;
import Md.C0888j0;
import Md.J0;
import Md.Q0;
import Vc.AbstractC1181u;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.d0;
import Vc.i0;
import Vc.m0;
import Vc.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: TypeAliasConstructorDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class T extends AbstractC1250s implements Q {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final Ld.n f11454X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private final m0 f11455Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private final Ld.j f11456Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private InterfaceC1165d f11457a0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f11453c0 = {kotlin.jvm.internal.D.h(new kotlin.jvm.internal.x(kotlin.jvm.internal.D.b(T.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"))};

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final a f11452b0 = new a(null);

    /* JADX INFO: compiled from: TypeAliasConstructorDescriptor.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final J0 c(m0 m0Var) {
            if (m0Var.s() == null) {
                return null;
            }
            return J0.f(m0Var.S());
        }

        public final Q b(Ld.n storageManager, m0 typeAliasDescriptor, InterfaceC1165d constructor) {
            InterfaceC1165d interfaceC1165dC;
            List<d0> listL;
            kotlin.jvm.internal.l.g(storageManager, "storageManager");
            kotlin.jvm.internal.l.g(typeAliasDescriptor, "typeAliasDescriptor");
            kotlin.jvm.internal.l.g(constructor, "constructor");
            J0 j0C = c(typeAliasDescriptor);
            if (j0C == null || (interfaceC1165dC = constructor.c(j0C)) == null) {
                return null;
            }
            Wc.h annotations = constructor.getAnnotations();
            InterfaceC1163b.a aVarI = constructor.i();
            kotlin.jvm.internal.l.f(aVarI, "getKind(...)");
            i0 i0VarJ = typeAliasDescriptor.j();
            kotlin.jvm.internal.l.f(i0VarJ, "getSource(...)");
            T t10 = new T(storageManager, typeAliasDescriptor, interfaceC1165dC, null, annotations, aVarI, i0VarJ, null);
            List<u0> listO0 = AbstractC1250s.O0(t10, constructor.h(), j0C);
            if (listO0 == null) {
                return null;
            }
            AbstractC0880f0 abstractC0880f0C = Md.N.c(interfaceC1165dC.getReturnType().Q0());
            AbstractC0880f0 abstractC0880f0T = typeAliasDescriptor.t();
            kotlin.jvm.internal.l.f(abstractC0880f0T, "getDefaultType(...)");
            AbstractC0880f0 abstractC0880f0J = C0888j0.j(abstractC0880f0C, abstractC0880f0T);
            d0 d0VarC0 = constructor.c0();
            d0 d0VarI = d0VarC0 != null ? p383yd.h.i(t10, j0C.n(d0VarC0.getType(), Q0.INVARIANT), Wc.h.f10353d.b()) : null;
            InterfaceC1166e interfaceC1166eS = typeAliasDescriptor.s();
            if (interfaceC1166eS != null) {
                List<d0> listO1 = constructor.o0();
                kotlin.jvm.internal.l.f(listO1, "getContextReceiverParameters(...)");
                listL = new ArrayList<>(C3181o.w(listO1, 10));
                int i10 = 0;
                for (Object obj : listO1) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        C3181o.v();
                    }
                    d0 d0Var = (d0) obj;
                    Md.U uN = j0C.n(d0Var.getType(), Q0.INVARIANT);
                    Gd.g value = d0Var.getValue();
                    kotlin.jvm.internal.l.e(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                    listL.add(p383yd.h.c(interfaceC1166eS, uN, ((Gd.f) value).a(), Wc.h.f10353d.b(), i10));
                    i10 = i11;
                }
            } else {
                listL = C3181o.l();
            }
            t10.R0(d0VarI, null, listL, typeAliasDescriptor.v(), listO0, abstractC0880f0J, Vc.F.FINAL, typeAliasDescriptor.getVisibility());
            return t10;
        }

        private a() {
        }
    }

    public /* synthetic */ T(Ld.n nVar, m0 m0Var, InterfaceC1165d interfaceC1165d, Q q10, Wc.h hVar, InterfaceC1163b.a aVar, i0 i0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, m0Var, interfaceC1165d, q10, hVar, aVar, i0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final T r1(T t10, InterfaceC1165d interfaceC1165d) {
        Ld.n nVar = t10.f11454X;
        m0 m0VarP1 = t10.p1();
        Wc.h annotations = interfaceC1165d.getAnnotations();
        InterfaceC1163b.a aVarI = interfaceC1165d.i();
        kotlin.jvm.internal.l.f(aVarI, "getKind(...)");
        i0 i0VarJ = t10.p1().j();
        kotlin.jvm.internal.l.f(i0VarJ, "getSource(...)");
        T t11 = new T(nVar, m0VarP1, interfaceC1165d, t10, annotations, aVarI, i0VarJ);
        J0 j0C = f11452b0.c(t10.p1());
        if (j0C == null) {
            return null;
        }
        d0 d0VarC0 = interfaceC1165d.c0();
        d0 d0VarC = d0VarC0 != null ? d0VarC0.c(j0C) : null;
        List<d0> listO0 = interfaceC1165d.o0();
        kotlin.jvm.internal.l.f(listO0, "getContextReceiverParameters(...)");
        ArrayList arrayList = new ArrayList(C3181o.w(listO0, 10));
        Iterator<T> it = listO0.iterator();
        while (it.hasNext()) {
            arrayList.add(((d0) it.next()).c(j0C));
        }
        t11.R0(null, d0VarC, arrayList, t10.p1().v(), t10.h(), t10.getReturnType(), Vc.F.FINAL, t10.p1().getVisibility());
        return t11;
    }

    @Override // Vc.InterfaceC1173l
    public boolean A() {
        return m0().A();
    }

    @Override // Vc.InterfaceC1173l
    public InterfaceC1166e B() {
        InterfaceC1166e interfaceC1166eB = m0().B();
        kotlin.jvm.internal.l.f(interfaceC1166eB, "getConstructedClass(...)");
        return interfaceC1166eB;
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1162a
    public Md.U getReturnType() {
        Md.U returnType = super.getReturnType();
        kotlin.jvm.internal.l.d(returnType);
        return returnType;
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1163b
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public Q u0(InterfaceC1174m newOwner, Vc.F modality, AbstractC1181u visibility, InterfaceC1163b.a kind, boolean z10) {
        kotlin.jvm.internal.l.g(newOwner, "newOwner");
        kotlin.jvm.internal.l.g(modality, "modality");
        kotlin.jvm.internal.l.g(visibility, "visibility");
        kotlin.jvm.internal.l.g(kind, "kind");
        InterfaceC1186z interfaceC1186zB = u().e(newOwner).m(modality).g(visibility).d(kind).j(z10).b();
        kotlin.jvm.internal.l.e(interfaceC1186zB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (Q) interfaceC1186zB;
    }

    @Override // Yc.Q
    public InterfaceC1165d m0() {
        return this.f11457a0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Yc.AbstractC1250s
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public T L0(InterfaceC1174m newOwner, InterfaceC1186z interfaceC1186z, InterfaceC1163b.a kind, p323ud.f fVar, Wc.h annotations, i0 source) {
        kotlin.jvm.internal.l.g(newOwner, "newOwner");
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(annotations, "annotations");
        kotlin.jvm.internal.l.g(source, "source");
        InterfaceC1163b.a aVar = InterfaceC1163b.a.DECLARATION;
        if (kind != aVar) {
            InterfaceC1163b.a aVar2 = InterfaceC1163b.a.SYNTHESIZED;
        }
        return new T(this.f11454X, p1(), m0(), this, annotations, aVar, source);
    }

    @Override // Yc.AbstractC1246n, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public m0 b() {
        return p1();
    }

    @Override // Yc.AbstractC1250s, Yc.AbstractC1246n, Yc.AbstractC1245m, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: o1, reason: merged with bridge method [inline-methods] */
    public Q a() {
        InterfaceC1186z interfaceC1186zA = super.a();
        kotlin.jvm.internal.l.e(interfaceC1186zA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (Q) interfaceC1186zA;
    }

    public m0 p1() {
        return this.f11455Y;
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1186z, Vc.k0
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public Q c(J0 substitutor) {
        kotlin.jvm.internal.l.g(substitutor, "substitutor");
        InterfaceC1186z interfaceC1186zC = super.c(substitutor);
        kotlin.jvm.internal.l.e(interfaceC1186zC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        T t10 = (T) interfaceC1186zC;
        J0 j0F = J0.f(t10.getReturnType());
        kotlin.jvm.internal.l.f(j0F, "create(...)");
        InterfaceC1165d interfaceC1165dC = m0().a().c(j0F);
        if (interfaceC1165dC == null) {
            return null;
        }
        t10.f11457a0 = interfaceC1165dC;
        return t10;
    }

    private T(Ld.n nVar, m0 m0Var, InterfaceC1165d interfaceC1165d, Q q10, Wc.h hVar, InterfaceC1163b.a aVar, i0 i0Var) {
        super(m0Var, q10, hVar, p323ud.h.f47570j, aVar, i0Var);
        this.f11454X = nVar;
        this.f11455Y = m0Var;
        V0(p1().E0());
        this.f11456Z = nVar.d(new S(this, interfaceC1165d));
        this.f11457a0 = interfaceC1165d;
    }
}
