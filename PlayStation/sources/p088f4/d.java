package p088f4;

import Z3.v;
import p284s4.j;

/* JADX INFO: compiled from: SimpleResource.java */
/* JADX INFO: loaded from: classes.dex */
public class d<T> implements v<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final T f32555q;

    public d(T t10) {
        this.f32555q = (T) j.d(t10);
    }

    @Override // Z3.v
    public final int a() {
        return 1;
    }

    @Override // Z3.v
    public Class<T> b() {
        return (Class<T>) this.f32555q.getClass();
    }

    @Override // Z3.v
    public final T get() {
        return this.f32555q;
    }

    @Override // Z3.v
    public void recycle() {
    }
}
