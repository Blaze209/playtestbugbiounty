package p187lc;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ServerRequestGetLATD.java */
/* JADX INFO: loaded from: classes2.dex */
public class E extends C {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f39264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f39265k;

    /* JADX INFO: compiled from: ServerRequestGetLATD.java */
    public interface a {
        void a(JSONObject jSONObject, C2958g c2958g);
    }

    E(Context context, y yVar, a aVar, int i10) {
        super(context, yVar);
        this.f39264j = aVar;
        this.f39265k = i10;
        JSONObject jSONObject = new JSONObject();
        try {
            E(jSONObject);
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException " + e10.getMessage());
        }
        M(context, jSONObject);
    }

    @Override // p187lc.C
    protected boolean H() {
        return true;
    }

    protected int Q() {
        return this.f39265k;
    }

    @Override // p187lc.C
    public void c() {
        this.f39264j = null;
    }

    @Override // p187lc.C
    public C.a h() {
        return C.a.V1_LATD;
    }

    @Override // p187lc.C
    public void o(int i10, String str) {
        a aVar = this.f39264j;
        if (aVar != null) {
            aVar.a(null, new C2958g("Failed to get last attributed touch data", i10));
        }
    }

    @Override // p187lc.C
    public boolean q() {
        return false;
    }

    @Override // p187lc.C
    public void w(K k10, C2955d c2955d) {
        a aVar = this.f39264j;
        if (aVar == null) {
            return;
        }
        if (k10 != null) {
            aVar.a(k10.c(), null);
        } else {
            o(-116, "Failed to get last attributed touch data");
        }
    }
}
