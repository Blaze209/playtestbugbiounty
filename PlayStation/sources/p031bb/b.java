package p031bb;

import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: NpConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p031bb.a f22289d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f22290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p031bb.a f22291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Map<String, String>> f22292c;

    /* JADX INFO: compiled from: NpConfig.java */
    static class a implements p031bb.a {
        a() {
        }

        @Override // p031bb.a
        public Future<String> a() {
            return null;
        }

        @Override // p031bb.a
        public Future<String> b() {
            return null;
        }

        @Override // p031bb.a
        public Future<String> c() {
            return null;
        }
    }

    public b() {
        this(null, null, null);
    }

    public p031bb.a a() {
        return this.f22291b;
    }

    public Map<String, Map<String, String>> b() {
        return this.f22292c;
    }

    public e c() {
        return this.f22290a;
    }

    public void d(Map<String, Map<String, String>> map) {
        this.f22292c = map;
    }

    public b(String str, p031bb.a aVar, Map<String, Map<String, String>> map) {
        this.f22290a = new e(str == null ? "e1-np" : str, null, null, 20000, 20000);
        this.f22291b = aVar == null ? f22289d : aVar;
        this.f22292c = map;
    }

    public b(e eVar, p031bb.a aVar) {
        this.f22290a = eVar;
        this.f22291b = aVar;
        this.f22292c = null;
    }
}
