package M1;

import G1.C0712m;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p037c1.C;

/* JADX INFO: compiled from: ScriptTagPayloadReader.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f5790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f5791d;

    public d() {
        super(new C0712m());
        this.f5789b = -9223372036854775807L;
        this.f5790c = new long[0];
        this.f5791d = new long[0];
    }

    private static Boolean g(C c10) {
        return Boolean.valueOf(c10.H() == 1);
    }

    private static Object h(C c10, int i10) {
        if (i10 == 0) {
            return j(c10);
        }
        if (i10 == 1) {
            return g(c10);
        }
        if (i10 == 2) {
            return n(c10);
        }
        if (i10 == 3) {
            return l(c10);
        }
        if (i10 == 8) {
            return k(c10);
        }
        if (i10 == 10) {
            return m(c10);
        }
        if (i10 != 11) {
            return null;
        }
        return i(c10);
    }

    private static Date i(C c10) {
        Date date = new Date((long) j(c10).doubleValue());
        c10.V(2);
        return date;
    }

    private static Double j(C c10) {
        return Double.valueOf(Double.longBitsToDouble(c10.A()));
    }

    private static HashMap<String, Object> k(C c10) {
        int iL = c10.L();
        HashMap<String, Object> map = new HashMap<>(iL);
        for (int i10 = 0; i10 < iL; i10++) {
            String strN = n(c10);
            Object objH = h(c10, o(c10));
            if (objH != null) {
                map.put(strN, objH);
            }
        }
        return map;
    }

    private static HashMap<String, Object> l(C c10) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strN = n(c10);
            int iO = o(c10);
            if (iO == 9) {
                return map;
            }
            Object objH = h(c10, iO);
            if (objH != null) {
                map.put(strN, objH);
            }
        }
    }

    private static ArrayList<Object> m(C c10) {
        int iL = c10.L();
        ArrayList<Object> arrayList = new ArrayList<>(iL);
        for (int i10 = 0; i10 < iL; i10++) {
            Object objH = h(c10, o(c10));
            if (objH != null) {
                arrayList.add(objH);
            }
        }
        return arrayList;
    }

    private static String n(C c10) {
        int iN = c10.N();
        int iF = c10.f();
        c10.V(iN);
        return new String(c10.e(), iF, iN);
    }

    private static int o(C c10) {
        return c10.H();
    }

    @Override // M1.e
    protected boolean b(C c10) {
        return true;
    }

    @Override // M1.e
    protected boolean c(C c10, long j10) {
        if (o(c10) != 2 || !"onMetaData".equals(n(c10)) || c10.a() == 0 || o(c10) != 8) {
            return false;
        }
        HashMap<String, Object> mapK = k(c10);
        Object obj = mapK.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f5789b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapK.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f5790c = new long[size];
                this.f5791d = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj5 = list.get(i10);
                    Object obj6 = list2.get(i10);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f5790c = new long[0];
                        this.f5791d = new long[0];
                        break;
                    }
                    this.f5790c[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f5791d[i10] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    public long d() {
        return this.f5789b;
    }

    public long[] e() {
        return this.f5791d;
    }

    public long[] f() {
        return this.f5790c;
    }
}
