package p353wd;

import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wd.h.b;

/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes3.dex */
final class h<FieldDescriptorType extends b<FieldDescriptorType>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h f48294d = new h(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f48296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f48297c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v<FieldDescriptorType, Object> f48295a = v.o(16);

    /* JADX INFO: compiled from: FieldSet.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f48298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f48299b;

        static {
            int[] iArr = new int[z.b.values().length];
            f48299b = iArr;
            try {
                iArr[z.b.f48398v.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f48299b[z.b.f48399w.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f48299b[z.b.f48400x.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f48299b[z.b.f48401y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f48299b[z.b.f48402z.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f48299b[z.b.f48384A.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f48299b[z.b.f48385B.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f48299b[z.b.f48386C.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f48299b[z.b.f48387D.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f48299b[z.b.f48390G.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f48299b[z.b.f48391H.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f48299b[z.b.f48393J.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f48299b[z.b.f48394K.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f48299b[z.b.f48395L.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f48299b[z.b.f48396M.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f48299b[z.b.f48388E.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f48299b[z.b.f48389F.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f48299b[z.b.f48392I.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[z.c.values().length];
            f48298a = iArr2;
            try {
                iArr2[z.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f48298a[z.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f48298a[z.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f48298a[z.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f48298a[z.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f48298a[z.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f48298a[z.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f48298a[z.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f48298a[z.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        int a();

        boolean c();

        z.b g();

        q.a i(q.a aVar, q qVar);

        z.c r();

        boolean s();
    }

    private h() {
    }

    private Object c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int d(z.b bVar, int i10, Object obj) {
        int iD = f.D(i10);
        if (bVar == z.b.f48388E) {
            iD *= 2;
        }
        return iD + e(bVar, obj);
    }

    private static int e(z.b bVar, Object obj) {
        switch (a.f48299b[bVar.ordinal()]) {
            case 1:
                return f.g(((Double) obj).doubleValue());
            case 2:
                return f.m(((Float) obj).floatValue());
            case 3:
                return f.q(((Long) obj).longValue());
            case 4:
                return f.F(((Long) obj).longValue());
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return f.p(((Integer) obj).intValue());
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return f.k(((Long) obj).longValue());
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return f.j(((Integer) obj).intValue());
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return f.b(((Boolean) obj).booleanValue());
            case 9:
                return f.C((String) obj);
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return obj instanceof d ? f.e((d) obj) : f.c((byte[]) obj);
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return f.E(((Integer) obj).intValue());
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                return f.x(((Integer) obj).intValue());
            case 13:
                return f.y(((Long) obj).longValue());
            case 14:
                return f.z(((Integer) obj).intValue());
            case 15:
                return f.B(((Long) obj).longValue());
            case 16:
                return f.n((q) obj);
            case 17:
                return obj instanceof l ? f.r((l) obj) : f.t((q) obj);
            case 18:
                return obj instanceof j.a ? f.i(((j.a) obj).a()) : f.i(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int f(b<?> bVar, Object obj) {
        z.b bVarG = bVar.g();
        int iA = bVar.a();
        if (!bVar.c()) {
            return d(bVarG, iA, obj);
        }
        int iD = 0;
        if (bVar.s()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iD += e(bVarG, it.next());
            }
            return f.D(iA) + iD + f.v(iD);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iD += d(bVarG, iA, it2.next());
        }
        return iD;
    }

    public static <T extends b<T>> h<T> g() {
        return f48294d;
    }

    static int l(z.b bVar, boolean z10) {
        if (z10) {
            return 2;
        }
        return bVar.d();
    }

    private boolean o(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.r() == z.c.MESSAGE) {
            if (key.c()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((q) it.next()).h()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof q)) {
                    if (value instanceof l) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((q) value).h()) {
                    return false;
                }
            }
        }
        return true;
    }

    private void s(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof l) {
            value = ((l) value).e();
        }
        if (key.c()) {
            Object objH = h(key);
            if (objH == null) {
                objH = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objH).add(c(it.next()));
            }
            this.f48295a.p(key, objH);
            return;
        }
        if (key.r() != z.c.MESSAGE) {
            this.f48295a.p(key, c(value));
            return;
        }
        Object objH2 = h(key);
        if (objH2 == null) {
            this.f48295a.p(key, c(value));
        } else {
            this.f48295a.p(key, key.i(((q) objH2).d(), (q) value).b());
        }
    }

    public static <T extends b<T>> h<T> t() {
        return new h<>();
    }

    public static Object u(e eVar, z.b bVar, boolean z10) {
        switch (a.f48299b[bVar.ordinal()]) {
            case 1:
                return Double.valueOf(eVar.m());
            case 2:
                return Float.valueOf(eVar.q());
            case 3:
                return Long.valueOf(eVar.t());
            case 4:
                return Long.valueOf(eVar.M());
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return Integer.valueOf(eVar.s());
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return Long.valueOf(eVar.p());
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                return Integer.valueOf(eVar.o());
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return Boolean.valueOf(eVar.k());
            case 9:
                return z10 ? eVar.J() : eVar.I();
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                return eVar.l();
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                return Integer.valueOf(eVar.L());
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                return Integer.valueOf(eVar.E());
            case 13:
                return Long.valueOf(eVar.F());
            case 14:
                return Integer.valueOf(eVar.G());
            case 15:
                return Long.valueOf(eVar.H());
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    private static void w(z.b bVar, Object obj) {
        obj.getClass();
        boolean z10 = true;
        boolean z11 = false;
        switch (a.f48298a[bVar.b().ordinal()]) {
            case 1:
                z11 = obj instanceof Integer;
                break;
            case 2:
                z11 = obj instanceof Long;
                break;
            case 3:
                z11 = obj instanceof Float;
                break;
            case 4:
                z11 = obj instanceof Double;
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                z11 = obj instanceof Boolean;
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                z11 = obj instanceof String;
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                if (!(obj instanceof d) && !(obj instanceof byte[])) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                if (!(obj instanceof Integer) && !(obj instanceof j.a)) {
                    z10 = false;
                }
                z11 = z10;
                break;
            case 9:
                if (!(obj instanceof q) && !(obj instanceof l)) {
                    z10 = false;
                }
                z11 = z10;
                break;
        }
        if (!z11) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    private static void x(f fVar, z.b bVar, int i10, Object obj) throws IOException {
        if (bVar == z.b.f48388E) {
            fVar.Y(i10, (q) obj);
        } else {
            fVar.w0(i10, l(bVar, false));
            y(fVar, bVar, obj);
        }
    }

    private static void y(f fVar, z.b bVar, Object obj) throws IOException {
        switch (a.f48299b[bVar.ordinal()]) {
            case 1:
                fVar.R(((Double) obj).doubleValue());
                break;
            case 2:
                fVar.X(((Float) obj).floatValue());
                break;
            case 3:
                fVar.c0(((Long) obj).longValue());
                break;
            case 4:
                fVar.z0(((Long) obj).longValue());
                break;
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                fVar.b0(((Integer) obj).intValue());
                break;
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                fVar.V(((Long) obj).longValue());
                break;
            case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                fVar.U(((Integer) obj).intValue());
                break;
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                fVar.M(((Boolean) obj).booleanValue());
                break;
            case 9:
                fVar.v0((String) obj);
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                if (!(obj instanceof d)) {
                    fVar.N((byte[]) obj);
                } else {
                    fVar.P((d) obj);
                }
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                fVar.y0(((Integer) obj).intValue());
                break;
            case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                fVar.q0(((Integer) obj).intValue());
                break;
            case 13:
                fVar.r0(((Long) obj).longValue());
                break;
            case 14:
                fVar.s0(((Integer) obj).intValue());
                break;
            case 15:
                fVar.u0(((Long) obj).longValue());
                break;
            case 16:
                fVar.Z((q) obj);
                break;
            case 17:
                fVar.e0((q) obj);
                break;
            case 18:
                if (!(obj instanceof j.a)) {
                    fVar.T(((Integer) obj).intValue());
                } else {
                    fVar.T(((j.a) obj).a());
                }
                break;
        }
    }

    public static void z(b<?> bVar, Object obj, f fVar) throws IOException {
        z.b bVarG = bVar.g();
        int iA = bVar.a();
        if (!bVar.c()) {
            if (obj instanceof l) {
                x(fVar, bVarG, iA, ((l) obj).e());
                return;
            } else {
                x(fVar, bVarG, iA, obj);
                return;
            }
        }
        List list = (List) obj;
        if (!bVar.s()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                x(fVar, bVarG, iA, it.next());
            }
            return;
        }
        fVar.w0(iA, 2);
        Iterator it2 = list.iterator();
        int iE = 0;
        while (it2.hasNext()) {
            iE += e(bVarG, it2.next());
        }
        fVar.o0(iE);
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            y(fVar, bVarG, it3.next());
        }
    }

    public void a(FieldDescriptorType fielddescriptortype, Object obj) {
        List arrayList;
        if (!fielddescriptortype.c()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        w(fielddescriptortype.g(), obj);
        Object objH = h(fielddescriptortype);
        if (objH == null) {
            arrayList = new ArrayList();
            this.f48295a.p(fielddescriptortype, arrayList);
        } else {
            arrayList = (List) objH;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h<FieldDescriptorType> clone() {
        h<FieldDescriptorType> hVarT = t();
        for (int i10 = 0; i10 < this.f48295a.j(); i10++) {
            Map.Entry<K, Object> entryI = this.f48295a.i(i10);
            hVarT.v((b) entryI.getKey(), entryI.getValue());
        }
        Iterator it = this.f48295a.k().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            hVarT.v((b) entry.getKey(), entry.getValue());
        }
        hVarT.f48297c = this.f48297c;
        return hVarT;
    }

    public Object h(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f48295a.get(fielddescriptortype);
        return obj instanceof l ? ((l) obj).e() : obj;
    }

    public Object i(FieldDescriptorType fielddescriptortype, int i10) {
        if (!fielddescriptortype.c()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objH = h(fielddescriptortype);
        if (objH != null) {
            return ((List) objH).get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public int j(FieldDescriptorType fielddescriptortype) {
        if (!fielddescriptortype.c()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objH = h(fielddescriptortype);
        if (objH == null) {
            return 0;
        }
        return ((List) objH).size();
    }

    public int k() {
        int iF = 0;
        for (int i10 = 0; i10 < this.f48295a.j(); i10++) {
            Map.Entry<K, Object> entryI = this.f48295a.i(i10);
            iF += f((b) entryI.getKey(), entryI.getValue());
        }
        Iterator it = this.f48295a.k().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iF += f((b) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    public boolean m(FieldDescriptorType fielddescriptortype) {
        if (fielddescriptortype.c()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f48295a.get(fielddescriptortype) != null;
    }

    public boolean n() {
        for (int i10 = 0; i10 < this.f48295a.j(); i10++) {
            if (!o(this.f48295a.i(i10))) {
                return false;
            }
        }
        Iterator it = this.f48295a.k().iterator();
        while (it.hasNext()) {
            if (!o((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<FieldDescriptorType, Object>> p() {
        return this.f48297c ? new l.c(this.f48295a.entrySet().iterator()) : this.f48295a.entrySet().iterator();
    }

    public void q() {
        if (this.f48296b) {
            return;
        }
        this.f48295a.n();
        this.f48296b = true;
    }

    public void r(h<FieldDescriptorType> hVar) {
        for (int i10 = 0; i10 < hVar.f48295a.j(); i10++) {
            s(hVar.f48295a.i(i10));
        }
        Iterator it = hVar.f48295a.k().iterator();
        while (it.hasNext()) {
            s((Map.Entry) it.next());
        }
    }

    public void v(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.c()) {
            w(fielddescriptortype.g(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                w(fielddescriptortype.g(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof l) {
            this.f48297c = true;
        }
        this.f48295a.p(fielddescriptortype, obj);
    }

    private h(boolean z10) {
        q();
    }
}
