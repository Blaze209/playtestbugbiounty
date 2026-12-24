package L4;

import java.util.Arrays;

/* JADX INFO: compiled from: Objects.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: compiled from: Objects.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0074a f5592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0074a f5593c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f5594d;

        /* JADX INFO: renamed from: L4.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Objects.java */
        private static final class C0074a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f5595a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f5596b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            C0074a f5597c;

            private C0074a() {
            }
        }

        private C0074a d() {
            C0074a c0074a = new C0074a();
            this.f5593c.f5597c = c0074a;
            this.f5593c = c0074a;
            return c0074a;
        }

        private a e(String str, Object obj) {
            C0074a c0074aD = d();
            c0074aD.f5596b = obj;
            c0074aD.f5595a = (String) k.g(str);
            return this;
        }

        public a a(String str, int i10) {
            return e(str, String.valueOf(i10));
        }

        public a b(String str, Object obj) {
            return e(str, obj);
        }

        public a c(String str, boolean z10) {
            return e(str, String.valueOf(z10));
        }

        public String toString() {
            boolean z10 = this.f5594d;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(this.f5591a);
            sb2.append('{');
            String str = "";
            for (C0074a c0074a = this.f5592b.f5597c; c0074a != null; c0074a = c0074a.f5597c) {
                Object obj = c0074a.f5596b;
                if (!z10 || obj != null) {
                    sb2.append(str);
                    String str2 = c0074a.f5595a;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                }
            }
            sb2.append('}');
            return sb2.toString();
        }

        private a(String str) {
            C0074a c0074a = new C0074a();
            this.f5592b = c0074a;
            this.f5593c = c0074a;
            this.f5594d = false;
            this.f5591a = (String) k.g(str);
        }
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static a b(Object obj) {
        return new a(obj.getClass().getSimpleName());
    }
}
