package Yc;

import Md.AbstractC0880f0;
import Md.AbstractC0901q;
import Md.Q0;
import Md.u0;
import Md.y0;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1176o;
import Vc.i0;
import Vc.l0;
import Vc.n0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Yc.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1240h extends AbstractC1246n implements n0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Ld.i<y0> f11492A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Ld.i<AbstractC0880f0> f11493B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Ld.n f11494C;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Q0 f11495x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f11496y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f11497z;

    /* JADX INFO: renamed from: Yc.h$a */
    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    class a implements Fc.a<y0> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Ld.n f11498q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ l0 f11499u;

        a(Ld.n nVar, l0 l0Var) {
            this.f11498q = nVar;
            this.f11499u = l0Var;
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public y0 invoke() {
            return new c(AbstractC1240h.this, this.f11498q, this.f11499u);
        }
    }

    /* JADX INFO: renamed from: Yc.h$b */
    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    class b implements Fc.a<AbstractC0880f0> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p323ud.f f11501q;

        /* JADX INFO: renamed from: Yc.h$b$a */
        /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
        class a implements Fc.a<Fd.k> {
            a() {
            }

            @Override // Fc.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Fd.k invoke() {
                return Fd.x.m("Scope for type parameter " + b.this.f11501q.d(), AbstractC1240h.this.getUpperBounds());
            }
        }

        b(p323ud.f fVar) {
            this.f11501q = fVar;
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC0880f0 invoke() {
            return Md.X.m(u0.f6192u.j(), AbstractC1240h.this.l(), Collections.emptyList(), false, new Fd.i(new a()));
        }
    }

    /* JADX INFO: renamed from: Yc.h$c */
    /* JADX INFO: compiled from: AbstractTypeParameterDescriptor.java */
    private class c extends AbstractC0901q {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final l0 f11504d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AbstractC1240h f11505e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC1240h abstractC1240h, Ld.n nVar, l0 l0Var) {
            super(nVar);
            if (nVar == null) {
                I(0);
            }
            this.f11505e = abstractC1240h;
            this.f11504d = l0Var;
        }

        private static /* synthetic */ void I(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    objArr[0] = "type";
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    objArr[0] = "supertypes";
                    break;
                case 9:
                    objArr[0] = "classifier";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i10 == 2) {
                objArr[1] = "getParameters";
            } else if (i10 == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i10 == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i10 == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i10 != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    objArr[2] = "processSupertypesWithoutCycles";
                    break;
                case 9:
                    objArr[2] = "isSameClassifier";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 8) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // Md.AbstractC0901q
        protected void A(Md.U u10) {
            if (u10 == null) {
                I(6);
            }
            this.f11505e.K0(u10);
        }

        @Override // Md.AbstractC0908w
        protected boolean e(InterfaceC1169h interfaceC1169h) {
            if (interfaceC1169h == null) {
                I(9);
            }
            return (interfaceC1169h instanceof n0) && p383yd.g.f50075a.m(this.f11505e, (n0) interfaceC1169h, true);
        }

        @Override // Md.y0
        public List<n0> getParameters() {
            List<n0> listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                I(2);
            }
            return listEmptyList;
        }

        @Override // Md.AbstractC0901q
        protected Collection<Md.U> n() {
            List<Md.U> listL0 = this.f11505e.L0();
            if (listL0 == null) {
                I(1);
            }
            return listL0;
        }

        @Override // Md.AbstractC0901q
        protected Md.U o() {
            return Od.l.d(Od.k.f6762N, new String[0]);
        }

        @Override // Md.y0
        public Sc.j q() {
            Sc.j jVarM = Cd.e.m(this.f11505e);
            if (jVarM == null) {
                I(4);
            }
            return jVarM;
        }

        @Override // Md.AbstractC0908w, Md.y0
        public InterfaceC1169h t() {
            AbstractC1240h abstractC1240h = this.f11505e;
            if (abstractC1240h == null) {
                I(3);
            }
            return abstractC1240h;
        }

        public String toString() {
            return this.f11505e.getName().toString();
        }

        @Override // Md.y0
        public boolean u() {
            return true;
        }

        @Override // Md.AbstractC0901q
        protected l0 w() {
            l0 l0Var = this.f11504d;
            if (l0Var == null) {
                I(5);
            }
            return l0Var;
        }

        @Override // Md.AbstractC0901q
        protected List<Md.U> y(List<Md.U> list) {
            if (list == null) {
                I(7);
            }
            List<Md.U> listF0 = this.f11505e.F0(list);
            if (listF0 == null) {
                I(8);
            }
            return listF0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC1240h(Ld.n nVar, InterfaceC1174m interfaceC1174m, Wc.h hVar, p323ud.f fVar, Q0 q10, boolean z10, int i10, i0 i0Var, l0 l0Var) {
        super(interfaceC1174m, hVar, fVar, i0Var);
        if (nVar == null) {
            G(0);
        }
        if (interfaceC1174m == null) {
            G(1);
        }
        if (hVar == null) {
            G(2);
        }
        if (fVar == null) {
            G(3);
        }
        if (q10 == null) {
            G(4);
        }
        if (i0Var == null) {
            G(5);
        }
        if (l0Var == null) {
            G(6);
        }
        this.f11495x = q10;
        this.f11496y = z10;
        this.f11497z = i10;
        this.f11492A = nVar.f(new a(nVar, l0Var));
        this.f11493B = nVar.f(new b(fVar));
        this.f11494C = nVar;
    }

    private static /* synthetic */ void G(int i10) {
        String str;
        int i11;
        switch (i10) {
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 14:
                i11 = 2;
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[0] = "source";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[0] = "supertypeLoopChecker";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[1] = "getVariance";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[1] = "getDefaultType";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[1] = "getOriginal";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i10) {
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 14:
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // Vc.n0
    public boolean E() {
        return this.f11496y;
    }

    protected List<Md.U> F0(List<Md.U> list) {
        if (list == null) {
            G(12);
        }
        if (list == null) {
            G(13);
        }
        return list;
    }

    protected abstract void K0(Md.U u10);

    protected abstract List<Md.U> L0();

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> interfaceC1176o, D d10) {
        return interfaceC1176o.k(this, d10);
    }

    @Override // Vc.n0
    public Ld.n e0() {
        Ld.n nVar = this.f11494C;
        if (nVar == null) {
            G(14);
        }
        return nVar;
    }

    @Override // Vc.n0
    public int getIndex() {
        return this.f11497z;
    }

    @Override // Vc.n0
    public List<Md.U> getUpperBounds() {
        List<Md.U> listR = ((c) l()).r();
        if (listR == null) {
            G(8);
        }
        return listR;
    }

    @Override // Vc.n0, Vc.InterfaceC1169h
    public final y0 l() {
        y0 y0VarInvoke = this.f11492A.invoke();
        if (y0VarInvoke == null) {
            G(9);
        }
        return y0VarInvoke;
    }

    @Override // Vc.n0
    public boolean l0() {
        return false;
    }

    @Override // Vc.n0
    public Q0 p() {
        Q0 q10 = this.f11495x;
        if (q10 == null) {
            G(7);
        }
        return q10;
    }

    @Override // Vc.InterfaceC1169h
    public AbstractC0880f0 t() {
        AbstractC0880f0 abstractC0880f0Invoke = this.f11493B.invoke();
        if (abstractC0880f0Invoke == null) {
            G(10);
        }
        return abstractC0880f0Invoke;
    }

    @Override // Yc.AbstractC1246n, Yc.AbstractC1245m, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public n0 K0() {
        n0 n0Var = (n0) super.K0();
        if (n0Var == null) {
            G(11);
        }
        return n0Var;
    }
}
