package L;

/* JADX INFO: renamed from: L.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Edge.java */
/* JADX INFO: loaded from: classes.dex */
public class C0839u<T> implements p340w0.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p340w0.a<T> f5351a;

    public void a(p340w0.a<T> aVar) {
        this.f5351a = aVar;
    }

    @Override // p340w0.a
    public void accept(T t10) {
        kotlin.jvm.internal.l.e(this.f5351a, "Listener is not set.");
        this.f5351a.accept(t10);
    }
}
