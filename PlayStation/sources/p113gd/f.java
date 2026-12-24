package p113gd;

import Ad.g;
import Fc.a;
import Ld.j;
import Md.U;
import Vc.AbstractC1181u;
import Vc.C1171j;
import Vc.F;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1174m;
import Vc.a0;
import Vc.c0;
import Vc.i0;
import Wc.h;
import Yc.K;
import Yc.L;
import Yc.M;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.List;
import p203md.k0;
import p262qc.n;
import p277rc.C3181o;

/* JADX INFO: compiled from: JavaPropertyDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends K implements a {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final boolean f35349V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final n<InterfaceC1162a.InterfaceC0146a<?>, ?> f35350W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private U f35351X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected f(InterfaceC1174m interfaceC1174m, h hVar, F f10, AbstractC1181u abstractC1181u, boolean z10, p323ud.f fVar, i0 i0Var, a0 a0Var, InterfaceC1163b.a aVar, boolean z11, n<InterfaceC1162a.InterfaceC0146a<?>, ?> nVar) {
        super(interfaceC1174m, a0Var, hVar, f10, abstractC1181u, z10, fVar, aVar, i0Var, false, false, false, false, false, false);
        if (interfaceC1174m == null) {
            G(0);
        }
        if (hVar == null) {
            G(1);
        }
        if (f10 == null) {
            G(2);
        }
        if (abstractC1181u == null) {
            G(3);
        }
        if (fVar == null) {
            G(4);
        }
        if (i0Var == null) {
            G(5);
        }
        if (aVar == null) {
            G(6);
        }
        this.f35351X = null;
        this.f35349V = z11;
        this.f35350W = nVar;
    }

    private static /* synthetic */ void G(int i10) {
        String str = i10 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 21 ? 3 : 2];
        switch (i10) {
            case 1:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[0] = "visibility";
                break;
            case 4:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[0] = "name";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 18:
                objArr[0] = "source";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 16:
                objArr[0] = "kind";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    public static f f1(InterfaceC1174m interfaceC1174m, h hVar, F f10, AbstractC1181u abstractC1181u, boolean z10, p323ud.f fVar, i0 i0Var, boolean z11) {
        if (interfaceC1174m == null) {
            G(7);
        }
        if (hVar == null) {
            G(8);
        }
        if (f10 == null) {
            G(9);
        }
        if (abstractC1181u == null) {
            G(10);
        }
        if (fVar == null) {
            G(11);
        }
        if (i0Var == null) {
            G(12);
        }
        return new f(interfaceC1174m, hVar, f10, abstractC1181u, z10, fVar, i0Var, null, InterfaceC1163b.a.DECLARATION, z11, null);
    }

    @Override // Yc.X, Vc.InterfaceC1162a
    public boolean F() {
        return false;
    }

    @Override // Yc.K, Vc.InterfaceC1162a
    public <V> V H0(InterfaceC1162a.InterfaceC0146a<V> interfaceC0146a) {
        n<InterfaceC1162a.InterfaceC0146a<?>, ?> nVar = this.f35350W;
        if (nVar == null || !nVar.c().equals(interfaceC0146a)) {
            return null;
        }
        return (V) this.f35350W.d();
    }

    @Override // Yc.K
    protected K P0(InterfaceC1174m interfaceC1174m, F f10, AbstractC1181u abstractC1181u, a0 a0Var, InterfaceC1163b.a aVar, p323ud.f fVar, i0 i0Var) {
        if (interfaceC1174m == null) {
            G(13);
        }
        if (f10 == null) {
            G(14);
        }
        if (abstractC1181u == null) {
            G(15);
        }
        if (aVar == null) {
            G(16);
        }
        if (fVar == null) {
            G(17);
        }
        if (i0Var == null) {
            G(18);
        }
        return new f(interfaceC1174m, getAnnotations(), f10, abstractC1181u, g0(), fVar, i0Var, a0Var, aVar, this.f35349V, this.f35350W);
    }

    @Override // Yc.K
    public void Z0(U u10) {
        if (u10 == null) {
            G(22);
        }
        this.f35351X = u10;
    }

    @Override // p113gd.a
    public a v0(U u10, List<U> list, U u11, n<InterfaceC1162a.InterfaceC0146a<?>, ?> nVar) {
        L l10;
        M m10;
        if (list == null) {
            G(19);
        }
        if (u11 == null) {
            G(20);
        }
        a0 a0VarK0 = K0() == this ? null : K0();
        f fVar = new f(b(), getAnnotations(), m(), getVisibility(), g0(), getName(), j(), a0VarK0, i(), this.f35349V, nVar);
        L lF = f();
        if (lF != null) {
            l10 = l;
            L l11 = new L(fVar, lF.getAnnotations(), lF.m(), lF.getVisibility(), lF.R(), lF.isExternal(), lF.isInline(), i(), a0VarK0 == null ? null : a0VarK0.f(), lF.j());
            l10.N0(lF.a0());
            l10.Q0(u11);
        } else {
            l10 = null;
        }
        c0 c0VarG = g();
        if (c0VarG != null) {
            M m11 = new M(fVar, c0VarG.getAnnotations(), c0VarG.m(), c0VarG.getVisibility(), c0VarG.R(), c0VarG.isExternal(), c0VarG.isInline(), i(), a0VarK0 == null ? null : a0VarK0.g(), c0VarG.j());
            m11.N0(m11.a0());
            m11.R0(c0VarG.h().get(0));
            m10 = m11;
        } else {
            m10 = null;
        }
        fVar.V0(l10, m10, n0(), k0());
        fVar.a1(W0());
        a<j<g<?>>> aVar = this.f11471A;
        if (aVar != null) {
            fVar.K0(this.f11473z, aVar);
        }
        fVar.x0(e());
        fVar.b1(u11, getTypeParameters(), c0(), u10 == null ? null : p383yd.h.i(this, u10, h.f10353d.b()), C3181o.l());
        return fVar;
    }

    @Override // Yc.K, Vc.v0
    public boolean y() {
        U type = getType();
        return this.f35349V && C1171j.a(type) && (!k0.i(type) || Sc.j.v0(type));
    }
}
