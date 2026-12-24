package p030ba;

/* JADX INFO: compiled from: WebSocketException.java */
/* JADX INFO: loaded from: classes2.dex */
public class T extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final S f22205q;

    public T(S s10, String str) {
        super(str);
        this.f22205q = s10;
    }

    public S a() {
        return this.f22205q;
    }

    public T(S s10, String str, Throwable th) {
        super(str, th);
        this.f22205q = s10;
    }
}
