package p031bb;

import java.util.Map;

/* JADX INFO: compiled from: NpContext.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f22294a;

    public d(b bVar) {
        d(bVar);
    }

    public a a() {
        return this.f22294a.a();
    }

    public Map<String, Map<String, String>> b() {
        return this.f22294a.b();
    }

    public e c() {
        return this.f22294a.c();
    }

    protected void d(b bVar) {
        if (bVar != null) {
            this.f22294a = bVar;
        } else {
            e();
        }
    }

    protected void e() {
        this.f22294a = new b();
    }
}
