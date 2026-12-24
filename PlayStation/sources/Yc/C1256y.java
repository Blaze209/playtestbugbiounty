package Yc;

import Md.AbstractC0880f0;
import Md.C0907v;
import Md.C0910y;
import Md.H0;
import Md.J0;
import Md.M0;
import Md.Q0;
import Md.y0;
import Vc.AbstractC1181u;
import Vc.EnumC1167f;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1176o;
import Vc.d0;
import Vc.i0;
import Vc.n0;
import Vc.s0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p277rc.C3181o;

/* JADX INFO: renamed from: Yc.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class C1256y extends z {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final z f11602u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final J0 f11603v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private J0 f11604w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<n0> f11605x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<n0> f11606y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private y0 f11607z;

    /* JADX INFO: renamed from: Yc.y$a */
    /* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
    class a implements Function1<n0, Boolean> {
        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(n0 n0Var) {
            return Boolean.valueOf(!n0Var.l0());
        }
    }

    /* JADX INFO: renamed from: Yc.y$b */
    /* JADX INFO: compiled from: LazySubstitutingClassDescriptor.java */
    class b implements Function1<AbstractC0880f0, AbstractC0880f0> {
        b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC0880f0 invoke(AbstractC0880f0 abstractC0880f0) {
            return C1256y.this.M0(abstractC0880f0);
        }
    }

    public C1256y(z zVar, J0 j10) {
        this.f11602u = zVar;
        this.f11603v = j10;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    private static /* synthetic */ void A0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? 3 : 2];
        if (i10 == 2) {
            objArr[0] = "typeArguments";
        } else if (i10 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 8) {
            objArr[0] = "typeArguments";
        } else if (i10 == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i10) {
            case 2:
            case 3:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[1] = "getMemberScope";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i10 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i10 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 8 && i10 != 10 && i10 != 13 && i10 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    private J0 K0() {
        if (this.f11604w == null) {
            if (this.f11603v.k()) {
                this.f11604w = this.f11603v;
            } else {
                List<n0> parameters = this.f11602u.l().getParameters();
                this.f11605x = new ArrayList(parameters.size());
                this.f11604w = Md.D.b(parameters, this.f11603v.j(), this, this.f11605x);
                this.f11606y = C3181o.c0(this.f11605x, new a());
            }
        }
        return this.f11604w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC0880f0 M0(AbstractC0880f0 abstractC0880f0) {
        return (abstractC0880f0 == null || this.f11603v.k()) ? abstractC0880f0 : (AbstractC0880f0) K0().p(abstractC0880f0, Q0.INVARIANT);
    }

    @Override // Vc.InterfaceC1166e
    public boolean C() {
        return this.f11602u.C();
    }

    @Override // Vc.InterfaceC1166e
    public Fd.k D0() {
        Fd.k kVarY = Y(Cd.e.r(p383yd.i.g(this.f11602u)));
        if (kVarY == null) {
            A0(12);
        }
        return kVarY;
    }

    @Override // Vc.E
    public boolean E0() {
        return this.f11602u.E0();
    }

    @Override // Yc.z
    public Fd.k G(H0 h10, Nd.g gVar) {
        if (h10 == null) {
            A0(5);
        }
        if (gVar == null) {
            A0(6);
        }
        Fd.k kVarG = this.f11602u.G(h10, gVar);
        if (!this.f11603v.k()) {
            return new Fd.t(kVarG, K0());
        }
        if (kVarG == null) {
            A0(7);
        }
        return kVarG;
    }

    @Override // Vc.InterfaceC1166e
    public List<d0> G0() {
        List<d0> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            A0(17);
        }
        return listEmptyList;
    }

    @Override // Vc.InterfaceC1166e
    public Collection<InterfaceC1166e> I() {
        Collection<InterfaceC1166e> collectionI = this.f11602u.I();
        if (collectionI == null) {
            A0(31);
        }
        return collectionI;
    }

    @Override // Vc.InterfaceC1166e
    public boolean I0() {
        return this.f11602u.I0();
    }

    @Override // Vc.E
    public boolean J() {
        return this.f11602u.J();
    }

    @Override // Vc.InterfaceC1166e
    public d0 J0() {
        throw new UnsupportedOperationException();
    }

    @Override // Vc.InterfaceC1170i
    public boolean K() {
        return this.f11602u.K();
    }

    @Override // Vc.k0
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1166e c(J0 j10) {
        if (j10 == null) {
            A0(23);
        }
        return j10.k() ? this : new C1256y(this, J0.h(j10.j(), K0().j()));
    }

    @Override // Vc.InterfaceC1166e
    public InterfaceC1165d N() {
        return this.f11602u.N();
    }

    @Override // Vc.InterfaceC1166e
    public Fd.k O() {
        Fd.k kVarO = this.f11602u.O();
        if (kVarO == null) {
            A0(15);
        }
        return kVarO;
    }

    @Override // Vc.InterfaceC1166e
    public InterfaceC1166e Q() {
        return this.f11602u.Q();
    }

    @Override // Yc.z
    public Fd.k Y(Nd.g gVar) {
        if (gVar == null) {
            A0(13);
        }
        Fd.k kVarY = this.f11602u.Y(gVar);
        if (!this.f11603v.k()) {
            return new Fd.t(kVarY, K0());
        }
        if (kVarY == null) {
            A0(14);
        }
        return kVarY;
    }

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1175n, Vc.InterfaceC1174m
    public InterfaceC1174m b() {
        InterfaceC1174m interfaceC1174mB = this.f11602u.b();
        if (interfaceC1174mB == null) {
            A0(22);
        }
        return interfaceC1174mB;
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> interfaceC1176o, D d10) {
        return interfaceC1176o.f(this, d10);
    }

    @Override // Wc.a
    public Wc.h getAnnotations() {
        Wc.h annotations = this.f11602u.getAnnotations();
        if (annotations == null) {
            A0(19);
        }
        return annotations;
    }

    @Override // Vc.K
    public p323ud.f getName() {
        p323ud.f name = this.f11602u.getName();
        if (name == null) {
            A0(20);
        }
        return name;
    }

    @Override // Vc.InterfaceC1166e, Vc.E, Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        AbstractC1181u visibility = this.f11602u.getVisibility();
        if (visibility == null) {
            A0(27);
        }
        return visibility;
    }

    @Override // Vc.InterfaceC1166e
    public Fd.k h0(H0 h10) {
        if (h10 == null) {
            A0(10);
        }
        Fd.k kVarG = G(h10, Cd.e.r(p383yd.i.g(this)));
        if (kVarG == null) {
            A0(11);
        }
        return kVarG;
    }

    @Override // Vc.InterfaceC1166e
    public EnumC1167f i() {
        EnumC1167f enumC1167fI = this.f11602u.i();
        if (enumC1167fI == null) {
            A0(25);
        }
        return enumC1167fI;
    }

    @Override // Vc.E
    public boolean isExternal() {
        return this.f11602u.isExternal();
    }

    @Override // Vc.InterfaceC1166e
    public boolean isInline() {
        return this.f11602u.isInline();
    }

    @Override // Vc.InterfaceC1177p
    public i0 j() {
        i0 i0Var = i0.f10124a;
        if (i0Var == null) {
            A0(29);
        }
        return i0Var;
    }

    @Override // Vc.InterfaceC1169h
    public y0 l() {
        y0 y0VarL = this.f11602u.l();
        if (this.f11603v.k()) {
            if (y0VarL == null) {
                A0(0);
            }
            return y0VarL;
        }
        if (this.f11607z == null) {
            J0 j0K0 = K0();
            Collection<Md.U> collectionR = y0VarL.r();
            ArrayList arrayList = new ArrayList(collectionR.size());
            Iterator<Md.U> it = collectionR.iterator();
            while (it.hasNext()) {
                arrayList.add(j0K0.p(it.next(), Q0.INVARIANT));
            }
            this.f11607z = new C0907v(this, this.f11605x, arrayList, Ld.f.f5673e);
        }
        y0 y0Var = this.f11607z;
        if (y0Var == null) {
            A0(1);
        }
        return y0Var;
    }

    @Override // Vc.InterfaceC1166e, Vc.E
    public Vc.F m() {
        Vc.F fM = this.f11602u.m();
        if (fM == null) {
            A0(26);
        }
        return fM;
    }

    @Override // Vc.InterfaceC1166e
    public Collection<InterfaceC1165d> n() {
        Collection<InterfaceC1165d> collectionN = this.f11602u.n();
        ArrayList arrayList = new ArrayList(collectionN.size());
        for (InterfaceC1165d interfaceC1165d : collectionN) {
            arrayList.add(((InterfaceC1165d) interfaceC1165d.u().k(interfaceC1165d.K0()).m(interfaceC1165d.m()).g(interfaceC1165d.getVisibility()).d(interfaceC1165d.i()).j(false).b()).c(K0()));
        }
        return arrayList;
    }

    @Override // Vc.InterfaceC1166e
    public boolean o() {
        return this.f11602u.o();
    }

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1169h
    public AbstractC0880f0 t() {
        AbstractC0880f0 abstractC0880f0M = Md.X.m(C0910y.f6217a.a(getAnnotations(), null, null), l(), M0.g(l().getParameters()), false, D0());
        if (abstractC0880f0M == null) {
            A0(16);
        }
        return abstractC0880f0M;
    }

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1170i
    public List<n0> v() {
        K0();
        List<n0> list = this.f11606y;
        if (list == null) {
            A0(30);
        }
        return list;
    }

    @Override // Vc.InterfaceC1166e
    public boolean x() {
        return this.f11602u.x();
    }

    @Override // Vc.InterfaceC1166e
    public Fd.k y0() {
        Fd.k kVarY0 = this.f11602u.y0();
        if (kVarY0 == null) {
            A0(28);
        }
        return kVarY0;
    }

    @Override // Vc.InterfaceC1166e
    public s0<AbstractC0880f0> z0() {
        s0<AbstractC0880f0> s0VarZ0 = this.f11602u.z0();
        if (s0VarZ0 == null) {
            return null;
        }
        return s0VarZ0.b(new b());
    }

    @Override // Yc.z, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: a */
    public InterfaceC1166e K0() {
        InterfaceC1166e interfaceC1166eA = this.f11602u.K0();
        if (interfaceC1166eA == null) {
            A0(21);
        }
        return interfaceC1166eA;
    }
}
