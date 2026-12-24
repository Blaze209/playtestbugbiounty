package P4;

import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: OOMSoftReference.java */
/* JADX INFO: loaded from: classes.dex */
public class f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SoftReference<T> f7118a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    SoftReference<T> f7119b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    SoftReference<T> f7120c = null;

    public void a() {
        SoftReference<T> softReference = this.f7118a;
        if (softReference != null) {
            softReference.clear();
            this.f7118a = null;
        }
        SoftReference<T> softReference2 = this.f7119b;
        if (softReference2 != null) {
            softReference2.clear();
            this.f7119b = null;
        }
        SoftReference<T> softReference3 = this.f7120c;
        if (softReference3 != null) {
            softReference3.clear();
            this.f7120c = null;
        }
    }

    public T b() {
        SoftReference<T> softReference = this.f7118a;
        if (softReference == null) {
            return null;
        }
        return softReference.get();
    }

    public void c(T t10) {
        this.f7118a = new SoftReference<>(t10);
        this.f7119b = new SoftReference<>(t10);
        this.f7120c = new SoftReference<>(t10);
    }
}
