package Tc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f8850c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final g f8851d = new g(C3181o.o(f.a.f8846e, f.d.f8849e, f.b.f8847e, f.c.f8848e));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<f> f8852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<p323ud.c, List<f>> f8853b;

    /* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a() {
            return g.f8851d;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: FunctionTypeKindExtractor.kt */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f8854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f8855b;

        public b(f kind, int i10) {
            l.g(kind, "kind");
            this.f8854a = kind;
            this.f8855b = i10;
        }

        public final f a() {
            return this.f8854a;
        }

        public final int b() {
            return this.f8855b;
        }

        public final f c() {
            return this.f8854a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return l.c(this.f8854a, bVar.f8854a) && this.f8855b == bVar.f8855b;
        }

        public int hashCode() {
            return (this.f8854a.hashCode() * 31) + Integer.hashCode(this.f8855b);
        }

        public String toString() {
            return "KindWithArity(kind=" + this.f8854a + ", arity=" + this.f8855b + ')';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(List<? extends f> kinds) {
        l.g(kinds, "kinds");
        this.f8852a = kinds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : kinds) {
            p323ud.c cVarB = ((f) obj).b();
            Object arrayList = linkedHashMap.get(cVarB);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(cVarB, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f8853b = linkedHashMap;
    }

    private final Integer d(String str) {
        if (str.length() == 0) {
            return null;
        }
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int iCharAt = str.charAt(i11) - '0';
            if (iCharAt < 0 || iCharAt >= 10) {
                return null;
            }
            i10 = (i10 * 10) + iCharAt;
        }
        return Integer.valueOf(i10);
    }

    public final f b(p323ud.c packageFqName, String className) {
        l.g(packageFqName, "packageFqName");
        l.g(className, "className");
        b bVarC = c(packageFqName, className);
        if (bVarC != null) {
            return bVarC.c();
        }
        return null;
    }

    public final b c(p323ud.c packageFqName, String className) {
        l.g(packageFqName, "packageFqName");
        l.g(className, "className");
        List<f> list = this.f8853b.get(packageFqName);
        if (list == null) {
            return null;
        }
        for (f fVar : list) {
            if (Zd.l.H(className, fVar.a(), false, 2, null)) {
                String strSubstring = className.substring(fVar.a().length());
                l.f(strSubstring, "substring(...)");
                Integer numD = d(strSubstring);
                if (numD != null) {
                    return new b(fVar, numD.intValue());
                }
            }
        }
        return null;
    }
}
