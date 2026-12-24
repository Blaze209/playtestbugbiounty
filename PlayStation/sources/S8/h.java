package S8;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MoreObjects.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: compiled from: MoreObjects.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f7957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f7958c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f7959d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f7960e;

        /* JADX INFO: compiled from: MoreObjects.java */
        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f7961a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f7962b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            a f7963c;

            a() {
            }
        }

        private a a() {
            a aVar = new a();
            this.f7958c.f7963c = aVar;
            this.f7958c = aVar;
            return aVar;
        }

        private b b(Object obj) {
            a().f7962b = obj;
            return this;
        }

        private static boolean d(Object obj) {
            if (obj instanceof CharSequence) {
                return ((CharSequence) obj).length() == 0;
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof k) {
                return !((k) obj).a();
            }
            return obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        public b c(Object obj) {
            return b(obj);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002c  */
        /* JADX WARN: Code duplicated, block: B:13:0x0033  */
        /* JADX WARN: Code duplicated, block: B:18:0x0059  */
        public String toString() {
            String str;
            boolean z10 = this.f7959d;
            boolean z11 = this.f7960e;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f7956a);
            sb2.append('{');
            String str2 = "";
            for (a aVar = this.f7957b.f7963c; aVar != null; aVar = aVar.f7963c) {
                Object obj = aVar.f7962b;
                if (obj == null) {
                    if (!z10) {
                        sb2.append(str2);
                        str = aVar.f7961a;
                        if (str != null) {
                            sb2.append(str);
                            sb2.append('=');
                        }
                        if (obj == null && obj.getClass().isArray()) {
                            String strDeepToString = Arrays.deepToString(new Object[]{obj});
                            sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                        } else {
                            sb2.append(obj);
                        }
                        str2 = ", ";
                    }
                } else if (!z11 || !d(obj)) {
                    sb2.append(str2);
                    str = aVar.f7961a;
                    if (str != null) {
                        sb2.append(str);
                        sb2.append('=');
                    }
                    if (obj == null) {
                        sb2.append(obj);
                    } else {
                        sb2.append(obj);
                    }
                    str2 = ", ";
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        private b(String str) {
            a aVar = new a();
            this.f7957b = aVar;
            this.f7958c = aVar;
            this.f7959d = false;
            this.f7960e = false;
            this.f7956a = (String) n.j(str);
        }
    }

    public static <T> T a(T t10, T t11) {
        if (t10 != null) {
            return t10;
        }
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static b b(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
