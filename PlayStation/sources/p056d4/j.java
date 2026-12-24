package p056d4;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LazyHeaders.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, List<i>> f30886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map<String, String> f30887d;

    /* JADX INFO: compiled from: LazyHeaders.java */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f30888d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map<String, List<i>> f30889e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f30890a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, List<i>> f30891b = f30889e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f30892c = true;

        static {
            String strG = g();
            f30888d = strG;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strG)) {
                map.put("User-Agent", Collections.singletonList(new b(strG)));
            }
            f30889e = Collections.unmodifiableMap(map);
        }

        private Map<String, List<i>> d() {
            HashMap map = new HashMap(this.f30891b.size());
            for (Map.Entry<String, List<i>> entry : this.f30891b.entrySet()) {
                map.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return map;
        }

        private void e() {
            if (this.f30890a) {
                this.f30890a = false;
                this.f30891b = d();
            }
        }

        private List<i> f(String str) {
            List<i> list = this.f30891b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f30891b.put(str, arrayList);
            return arrayList;
        }

        static String g() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb2 = new StringBuilder(property.length());
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = property.charAt(i10);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append('?');
                }
            }
            return sb2.toString();
        }

        public a a(String str, i iVar) {
            if (this.f30892c && "User-Agent".equalsIgnoreCase(str)) {
                return h(str, iVar);
            }
            e();
            f(str).add(iVar);
            return this;
        }

        public a b(String str, String str2) {
            return a(str, new b(str2));
        }

        public j c() {
            this.f30890a = true;
            return new j(this.f30891b);
        }

        public a h(String str, i iVar) {
            e();
            if (iVar == null) {
                this.f30891b.remove(str);
            } else {
                List<i> listF = f(str);
                listF.clear();
                listF.add(iVar);
            }
            if (this.f30892c && "User-Agent".equalsIgnoreCase(str)) {
                this.f30892c = false;
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: LazyHeaders.java */
    static final class b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f30893a;

        b(String str) {
            this.f30893a = str;
        }

        @Override // p056d4.i
        public String a() {
            return this.f30893a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f30893a.equals(((b) obj).f30893a);
            }
            return false;
        }

        public int hashCode() {
            return this.f30893a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f30893a + "'}";
        }
    }

    j(Map<String, List<i>> map) {
        this.f30886c = Collections.unmodifiableMap(map);
    }

    private String b(List<i> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strA = list.get(i10).a();
            if (!TextUtils.isEmpty(strA)) {
                sb2.append(strA);
                if (i10 != list.size() - 1) {
                    sb2.append(',');
                }
            }
        }
        return sb2.toString();
    }

    private Map<String, String> c() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<i>> entry : this.f30886c.entrySet()) {
            String strB = b(entry.getValue());
            if (!TextUtils.isEmpty(strB)) {
                map.put(entry.getKey(), strB);
            }
        }
        return map;
    }

    @Override // p056d4.h
    public Map<String, String> a() {
        if (this.f30887d == null) {
            synchronized (this) {
                try {
                    if (this.f30887d == null) {
                        this.f30887d = Collections.unmodifiableMap(c());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f30887d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f30886c.equals(((j) obj).f30886c);
        }
        return false;
    }

    public int hashCode() {
        return this.f30886c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f30886c + '}';
    }
}
