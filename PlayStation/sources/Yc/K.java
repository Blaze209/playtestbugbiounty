package Yc;

import Md.H0;
import Md.J0;
import Md.Q0;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.InterfaceC1162a;
import Vc.InterfaceC1163b;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1176o;
import Vc.InterfaceC1183w;
import Vc.InterfaceC1186z;
import Vc.Z;
import Vc.a0;
import Vc.b0;
import Vc.c0;
import Vc.d0;
import Vc.i0;
import Vc.n0;
import Vc.u0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PropertyDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class K extends Y implements a0 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Vc.F f11409B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private AbstractC1181u f11410C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Collection<? extends a0> f11411D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final a0 f11412E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final InterfaceC1163b.a f11413F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final boolean f11414G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final boolean f11415H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final boolean f11416I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final boolean f11417J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final boolean f11418K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final boolean f11419L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private List<d0> f11420M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private d0 f11421N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private d0 f11422O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private List<n0> f11423P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private L f11424Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private c0 f11425R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f11426S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private InterfaceC1183w f11427T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private InterfaceC1183w f11428U;

    /* JADX INFO: compiled from: PropertyDescriptorImpl.java */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InterfaceC1174m f11429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Vc.F f11430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AbstractC1181u f11431c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private InterfaceC1163b.a f11434f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private d0 f11437i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private p323ud.f f11439k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Md.U f11440l;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private a0 f11432d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f11433e = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private H0 f11435g = H0.f6061b;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f11436h = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List<n0> f11438j = null;

        public a() {
            this.f11429a = K.this.b();
            this.f11430b = K.this.m();
            this.f11431c = K.this.getVisibility();
            this.f11434f = K.this.i();
            this.f11437i = K.this.f11421N;
            this.f11439k = K.this.getName();
            this.f11440l = K.this.getType();
        }

        private static /* synthetic */ void a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case 9:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = "type";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    objArr[0] = "modality";
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    objArr[0] = "visibility";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    objArr[0] = "kind";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = "name";
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "setOwner";
            } else if (i10 == 2) {
                objArr[1] = "setOriginal";
            } else if (i10 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i10 == 5) {
                objArr[1] = "setReturnType";
            } else if (i10 == 7) {
                objArr[1] = "setModality";
            } else if (i10 == 9) {
                objArr[1] = "setVisibility";
            } else if (i10 == 11) {
                objArr[1] = "setKind";
            } else if (i10 == 19) {
                objArr[1] = "setName";
            } else if (i10 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i10 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i10 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i10 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                case 9:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    objArr[2] = "setModality";
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    objArr[2] = "setVisibility";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    objArr[2] = "setKind";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 5 && i10 != 7 && i10 != 9 && i10 != 11 && i10 != 19 && i10 != 13 && i10 != 14 && i10 != 16 && i10 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public a0 n() {
            return K.this.Q0(this);
        }

        b0 o() {
            a0 a0Var = this.f11432d;
            if (a0Var == null) {
                return null;
            }
            return a0Var.f();
        }

        c0 p() {
            a0 a0Var = this.f11432d;
            if (a0Var == null) {
                return null;
            }
            return a0Var.g();
        }

        public a q(boolean z10) {
            this.f11436h = z10;
            return this;
        }

        public a r(InterfaceC1163b.a aVar) {
            if (aVar == null) {
                a(10);
            }
            this.f11434f = aVar;
            return this;
        }

        public a s(Vc.F f10) {
            if (f10 == null) {
                a(6);
            }
            this.f11430b = f10;
            return this;
        }

        public a t(InterfaceC1163b interfaceC1163b) {
            this.f11432d = (a0) interfaceC1163b;
            return this;
        }

        public a u(InterfaceC1174m interfaceC1174m) {
            if (interfaceC1174m == null) {
                a(0);
            }
            this.f11429a = interfaceC1174m;
            return this;
        }

        public a v(H0 h10) {
            if (h10 == null) {
                a(15);
            }
            this.f11435g = h10;
            return this;
        }

        public a w(AbstractC1181u abstractC1181u) {
            if (abstractC1181u == null) {
                a(8);
            }
            this.f11431c = abstractC1181u;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected K(InterfaceC1174m interfaceC1174m, a0 a0Var, Wc.h hVar, Vc.F f10, AbstractC1181u abstractC1181u, boolean z10, p323ud.f fVar, InterfaceC1163b.a aVar, i0 i0Var, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        super(interfaceC1174m, hVar, fVar, null, z10, i0Var);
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
        if (aVar == null) {
            G(5);
        }
        if (i0Var == null) {
            G(6);
        }
        this.f11411D = null;
        this.f11420M = Collections.emptyList();
        this.f11409B = f10;
        this.f11410C = abstractC1181u;
        this.f11412E = a0Var == null ? this : a0Var;
        this.f11413F = aVar;
        this.f11414G = z11;
        this.f11415H = z12;
        this.f11416I = z13;
        this.f11417J = z14;
        this.f11418K = z15;
        this.f11419L = z16;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    private static /* synthetic */ void G(int i10) {
        String str;
        int i11;
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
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
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[0] = "name";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 35:
                objArr[0] = "kind";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case SessionFilenameInfo.uuidLength /* 36 */:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i10 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i10 == 38) {
            objArr[1] = "getOriginal";
        } else if (i10 == 39) {
            objArr[1] = "getKind";
        } else if (i10 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 42) {
            switch (i10) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 33:
            case 34:
            case 35:
            case SessionFilenameInfo.uuidLength /* 36 */:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static K O0(InterfaceC1174m interfaceC1174m, Wc.h hVar, Vc.F f10, AbstractC1181u abstractC1181u, boolean z10, p323ud.f fVar, InterfaceC1163b.a aVar, i0 i0Var, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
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
        if (aVar == null) {
            G(12);
        }
        if (i0Var == null) {
            G(13);
        }
        return new K(interfaceC1174m, null, hVar, f10, abstractC1181u, z10, fVar, aVar, i0Var, z11, z12, z13, z14, z15, z16);
    }

    private i0 S0(boolean z10, a0 a0Var) {
        i0 i0VarJ;
        if (z10) {
            if (a0Var == null) {
                a0Var = K0();
            }
            i0VarJ = a0Var.j();
        } else {
            i0VarJ = i0.f10124a;
        }
        if (i0VarJ == null) {
            G(28);
        }
        return i0VarJ;
    }

    private static InterfaceC1186z T0(J0 j10, Z z10) {
        if (j10 == null) {
            G(30);
        }
        if (z10 == null) {
            G(31);
        }
        if (z10.a0() != null) {
            return z10.a0().c(j10);
        }
        return null;
    }

    private static AbstractC1181u Y0(AbstractC1181u abstractC1181u, InterfaceC1163b.a aVar) {
        return (aVar == InterfaceC1163b.a.FAKE_OVERRIDE && C1180t.g(abstractC1181u.f())) ? C1180t.f10139h : abstractC1181u;
    }

    private static d0 d1(J0 j10, a0 a0Var, d0 d0Var) {
        Md.U uP = j10.p(d0Var.getType(), Q0.IN_VARIANCE);
        if (uP == null) {
            return null;
        }
        return new N(a0Var, new Gd.c(a0Var, uP, ((Gd.f) d0Var.getValue()).a(), d0Var.getValue()), d0Var.getAnnotations());
    }

    private static d0 e1(J0 j10, a0 a0Var, d0 d0Var) {
        Md.U uP = j10.p(d0Var.getType(), Q0.IN_VARIANCE);
        if (uP == null) {
            return null;
        }
        return new N(a0Var, new Gd.d(a0Var, uP, d0Var.getValue()), d0Var.getAnnotations());
    }

    @Override // Vc.E
    public boolean E0() {
        return this.f11417J;
    }

    @Override // Vc.InterfaceC1162a
    public <V> V H0(InterfaceC1162a.InterfaceC0146a<V> interfaceC0146a) {
        return null;
    }

    @Override // Vc.E
    public boolean J() {
        return this.f11416I;
    }

    @Override // Vc.w0
    public boolean L() {
        return this.f11419L;
    }

    @Override // Vc.InterfaceC1163b
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public a0 u0(InterfaceC1174m interfaceC1174m, Vc.F f10, AbstractC1181u abstractC1181u, InterfaceC1163b.a aVar, boolean z10) {
        a0 a0VarN = X0().u(interfaceC1174m).t(null).s(f10).w(abstractC1181u).r(aVar).q(z10).n();
        if (a0VarN == null) {
            G(42);
        }
        return a0VarN;
    }

    protected K P0(InterfaceC1174m interfaceC1174m, Vc.F f10, AbstractC1181u abstractC1181u, a0 a0Var, InterfaceC1163b.a aVar, p323ud.f fVar, i0 i0Var) {
        if (interfaceC1174m == null) {
            G(32);
        }
        if (f10 == null) {
            G(33);
        }
        if (abstractC1181u == null) {
            G(34);
        }
        if (aVar == null) {
            G(35);
        }
        if (fVar == null) {
            G(36);
        }
        if (i0Var == null) {
            G(37);
        }
        return new K(interfaceC1174m, a0Var, getAnnotations(), f10, abstractC1181u, g0(), fVar, aVar, i0Var, p0(), y(), J(), E0(), isExternal(), L());
    }

    protected a0 Q0(a aVar) {
        d0 d0Var;
        Fc.a<Ld.j<Ad.g<?>>> aVar2;
        if (aVar == null) {
            G(29);
        }
        K kP0 = P0(aVar.f11429a, aVar.f11430b, aVar.f11431c, aVar.f11432d, aVar.f11434f, aVar.f11439k, S0(aVar.f11433e, aVar.f11432d));
        List<n0> typeParameters = aVar.f11438j == null ? getTypeParameters() : aVar.f11438j;
        ArrayList arrayList = new ArrayList(typeParameters.size());
        J0 j0B = Md.D.b(typeParameters, aVar.f11435g, kP0, arrayList);
        Md.U u10 = aVar.f11440l;
        Md.U uP = j0B.p(u10, Q0.OUT_VARIANCE);
        if (uP == null) {
            return null;
        }
        Md.U uP2 = j0B.p(u10, Q0.IN_VARIANCE);
        if (uP2 != null) {
            kP0.Z0(uP2);
        }
        d0 d0Var2 = aVar.f11437i;
        if (d0Var2 != null) {
            d0 d0VarC = d0Var2.c(j0B);
            if (d0VarC == null) {
                return null;
            }
            d0Var = d0VarC;
        } else {
            d0Var = null;
        }
        d0 d0Var3 = this.f11422O;
        d0 d0VarE1 = d0Var3 != null ? e1(j0B, kP0, d0Var3) : null;
        ArrayList arrayList2 = new ArrayList();
        Iterator<d0> it = this.f11420M.iterator();
        while (it.hasNext()) {
            d0 d0VarD1 = d1(j0B, kP0, it.next());
            if (d0VarD1 != null) {
                arrayList2.add(d0VarD1);
            }
        }
        kP0.b1(uP, arrayList, d0Var, d0VarE1, arrayList2);
        L l10 = this.f11424Q == null ? null : new L(kP0, this.f11424Q.getAnnotations(), aVar.f11430b, Y0(this.f11424Q.getVisibility(), aVar.f11434f), this.f11424Q.R(), this.f11424Q.isExternal(), this.f11424Q.isInline(), aVar.f11434f, aVar.o(), i0.f10124a);
        if (l10 != null) {
            Md.U returnType = this.f11424Q.getReturnType();
            l10.N0(T0(j0B, this.f11424Q));
            l10.Q0(returnType != null ? j0B.p(returnType, Q0.OUT_VARIANCE) : null);
        }
        M m10 = this.f11425R == null ? null : new M(kP0, this.f11425R.getAnnotations(), aVar.f11430b, Y0(this.f11425R.getVisibility(), aVar.f11434f), this.f11425R.R(), this.f11425R.isExternal(), this.f11425R.isInline(), aVar.f11434f, aVar.p(), i0.f10124a);
        if (m10 != null) {
            List<u0> listP0 = AbstractC1250s.P0(m10, this.f11425R.h(), j0B, false, false, null);
            if (listP0 == null) {
                kP0.a1(true);
                listP0 = Collections.singletonList(M.P0(m10, Cd.e.m(aVar.f11429a).H(), this.f11425R.h().get(0).getAnnotations()));
            }
            if (listP0.size() != 1) {
                throw new IllegalStateException();
            }
            m10.N0(T0(j0B, this.f11425R));
            m10.R0(listP0.get(0));
        }
        InterfaceC1183w interfaceC1183w = this.f11427T;
        r rVar = interfaceC1183w == null ? null : new r(interfaceC1183w.getAnnotations(), kP0);
        InterfaceC1183w interfaceC1183w2 = this.f11428U;
        kP0.V0(l10, m10, rVar, interfaceC1183w2 != null ? new r(interfaceC1183w2.getAnnotations(), kP0) : null);
        if (aVar.f11436h) {
            Wd.l lVarC = Wd.l.c();
            Iterator<? extends a0> it2 = e().iterator();
            while (it2.hasNext()) {
                lVarC.add(it2.next().c(j0B));
            }
            kP0.x0(lVarC);
        }
        if (y() && (aVar2 = this.f11471A) != null) {
            kP0.K0(this.f11473z, aVar2);
        }
        return kP0;
    }

    @Override // Vc.a0
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public L f() {
        return this.f11424Q;
    }

    public void U0(L l10, c0 c0Var) {
        V0(l10, c0Var, null, null);
    }

    public void V0(L l10, c0 c0Var, InterfaceC1183w interfaceC1183w, InterfaceC1183w interfaceC1183w2) {
        this.f11424Q = l10;
        this.f11425R = c0Var;
        this.f11427T = interfaceC1183w;
        this.f11428U = interfaceC1183w2;
    }

    public boolean W0() {
        return this.f11426S;
    }

    public a X0() {
        return new a();
    }

    public void Z0(Md.U u10) {
        if (u10 == null) {
            G(14);
        }
    }

    public void a1(boolean z10) {
        this.f11426S = z10;
    }

    @Override // Vc.InterfaceC1174m
    public <R, D> R b0(InterfaceC1176o<R, D> interfaceC1176o, D d10) {
        return interfaceC1176o.g(this, d10);
    }

    public void b1(Md.U u10, List<? extends n0> list, d0 d0Var, d0 d0Var2, List<d0> list2) {
        if (u10 == null) {
            G(17);
        }
        if (list == null) {
            G(18);
        }
        if (list2 == null) {
            G(19);
        }
        F0(u10);
        this.f11423P = new ArrayList(list);
        this.f11422O = d0Var2;
        this.f11421N = d0Var;
        this.f11420M = list2;
    }

    @Override // Yc.X, Vc.InterfaceC1162a
    public d0 c0() {
        return this.f11421N;
    }

    public void c1(AbstractC1181u abstractC1181u) {
        if (abstractC1181u == null) {
            G(20);
        }
        this.f11410C = abstractC1181u;
    }

    @Override // Vc.InterfaceC1162a
    public Collection<? extends a0> e() {
        Collection<? extends a0> collectionEmptyList = this.f11411D;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList == null) {
            G(41);
        }
        return collectionEmptyList;
    }

    @Override // Vc.a0
    public c0 g() {
        return this.f11425R;
    }

    @Override // Yc.X, Vc.InterfaceC1162a
    public Md.U getReturnType() {
        Md.U type = getType();
        if (type == null) {
            G(23);
        }
        return type;
    }

    @Override // Yc.X, Vc.InterfaceC1162a
    public List<n0> getTypeParameters() {
        List<n0> list = this.f11423P;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        AbstractC1181u abstractC1181u = this.f11410C;
        if (abstractC1181u == null) {
            G(25);
        }
        return abstractC1181u;
    }

    @Override // Vc.InterfaceC1163b
    public InterfaceC1163b.a i() {
        InterfaceC1163b.a aVar = this.f11413F;
        if (aVar == null) {
            G(39);
        }
        return aVar;
    }

    public boolean isExternal() {
        return this.f11418K;
    }

    @Override // Yc.X, Vc.InterfaceC1162a
    public d0 j0() {
        return this.f11422O;
    }

    @Override // Vc.a0
    public InterfaceC1183w k0() {
        return this.f11428U;
    }

    @Override // Vc.E
    public Vc.F m() {
        Vc.F f10 = this.f11409B;
        if (f10 == null) {
            G(24);
        }
        return f10;
    }

    @Override // Vc.a0
    public InterfaceC1183w n0() {
        return this.f11427T;
    }

    @Override // Vc.InterfaceC1162a
    public List<d0> o0() {
        List<d0> list = this.f11420M;
        if (list == null) {
            G(22);
        }
        return list;
    }

    @Override // Vc.v0
    public boolean p0() {
        return this.f11414G;
    }

    @Override // Vc.a0
    public List<Z> w() {
        ArrayList arrayList = new ArrayList(2);
        L l10 = this.f11424Q;
        if (l10 != null) {
            arrayList.add(l10);
        }
        c0 c0Var = this.f11425R;
        if (c0Var != null) {
            arrayList.add(c0Var);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Vc.InterfaceC1163b
    public void x0(Collection<? extends InterfaceC1163b> collection) {
        if (collection == 0) {
            G(40);
        }
        this.f11411D = collection;
    }

    @Override // Vc.v0
    public boolean y() {
        return this.f11415H;
    }

    @Override // Vc.k0
    public a0 c(J0 j10) {
        if (j10 == null) {
            G(27);
        }
        return j10.k() ? this : X0().v(j10.j()).t(K0()).n();
    }

    @Override // Yc.AbstractC1246n, Yc.AbstractC1245m, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: a */
    public a0 K0() {
        a0 a0Var = this.f11412E;
        a0 a0VarK0 = a0Var == this ? this : a0Var.K0();
        if (a0VarK0 == null) {
            G(38);
        }
        return a0VarK0;
    }
}
