package Ld;

/* JADX INFO: compiled from: SingleThreadValue.java */
/* JADX INFO: loaded from: classes3.dex */
class l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f5700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f5701b = Thread.currentThread();

    l(T t10) {
        this.f5700a = t10;
    }

    public T a() {
        if (b()) {
            return this.f5700a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    public boolean b() {
        return this.f5701b == Thread.currentThread();
    }
}
