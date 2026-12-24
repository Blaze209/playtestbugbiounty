package Id;

import Ad.C0654a;
import Ad.C0655b;
import Ad.C0656c;
import Ad.C0657d;
import Ad.C0658e;
import Md.AbstractC0880f0;
import Vc.C1185y;
import Vc.InterfaceC1165d;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.i0;
import Vc.u0;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p277rc.C3181o;

/* JADX INFO: renamed from: Id.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnnotationDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0755g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Vc.I f4022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Vc.N f4023b;

    /* JADX INFO: renamed from: Id.g$a */
    /* JADX INFO: compiled from: AnnotationDeserializer.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4024a;

        static {
            int[] iArr = new int[p248pd.b.C0487b.c.EnumC0490c.values().length];
            try {
                iArr[p248pd.b.C0487b.c.EnumC0490c.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p248pd.b.C0487b.c.EnumC0490c.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p248pd.b.C0487b.c.EnumC0490c.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p248pd.b.C0487b.c.EnumC0490c.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p248pd.b.C0487b.c.EnumC0490c.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[p248pd.b.C0487b.c.EnumC0490c.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[p248pd.b.C0487b.c.EnumC0490c.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[p248pd.b.C0487b.c.EnumC0490c.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[p248pd.b.C0487b.c.EnumC0490c.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[p248pd.b.C0487b.c.EnumC0490c.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[p248pd.b.C0487b.c.EnumC0490c.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[p248pd.b.C0487b.c.EnumC0490c.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[p248pd.b.C0487b.c.EnumC0490c.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f4024a = iArr;
        }
    }

    public C0755g(Vc.I module, Vc.N notFoundClasses) {
        kotlin.jvm.internal.l.g(module, "module");
        kotlin.jvm.internal.l.g(notFoundClasses, "notFoundClasses");
        this.f4022a = module;
        this.f4023b = notFoundClasses;
    }

    private final boolean b(Ad.g<?> gVar, Md.U u10, p248pd.b.C0487b.c cVar) {
        p248pd.b.C0487b.c.EnumC0490c enumC0490cU = cVar.U();
        int i10 = enumC0490cU == null ? -1 : a.f4024a[enumC0490cU.ordinal()];
        if (i10 == 10) {
            InterfaceC1169h interfaceC1169hT = u10.N0().t();
            InterfaceC1166e interfaceC1166e = interfaceC1169hT instanceof InterfaceC1166e ? (InterfaceC1166e) interfaceC1169hT : null;
            if (interfaceC1166e != null && !Sc.j.l0(interfaceC1166e)) {
                return false;
            }
        } else {
            if (i10 != 13) {
                return kotlin.jvm.internal.l.c(gVar.a(this.f4022a), u10);
            }
            if (!(gVar instanceof C0655b) || ((C0655b) gVar).b().size() != cVar.L().size()) {
                throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + gVar).toString());
            }
            Md.U uK = c().k(u10);
            kotlin.jvm.internal.l.f(uK, "getArrayElementType(...)");
            C0655b c0655b = (C0655b) gVar;
            Iterable iterableM = C3181o.m(c0655b.b());
            if (!(iterableM instanceof Collection) || !((Collection) iterableM).isEmpty()) {
                Iterator it = iterableM.iterator();
                while (it.hasNext()) {
                    int iC = ((p277rc.G) it).c();
                    Ad.g<?> gVar2 = c0655b.b().get(iC);
                    p248pd.b.C0487b.c cVarJ = cVar.J(iC);
                    kotlin.jvm.internal.l.f(cVarJ, "getArrayElement(...)");
                    if (!b(gVar2, uK, cVarJ)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private final Sc.j c() {
        return this.f4022a.q();
    }

    private final p262qc.n<p323ud.f, Ad.g<?>> d(p248pd.b.C0487b c0487b, Map<p323ud.f, ? extends u0> map, p278rd.c cVar) {
        u0 u0Var = map.get(L.b(cVar, c0487b.y()));
        if (u0Var == null) {
            return null;
        }
        p323ud.f fVarB = L.b(cVar, c0487b.y());
        Md.U type = u0Var.getType();
        kotlin.jvm.internal.l.f(type, "getType(...)");
        p248pd.b.C0487b.c cVarZ = c0487b.z();
        kotlin.jvm.internal.l.f(cVarZ, "getValue(...)");
        return new p262qc.n<>(fVarB, g(type, cVarZ, cVar));
    }

    private final InterfaceC1166e e(p323ud.b bVar) {
        return C1185y.d(this.f4022a, bVar, this.f4023b);
    }

    private final Ad.g<?> g(Md.U u10, p248pd.b.C0487b.c cVar, p278rd.c cVar2) {
        Ad.g<?> gVarF = f(u10, cVar, cVar2);
        if (!b(gVarF, u10, cVar)) {
            gVarF = null;
        }
        if (gVarF != null) {
            return gVarF;
        }
        return Ad.l.f560b.a("Unexpected argument value: actual type " + cVar.U() + " != expected type " + u10);
    }

    public final Wc.c a(p248pd.b proto, p278rd.c nameResolver) {
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        InterfaceC1166e interfaceC1166eE = e(L.a(nameResolver, proto.C()));
        Map mapH = p277rc.I.h();
        if (proto.z() != 0 && !Od.l.m(interfaceC1166eE) && p383yd.i.t(interfaceC1166eE)) {
            Collection<InterfaceC1165d> collectionN = interfaceC1166eE.n();
            kotlin.jvm.internal.l.f(collectionN, "getConstructors(...)");
            InterfaceC1165d interfaceC1165d = (InterfaceC1165d) C3181o.E0(collectionN);
            if (interfaceC1165d != null) {
                List<u0> listH = interfaceC1165d.h();
                kotlin.jvm.internal.l.f(listH, "getValueParameters(...)");
                LinkedHashMap linkedHashMap = new LinkedHashMap(Lc.g.d(p277rc.I.d(C3181o.w(listH, 10)), 16));
                for (Object obj : listH) {
                    linkedHashMap.put(((u0) obj).getName(), obj);
                }
                List<p248pd.b.C0487b> listA = proto.A();
                kotlin.jvm.internal.l.f(listA, "getArgumentList(...)");
                ArrayList arrayList = new ArrayList();
                for (p248pd.b.C0487b c0487b : listA) {
                    kotlin.jvm.internal.l.d(c0487b);
                    p262qc.n<p323ud.f, Ad.g<?>> nVarD = d(c0487b, linkedHashMap, nameResolver);
                    if (nVarD != null) {
                        arrayList.add(nVarD);
                    }
                }
                mapH = p277rc.I.s(arrayList);
            }
        }
        return new Wc.d(interfaceC1166eE.t(), mapH, i0.f10124a);
    }

    public final Ad.g<?> f(Md.U expectedType, p248pd.b.C0487b.c value, p278rd.c nameResolver) {
        Ad.g<?> b10;
        kotlin.jvm.internal.l.g(expectedType, "expectedType");
        kotlin.jvm.internal.l.g(value, "value");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        Boolean boolD = p278rd.b.f45825P.d(value.Q());
        kotlin.jvm.internal.l.f(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        p248pd.b.C0487b.c.EnumC0490c enumC0490cU = value.U();
        switch (enumC0490cU == null ? -1 : a.f4024a[enumC0490cU.ordinal()]) {
            case 1:
                byte bS = (byte) value.S();
                b10 = zBooleanValue ? new Ad.B(bS) : new C0657d(bS);
                break;
            case 2:
                return new C0658e((char) value.S());
            case 3:
                short S10 = (short) value.S();
                b10 = zBooleanValue ? new Ad.E(S10) : new Ad.x(S10);
                break;
            case 4:
                int iS = (int) value.S();
                b10 = zBooleanValue ? new Ad.C(iS) : new Ad.n(iS);
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                long jS = value.S();
                return zBooleanValue ? new Ad.D(jS) : new Ad.u(jS);
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return new Ad.m(value.R());
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return new Ad.j(value.O());
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return new C0656c(value.S() != 0);
            case 9:
                return new Ad.y(nameResolver.getString(value.T()));
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return new Ad.t(L.a(nameResolver, value.M()), value.I());
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return new Ad.k(L.a(nameResolver, value.M()), L.b(nameResolver, value.P()));
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                p248pd.b bVarH = value.H();
                kotlin.jvm.internal.l.f(bVarH, "getAnnotation(...)");
                return new C0654a(a(bVarH, nameResolver));
            case 13:
                Ad.i iVar = Ad.i.f557a;
                List<p248pd.b.C0487b.c> listL = value.L();
                kotlin.jvm.internal.l.f(listL, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList(C3181o.w(listL, 10));
                for (p248pd.b.C0487b.c cVar : listL) {
                    AbstractC0880f0 abstractC0880f0I = c().i();
                    kotlin.jvm.internal.l.f(abstractC0880f0I, "getAnyType(...)");
                    kotlin.jvm.internal.l.d(cVar);
                    arrayList.add(f(abstractC0880f0I, cVar, nameResolver));
                }
                return iVar.b(arrayList, expectedType);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.U() + " (expected " + expectedType + ')').toString());
        }
        return b10;
    }
}
