package p060d8;

/* JADX INFO: renamed from: d8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
final class C2114g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f31054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f31055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f31056c;

    C2114g(Object obj, Object obj2, Object obj3) {
        this.f31054a = obj;
        this.f31055b = obj2;
        this.f31056c = obj3;
    }

    final IllegalArgumentException a() {
        Object obj = this.f31056c;
        Object obj2 = this.f31055b;
        Object obj3 = this.f31054a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + "=" + String.valueOf(obj2) + " and " + String.valueOf(obj3) + "=" + String.valueOf(obj));
    }
}
