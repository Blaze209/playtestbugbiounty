package p154j9;

import p029b9.C;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: classes2.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<T> f37631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f37632b;

    public a(Class<T> cls, T t10) {
        this.f37631a = (Class) C.b(cls);
        this.f37632b = (T) C.b(t10);
    }

    public Class<T> a() {
        return this.f37631a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f37631a, this.f37632b);
    }
}
