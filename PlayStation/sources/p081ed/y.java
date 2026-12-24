package p081ed;

import Gd.g;
import Vc.AbstractC1181u;
import Vc.C1180t;
import Vc.InterfaceC1174m;
import Vc.InterfaceC1178q;
import Vc.O;
import Vc.r;
import Vc.y0;
import app.notifee.core.event.BlockStateEvent;
import java.util.HashMap;
import java.util.Map;
import p383yd.i;

/* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
/* JADX INFO: loaded from: classes3.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC1181u f32270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AbstractC1181u f32271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AbstractC1181u f32272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<y0, AbstractC1181u> f32273d;

    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    static class a extends r {
        a(y0 y0Var) {
            super(y0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "from";
            } else if (i10 == 2) {
                objArr[0] = "fromPackage";
            } else if (i10 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "myPackage";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
            if (i10 == 2 || i10 == 3) {
                objArr[2] = "visibleFromPackage";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Vc.AbstractC1181u
        public boolean e(g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
            if (interfaceC1178q == null) {
                g(0);
            }
            if (interfaceC1174m == null) {
                g(1);
            }
            return y.d(interfaceC1178q, interfaceC1174m);
        }
    }

    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    static class b extends r {
        b(y0 y0Var) {
            super(y0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Vc.AbstractC1181u
        public boolean e(g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
            if (interfaceC1178q == null) {
                g(0);
            }
            if (interfaceC1174m == null) {
                g(1);
            }
            return y.e(gVar, interfaceC1178q, interfaceC1174m);
        }
    }

    /* JADX INFO: compiled from: JavaDescriptorVisibilities.java */
    static class c extends r {
        c(y0 y0Var) {
            super(y0Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // Vc.AbstractC1181u
        public boolean e(g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m, boolean z10) {
            if (interfaceC1178q == null) {
                g(0);
            }
            if (interfaceC1174m == null) {
                g(1);
            }
            return y.e(gVar, interfaceC1178q, interfaceC1174m);
        }
    }

    static {
        a aVar = new a(Zc.a.f12811c);
        f32270a = aVar;
        b bVar = new b(Zc.c.f12813c);
        f32271b = bVar;
        c cVar = new c(Zc.b.f12812c);
        f32272c = cVar;
        f32273d = new HashMap();
        f(aVar);
        f(bVar);
        f(cVar);
    }

    private static /* synthetic */ void a(int i10) {
        String str = (i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i10 == 5 || i10 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i10 == 2 || i10 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i10 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i10 != 5 && i10 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(InterfaceC1174m interfaceC1174m, InterfaceC1174m interfaceC1174m2) {
        if (interfaceC1174m == null) {
            a(2);
        }
        if (interfaceC1174m2 == null) {
            a(3);
        }
        O o10 = (O) i.r(interfaceC1174m, O.class, false);
        O o11 = (O) i.r(interfaceC1174m2, O.class, false);
        return (o11 == null || o10 == null || !o10.d().equals(o11.d())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e(g gVar, InterfaceC1178q interfaceC1178q, InterfaceC1174m interfaceC1174m) {
        if (interfaceC1178q == null) {
            a(0);
        }
        if (interfaceC1174m == null) {
            a(1);
        }
        if (d(i.M(interfaceC1178q), interfaceC1174m)) {
            return true;
        }
        return C1180t.f10134c.e(gVar, interfaceC1178q, interfaceC1174m, false);
    }

    private static void f(AbstractC1181u abstractC1181u) {
        f32273d.put(abstractC1181u.b(), abstractC1181u);
    }

    public static AbstractC1181u g(y0 y0Var) {
        if (y0Var == null) {
            a(4);
        }
        AbstractC1181u abstractC1181u = f32273d.get(y0Var);
        if (abstractC1181u != null) {
            return abstractC1181u;
        }
        AbstractC1181u abstractC1181uJ = C1180t.j(y0Var);
        if (abstractC1181uJ == null) {
            a(5);
        }
        return abstractC1181uJ;
    }
}
