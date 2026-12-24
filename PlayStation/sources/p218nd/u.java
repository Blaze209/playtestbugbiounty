package p218nd;

import Dd.d;
import Dd.e;
import Sc.m;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
final class u implements t<s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f41027a = new u();

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41028a;

        static {
            int[] iArr = new int[m.values().length];
            try {
                iArr[m.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[m.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[m.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[m.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[m.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[m.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f41028a = iArr;
        }
    }

    private u() {
    }

    @Override // p218nd.t
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public s e(s possiblyPrimitiveType) {
        l.g(possiblyPrimitiveType, "possiblyPrimitiveType");
        if (!(possiblyPrimitiveType instanceof s.d)) {
            return possiblyPrimitiveType;
        }
        s.d dVar = (s.d) possiblyPrimitiveType;
        if (dVar.i() == null) {
            return possiblyPrimitiveType;
        }
        String strF = d.c(dVar.i().k()).f();
        l.f(strF, "getInternalName(...)");
        return d(strF);
    }

    @Override // p218nd.t
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public s c(String representation) {
        e eVar;
        l.g(representation, "representation");
        representation.length();
        char cCharAt = representation.charAt(0);
        e[] eVarArrValues = e.values();
        int length = eVarArrValues.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                eVar = null;
                break;
            }
            eVar = eVarArrValues[i10];
            if (eVar.f().charAt(0) == cCharAt) {
                break;
            }
            i10++;
        }
        if (eVar != null) {
            return new s.d(eVar);
        }
        if (cCharAt == 'V') {
            return new s.d(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            l.f(strSubstring, "substring(...)");
            return new s.a(c(strSubstring));
        }
        if (cCharAt == 'L') {
            Zd.l.P(representation, ';', false, 2, null);
        }
        String strSubstring2 = representation.substring(1, representation.length() - 1);
        l.f(strSubstring2, "substring(...)");
        return new s.c(strSubstring2);
    }

    @Override // p218nd.t
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public s.c d(String internalName) {
        l.g(internalName, "internalName");
        return new s.c(internalName);
    }

    @Override // p218nd.t
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public s a(m primitiveType) {
        l.g(primitiveType, "primitiveType");
        switch (a.f41028a[primitiveType.ordinal()]) {
            case 1:
                return s.f41015a.a();
            case 2:
                return s.f41015a.c();
            case 3:
                return s.f41015a.b();
            case 4:
                return s.f41015a.h();
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return s.f41015a.f();
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return s.f41015a.e();
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return s.f41015a.g();
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return s.f41015a.d();
            default:
                throw new p262qc.l();
        }
    }

    @Override // p218nd.t
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public s f() {
        return d("java/lang/Class");
    }

    @Override // p218nd.t
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String b(s type) {
        String strF;
        l.g(type, "type");
        if (type instanceof s.a) {
            return '[' + b(((s.a) type).i());
        }
        if (type instanceof s.d) {
            e eVarI = ((s.d) type).i();
            return (eVarI == null || (strF = eVarI.f()) == null) ? "V" : strF;
        }
        if (!(type instanceof s.c)) {
            throw new p262qc.l();
        }
        return 'L' + ((s.c) type).i() + ';';
    }
}
