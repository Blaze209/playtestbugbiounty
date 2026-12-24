package Yc;

import Md.AbstractC0880f0;
import Md.H0;
import Md.J0;
import Md.M0;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1176o;
import Vc.d0;
import Vc.m0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Yc.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractClassDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1233a extends z {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p323ud.f f11474u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected final Ld.i<AbstractC0880f0> f11475v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Ld.i<Fd.k> f11476w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Ld.i<d0> f11477x;

    /* JADX INFO: renamed from: Yc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    class C0165a implements Fc.a<AbstractC0880f0> {

        /* JADX INFO: renamed from: Yc.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractClassDescriptor.java */
        class C0166a implements Function1<Nd.g, AbstractC0880f0> {
            C0166a() {
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AbstractC0880f0 invoke(Nd.g gVar) {
                InterfaceC1169h interfaceC1169hF = gVar.f(AbstractC1233a.this);
                if (interfaceC1169hF == null) {
                    return AbstractC1233a.this.f11475v.invoke();
                }
                if (interfaceC1169hF instanceof m0) {
                    return Md.X.c((m0) interfaceC1169hF, M0.g(interfaceC1169hF.l().getParameters()));
                }
                return interfaceC1169hF instanceof z ? M0.u(interfaceC1169hF.l().s(gVar), ((z) interfaceC1169hF).Y(gVar), this) : interfaceC1169hF.t();
            }
        }

        C0165a() {
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC0880f0 invoke() {
            AbstractC1233a abstractC1233a = AbstractC1233a.this;
            return M0.v(abstractC1233a, abstractC1233a.D0(), new C0166a());
        }
    }

    /* JADX INFO: renamed from: Yc.a$b */
    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    class b implements Fc.a<Fd.k> {
        b() {
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Fd.k invoke() {
            return new Fd.g(AbstractC1233a.this.D0());
        }
    }

    /* JADX INFO: renamed from: Yc.a$c */
    /* JADX INFO: compiled from: AbstractClassDescriptor.java */
    class c implements Fc.a<d0> {
        c() {
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d0 invoke() {
            return new C1251t(AbstractC1233a.this);
        }
    }

    public AbstractC1233a(Ld.n nVar, p323ud.f fVar) {
        if (nVar == null) {
            A0(0);
        }
        if (fVar == null) {
            A0(1);
        }
        this.f11474u = fVar;
        this.f11475v = nVar.f(new C0165a());
        this.f11476w = nVar.f(new b());
        this.f11477x = nVar.f(new c());
    }

    private static /* synthetic */ void A0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i10 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i10 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i10 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i10 == 19) {
            objArr[1] = "substitute";
        } else if (i10 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i10) {
            case 2:
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 6 && i10 != 9 && i10 != 12 && i10 != 14 && i10 != 16 && i10 != 17 && i10 != 19 && i10 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Vc.InterfaceC1166e
    public Fd.k D0() {
        Fd.k kVarY = Y(Cd.e.r(p383yd.i.g(this)));
        if (kVarY == null) {
            A0(17);
        }
        return kVarY;
    }

    @Override // Vc.k0
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1166e c(J0 j10) {
        if (j10 == null) {
            A0(18);
        }
        return j10.k() ? this : new C1256y(this, j10);
    }

    @Override // Yc.z
    public Fd.k G(H0 h10, Nd.g gVar) {
        if (h10 == null) {
            A0(10);
        }
        if (gVar == null) {
            A0(11);
        }
        if (!h10.f()) {
            return new Fd.t(Y(gVar), J0.g(h10));
        }
        Fd.k kVarY = Y(gVar);
        if (kVarY == null) {
            A0(12);
        }
        return kVarY;
    }

    @Override // Vc.InterfaceC1166e
    public List<d0> G0() {
        List<d0> listEmptyList = Collections.emptyList();
        if (listEmptyList == null) {
            A0(6);
        }
        return listEmptyList;
    }

    @Override // Vc.InterfaceC1166e
    public d0 J0() {
        d0 d0VarInvoke = this.f11477x.invoke();
        if (d0VarInvoke == null) {
            A0(5);
        }
        return d0VarInvoke;
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> interfaceC1176o, D d10) {
        return interfaceC1176o.f(this, d10);
    }

    @Override // Vc.K
    public p323ud.f getName() {
        p323ud.f fVar = this.f11474u;
        if (fVar == null) {
            A0(2);
        }
        return fVar;
    }

    @Override // Vc.InterfaceC1166e
    public Fd.k h0(H0 h10) {
        if (h10 == null) {
            A0(15);
        }
        Fd.k kVarG = G(h10, Cd.e.r(p383yd.i.g(this)));
        if (kVarG == null) {
            A0(16);
        }
        return kVarG;
    }

    @Override // Vc.InterfaceC1166e, Vc.InterfaceC1169h
    public AbstractC0880f0 t() {
        AbstractC0880f0 abstractC0880f0Invoke = this.f11475v.invoke();
        if (abstractC0880f0Invoke == null) {
            A0(20);
        }
        return abstractC0880f0Invoke;
    }

    @Override // Vc.InterfaceC1166e
    public Fd.k y0() {
        Fd.k kVarInvoke = this.f11476w.invoke();
        if (kVarInvoke == null) {
            A0(4);
        }
        return kVarInvoke;
    }

    @Override // Yc.z, Vc.InterfaceC1174m
    public InterfaceC1166e a() {
        return this;
    }
}
