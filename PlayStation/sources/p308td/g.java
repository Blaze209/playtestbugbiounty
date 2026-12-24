package p308td;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p277rc.I;
import p277rc.IndexedValue;
import p278rd.c;

/* JADX INFO: compiled from: JvmNameResolverBase.kt */
/* JADX INFO: loaded from: classes3.dex */
public class g implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f46870d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f46871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<String> f46872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<String, Integer> f46873g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f46874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Integer> f46875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<sd.a.e.c> f46876c;

    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: JvmNameResolverBase.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46877a;

        static {
            int[] iArr = new int[sd.a.e.c.EnumC0530c.values().length];
            try {
                iArr[sd.a.e.c.EnumC0530c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sd.a.e.c.EnumC0530c.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[sd.a.e.c.EnumC0530c.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f46877a = iArr;
        }
    }

    static {
        String strP0 = C3181o.p0(C3181o.o('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        f46871e = strP0;
        List<String> listO = C3181o.o(strP0 + "/Any", strP0 + "/Nothing", strP0 + "/Unit", strP0 + "/Throwable", strP0 + "/Number", strP0 + "/Byte", strP0 + "/Double", strP0 + "/Float", strP0 + "/Int", strP0 + "/Long", strP0 + "/Short", strP0 + "/Boolean", strP0 + "/Char", strP0 + "/CharSequence", strP0 + "/String", strP0 + "/Comparable", strP0 + "/Enum", strP0 + "/Array", strP0 + "/ByteArray", strP0 + "/DoubleArray", strP0 + "/FloatArray", strP0 + "/IntArray", strP0 + "/LongArray", strP0 + "/ShortArray", strP0 + "/BooleanArray", strP0 + "/CharArray", strP0 + "/Cloneable", strP0 + "/Annotation", strP0 + "/collections/Iterable", strP0 + "/collections/MutableIterable", strP0 + "/collections/Collection", strP0 + "/collections/MutableCollection", strP0 + "/collections/List", strP0 + "/collections/MutableList", strP0 + "/collections/Set", strP0 + "/collections/MutableSet", strP0 + "/collections/Map", strP0 + "/collections/MutableMap", strP0 + "/collections/Map.Entry", strP0 + "/collections/MutableMap.MutableEntry", strP0 + "/collections/Iterator", strP0 + "/collections/MutableIterator", strP0 + "/collections/ListIterator", strP0 + "/collections/MutableListIterator");
        f46872f = listO;
        Iterable<IndexedValue> iterableV0 = C3181o.V0(listO);
        LinkedHashMap linkedHashMap = new LinkedHashMap(Lc.g.d(I.d(C3181o.w(iterableV0, 10)), 16));
        for (IndexedValue indexedValue : iterableV0) {
            linkedHashMap.put((String) indexedValue.d(), Integer.valueOf(indexedValue.c()));
        }
        f46873g = linkedHashMap;
    }

    public g(String[] strings, Set<Integer> localNameIndices, List<sd.a.e.c> records) {
        l.g(strings, "strings");
        l.g(localNameIndices, "localNameIndices");
        l.g(records, "records");
        this.f46874a = strings;
        this.f46875b = localNameIndices;
        this.f46876c = records;
    }

    @Override // p278rd.c
    public String a(int i10) {
        return getString(i10);
    }

    @Override // p278rd.c
    public boolean b(int i10) {
        return this.f46875b.contains(Integer.valueOf(i10));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // p278rd.c
    public String getString(int i10) {
        String strSubstring;
        sd.a.e.c cVar = this.f46876c.get(i10);
        if (cVar.R()) {
            strSubstring = cVar.K();
        } else if (cVar.P()) {
            List<String> list = f46872f;
            int size = list.size();
            int iG = cVar.G();
            if (iG < 0 || iG >= size) {
                strSubstring = this.f46874a[i10];
            } else {
                strSubstring = list.get(cVar.G());
            }
        } else {
            strSubstring = this.f46874a[i10];
        }
        if (cVar.M() >= 2) {
            List<Integer> listN = cVar.N();
            l.d(listN);
            Integer num = listN.get(0);
            Integer num2 = listN.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strSubstring.length()) {
                l.d(strSubstring);
                l.d(num);
                int iIntValue = num.intValue();
                l.d(num2);
                strSubstring = strSubstring.substring(iIntValue, num2.intValue());
                l.f(strSubstring, "substring(...)");
            }
        }
        String strA = strSubstring;
        if (cVar.I() >= 2) {
            List<Integer> listJ = cVar.J();
            l.d(listJ);
            Integer num3 = listJ.get(0);
            Integer num4 = listJ.get(1);
            l.d(strA);
            strA = Zd.l.A(strA, (char) num3.intValue(), (char) num4.intValue(), false, 4, null);
        }
        String strA2 = strA;
        sd.a.e.c.EnumC0530c enumC0530cF = cVar.F();
        if (enumC0530cF == null) {
            enumC0530cF = sd.a.e.c.EnumC0530c.NONE;
        }
        int i11 = b.f46877a[enumC0530cF.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                l.d(strA2);
                strA2 = Zd.l.A(strA2, '$', '.', false, 4, null);
            } else {
                if (i11 != 3) {
                    throw new p262qc.l();
                }
                if (strA2.length() >= 2) {
                    l.d(strA2);
                    strA2 = strA2.substring(1, strA2.length() - 1);
                    l.f(strA2, "substring(...)");
                }
                String str = strA2;
                l.d(str);
                strA2 = Zd.l.A(str, '$', '.', false, 4, null);
            }
        }
        l.d(strA2);
        return strA2;
    }
}
