package Gb;

import java.net.HttpURLConnection;
import java.net.ProtocolException;

/* JADX INFO: compiled from: NpHttpRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f3438c;

    protected f(String str) {
        this.f3437b = str;
    }

    void h(HttpURLConnection httpURLConnection) throws ProtocolException {
        httpURLConnection.setRequestMethod(l());
        httpURLConnection.setDoInput(i());
        httpURLConnection.setDoOutput(j());
        c cVar = this.f3438c;
        if (cVar != null) {
            httpURLConnection.setRequestProperty("Content-Type", cVar.b());
        }
        for (d dVar : e()) {
            httpURLConnection.setRequestProperty(dVar.a(), dVar.b());
        }
    }

    protected abstract boolean i();

    protected abstract boolean j();

    c k() {
        return this.f3438c;
    }

    protected abstract String l();

    public String m() {
        return this.f3437b;
    }

    public void n(c cVar) {
        this.f3438c = cVar;
    }
}
