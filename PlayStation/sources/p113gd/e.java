package p113gd;

import Md.U;
import Td.s;
import Vc.AbstractC1181u;
import Vc.F;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1186z;
import Vc.d0;
import Vc.h0;
import Vc.i0;
import Vc.n0;
import Vc.u0;
import Wc.h;
import Yc.O;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.List;
import java.util.Map;
import p262qc.n;
import p323ud.f;

/* JADX INFO: compiled from: JavaMethodDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends O implements p113gd.a {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final InterfaceC1162a.InterfaceC0146a<u0> f35338Z = new a();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final InterfaceC1162a.InterfaceC0146a<Boolean> f35339a0 = new b();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private c f35340X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private final boolean f35341Y;

    /* JADX INFO: compiled from: JavaMethodDescriptor.java */
    static class a implements InterfaceC1162a.InterfaceC0146a<u0> {
        a() {
        }
    }

    /* JADX INFO: compiled from: JavaMethodDescriptor.java */
    static class b implements InterfaceC1162a.InterfaceC0146a<Boolean> {
        b() {
        }
    }

    /* JADX INFO: compiled from: JavaMethodDescriptor.java */
    private enum c {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final boolean f35347q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final boolean f35348u;

        c(boolean z10, boolean z11) {
            this.f35347q = z10;
            this.f35348u = z11;
        }

        private static /* synthetic */ void b(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus", "get"));
        }

        public static c d(boolean z10, boolean z11) {
            c cVar;
            if (z10) {
                cVar = z11 ? STABLE_SYNTHESIZED : STABLE_DECLARED;
            } else {
                cVar = z11 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
            }
            if (cVar == null) {
                b(0);
            }
            return cVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected e(InterfaceC1174m interfaceC1174m, h0 h0Var, h hVar, f fVar, InterfaceC1163b.a aVar, i0 i0Var, boolean z10) {
        super(interfaceC1174m, h0Var, hVar, fVar, aVar, i0Var);
        if (interfaceC1174m == null) {
            G(0);
        }
        if (hVar == null) {
            G(1);
        }
        if (fVar == null) {
            G(2);
        }
        if (aVar == null) {
            G(3);
        }
        if (i0Var == null) {
            G(4);
        }
        this.f35340X = null;
        this.f35341Y = z10;
    }

    private static /* synthetic */ void G(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 21) ? 2 : 3];
        switch (i10) {
            case 1:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 17:
                objArr[0] = "source";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[0] = "typeParameters";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 13) {
            objArr[1] = "initialize";
        } else if (i10 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static e p1(InterfaceC1174m interfaceC1174m, h hVar, f fVar, i0 i0Var, boolean z10) {
        if (interfaceC1174m == null) {
            G(5);
        }
        if (hVar == null) {
            G(6);
        }
        if (fVar == null) {
            G(7);
        }
        if (i0Var == null) {
            G(8);
        }
        return new e(interfaceC1174m, null, hVar, fVar, InterfaceC1163b.a.DECLARATION, i0Var, z10);
    }

    @Override // Yc.AbstractC1250s, Vc.InterfaceC1162a
    public boolean F() {
        return this.f35340X.f35348u;
    }

    @Override // Yc.AbstractC1250s
    public boolean Q0() {
        return this.f35340X.f35347q;
    }

    @Override // Yc.O
    public O o1(d0 d0Var, d0 d0Var2, List<d0> list, List<? extends n0> list2, List<u0> list3, U u10, F f10, AbstractC1181u abstractC1181u, Map<? extends InterfaceC1162a.InterfaceC0146a<?>, ?> map) {
        if (list == null) {
            G(9);
        }
        if (list2 == null) {
            G(10);
        }
        if (list3 == null) {
            G(11);
        }
        if (abstractC1181u == null) {
            G(12);
        }
        O oO1 = super.o1(d0Var, d0Var2, list, list2, list3, u10, f10, abstractC1181u, map);
        f1(s.f8896a.a(oO1).a());
        if (oO1 == null) {
            G(13);
        }
        return oO1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Yc.O, Yc.AbstractC1250s
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public e o1(InterfaceC1174m interfaceC1174m, InterfaceC1186z interfaceC1186z, InterfaceC1163b.a aVar, f fVar, h hVar, i0 i0Var) {
        if (interfaceC1174m == null) {
            G(14);
        }
        if (aVar == null) {
            G(15);
        }
        if (hVar == null) {
            G(16);
        }
        if (i0Var == null) {
            G(17);
        }
        h0 h0Var = (h0) interfaceC1186z;
        if (fVar == null) {
            fVar = getName();
        }
        e eVar = new e(interfaceC1174m, h0Var, hVar, fVar, aVar, i0Var, this.f35341Y);
        eVar.s1(Q0(), F());
        return eVar;
    }

    @Override // p113gd.a
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public e v0(U u10, List<U> list, U u11, n<InterfaceC1162a.InterfaceC0146a<?>, ?> nVar) {
        if (list == null) {
            G(19);
        }
        if (u11 == null) {
            G(20);
        }
        e eVar = (e) u().f(h.a(list, h(), this)).r(u11).t(u10 == null ? null : p383yd.h.i(this, u10, h.f10353d.b())).c().h().b();
        if (nVar != null) {
            eVar.U0(nVar.c(), nVar.d());
        }
        if (eVar == null) {
            G(21);
        }
        return eVar;
    }

    public void s1(boolean z10, boolean z11) {
        this.f35340X = c.d(z10, z11);
    }
}
