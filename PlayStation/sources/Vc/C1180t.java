package Vc;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;

/* JADX INFO: renamed from: Vc.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DescriptorVisibilities.java */
/* JADX INFO: loaded from: classes3.dex */
public class C1180t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC1181u f10132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC1181u f10133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AbstractC1181u f10134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AbstractC1181u f10135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AbstractC1181u f10136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AbstractC1181u f10137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AbstractC1181u f10138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AbstractC1181u f10139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AbstractC1181u f10140i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Set<AbstractC1181u> f10141j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map<AbstractC1181u, Integer> f10142k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AbstractC1181u f10143l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Gd.g f10144m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Gd.g f10145n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Deprecated
    public static final Gd.g f10146o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Td.l f10147p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Map<y0, AbstractC1181u> f10148q;

    /* JADX INFO: renamed from: Vc.t$a */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class a implements Gd.g {
        a() {
        }

        @Override // Gd.g
        public Md.U getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: Vc.t$b */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class b implements Gd.g {
        b() {
        }

        @Override // Gd.g
        public Md.U getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: Vc.t$c */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class c implements Gd.g {
        c() {
        }

        @Override // Gd.g
        public Md.U getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: Vc.t$d */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class d extends r {
        d(y0 y0Var) {
            super(y0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "what";
            } else if (i10 != 2) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "isVisible";
            } else {
                objArr[2] = "hasContainingSourceFile";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private boolean h(InterfaceC1174m interfaceC1174m) {
            if (interfaceC1174m == null) {
                g(0);
            }
            return p383yd.i.j(interfaceC1174m) != j0.f10126a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Vc.AbstractC1181u
        public boolean e(Gd.g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
            if (interfaceC1178q == 0) {
                g(1);
            }
            if (interfaceC1174m == null) {
                g(2);
            }
            if (p383yd.i.J(interfaceC1178q) && h(interfaceC1174m)) {
                return C1180t.f(interfaceC1178q, interfaceC1174m);
            }
            if (interfaceC1178q instanceof InterfaceC1173l) {
                InterfaceC1170i interfaceC1170iB = ((InterfaceC1173l) interfaceC1178q).b();
                if (z10 && p383yd.i.G(interfaceC1170iB) && p383yd.i.J(interfaceC1170iB) && (interfaceC1174m instanceof InterfaceC1173l) && p383yd.i.J(interfaceC1174m.b()) && C1180t.f(interfaceC1178q, interfaceC1174m)) {
                    return true;
                }
            }
            while (interfaceC1178q != 0) {
                interfaceC1178q = interfaceC1178q.b();
                if (((interfaceC1178q instanceof InterfaceC1166e) && !p383yd.i.x(interfaceC1178q)) || (interfaceC1178q instanceof O)) {
                    break;
                }
            }
            if (interfaceC1178q == 0) {
                return false;
            }
            while (interfaceC1174m != null) {
                if (interfaceC1178q == interfaceC1174m) {
                    return true;
                }
                if (interfaceC1174m instanceof O) {
                    return (interfaceC1178q instanceof O) && ((O) interfaceC1178q).d().equals(((O) interfaceC1174m).d()) && p383yd.i.b(interfaceC1174m, interfaceC1178q);
                }
                interfaceC1174m = interfaceC1174m.b();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: Vc.t$e */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class e extends r {
        e(y0 y0Var) {
            super(y0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Vc.AbstractC1181u
        public boolean e(Gd.g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
            InterfaceC1174m interfaceC1174mQ;
            if (interfaceC1178q == null) {
                g(0);
            }
            if (interfaceC1174m == null) {
                g(1);
            }
            if (C1180t.f10132a.e(gVar, interfaceC1178q, interfaceC1174m, z10)) {
                if (gVar == C1180t.f10145n) {
                    return true;
                }
                if (gVar != C1180t.f10144m && (interfaceC1174mQ = p383yd.i.q(interfaceC1178q, InterfaceC1166e.class)) != null && (gVar instanceof Gd.i)) {
                    return ((Gd.i) gVar).s().a().equals(interfaceC1174mQ.a());
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: Vc.t$f */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class f extends r {
        f(y0 y0Var) {
            super(y0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "from";
            } else if (i10 == 2) {
                objArr[0] = "whatDeclaration";
            } else if (i10 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "fromClass";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
            if (i10 == 2 || i10 == 3) {
                objArr[2] = "doesReceiverFitForProtectedVisibility";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private boolean h(Gd.g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1166e interfaceC1166e) {
            if (interfaceC1178q == null) {
                g(2);
            }
            if (interfaceC1166e == null) {
                g(3);
            }
            if (gVar == C1180t.f10146o) {
                return false;
            }
            if (!(interfaceC1178q instanceof InterfaceC1163b) || (interfaceC1178q instanceof InterfaceC1173l) || gVar == C1180t.f10145n) {
                return true;
            }
            if (gVar == C1180t.f10144m || gVar == null) {
                return false;
            }
            Md.U uB = gVar instanceof Gd.h ? ((Gd.h) gVar).b() : gVar.getType();
            return p383yd.i.I(uB, interfaceC1166e) || Md.G.a(uB);
        }

        @Override // Vc.AbstractC1181u
        public boolean e(Gd.g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
            InterfaceC1166e interfaceC1166e;
            if (interfaceC1178q == null) {
                g(0);
            }
            if (interfaceC1174m == null) {
                g(1);
            }
            InterfaceC1166e interfaceC1166e2 = (InterfaceC1166e) p383yd.i.q(interfaceC1178q, InterfaceC1166e.class);
            InterfaceC1166e interfaceC1166e3 = (InterfaceC1166e) p383yd.i.r(interfaceC1174m, InterfaceC1166e.class, false);
            if (interfaceC1166e3 == null) {
                return false;
            }
            if (interfaceC1166e2 != null && p383yd.i.x(interfaceC1166e2) && (interfaceC1166e = (InterfaceC1166e) p383yd.i.q(interfaceC1166e2, InterfaceC1166e.class)) != null && p383yd.i.H(interfaceC1166e3, interfaceC1166e)) {
                return true;
            }
            InterfaceC1178q interfaceC1178qM = p383yd.i.M(interfaceC1178q);
            InterfaceC1166e interfaceC1166e4 = (InterfaceC1166e) p383yd.i.q(interfaceC1178qM, InterfaceC1166e.class);
            if (interfaceC1166e4 == null) {
                return false;
            }
            if (p383yd.i.H(interfaceC1166e3, interfaceC1166e4) && h(gVar, interfaceC1178qM, interfaceC1166e3)) {
                return true;
            }
            return e(gVar, interfaceC1178q, interfaceC1166e3.b(), z10);
        }
    }

    /* JADX INFO: renamed from: Vc.t$g */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class g extends r {
        g(y0 y0Var) {
            super(y0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Vc.AbstractC1181u
        public boolean e(Gd.g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
            if (interfaceC1178q == null) {
                g(0);
            }
            if (interfaceC1174m == null) {
                g(1);
            }
            if (p383yd.i.g(interfaceC1174m).z(p383yd.i.g(interfaceC1178q))) {
                return C1180t.f10147p.a(interfaceC1178q, interfaceC1174m);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: Vc.t$h */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class h extends r {
        h(y0 y0Var) {
            super(y0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Vc.AbstractC1181u
        public boolean e(Gd.g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
            if (interfaceC1178q == null) {
                g(0);
            }
            if (interfaceC1174m == null) {
                g(1);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: Vc.t$i */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class i extends r {
        i(y0 y0Var) {
            super(y0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Vc.AbstractC1181u
        public boolean e(Gd.g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
            if (interfaceC1178q == null) {
                g(0);
            }
            if (interfaceC1174m == null) {
                g(1);
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    /* JADX INFO: renamed from: Vc.t$j */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class j extends r {
        j(y0 y0Var) {
            super(y0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Vc.AbstractC1181u
        public boolean e(Gd.g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
            if (interfaceC1178q == null) {
                g(0);
            }
            if (interfaceC1174m == null) {
                g(1);
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    /* JADX INFO: renamed from: Vc.t$k */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class k extends r {
        k(y0 y0Var) {
            super(y0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Vc.AbstractC1181u
        public boolean e(Gd.g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
            if (interfaceC1178q == null) {
                g(0);
            }
            if (interfaceC1174m == null) {
                g(1);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: Vc.t$l */
    /* JADX INFO: compiled from: DescriptorVisibilities.java */
    static class l extends r {
        l(y0 y0Var) {
            super(y0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Vc.AbstractC1181u
        public boolean e(Gd.g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
            if (interfaceC1178q == null) {
                g(0);
            }
            if (interfaceC1174m == null) {
                g(1);
            }
            return false;
        }
    }

    static {
        d dVar = new d(x0.e.f10158c);
        f10132a = dVar;
        e eVar = new e(x0.f.f10159c);
        f10133b = eVar;
        f fVar = new f(x0.g.f10160c);
        f10134c = fVar;
        g gVar = new g(x0.b.f10155c);
        f10135d = gVar;
        h hVar = new h(x0.h.f10161c);
        f10136e = hVar;
        i iVar = new i(x0.d.f10157c);
        f10137f = iVar;
        j jVar = new j(x0.a.f10154c);
        f10138g = jVar;
        k kVar = new k(x0.c.f10156c);
        f10139h = kVar;
        l lVar = new l(x0.i.f10162c);
        f10140i = lVar;
        f10141j = Collections.unmodifiableSet(p277rc.Q.h(dVar, eVar, gVar, iVar));
        HashMap mapE = Wd.a.e(4);
        mapE.put(eVar, 0);
        mapE.put(dVar, 0);
        mapE.put(gVar, 1);
        mapE.put(fVar, 1);
        mapE.put(hVar, 2);
        f10142k = Collections.unmodifiableMap(mapE);
        f10143l = hVar;
        f10144m = new a();
        f10145n = new b();
        f10146o = new c();
        Iterator it = ServiceLoader.load(Td.l.class, Td.l.class.getClassLoader()).iterator();
        f10147p = it.hasNext() ? (Td.l) it.next() : Td.l.a.f8886a;
        f10148q = new HashMap();
        i(dVar);
        i(eVar);
        i(fVar);
        i(gVar);
        i(hVar);
        i(iVar);
        i(jVar);
        i(kVar);
        i(lVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    private static /* synthetic */ void a(int i10) {
        String str = i10 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 16 ? 3 : 2];
        if (i10 != 1 && i10 != 3 && i10 != 5 && i10 != 7) {
            switch (i10) {
                case 9:
                    objArr[0] = "from";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    objArr[0] = "first";
                    break;
                case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = "from";
        }
        if (i10 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i10) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[2] = "inSameFile";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[2] = "compareLocal";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    public static Integer d(AbstractC1181u abstractC1181u, AbstractC1181u abstractC1181u2) {
        if (abstractC1181u == null) {
            a(12);
        }
        if (abstractC1181u2 == null) {
            a(13);
        }
        Integer numA = abstractC1181u.a(abstractC1181u2);
        if (numA != null) {
            return numA;
        }
        Integer numA2 = abstractC1181u2.a(abstractC1181u);
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    public static InterfaceC1178q e(Gd.g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
        InterfaceC1178q interfaceC1178qE;
        if (interfaceC1178q == null) {
            a(8);
        }
        if (interfaceC1174m == null) {
            a(9);
        }
        for (InterfaceC1178q interfaceC1178q2 = (InterfaceC1178q) interfaceC1178q.a(); interfaceC1178q2 != null && interfaceC1178q2.getVisibility() != f10137f; interfaceC1178q2 = (InterfaceC1178q) p383yd.i.q(interfaceC1178q2, InterfaceC1178q.class)) {
            if (!interfaceC1178q2.getVisibility().e(gVar, interfaceC1178q2, interfaceC1174m, z10)) {
                return interfaceC1178q2;
            }
        }
        if (!(interfaceC1178q instanceof Yc.Q) || (interfaceC1178qE = e(gVar, ((Yc.Q) interfaceC1178q).m0(), interfaceC1174m, z10)) == null) {
            return null;
        }
        return interfaceC1178qE;
    }

    public static boolean f(InterfaceC1174m interfaceC1174m, InterfaceC1174m interfaceC1174m2) {
        if (interfaceC1174m == null) {
            a(6);
        }
        if (interfaceC1174m2 == null) {
            a(7);
        }
        j0 j0VarJ = p383yd.i.j(interfaceC1174m2);
        if (j0VarJ != j0.f10126a) {
            return j0VarJ.equals(p383yd.i.j(interfaceC1174m));
        }
        return false;
    }

    public static boolean g(AbstractC1181u abstractC1181u) {
        if (abstractC1181u == null) {
            a(14);
        }
        return abstractC1181u == f10132a || abstractC1181u == f10133b;
    }

    public static boolean h(InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
        if (interfaceC1178q == null) {
            a(2);
        }
        if (interfaceC1174m == null) {
            a(3);
        }
        return e(f10145n, interfaceC1178q, interfaceC1174m, z10) == null;
    }

    private static void i(AbstractC1181u abstractC1181u) {
        f10148q.put(abstractC1181u.b(), abstractC1181u);
    }

    public static AbstractC1181u j(y0 y0Var) {
        if (y0Var == null) {
            a(15);
        }
        AbstractC1181u abstractC1181u = f10148q.get(y0Var);
        if (abstractC1181u != null) {
            return abstractC1181u;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + y0Var);
    }
}
