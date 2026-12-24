package p202mc;

import android.content.Context;
import org.json.JSONObject;
import p187lc.C;
import p187lc.C2955d;
import p187lc.K;
import p187lc.y;

/* JADX INFO: compiled from: ServerRequestCreateQRCode.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends C {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private JSONObject f40292j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final y f40293k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f40294l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Context f40295m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a.d f40296n;

    protected b(y yVar, JSONObject jSONObject, Context context, a.d dVar) {
        super(y.QRCode, jSONObject, context);
        this.f40294l = 0L;
        this.f40295m = context;
        this.f40293k = yVar;
        this.f40292j = jSONObject;
        this.f40296n = dVar;
    }

    @Override // p187lc.C
    public void c() {
        this.f40296n = null;
    }

    @Override // p187lc.C
    public void o(int i10, String str) {
        this.f40296n.onFailure(new Exception("Failed server request: " + i10 + str));
    }

    @Override // p187lc.C
    public boolean q() {
        return false;
    }

    @Override // p187lc.C
    public void v() {
        this.f40294l = System.currentTimeMillis();
    }

    @Override // p187lc.C
    public void w(K k10, C2955d c2955d) {
        this.f40296n.a(k10);
    }

    @Override // p187lc.C
    protected boolean y() {
        return true;
    }
}
