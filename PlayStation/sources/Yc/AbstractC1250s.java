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
import Vc.InterfaceC1186z;
import Vc.d0;
import Vc.i0;
import Vc.n0;
import Vc.u0;
import Vc.v0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p277rc.C3181o;

/* JADX INFO: renamed from: Yc.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunctionDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1250s extends AbstractC1246n implements InterfaceC1186z {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private List<d0> f11538A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private d0 f11539B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private d0 f11540C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Vc.F f11541D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private AbstractC1181u f11542E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f11543F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f11544G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f11545H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f11546I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f11547J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f11548K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f11549L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f11550M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f11551N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f11552O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f11553P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f11554Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private Collection<? extends InterfaceC1186z> f11555R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private volatile Fc.a<Collection<InterfaceC1186z>> f11556S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final InterfaceC1186z f11557T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final InterfaceC1163b.a f11558U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private InterfaceC1186z f11559V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    protected Map<InterfaceC1162a.InterfaceC0146a<?>, Object> f11560W;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<n0> f11561x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<u0> f11562y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Md.U f11563z;

    /* JADX INFO: renamed from: Yc.s$a */
    /* JADX INFO: compiled from: FunctionDescriptorImpl.java */
    class a implements Fc.a<Collection<InterfaceC1186z>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ J0 f11564q;

        a(J0 j10) {
            this.f11564q = j10;
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<InterfaceC1186z> invoke() {
            Wd.k kVar = new Wd.k();
            Iterator<? extends InterfaceC1186z> it = AbstractC1250s.this.e().iterator();
            while (it.hasNext()) {
                kVar.add(it.next().c(this.f11564q));
            }
            return kVar;
        }
    }

    /* JADX INFO: renamed from: Yc.s$b */
    /* JADX INFO: compiled from: FunctionDescriptorImpl.java */
    static class b implements Fc.a<List<v0>> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ List f11566q;

        b(List list) {
            this.f11566q = list;
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<v0> invoke() {
            return this.f11566q;
        }
    }

    /* JADX INFO: renamed from: Yc.s$c */
    /* JADX INFO: compiled from: FunctionDescriptorImpl.java */
    public class c implements InterfaceC1186z.a<InterfaceC1186z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected H0 f11567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected InterfaceC1174m f11568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected Vc.F f11569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected AbstractC1181u f11570d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected InterfaceC1186z f11571e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected InterfaceC1163b.a f11572f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected List<u0> f11573g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected List<d0> f11574h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected d0 f11575i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        protected d0 f11576j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        protected Md.U f11577k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        protected p323ud.f f11578l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        protected boolean f11579m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        protected boolean f11580n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        protected boolean f11581o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        protected boolean f11582p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f11583q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List<n0> f11584r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Wc.h f11585s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f11586t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Map<InterfaceC1162a.InterfaceC0146a<?>, Object> f11587u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private Boolean f11588v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        protected boolean f11589w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ AbstractC1250s f11590x;

        public c(AbstractC1250s abstractC1250s, H0 h10, InterfaceC1174m interfaceC1174m, Vc.F f10, AbstractC1181u abstractC1181u, InterfaceC1163b.a aVar, List<u0> list, List<d0> list2, d0 d0Var, Md.U u10, p323ud.f fVar) {
            if (h10 == null) {
                a(0);
            }
            if (interfaceC1174m == null) {
                a(1);
            }
            if (f10 == null) {
                a(2);
            }
            if (abstractC1181u == null) {
                a(3);
            }
            if (aVar == null) {
                a(4);
            }
            if (list == null) {
                a(5);
            }
            if (list2 == null) {
                a(6);
            }
            if (u10 == null) {
                a(7);
            }
            this.f11590x = abstractC1250s;
            this.f11571e = null;
            this.f11576j = abstractC1250s.f11540C;
            this.f11579m = true;
            this.f11580n = false;
            this.f11581o = false;
            this.f11582p = false;
            this.f11583q = abstractC1250s.w0();
            this.f11584r = null;
            this.f11585s = null;
            this.f11586t = abstractC1250s.C0();
            this.f11587u = new LinkedHashMap();
            this.f11588v = null;
            this.f11589w = false;
            this.f11567a = h10;
            this.f11568b = interfaceC1174m;
            this.f11569c = f10;
            this.f11570d = abstractC1181u;
            this.f11572f = aVar;
            this.f11573g = list;
            this.f11574h = list2;
            this.f11575i = d0Var;
            this.f11577k = u10;
            this.f11578l = fVar;
        }

        private static /* synthetic */ void a(int i10) {
            String str;
            int i11;
            switch (i10) {
                case 9:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                case 33:
                case 34:
                case SessionFilenameInfo.uuidLength /* 36 */:
                case 38:
                case 40:
                case 41:
                case 42:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i10) {
                case 9:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                case 33:
                case 34:
                case SessionFilenameInfo.uuidLength /* 36 */:
                case 38:
                case 40:
                case 41:
                case 42:
                    i11 = 2;
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    i11 = 3;
                    break;
            }
            Object[] objArr = new Object[i11];
            switch (i10) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 14:
                    objArr[0] = "kind";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                    objArr[0] = "newContextReceiverParameters";
                    break;
                case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                    objArr[0] = "newReturnType";
                    break;
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    objArr[0] = "owner";
                    break;
                case 9:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                case 33:
                case 34:
                case SessionFilenameInfo.uuidLength /* 36 */:
                case 38:
                case 40:
                case 41:
                case 42:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    objArr[0] = "modality";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    objArr[0] = "visibility";
                    break;
                case 17:
                    objArr[0] = "name";
                    break;
                case 19:
                case 21:
                    objArr[0] = "parameters";
                    break;
                case 23:
                    objArr[0] = "type";
                    break;
                case 25:
                    objArr[0] = "contextReceiverParameters";
                    break;
                case 35:
                    objArr[0] = "additionalAnnotations";
                    break;
                case 37:
                default:
                    objArr[0] = "substitution";
                    break;
                case 39:
                    objArr[0] = "userDataKey";
                    break;
            }
            switch (i10) {
                case 9:
                    objArr[1] = "setOwner";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                    objArr[1] = "setModality";
                    break;
                case 13:
                    objArr[1] = "setVisibility";
                    break;
                case 15:
                    objArr[1] = "setKind";
                    break;
                case 16:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 18:
                    objArr[1] = "setName";
                    break;
                case 20:
                    objArr[1] = "setValueParameters";
                    break;
                case 22:
                    objArr[1] = "setTypeParameters";
                    break;
                case 24:
                    objArr[1] = "setReturnType";
                    break;
                case 26:
                    objArr[1] = "setContextReceiverParameters";
                    break;
                case 27:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case 28:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case 29:
                    objArr[1] = "setOriginal";
                    break;
                case 30:
                    objArr[1] = "setSignatureChange";
                    break;
                case 31:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case 33:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case 34:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case SessionFilenameInfo.uuidLength /* 36 */:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case 38:
                    objArr[1] = "setSubstitution";
                    break;
                case 40:
                    objArr[1] = "putUserData";
                    break;
                case 41:
                    objArr[1] = "getSubstitution";
                    break;
                case 42:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
            }
            switch (i10) {
                case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                    objArr[2] = "setOwner";
                    break;
                case 9:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                case 33:
                case 34:
                case SessionFilenameInfo.uuidLength /* 36 */:
                case 38:
                case 40:
                case 41:
                case 42:
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                    objArr[2] = "setModality";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    objArr[2] = "setVisibility";
                    break;
                case 14:
                    objArr[2] = "setKind";
                    break;
                case 17:
                    objArr[2] = "setName";
                    break;
                case 19:
                    objArr[2] = "setValueParameters";
                    break;
                case 21:
                    objArr[2] = "setTypeParameters";
                    break;
                case 23:
                    objArr[2] = "setReturnType";
                    break;
                case 25:
                    objArr[2] = "setContextReceiverParameters";
                    break;
                case 35:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case 37:
                    objArr[2] = "setSubstitution";
                    break;
                case 39:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            switch (i10) {
                case 9:
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                case 33:
                case 34:
                case SessionFilenameInfo.uuidLength /* 36 */:
                case 38:
                case 40:
                case 41:
                case 42:
                    throw new IllegalStateException(str2);
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 14:
                case 17:
                case 19:
                case 21:
                case 23:
                case 25:
                case 35:
                case 37:
                case 39:
                default:
                    throw new IllegalArgumentException(str2);
            }
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public c l(Wc.h hVar) {
            if (hVar == null) {
                a(35);
            }
            this.f11585s = hVar;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public c j(boolean z10) {
            this.f11579m = z10;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public c q(d0 d0Var) {
            this.f11576j = d0Var;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public c c() {
            this.f11582p = true;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public c t(d0 d0Var) {
            this.f11575i = d0Var;
            return this;
        }

        public c H(boolean z10) {
            this.f11588v = Boolean.valueOf(z10);
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public c i() {
            this.f11586t = true;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public c s() {
            this.f11583q = true;
            return this;
        }

        public c K(boolean z10) {
            this.f11589w = z10;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public c d(InterfaceC1163b.a aVar) {
            if (aVar == null) {
                a(14);
            }
            this.f11572f = aVar;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public c m(Vc.F f10) {
            if (f10 == null) {
                a(10);
            }
            this.f11569c = f10;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public c p(p323ud.f fVar) {
            if (fVar == null) {
                a(17);
            }
            this.f11578l = fVar;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public c k(InterfaceC1163b interfaceC1163b) {
            this.f11571e = (InterfaceC1186z) interfaceC1163b;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public c e(InterfaceC1174m interfaceC1174m) {
            if (interfaceC1174m == null) {
                a(8);
            }
            this.f11568b = interfaceC1174m;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public c h() {
            this.f11581o = true;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public c r(Md.U u10) {
            if (u10 == null) {
                a(23);
            }
            this.f11577k = u10;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public c v() {
            this.f11580n = true;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public c u(H0 h10) {
            if (h10 == null) {
                a(37);
            }
            this.f11567a = h10;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public c o(List<n0> list) {
            if (list == null) {
                a(21);
            }
            this.f11584r = list;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public c f(List<u0> list) {
            if (list == null) {
                a(19);
            }
            this.f11573g = list;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public c g(AbstractC1181u abstractC1181u) {
            if (abstractC1181u == null) {
                a(12);
            }
            this.f11570d = abstractC1181u;
            return this;
        }

        @Override // Vc.InterfaceC1186z.a
        public InterfaceC1186z b() {
            return this.f11590x.M0(this);
        }

        @Override // Vc.InterfaceC1186z.a
        public <V> InterfaceC1186z.a<InterfaceC1186z> n(InterfaceC1162a.InterfaceC0146a<V> interfaceC0146a, V v10) {
            if (interfaceC0146a == null) {
                a(39);
            }
            this.f11587u.put(interfaceC0146a, v10);
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC1250s(InterfaceC1174m interfaceC1174m, InterfaceC1186z interfaceC1186z, Wc.h hVar, p323ud.f fVar, InterfaceC1163b.a aVar, i0 i0Var) {
        super(interfaceC1174m, hVar, fVar, i0Var);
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
        this.f11542E = C1180t.f10140i;
        this.f11543F = false;
        this.f11544G = false;
        this.f11545H = false;
        this.f11546I = false;
        this.f11547J = false;
        this.f11548K = false;
        this.f11549L = false;
        this.f11550M = false;
        this.f11551N = false;
        this.f11552O = false;
        this.f11553P = true;
        this.f11554Q = false;
        this.f11555R = null;
        this.f11556S = null;
        this.f11559V = null;
        this.f11560W = null;
        this.f11557T = interfaceC1186z == null ? this : interfaceC1186z;
        this.f11558U = aVar;
    }

    private static /* synthetic */ void G(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i11 = 2;
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[0] = "contextReceiverParameters";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[0] = "typeParameters";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "initialize";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i10) {
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[2] = "setVisibility";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[2] = "setReturnType";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    private i0 N0(boolean z10, InterfaceC1186z interfaceC1186z) {
        i0 i0VarJ;
        if (z10) {
            if (interfaceC1186z == null) {
                interfaceC1186z = K0();
            }
            i0VarJ = interfaceC1186z.j();
        } else {
            i0VarJ = i0.f10124a;
        }
        if (i0VarJ == null) {
            G(27);
        }
        return i0VarJ;
    }

    public static List<u0> O0(InterfaceC1186z interfaceC1186z, List<u0> list, J0 j10) {
        if (list == null) {
            G(28);
        }
        if (j10 == null) {
            G(29);
        }
        return P0(interfaceC1186z, list, j10, false, false, null);
    }

    public static List<u0> P0(InterfaceC1186z interfaceC1186z, List<u0> list, J0 j10, boolean z10, boolean z11, boolean[] zArr) {
        if (list == null) {
            G(30);
        }
        if (j10 == null) {
            G(31);
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (u0 u0Var : list) {
            Md.U type = u0Var.getType();
            Q0 q10 = Q0.IN_VARIANCE;
            Md.U uP = j10.p(type, q10);
            Md.U uI0 = u0Var.i0();
            Md.U uP2 = uI0 == null ? null : j10.p(uI0, q10);
            if (uP == null) {
                return null;
            }
            if ((uP != u0Var.getType() || uI0 != uP2) && zArr != null) {
                zArr[0] = true;
            }
            arrayList.add(V.K0(interfaceC1186z, z10 ? null : u0Var, u0Var.getIndex(), u0Var.getAnnotations(), u0Var.getName(), uP, u0Var.s0(), u0Var.X(), u0Var.U(), uP2, z11 ? u0Var.j() : i0.f10124a, u0Var instanceof V.b ? new b(((V.b) u0Var).P0()) : null));
        }
        return arrayList;
    }

    private void T0() {
        Fc.a<Collection<InterfaceC1186z>> aVar = this.f11556S;
        if (aVar != null) {
            this.f11555R = aVar.invoke();
            this.f11556S = null;
        }
    }

    private void a1(boolean z10) {
        this.f11551N = z10;
    }

    private void b1(boolean z10) {
        this.f11550M = z10;
    }

    private void d1(InterfaceC1186z interfaceC1186z) {
        this.f11559V = interfaceC1186z;
    }

    @Override // Vc.InterfaceC1186z
    public boolean C0() {
        return this.f11551N;
    }

    @Override // Vc.E
    public boolean E0() {
        return this.f11549L;
    }

    @Override // Vc.InterfaceC1162a
    public boolean F() {
        return this.f11554Q;
    }

    public <V> V H0(InterfaceC1162a.InterfaceC0146a<V> interfaceC0146a) {
        Map<InterfaceC1162a.InterfaceC0146a<?>, Object> map = this.f11560W;
        if (map == null) {
            return null;
        }
        return (V) map.get(interfaceC0146a);
    }

    @Override // Vc.E
    public boolean J() {
        return this.f11548K;
    }

    @Override // Vc.InterfaceC1163b
    /* JADX INFO: renamed from: K0 */
    public InterfaceC1186z u0(InterfaceC1174m interfaceC1174m, Vc.F f10, AbstractC1181u abstractC1181u, InterfaceC1163b.a aVar, boolean z10) {
        InterfaceC1186z interfaceC1186zB = u().e(interfaceC1174m).m(f10).g(abstractC1181u).d(aVar).j(z10).b();
        if (interfaceC1186zB == null) {
            G(26);
        }
        return interfaceC1186zB;
    }

    /* JADX INFO: renamed from: L0 */
    protected abstract AbstractC1250s o1(InterfaceC1174m interfaceC1174m, InterfaceC1186z interfaceC1186z, InterfaceC1163b.a aVar, p323ud.f fVar, Wc.h hVar, i0 i0Var);

    public boolean M() {
        return this.f11547J;
    }

    protected InterfaceC1186z M0(c cVar) {
        N n10;
        d0 d0Var;
        Md.U uP;
        if (cVar == null) {
            G(25);
        }
        boolean[] zArr = new boolean[1];
        Wc.h hVarA = cVar.f11585s != null ? Wc.j.a(getAnnotations(), cVar.f11585s) : getAnnotations();
        InterfaceC1174m interfaceC1174m = cVar.f11568b;
        InterfaceC1186z interfaceC1186z = cVar.f11571e;
        AbstractC1250s abstractC1250sL0 = o1(interfaceC1174m, interfaceC1186z, cVar.f11572f, cVar.f11578l, hVarA, N0(cVar.f11581o, interfaceC1186z));
        List<n0> typeParameters = cVar.f11584r == null ? getTypeParameters() : cVar.f11584r;
        zArr[0] = zArr[0] | (!typeParameters.isEmpty());
        ArrayList arrayList = new ArrayList(typeParameters.size());
        J0 j0C = Md.D.c(typeParameters, cVar.f11567a, abstractC1250sL0, arrayList, zArr);
        if (j0C == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!cVar.f11574h.isEmpty()) {
            int i10 = 0;
            for (d0 d0Var2 : cVar.f11574h) {
                Md.U uP2 = j0C.p(d0Var2.getType(), Q0.IN_VARIANCE);
                if (uP2 == null) {
                    return null;
                }
                int i11 = i10 + 1;
                arrayList2.add(p383yd.h.b(abstractC1250sL0, uP2, ((Gd.f) d0Var2.getValue()).a(), d0Var2.getAnnotations(), i10));
                zArr[0] = zArr[0] | (uP2 != d0Var2.getType());
                i10 = i11;
            }
        }
        d0 d0Var3 = cVar.f11575i;
        if (d0Var3 != null) {
            Md.U uP3 = j0C.p(d0Var3.getType(), Q0.IN_VARIANCE);
            if (uP3 == null) {
                return null;
            }
            N n11 = new N(abstractC1250sL0, new Gd.d(abstractC1250sL0, uP3, cVar.f11575i.getValue()), cVar.f11575i.getAnnotations());
            zArr[0] = (uP3 != cVar.f11575i.getType()) | zArr[0];
            n10 = n11;
        } else {
            n10 = null;
        }
        d0 d0Var4 = cVar.f11576j;
        if (d0Var4 != null) {
            d0 d0VarC = d0Var4.c(j0C);
            if (d0VarC == null) {
                return null;
            }
            zArr[0] = zArr[0] | (d0VarC != cVar.f11576j);
            d0Var = d0VarC;
        } else {
            d0Var = null;
        }
        List<u0> listP0 = P0(abstractC1250sL0, cVar.f11573g, j0C, cVar.f11582p, cVar.f11581o, zArr);
        if (listP0 == null || (uP = j0C.p(cVar.f11577k, Q0.OUT_VARIANCE)) == null) {
            return null;
        }
        boolean z10 = zArr[0] | (uP != cVar.f11577k);
        zArr[0] = z10;
        if (!z10 && cVar.f11589w) {
            return this;
        }
        abstractC1250sL0.R0(n10, d0Var, arrayList2, arrayList, listP0, uP, cVar.f11569c, cVar.f11570d);
        abstractC1250sL0.f1(this.f11543F);
        abstractC1250sL0.c1(this.f11544G);
        abstractC1250sL0.X0(this.f11545H);
        abstractC1250sL0.e1(this.f11546I);
        abstractC1250sL0.i1(this.f11547J);
        abstractC1250sL0.h1(this.f11552O);
        abstractC1250sL0.W0(this.f11548K);
        abstractC1250sL0.V0(this.f11549L);
        abstractC1250sL0.Y0(this.f11553P);
        abstractC1250sL0.b1(cVar.f11583q);
        abstractC1250sL0.a1(cVar.f11586t);
        abstractC1250sL0.Z0(cVar.f11588v != null ? cVar.f11588v.booleanValue() : this.f11554Q);
        if (!cVar.f11587u.isEmpty() || this.f11560W != null) {
            Map<InterfaceC1162a.InterfaceC0146a<?>, Object> map = cVar.f11587u;
            Map<InterfaceC1162a.InterfaceC0146a<?>, Object> map2 = this.f11560W;
            if (map2 != null) {
                for (Map.Entry<InterfaceC1162a.InterfaceC0146a<?>, Object> entry : map2.entrySet()) {
                    if (!map.containsKey(entry.getKey())) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map.size() == 1) {
                abstractC1250sL0.f11560W = Collections.singletonMap(map.keySet().iterator().next(), map.values().iterator().next());
            } else {
                abstractC1250sL0.f11560W = map;
            }
        }
        if (cVar.f11580n || a0() != null) {
            abstractC1250sL0.d1((a0() != null ? a0() : this).c(j0C));
        }
        if (cVar.f11579m && !K0().e().isEmpty()) {
            if (cVar.f11567a.f()) {
                Fc.a<Collection<InterfaceC1186z>> aVar = this.f11556S;
                if (aVar != null) {
                    abstractC1250sL0.f11556S = aVar;
                } else {
                    abstractC1250sL0.x0(e());
                }
            } else {
                abstractC1250sL0.f11556S = new a(j0C);
            }
        }
        return abstractC1250sL0;
    }

    public boolean Q0() {
        return this.f11553P;
    }

    public AbstractC1250s R0(d0 d0Var, d0 d0Var2, List<d0> list, List<? extends n0> list2, List<u0> list3, Md.U u10, Vc.F f10, AbstractC1181u abstractC1181u) {
        if (list == null) {
            G(5);
        }
        if (list2 == null) {
            G(6);
        }
        if (list3 == null) {
            G(7);
        }
        if (abstractC1181u == null) {
            G(8);
        }
        this.f11561x = C3181o.P0(list2);
        this.f11562y = C3181o.P0(list3);
        this.f11563z = u10;
        this.f11541D = f10;
        this.f11542E = abstractC1181u;
        this.f11539B = d0Var;
        this.f11540C = d0Var2;
        this.f11538A = list;
        for (int i10 = 0; i10 < list2.size(); i10++) {
            n0 n0Var = list2.get(i10);
            if (n0Var.getIndex() != i10) {
                throw new IllegalStateException(n0Var + " index is " + n0Var.getIndex() + " but position is " + i10);
            }
        }
        for (int i11 = 0; i11 < list3.size(); i11++) {
            u0 u0Var = list3.get(i11);
            if (u0Var.getIndex() != i11) {
                throw new IllegalStateException(u0Var + "index is " + u0Var.getIndex() + " but position is " + i11);
            }
        }
        return this;
    }

    protected c S0(J0 j10) {
        if (j10 == null) {
            G(24);
        }
        return new c(this, j10.j(), b(), m(), getVisibility(), i(), h(), o0(), j0(), getReturnType(), null);
    }

    public <V> void U0(InterfaceC1162a.InterfaceC0146a<V> interfaceC0146a, Object obj) {
        if (this.f11560W == null) {
            this.f11560W = new LinkedHashMap();
        }
        this.f11560W.put(interfaceC0146a, obj);
    }

    public void V0(boolean z10) {
        this.f11549L = z10;
    }

    public void W0(boolean z10) {
        this.f11548K = z10;
    }

    public void X0(boolean z10) {
        this.f11545H = z10;
    }

    public void Y0(boolean z10) {
        this.f11553P = z10;
    }

    public void Z0(boolean z10) {
        this.f11554Q = z10;
    }

    @Override // Vc.InterfaceC1186z
    public InterfaceC1186z a0() {
        return this.f11559V;
    }

    public <R, D> R b0(InterfaceC1176o<R, D> interfaceC1176o, D d10) {
        return interfaceC1176o.e(this, d10);
    }

    @Override // Vc.InterfaceC1162a
    public d0 c0() {
        return this.f11540C;
    }

    public void c1(boolean z10) {
        this.f11544G = z10;
    }

    public Collection<? extends InterfaceC1186z> e() {
        T0();
        Collection<? extends InterfaceC1186z> collectionEmptyList = this.f11555R;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList == null) {
            G(14);
        }
        return collectionEmptyList;
    }

    public void e1(boolean z10) {
        this.f11546I = z10;
    }

    public void f1(boolean z10) {
        this.f11543F = z10;
    }

    public void g1(Md.U u10) {
        if (u10 == null) {
            G(11);
        }
        this.f11563z = u10;
    }

    public Md.U getReturnType() {
        return this.f11563z;
    }

    @Override // Vc.InterfaceC1162a
    public List<n0> getTypeParameters() {
        List<n0> list = this.f11561x;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // Vc.InterfaceC1178q
    public AbstractC1181u getVisibility() {
        AbstractC1181u abstractC1181u = this.f11542E;
        if (abstractC1181u == null) {
            G(16);
        }
        return abstractC1181u;
    }

    @Override // Vc.InterfaceC1162a
    public List<u0> h() {
        List<u0> list = this.f11562y;
        if (list == null) {
            G(19);
        }
        return list;
    }

    public void h1(boolean z10) {
        this.f11552O = z10;
    }

    @Override // Vc.InterfaceC1163b
    public InterfaceC1163b.a i() {
        InterfaceC1163b.a aVar = this.f11558U;
        if (aVar == null) {
            G(21);
        }
        return aVar;
    }

    public void i1(boolean z10) {
        this.f11547J = z10;
    }

    public boolean isExternal() {
        return this.f11545H;
    }

    @Override // Vc.InterfaceC1186z
    public boolean isInfix() {
        if (this.f11544G) {
            return true;
        }
        Iterator<? extends InterfaceC1186z> it = K0().e().iterator();
        while (it.hasNext()) {
            if (it.next().isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.f11546I;
    }

    @Override // Vc.InterfaceC1186z
    public boolean isOperator() {
        if (this.f11543F) {
            return true;
        }
        Iterator<? extends InterfaceC1186z> it = K0().e().iterator();
        while (it.hasNext()) {
            if (it.next().isOperator()) {
                return true;
            }
        }
        return false;
    }

    public boolean isSuspend() {
        return this.f11552O;
    }

    @Override // Vc.InterfaceC1162a
    public d0 j0() {
        return this.f11539B;
    }

    public void j1(AbstractC1181u abstractC1181u) {
        if (abstractC1181u == null) {
            G(10);
        }
        this.f11542E = abstractC1181u;
    }

    @Override // Vc.E
    public Vc.F m() {
        Vc.F f10 = this.f11541D;
        if (f10 == null) {
            G(15);
        }
        return f10;
    }

    @Override // Vc.InterfaceC1162a
    public List<d0> o0() {
        List<d0> list = this.f11538A;
        if (list == null) {
            G(13);
        }
        return list;
    }

    public InterfaceC1186z.a<? extends InterfaceC1186z> u() {
        c cVarS0 = S0(J0.f6066b);
        if (cVarS0 == null) {
            G(23);
        }
        return cVarS0;
    }

    @Override // Vc.InterfaceC1186z
    public boolean w0() {
        return this.f11550M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void x0(Collection<? extends InterfaceC1163b> collection) {
        if (collection == 0) {
            G(17);
        }
        this.f11555R = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1186z) it.next()).C0()) {
                this.f11551N = true;
                return;
            }
        }
    }

    @Override // Vc.InterfaceC1186z, Vc.k0
    public InterfaceC1186z c(J0 j10) {
        if (j10 == null) {
            G(22);
        }
        return j10.k() ? this : S0(j10).k(K0()).h().K(true).b();
    }

    @Override // Yc.AbstractC1246n, Yc.AbstractC1245m, Vc.InterfaceC1174m
    /* JADX INFO: renamed from: a */
    public InterfaceC1186z K0() {
        InterfaceC1186z interfaceC1186z = this.f11557T;
        InterfaceC1186z interfaceC1186zA = interfaceC1186z == this ? this : interfaceC1186z.K0();
        if (interfaceC1186zA == null) {
            G(20);
        }
        return interfaceC1186zA;
    }
}
