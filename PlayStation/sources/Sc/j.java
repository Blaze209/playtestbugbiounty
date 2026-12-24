package Sc;

import Md.AbstractC0880f0;
import Md.G0;
import Md.M0;
import Md.Q0;
import Md.U;
import Md.X;
import Md.v0;
import Md.y0;
import Vc.C1179s;
import Vc.C1185y;
import Vc.I;
import Vc.InterfaceC1166e;
import Vc.InterfaceC1169h;
import Vc.InterfaceC1174m;
import Vc.O;
import Vc.W;
import Vc.a0;
import Vc.b0;
import Vc.c0;
import Yc.F;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import com.swmansion.reanimated.BuildConfig;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: KotlinBuiltIns.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p323ud.f f8236g = p323ud.f.m("<built-ins module>");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private F f8237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Ld.i<F> f8238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Ld.i<e> f8239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Ld.i<Collection<W>> f8240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Ld.g<p323ud.f, InterfaceC1166e> f8241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Ld.n f8242f;

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    class a implements Fc.a<Collection<W>> {
        a() {
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<W> invoke() {
            return Arrays.asList(j.this.r().W(p.f8283A), j.this.r().W(p.f8285C), j.this.r().W(p.f8286D), j.this.r().W(p.f8284B));
        }
    }

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    class b implements Fc.a<e> {
        b() {
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e invoke() {
            EnumMap enumMap = new EnumMap(m.class);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (m mVar : m.values()) {
                AbstractC0880f0 abstractC0880f0Q = j.this.q(mVar.l().d());
                AbstractC0880f0 abstractC0880f0Q2 = j.this.q(mVar.j().d());
                enumMap.put(mVar, abstractC0880f0Q2);
                map.put(abstractC0880f0Q, abstractC0880f0Q2);
                map2.put(abstractC0880f0Q2, abstractC0880f0Q);
            }
            return new e(enumMap, map, map2, null);
        }
    }

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    class c implements Function1<p323ud.f, InterfaceC1166e> {
        c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC1166e invoke(p323ud.f fVar) {
            InterfaceC1169h interfaceC1169hG = j.this.s().g(fVar, p065dd.d.FROM_BUILTINS);
            if (interfaceC1169hG == null) {
                throw new AssertionError("Built-in class " + p.f8283A.c(fVar) + " is not found");
            }
            if (interfaceC1169hG instanceof InterfaceC1166e) {
                return (InterfaceC1166e) interfaceC1169hG;
            }
            throw new AssertionError("Must be a class descriptor " + fVar + ", but was " + interfaceC1169hG);
        }
    }

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    class d implements Fc.a<Void> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ F f8246q;

        d(F f10) {
            this.f8246q = f10;
        }

        @Override // Fc.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void invoke() {
            if (j.this.f8237a == null) {
                j.this.f8237a = this.f8246q;
                return null;
            }
            throw new AssertionError("Built-ins module is already set: " + j.this.f8237a + " (attempting to reset to " + this.f8246q + ")");
        }
    }

    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<m, AbstractC0880f0> f8248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<U, AbstractC0880f0> f8249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map<AbstractC0880f0, AbstractC0880f0> f8250c;

        /* synthetic */ e(Map map, Map map2, Map map3, a aVar) {
            this(map, map2, map3);
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
            } else if (i10 != 2) {
                objArr[0] = "primitiveTypeToArrayKotlinType";
            } else {
                objArr[0] = "kotlinArrayTypeToPrimitiveKotlinType";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private e(Map<m, AbstractC0880f0> map, Map<U, AbstractC0880f0> map2, Map<AbstractC0880f0, AbstractC0880f0> map3) {
            if (map == null) {
                a(0);
            }
            if (map2 == null) {
                a(1);
            }
            if (map3 == null) {
                a(2);
            }
            this.f8248a = map;
            this.f8249b = map2;
            this.f8250c = map3;
        }
    }

    protected j(Ld.n nVar) {
        if (nVar == null) {
            a(0);
        }
        this.f8242f = nVar;
        this.f8240d = nVar.f(new a());
        this.f8239c = nVar.f(new b());
        this.f8241e = nVar.h(new c());
    }

    private static U A(U u10, I i10) {
        p323ud.b bVarN;
        p323ud.b bVarA;
        InterfaceC1166e interfaceC1166eB;
        if (u10 == null) {
            a(72);
        }
        if (i10 == null) {
            a(73);
        }
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        if (interfaceC1169hT == null) {
            return null;
        }
        t tVar = t.f8428a;
        if (!tVar.b(interfaceC1169hT.getName()) || (bVarN = Cd.e.n(interfaceC1169hT)) == null || (bVarA = tVar.a(bVarN)) == null || (interfaceC1166eB = C1185y.b(i10, bVarA)) == null) {
            return null;
        }
        return interfaceC1166eB.t();
    }

    public static boolean A0(U u10) {
        if (u10 == null) {
            a(130);
        }
        return i0(u10, p.a.f8334I0.j());
    }

    public static boolean B0(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(10);
        }
        while (interfaceC1174m != null) {
            if (interfaceC1174m instanceof O) {
                return ((O) interfaceC1174m).d().i(p.f8316z);
            }
            interfaceC1174m = interfaceC1174m.b();
        }
        return false;
    }

    public static boolean C0(U u10) {
        if (u10 == null) {
            a(143);
        }
        return m0(u10, p.a.f8368f);
    }

    public static boolean D0(U u10) {
        if (u10 == null) {
            a(133);
        }
        return x0(u10) || A0(u10) || y0(u10) || z0(u10);
    }

    public static m N(U u10) {
        if (u10 == null) {
            a(93);
        }
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        if (interfaceC1169hT == null) {
            return null;
        }
        return P(interfaceC1169hT);
    }

    public static m P(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(78);
        }
        if (p.a.f8342M0.contains(interfaceC1174m.getName())) {
            return p.a.f8346O0.get(p383yd.i.m(interfaceC1174m));
        }
        return null;
    }

    private InterfaceC1166e Q(m mVar) {
        if (mVar == null) {
            a(16);
        }
        return p(mVar.l().d());
    }

    public static m S(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(77);
        }
        if (p.a.f8340L0.contains(interfaceC1174m.getName())) {
            return p.a.f8344N0.get(p383yd.i.m(interfaceC1174m));
        }
        return null;
    }

    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 33:
            case 34:
            case 35:
            case SessionFilenameInfo.uuidLength /* 36 */:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 33:
            case 34:
            case 35:
            case SessionFilenameInfo.uuidLength /* 36 */:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                i11 = 2;
                break;
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 73:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 33:
            case 34:
            case 35:
            case SessionFilenameInfo.uuidLength /* 36 */:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
            case 78:
            case 90:
            case 97:
            case 104:
            case 108:
            case 109:
            case 144:
            case 147:
            case 148:
            case 150:
            case 158:
            case 159:
            case 160:
            case 161:
                objArr[0] = "descriptor";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 99:
            case 101:
            case 103:
            case 105:
            case 107:
            case 136:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case 89:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 98:
            case 100:
            case 106:
            case 110:
            case 111:
            case 112:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case 145:
            case 146:
            case 149:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 163:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
                objArr[0] = "arrayType";
                break;
            case 72:
                objArr[0] = "notNullArrayType";
                break;
            case 74:
                objArr[0] = "primitiveType";
                break;
            case 76:
                objArr[0] = "kotlinType";
                break;
            case 79:
            case 83:
                objArr[0] = "projectionType";
                break;
            case 80:
            case 84:
            case 86:
                objArr[0] = "argument";
                break;
            case 81:
                objArr[0] = "annotations";
                break;
            case 102:
                objArr[0] = "typeConstructor";
                break;
            case 113:
                objArr[0] = "classDescriptor";
                break;
            case 162:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 3:
                objArr[1] = "getAdditionalClassPartsProvider";
                break;
            case 4:
                objArr[1] = "getPlatformDependentDeclarationFilter";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[1] = "getClassDescriptorFactories";
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                objArr[1] = "getStorageManager";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[1] = "getBuiltInsModule";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[1] = "getBuiltInPackagesImportedByDefault";
                break;
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[1] = "getBuiltInsPackageScope";
                break;
            case 13:
                objArr[1] = "getBuiltInClassByFqName";
                break;
            case 15:
                objArr[1] = "getBuiltInClassByName";
                break;
            case 18:
                objArr[1] = "getSuspendFunction";
                break;
            case 19:
                objArr[1] = "getKFunction";
                break;
            case 20:
                objArr[1] = "getKSuspendFunction";
                break;
            case 21:
                objArr[1] = "getKClass";
                break;
            case 22:
                objArr[1] = "getKType";
                break;
            case 23:
                objArr[1] = "getKCallable";
                break;
            case 24:
                objArr[1] = "getKProperty";
                break;
            case 25:
                objArr[1] = "getKProperty0";
                break;
            case 26:
                objArr[1] = "getKProperty1";
                break;
            case 27:
                objArr[1] = "getKProperty2";
                break;
            case 28:
                objArr[1] = "getKMutableProperty0";
                break;
            case 29:
                objArr[1] = "getKMutableProperty1";
                break;
            case 30:
                objArr[1] = "getKMutableProperty2";
                break;
            case 31:
                objArr[1] = "getIterator";
                break;
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                objArr[1] = "getIterable";
                break;
            case 33:
                objArr[1] = "getMutableIterable";
                break;
            case 34:
                objArr[1] = "getMutableIterator";
                break;
            case 35:
                objArr[1] = "getCollection";
                break;
            case SessionFilenameInfo.uuidLength /* 36 */:
                objArr[1] = "getMutableCollection";
                break;
            case 37:
                objArr[1] = "getList";
                break;
            case 38:
                objArr[1] = "getMutableList";
                break;
            case 39:
                objArr[1] = "getSet";
                break;
            case 40:
                objArr[1] = "getMutableSet";
                break;
            case 41:
                objArr[1] = "getMap";
                break;
            case 42:
                objArr[1] = "getMutableMap";
                break;
            case 43:
                objArr[1] = "getMapEntry";
                break;
            case 44:
                objArr[1] = "getMutableMapEntry";
                break;
            case 45:
                objArr[1] = "getListIterator";
                break;
            case 46:
                objArr[1] = "getMutableListIterator";
                break;
            case 48:
                objArr[1] = "getBuiltInTypeByClassName";
                break;
            case 49:
                objArr[1] = "getNothingType";
                break;
            case 50:
                objArr[1] = "getNullableNothingType";
                break;
            case 51:
                objArr[1] = "getAnyType";
                break;
            case 52:
                objArr[1] = "getNullableAnyType";
                break;
            case 53:
                objArr[1] = "getDefaultBound";
                break;
            case 55:
                objArr[1] = "getPrimitiveKotlinType";
                break;
            case 56:
                objArr[1] = "getNumberType";
                break;
            case 57:
                objArr[1] = "getByteType";
                break;
            case 58:
                objArr[1] = "getShortType";
                break;
            case 59:
                objArr[1] = "getIntType";
                break;
            case 60:
                objArr[1] = "getLongType";
                break;
            case 61:
                objArr[1] = "getFloatType";
                break;
            case 62:
                objArr[1] = "getDoubleType";
                break;
            case 63:
                objArr[1] = "getCharType";
                break;
            case 64:
                objArr[1] = "getBooleanType";
                break;
            case 65:
                objArr[1] = "getUnitType";
                break;
            case 66:
                objArr[1] = "getStringType";
                break;
            case 67:
                objArr[1] = "getIterableType";
                break;
            case 69:
            case 70:
            case 71:
                objArr[1] = "getArrayElementType";
                break;
            case 75:
                objArr[1] = "getPrimitiveArrayKotlinType";
                break;
            case 82:
            case 85:
                objArr[1] = "getArrayType";
                break;
            case 87:
                objArr[1] = "getEnumType";
                break;
            case 88:
                objArr[1] = "getAnnotationType";
                break;
        }
        switch (i10) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 33:
            case 34:
            case 35:
            case SessionFilenameInfo.uuidLength /* 36 */:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case 72:
            case 73:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 74:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 76:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
            case 94:
                objArr[2] = "getPrimitiveType";
                break;
            case 78:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
                objArr[2] = "getArrayType";
                break;
            case 86:
                objArr[2] = "getEnumType";
                break;
            case 89:
                objArr[2] = "isArray";
                break;
            case 90:
            case 91:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 92:
                objArr[2] = "isPrimitiveArray";
                break;
            case 93:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 95:
                objArr[2] = "isPrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 97:
                objArr[2] = "isPrimitiveClass";
                break;
            case 98:
            case 99:
            case 100:
            case 101:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 102:
            case 103:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 104:
            case 105:
                objArr[2] = "classFqNameEquals";
                break;
            case 106:
            case 107:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 108:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 109:
            case 110:
                objArr[2] = "isAny";
                break;
            case 111:
            case 113:
                objArr[2] = "isBoolean";
                break;
            case 112:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 114:
                objArr[2] = "isNumber";
                break;
            case 115:
                objArr[2] = "isChar";
                break;
            case 116:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 117:
                objArr[2] = "isInt";
                break;
            case 118:
                objArr[2] = "isByte";
                break;
            case 119:
                objArr[2] = "isLong";
                break;
            case 120:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 121:
                objArr[2] = "isShort";
                break;
            case 122:
                objArr[2] = "isFloat";
                break;
            case 123:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 124:
                objArr[2] = "isDouble";
                break;
            case 125:
                objArr[2] = "isUByte";
                break;
            case 126:
                objArr[2] = "isUShort";
                break;
            case 127:
                objArr[2] = "isUInt";
                break;
            case 128:
                objArr[2] = "isULong";
                break;
            case 129:
                objArr[2] = "isUByteArray";
                break;
            case 130:
                objArr[2] = "isUShortArray";
                break;
            case 131:
                objArr[2] = "isUIntArray";
                break;
            case 132:
                objArr[2] = "isULongArray";
                break;
            case 133:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 134:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 135:
            case 136:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 137:
                objArr[2] = "isNothing";
                break;
            case 138:
                objArr[2] = "isNullableNothing";
                break;
            case 139:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 140:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 141:
                objArr[2] = "isNullableAny";
                break;
            case 142:
                objArr[2] = "isDefaultBound";
                break;
            case 143:
                objArr[2] = "isUnit";
                break;
            case 144:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 145:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 146:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 147:
                objArr[2] = "isMemberOfAny";
                break;
            case 148:
            case 149:
                objArr[2] = "isEnum";
                break;
            case 150:
            case 151:
                objArr[2] = "isComparable";
                break;
            case 152:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 153:
                objArr[2] = "isListOrNullableList";
                break;
            case 154:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 155:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 156:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 157:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 158:
                objArr[2] = "isThrowable";
                break;
            case 159:
                objArr[2] = "isKClass";
                break;
            case 160:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 161:
                objArr[2] = "isCloneable";
                break;
            case 162:
                objArr[2] = "isDeprecated";
                break;
            case 163:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 3:
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
            case 33:
            case 34:
            case 35:
            case SessionFilenameInfo.uuidLength /* 36 */:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88:
                throw new IllegalStateException(str2);
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case 73:
            case 74:
            case 76:
            case BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
            case 78:
            case 79:
            case 80:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static boolean a0(InterfaceC1166e interfaceC1166e) {
        if (interfaceC1166e == null) {
            a(109);
        }
        return e(interfaceC1166e, p.a.f8360b);
    }

    public static boolean b0(U u10) {
        if (u10 == null) {
            a(140);
        }
        return h0(u10, p.a.f8360b);
    }

    public static boolean c0(U u10) {
        if (u10 == null) {
            a(89);
        }
        return h0(u10, p.a.f8374i);
    }

    public static boolean d0(U u10) {
        if (u10 == null) {
            a(91);
        }
        return c0(u10) || q0(u10);
    }

    private static boolean e(InterfaceC1169h interfaceC1169h, p323ud.d dVar) {
        if (interfaceC1169h == null) {
            a(104);
        }
        if (dVar == null) {
            a(105);
        }
        return interfaceC1169h.getName().equals(dVar.i()) && dVar.equals(p383yd.i.m(interfaceC1169h));
    }

    public static boolean e0(InterfaceC1166e interfaceC1166e) {
        if (interfaceC1166e == null) {
            a(90);
        }
        return e(interfaceC1166e, p.a.f8374i) || P(interfaceC1166e) != null;
    }

    public static boolean f0(U u10) {
        if (u10 == null) {
            a(111);
        }
        return i0(u10, p.a.f8376j);
    }

    public static boolean g0(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(9);
        }
        return p383yd.i.r(interfaceC1174m, Sc.c.class, false) != null;
    }

    private static boolean h0(U u10, p323ud.d dVar) {
        if (u10 == null) {
            a(98);
        }
        if (dVar == null) {
            a(99);
        }
        return w0(u10.N0(), dVar);
    }

    private static boolean i0(U u10, p323ud.d dVar) {
        if (u10 == null) {
            a(135);
        }
        if (dVar == null) {
            a(136);
        }
        return h0(u10, dVar) && !u10.O0();
    }

    public static boolean j0(U u10) {
        if (u10 == null) {
            a(142);
        }
        return p0(u10);
    }

    public static boolean k0(InterfaceC1174m interfaceC1174m) {
        if (interfaceC1174m == null) {
            a(162);
        }
        if (interfaceC1174m.K0().getAnnotations().j(p.a.f8406y)) {
            return true;
        }
        if (!(interfaceC1174m instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) interfaceC1174m;
        boolean zG0 = a0Var.g0();
        b0 b0VarF = a0Var.f();
        c0 c0VarG = a0Var.g();
        if (b0VarF != null && k0(b0VarF)) {
            if (!zG0) {
                return true;
            }
            if (c0VarG != null && k0(c0VarG)) {
                return true;
            }
        }
        return false;
    }

    public static boolean l0(InterfaceC1166e interfaceC1166e) {
        if (interfaceC1166e == null) {
            a(159);
        }
        return e(interfaceC1166e, p.a.f8381l0);
    }

    private static boolean m0(U u10, p323ud.d dVar) {
        if (u10 == null) {
            a(106);
        }
        if (dVar == null) {
            a(107);
        }
        return !u10.O0() && h0(u10, dVar);
    }

    public static boolean n0(U u10) {
        if (u10 == null) {
            a(137);
        }
        return o0(u10) && !M0.l(u10);
    }

    public static boolean o0(U u10) {
        if (u10 == null) {
            a(139);
        }
        return h0(u10, p.a.f8362c);
    }

    private InterfaceC1166e p(String str) {
        if (str == null) {
            a(14);
        }
        InterfaceC1166e interfaceC1166eInvoke = this.f8241e.invoke(p323ud.f.j(str));
        if (interfaceC1166eInvoke == null) {
            a(15);
        }
        return interfaceC1166eInvoke;
    }

    public static boolean p0(U u10) {
        if (u10 == null) {
            a(141);
        }
        return b0(u10) && u10.O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC0880f0 q(String str) {
        if (str == null) {
            a(47);
        }
        AbstractC0880f0 abstractC0880f0T = p(str).t();
        if (abstractC0880f0T == null) {
            a(48);
        }
        return abstractC0880f0T;
    }

    public static boolean q0(U u10) {
        if (u10 == null) {
            a(92);
        }
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        return (interfaceC1169hT == null || P(interfaceC1169hT) == null) ? false : true;
    }

    public static boolean r0(InterfaceC1166e interfaceC1166e) {
        if (interfaceC1166e == null) {
            a(97);
        }
        return S(interfaceC1166e) != null;
    }

    public static boolean s0(U u10) {
        if (u10 == null) {
            a(95);
        }
        return !u10.O0() && t0(u10);
    }

    public static boolean t0(U u10) {
        if (u10 == null) {
            a(96);
        }
        InterfaceC1169h interfaceC1169hT = u10.N0().t();
        return (interfaceC1169hT instanceof InterfaceC1166e) && r0((InterfaceC1166e) interfaceC1169hT);
    }

    public static boolean u0(InterfaceC1166e interfaceC1166e) {
        if (interfaceC1166e == null) {
            a(108);
        }
        return e(interfaceC1166e, p.a.f8360b) || e(interfaceC1166e, p.a.f8362c);
    }

    public static boolean v0(U u10) {
        return u10 != null && m0(u10, p.a.f8372h);
    }

    public static boolean w0(y0 y0Var, p323ud.d dVar) {
        if (y0Var == null) {
            a(102);
        }
        if (dVar == null) {
            a(103);
        }
        InterfaceC1169h interfaceC1169hT = y0Var.t();
        return (interfaceC1169hT instanceof InterfaceC1166e) && e(interfaceC1169hT, dVar);
    }

    public static boolean x0(U u10) {
        if (u10 == null) {
            a(129);
        }
        return i0(u10, p.a.f8332H0.j());
    }

    public static boolean y0(U u10) {
        if (u10 == null) {
            a(131);
        }
        return i0(u10, p.a.f8336J0.j());
    }

    public static boolean z0(U u10) {
        if (u10 == null) {
            a(132);
        }
        return i0(u10, p.a.f8338K0.j());
    }

    public AbstractC0880f0 B() {
        AbstractC0880f0 abstractC0880f0R = R(m.FLOAT);
        if (abstractC0880f0R == null) {
            a(61);
        }
        return abstractC0880f0R;
    }

    public InterfaceC1166e C(int i10) {
        return p(p.b(i10));
    }

    public AbstractC0880f0 D() {
        AbstractC0880f0 abstractC0880f0R = R(m.INT);
        if (abstractC0880f0R == null) {
            a(59);
        }
        return abstractC0880f0R;
    }

    public InterfaceC1166e E() {
        InterfaceC1166e interfaceC1166eO = o(p.a.f8381l0.l());
        if (interfaceC1166eO == null) {
            a(21);
        }
        return interfaceC1166eO;
    }

    public void E0(F f10) {
        if (f10 == null) {
            a(1);
        }
        this.f8242f.e(new d(f10));
    }

    public AbstractC0880f0 F() {
        AbstractC0880f0 abstractC0880f0R = R(m.LONG);
        if (abstractC0880f0R == null) {
            a(60);
        }
        return abstractC0880f0R;
    }

    public InterfaceC1166e G() {
        return p("Nothing");
    }

    public AbstractC0880f0 H() {
        AbstractC0880f0 abstractC0880f0T = G().t();
        if (abstractC0880f0T == null) {
            a(49);
        }
        return abstractC0880f0T;
    }

    public AbstractC0880f0 I() {
        AbstractC0880f0 abstractC0880f0U0 = i().R0(true);
        if (abstractC0880f0U0 == null) {
            a(52);
        }
        return abstractC0880f0U0;
    }

    public AbstractC0880f0 J() {
        AbstractC0880f0 abstractC0880f0U0 = H().R0(true);
        if (abstractC0880f0U0 == null) {
            a(50);
        }
        return abstractC0880f0U0;
    }

    public InterfaceC1166e K() {
        return p("Number");
    }

    public AbstractC0880f0 L() {
        AbstractC0880f0 abstractC0880f0T = K().t();
        if (abstractC0880f0T == null) {
            a(56);
        }
        return abstractC0880f0T;
    }

    protected Xc.c M() {
        Xc.c.b bVar = Xc.c.b.f10923a;
        if (bVar == null) {
            a(4);
        }
        return bVar;
    }

    public AbstractC0880f0 O(m mVar) {
        if (mVar == null) {
            a(74);
        }
        AbstractC0880f0 abstractC0880f0 = this.f8239c.invoke().f8248a.get(mVar);
        if (abstractC0880f0 == null) {
            a(75);
        }
        return abstractC0880f0;
    }

    public AbstractC0880f0 R(m mVar) {
        if (mVar == null) {
            a(54);
        }
        AbstractC0880f0 abstractC0880f0T = Q(mVar).t();
        if (abstractC0880f0T == null) {
            a(55);
        }
        return abstractC0880f0T;
    }

    public AbstractC0880f0 T() {
        AbstractC0880f0 abstractC0880f0R = R(m.SHORT);
        if (abstractC0880f0R == null) {
            a(58);
        }
        return abstractC0880f0R;
    }

    protected Ld.n U() {
        Ld.n nVar = this.f8242f;
        if (nVar == null) {
            a(6);
        }
        return nVar;
    }

    public InterfaceC1166e V() {
        return p("String");
    }

    public AbstractC0880f0 W() {
        AbstractC0880f0 abstractC0880f0T = V().t();
        if (abstractC0880f0T == null) {
            a(66);
        }
        return abstractC0880f0T;
    }

    public InterfaceC1166e X(int i10) {
        InterfaceC1166e interfaceC1166eO = o(p.f8309s.c(p323ud.f.j(p.d(i10))));
        if (interfaceC1166eO == null) {
            a(18);
        }
        return interfaceC1166eO;
    }

    public InterfaceC1166e Y() {
        return p("Unit");
    }

    public AbstractC0880f0 Z() {
        AbstractC0880f0 abstractC0880f0T = Y().t();
        if (abstractC0880f0T == null) {
            a(65);
        }
        return abstractC0880f0T;
    }

    protected void f(boolean z10) {
        F f10 = new F(f8236g, this.f8242f, this, null);
        this.f8237a = f10;
        f10.O0(Sc.b.f8228a.c().a(this.f8242f, this.f8237a, v(), M(), g(), z10));
        F f11 = this.f8237a;
        f11.W0(f11);
    }

    protected Xc.a g() {
        Xc.a.C0160a c0160a = Xc.a.C0160a.f10921a;
        if (c0160a == null) {
            a(3);
        }
        return c0160a;
    }

    public InterfaceC1166e h() {
        return p("Any");
    }

    public AbstractC0880f0 i() {
        AbstractC0880f0 abstractC0880f0T = h().t();
        if (abstractC0880f0T == null) {
            a(51);
        }
        return abstractC0880f0T;
    }

    public InterfaceC1166e j() {
        return p("Array");
    }

    public U k(U u10) {
        U uA;
        if (u10 == null) {
            a(68);
        }
        if (c0(u10)) {
            if (u10.L0().size() != 1) {
                throw new IllegalStateException();
            }
            U type = u10.L0().get(0).getType();
            if (type == null) {
                a(69);
            }
            return type;
        }
        U uN = M0.n(u10);
        AbstractC0880f0 abstractC0880f0 = this.f8239c.invoke().f8250c.get(uN);
        if (abstractC0880f0 != null) {
            return abstractC0880f0;
        }
        I iH = p383yd.i.h(uN);
        if (iH != null && (uA = A(uN, iH)) != null) {
            return uA;
        }
        throw new IllegalStateException("not array: " + u10);
    }

    public AbstractC0880f0 l(Q0 q10, U u10) {
        if (q10 == null) {
            a(83);
        }
        if (u10 == null) {
            a(84);
        }
        AbstractC0880f0 abstractC0880f0M = m(q10, u10, Wc.h.f10353d.b());
        if (abstractC0880f0M == null) {
            a(85);
        }
        return abstractC0880f0M;
    }

    public AbstractC0880f0 m(Q0 q10, U u10, Wc.h hVar) {
        if (q10 == null) {
            a(79);
        }
        if (u10 == null) {
            a(80);
        }
        if (hVar == null) {
            a(81);
        }
        AbstractC0880f0 abstractC0880f0H = X.h(v0.b(hVar), j(), Collections.singletonList(new G0(q10, u10)));
        if (abstractC0880f0H == null) {
            a(82);
        }
        return abstractC0880f0H;
    }

    public AbstractC0880f0 n() {
        AbstractC0880f0 abstractC0880f0R = R(m.BOOLEAN);
        if (abstractC0880f0R == null) {
            a(64);
        }
        return abstractC0880f0R;
    }

    public InterfaceC1166e o(p323ud.c cVar) {
        if (cVar == null) {
            a(12);
        }
        InterfaceC1166e interfaceC1166eD = C1179s.d(r(), cVar, p065dd.d.FROM_BUILTINS);
        if (interfaceC1166eD == null) {
            a(13);
        }
        return interfaceC1166eD;
    }

    public F r() {
        if (this.f8237a == null) {
            this.f8237a = this.f8238b.invoke();
        }
        F f10 = this.f8237a;
        if (f10 == null) {
            a(7);
        }
        return f10;
    }

    public Fd.k s() {
        Fd.k kVarR = r().W(p.f8283A).r();
        if (kVarR == null) {
            a(11);
        }
        return kVarR;
    }

    public AbstractC0880f0 t() {
        AbstractC0880f0 abstractC0880f0R = R(m.BYTE);
        if (abstractC0880f0R == null) {
            a(57);
        }
        return abstractC0880f0R;
    }

    public AbstractC0880f0 u() {
        AbstractC0880f0 abstractC0880f0R = R(m.CHAR);
        if (abstractC0880f0R == null) {
            a(63);
        }
        return abstractC0880f0R;
    }

    protected Iterable<Xc.b> v() {
        List listSingletonList = Collections.singletonList(new Tc.a(this.f8242f, r()));
        if (listSingletonList == null) {
            a(5);
        }
        return listSingletonList;
    }

    public InterfaceC1166e w() {
        InterfaceC1166e interfaceC1166eO = o(p.a.f8355X);
        if (interfaceC1166eO == null) {
            a(35);
        }
        return interfaceC1166eO;
    }

    public InterfaceC1166e x() {
        return p("Comparable");
    }

    public AbstractC0880f0 y() {
        AbstractC0880f0 abstractC0880f0I = I();
        if (abstractC0880f0I == null) {
            a(53);
        }
        return abstractC0880f0I;
    }

    public AbstractC0880f0 z() {
        AbstractC0880f0 abstractC0880f0R = R(m.DOUBLE);
        if (abstractC0880f0R == null) {
            a(62);
        }
        return abstractC0880f0R;
    }
}
