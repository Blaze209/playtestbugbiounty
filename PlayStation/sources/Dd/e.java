package Dd;

import Sc.m;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: JvmPrimitiveType.java */
/* JADX INFO: loaded from: classes3.dex */
public enum e {
    BOOLEAN(m.BOOLEAN, "boolean", "Z", "java.lang.Boolean"),
    CHAR(m.CHAR, "char", "C", "java.lang.Character"),
    BYTE(m.BYTE, "byte", "B", "java.lang.Byte"),
    SHORT(m.SHORT, "short", "S", "java.lang.Short"),
    INT(m.INT, "int", "I", "java.lang.Integer"),
    FLOAT(m.FLOAT, "float", "F", "java.lang.Float"),
    LONG(m.LONG, "long", "J", "java.lang.Long"),
    DOUBLE(m.DOUBLE, "double", "D", "java.lang.Double");


    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final Map<String, e> f1657F = new HashMap();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final Map<m, e> f1658G = new EnumMap(m.class);

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final Map<String, e> f1659H = new HashMap();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final Set<String> f1660I = new HashSet();

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final Map<String, String> f1661J = new HashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m f1666q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f1667u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f1668v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p323ud.c f1669w;

    static {
        for (e eVar : values()) {
            f1657F.put(eVar.h(), eVar);
            f1658G.put(eVar.j(), eVar);
            f1659H.put(eVar.f(), eVar);
            String strReplace = eVar.f1669w.b().replace('.', '/');
            f1660I.add(strReplace);
            f1661J.put(strReplace, "(" + eVar.f1668v + ")L" + strReplace + ";");
        }
    }

    e(m mVar, String str, String str2, String str3) {
        if (mVar == null) {
            b(8);
        }
        if (str == null) {
            b(9);
        }
        if (str2 == null) {
            b(10);
        }
        if (str3 == null) {
            b(11);
        }
        this.f1666q = mVar;
        this.f1667u = str;
        this.f1668v = str2;
        this.f1669w = new p323ud.c(str3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    private static /* synthetic */ void b(int i10) {
        String str;
        int i11;
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 13:
                case 14:
                case 15:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 13:
                case 14:
                case 15:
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
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "methodDescriptor";
                break;
            case 3:
            case 9:
                objArr[0] = "name";
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[0] = "type";
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                objArr[0] = "desc";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                objArr[0] = "primitiveType";
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[0] = "wrapperClassName";
                break;
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                    objArr[1] = "getPrimitiveType";
                    break;
                case 13:
                    objArr[1] = "getJavaKeywordName";
                    break;
                case 14:
                    objArr[1] = "getDesc";
                    break;
                case 15:
                    objArr[1] = "getWrapperFqName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                    break;
            }
        } else {
            objArr[1] = "get";
        }
        switch (i10) {
            case 1:
            case 2:
                objArr[2] = "isBoxingMethodDescriptor";
                break;
            case 3:
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                objArr[2] = "get";
                break;
            case 4:
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
            case 13:
            case 14:
            case 15:
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                objArr[2] = "getByDesc";
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
            case 9:
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "isWrapperClassInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 6) {
            switch (i10) {
                case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                case 13:
                case 14:
                case 15:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static e d(m mVar) {
        if (mVar == null) {
            b(5);
        }
        e eVar = f1658G.get(mVar);
        if (eVar == null) {
            b(6);
        }
        return eVar;
    }

    public static e e(String str) {
        if (str == null) {
            b(3);
        }
        e eVar = f1657F.get(str);
        if (eVar != null) {
            return eVar;
        }
        throw new AssertionError("Non-primitive type name passed: " + str);
    }

    public String f() {
        String str = this.f1668v;
        if (str == null) {
            b(14);
        }
        return str;
    }

    public String h() {
        String str = this.f1667u;
        if (str == null) {
            b(13);
        }
        return str;
    }

    public m j() {
        m mVar = this.f1666q;
        if (mVar == null) {
            b(12);
        }
        return mVar;
    }

    public p323ud.c k() {
        p323ud.c cVar = this.f1669w;
        if (cVar == null) {
            b(15);
        }
        return cVar;
    }
}
