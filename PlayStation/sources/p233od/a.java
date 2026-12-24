package p233od;

import Lc.g;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p277rc.C3175i;
import p277rc.C3181o;
import p277rc.I;
import p308td.e;

/* JADX INFO: compiled from: KotlinClassHeader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumC0474a f42078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f42079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f42080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f42081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f42082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f42083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f42084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f42085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f42086i;

    /* JADX INFO: renamed from: od.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KotlinClassHeader.kt */
    public enum EnumC0474a {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);


        /* JADX INFO: renamed from: D, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f42090D = p382yc.a.a(b());

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final C0475a f42091u = new C0475a(null);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final Map<Integer, EnumC0474a> f42092v;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f42097q;

        /* JADX INFO: renamed from: od.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KotlinClassHeader.kt */
        public static final class C0475a {
            public /* synthetic */ C0475a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final EnumC0474a a(int i10) {
                EnumC0474a enumC0474a = (EnumC0474a) EnumC0474a.f42092v.get(Integer.valueOf(i10));
                return enumC0474a == null ? EnumC0474a.UNKNOWN : enumC0474a;
            }

            private C0475a() {
            }
        }

        static {
            EnumC0474a[] enumC0474aArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(g.d(I.d(enumC0474aArrValues.length), 16));
            for (EnumC0474a enumC0474a : enumC0474aArrValues) {
                linkedHashMap.put(Integer.valueOf(enumC0474a.f42097q), enumC0474a);
            }
            f42092v = linkedHashMap;
        }

        EnumC0474a(int i10) {
            this.f42097q = i10;
        }

        public static final EnumC0474a e(int i10) {
            return f42091u.a(i10);
        }
    }

    public a(EnumC0474a kind, e metadataVersion, String[] strArr, String[] strArr2, String[] strArr3, String str, int i10, String str2, byte[] bArr) {
        l.g(kind, "kind");
        l.g(metadataVersion, "metadataVersion");
        this.f42078a = kind;
        this.f42079b = metadataVersion;
        this.f42080c = strArr;
        this.f42081d = strArr2;
        this.f42082e = strArr3;
        this.f42083f = str;
        this.f42084g = i10;
        this.f42085h = str2;
        this.f42086i = bArr;
    }

    private final boolean h(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public final String[] a() {
        return this.f42080c;
    }

    public final String[] b() {
        return this.f42081d;
    }

    public final EnumC0474a c() {
        return this.f42078a;
    }

    public final e d() {
        return this.f42079b;
    }

    public final String e() {
        String str = this.f42083f;
        if (this.f42078a == EnumC0474a.MULTIFILE_CLASS_PART) {
            return str;
        }
        return null;
    }

    public final List<String> f() {
        String[] strArr = this.f42080c;
        if (this.f42078a != EnumC0474a.MULTIFILE_CLASS) {
            strArr = null;
        }
        List<String> listE = strArr != null ? C3175i.e(strArr) : null;
        return listE == null ? C3181o.l() : listE;
    }

    public final String[] g() {
        return this.f42082e;
    }

    public final boolean i() {
        return h(this.f42084g, 2);
    }

    public final boolean j() {
        return h(this.f42084g, 16) && !h(this.f42084g, 32);
    }

    public String toString() {
        return this.f42078a + " version=" + this.f42079b;
    }
}
