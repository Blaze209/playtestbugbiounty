package p380ya;

/* JADX INFO: compiled from: WebViewEventEmitter.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f50058a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f50059b = null;

    public void a(com.facebook.react.uimanager.events.d dVar) {
        c cVar;
        if (!this.f50058a || (cVar = this.f50059b) == null) {
            return;
        }
        cVar.a(dVar);
    }

    public void b(boolean z10) {
        this.f50058a = z10;
    }

    public void c(c cVar) {
        this.f50059b = cVar;
    }
}
