package p085f1;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: HttpDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f32481a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f32482b;

    public synchronized void a(Map<String, String> map) {
        this.f32482b = null;
        this.f32481a.clear();
        this.f32481a.putAll(map);
    }

    public synchronized Map<String, String> b() {
        try {
            if (this.f32482b == null) {
                this.f32482b = Collections.unmodifiableMap(new HashMap(this.f32481a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f32482b;
    }
}
