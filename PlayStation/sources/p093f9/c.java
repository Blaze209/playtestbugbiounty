package p093f9;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FieldDescriptor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Object> f33620b;

    /* JADX INFO: compiled from: FieldDescriptor.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f33621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<Class<?>, Object> f33622b = null;

        b(String str) {
            this.f33621a = str;
        }

        public c a() {
            return new c(this.f33621a, this.f33622b == null ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap(this.f33622b)));
        }

        public <T extends Annotation> b b(T t10) {
            if (this.f33622b == null) {
                this.f33622b = new HashMap();
            }
            this.f33622b.put(t10.annotationType(), t10);
            return this;
        }
    }

    public static b a(String str) {
        return new b(str);
    }

    public static c d(String str) {
        return new c(str, Collections.emptyMap());
    }

    public String b() {
        return this.f33619a;
    }

    public <T extends Annotation> T c(Class<T> cls) {
        return (T) this.f33620b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f33619a.equals(cVar.f33619a) && this.f33620b.equals(cVar.f33620b);
    }

    public int hashCode() {
        return (this.f33619a.hashCode() * 31) + this.f33620b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f33619a + ", properties=" + this.f33620b.values() + "}";
    }

    private c(String str, Map<Class<?>, Object> map) {
        this.f33619a = str;
        this.f33620b = map;
    }
}
