package R7;

import M7.C0858h;
import M7.C0860j;
import android.os.Parcel;
import app.notifee.core.event.NotificationEvent;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public interface b<I, O> {
        Object b(Object obj);
    }

    protected static final Object p(C0109a c0109a, Object obj) {
        return c0109a.f7814D != null ? c0109a.A(obj) : obj;
    }

    private static final void r(StringBuilder sb2, C0109a c0109a, Object obj) {
        int i10 = c0109a.f7816u;
        if (i10 == 11) {
            Class cls = c0109a.f7811A;
            C0860j.l(cls);
            sb2.append(((a) cls.cast(obj)).toString());
        } else {
            if (i10 != 7) {
                sb2.append(obj);
                return;
            }
            sb2.append("\"");
            sb2.append(T7.j.a((String) obj));
            sb2.append("\"");
        }
    }

    public abstract Map<String, C0109a<?, ?>> a();

    protected Object b(C0109a c0109a) {
        String str = c0109a.f7820y;
        if (c0109a.f7811A == null) {
            return c(str);
        }
        C0860j.q(c(str) == null, "Concrete field shouldn't be value object: %s", c0109a.f7820y);
        try {
            return getClass().getMethod("get" + Character.toUpperCase(str.charAt(0)) + str.substring(1), new Class[0]).invoke(this, new Object[0]);
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    protected abstract Object c(String str);

    protected boolean g(C0109a c0109a) {
        if (c0109a.f7818w != 11) {
            return i(c0109a.f7820y);
        }
        if (c0109a.f7819x) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    protected abstract boolean i(String str);

    public String toString() {
        Map<String, C0109a<?, ?>> mapA = a();
        StringBuilder sb2 = new StringBuilder(100);
        for (String str : mapA.keySet()) {
            C0109a<?, ?> c0109a = mapA.get(str);
            if (g(c0109a)) {
                Object objP = p(c0109a, b(c0109a));
                if (sb2.length() == 0) {
                    sb2.append("{");
                } else {
                    sb2.append(",");
                }
                sb2.append("\"");
                sb2.append(str);
                sb2.append("\":");
                if (objP != null) {
                    switch (c0109a.f7818w) {
                        case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                            sb2.append("\"");
                            sb2.append(T7.c.a((byte[]) objP));
                            sb2.append("\"");
                            break;
                        case 9:
                            sb2.append("\"");
                            sb2.append(T7.c.b((byte[]) objP));
                            sb2.append("\"");
                            break;
                        case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                            T7.k.a(sb2, (HashMap) objP);
                            break;
                        default:
                            if (c0109a.f7817v) {
                                ArrayList arrayList = (ArrayList) objP;
                                sb2.append("[");
                                int size = arrayList.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    if (i10 > 0) {
                                        sb2.append(",");
                                    }
                                    Object obj = arrayList.get(i10);
                                    if (obj != null) {
                                        r(sb2, c0109a, obj);
                                    }
                                }
                                sb2.append("]");
                            } else {
                                r(sb2, c0109a, objP);
                            }
                            break;
                    }
                } else {
                    sb2.append("null");
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.append("}");
        } else {
            sb2.append("{}");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: R7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class C0109a<I, O> extends N7.a {
        public static final d CREATOR = new d();

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        protected final Class f7811A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        protected final String f7812B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private h f7813C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private final b f7814D;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f7815q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        protected final int f7816u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        protected final boolean f7817v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        protected final int f7818w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        protected final boolean f7819x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        protected final String f7820y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        protected final int f7821z;

        C0109a(int i10, int i11, boolean z10, int i12, boolean z11, String str, int i13, String str2, Q7.b bVar) {
            this.f7815q = i10;
            this.f7816u = i11;
            this.f7817v = z10;
            this.f7818w = i12;
            this.f7819x = z11;
            this.f7820y = str;
            this.f7821z = i13;
            if (str2 == null) {
                this.f7811A = null;
                this.f7812B = null;
            } else {
                this.f7811A = c.class;
                this.f7812B = str2;
            }
            if (bVar == null) {
                this.f7814D = null;
            } else {
                this.f7814D = bVar.p();
            }
        }

        public static C0109a<byte[], byte[]> i(String str, int i10) {
            return new C0109a<>(8, false, 8, false, str, i10, null, null);
        }

        public static <T extends a> C0109a<T, T> p(String str, int i10, Class<T> cls) {
            return new C0109a<>(11, false, 11, false, str, i10, cls, null);
        }

        public static <T extends a> C0109a<ArrayList<T>, ArrayList<T>> r(String str, int i10, Class<T> cls) {
            return new C0109a<>(11, true, 11, true, str, i10, cls, null);
        }

        public static C0109a<Integer, Integer> s(String str, int i10) {
            return new C0109a<>(0, false, 0, false, str, i10, null, null);
        }

        public static C0109a<String, String> t(String str, int i10) {
            return new C0109a<>(7, false, 7, false, str, i10, null, null);
        }

        public static C0109a<ArrayList<String>, ArrayList<String>> w(String str, int i10) {
            return new C0109a<>(7, true, 7, true, str, i10, null, null);
        }

        public final Object A(Object obj) {
            C0860j.l(this.f7814D);
            return this.f7814D.b(obj);
        }

        final String B() {
            String str = this.f7812B;
            if (str == null) {
                return null;
            }
            return str;
        }

        public final Map C() {
            C0860j.l(this.f7812B);
            C0860j.l(this.f7813C);
            return (Map) C0860j.l(this.f7813C.p(this.f7812B));
        }

        public final void D(h hVar) {
            this.f7813C = hVar;
        }

        public final boolean E() {
            return this.f7814D != null;
        }

        public final String toString() {
            C0858h.a aVarA = C0858h.d(this).a("versionCode", Integer.valueOf(this.f7815q)).a("typeIn", Integer.valueOf(this.f7816u)).a("typeInArray", Boolean.valueOf(this.f7817v)).a("typeOut", Integer.valueOf(this.f7818w)).a("typeOutArray", Boolean.valueOf(this.f7819x)).a("outputFieldName", this.f7820y).a("safeParcelFieldId", Integer.valueOf(this.f7821z)).a("concreteTypeName", B());
            Class cls = this.f7811A;
            if (cls != null) {
                aVarA.a("concreteType.class", cls.getCanonicalName());
            }
            b bVar = this.f7814D;
            if (bVar != null) {
                aVarA.a("converterName", bVar.getClass().getCanonicalName());
            }
            return aVarA.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int i11 = this.f7815q;
            int iA = N7.c.a(parcel);
            N7.c.k(parcel, 1, i11);
            N7.c.k(parcel, 2, this.f7816u);
            N7.c.c(parcel, 3, this.f7817v);
            N7.c.k(parcel, 4, this.f7818w);
            N7.c.c(parcel, 5, this.f7819x);
            N7.c.s(parcel, 6, this.f7820y, false);
            N7.c.k(parcel, 7, x());
            N7.c.s(parcel, 8, B(), false);
            N7.c.q(parcel, 9, y(), i10, false);
            N7.c.b(parcel, iA);
        }

        public int x() {
            return this.f7821z;
        }

        final Q7.b y() {
            b bVar = this.f7814D;
            if (bVar == null) {
                return null;
            }
            return Q7.b.i(bVar);
        }

        protected C0109a(int i10, boolean z10, int i11, boolean z11, String str, int i12, Class cls, b bVar) {
            this.f7815q = 1;
            this.f7816u = i10;
            this.f7817v = z10;
            this.f7818w = i11;
            this.f7819x = z11;
            this.f7820y = str;
            this.f7821z = i12;
            this.f7811A = cls;
            if (cls == null) {
                this.f7812B = null;
            } else {
                this.f7812B = cls.getCanonicalName();
            }
            this.f7814D = bVar;
        }
    }
}
