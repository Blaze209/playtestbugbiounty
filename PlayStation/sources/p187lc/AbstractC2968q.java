package p187lc;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p187lc.AbstractC2968q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: lc.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BranchUrlBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2968q<T extends AbstractC2968q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected JSONObject f39495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f39496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f39497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f39498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f39499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f39500f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected ArrayList<String> f39503i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Context f39506l;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f39501g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f39502h = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f39505k = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected C2955d f39504j = C2955d.V();

    protected AbstractC2968q(Context context) {
        this.f39506l = context.getApplicationContext();
    }

    public T a(String str, Object obj) {
        try {
            if (this.f39495a == null) {
                this.f39495a = new JSONObject();
            }
            this.f39495a.put(str, obj);
        } catch (JSONException e10) {
            C2961j.j("Caught JSONException" + e10.getMessage());
        }
        return this;
    }

    public T b(List<String> list) {
        if (this.f39503i == null) {
            this.f39503i = new ArrayList<>();
        }
        this.f39503i.addAll(list);
        return this;
    }

    protected void c(C2955d.InterfaceC0449d interfaceC0449d) {
        if (this.f39504j != null) {
            this.f39504j.J(new D(this.f39506l, this.f39500f, this.f39501g, this.f39502h, this.f39503i, this.f39496b, this.f39497c, this.f39498d, this.f39499e, this.f39495a, interfaceC0449d, true, this.f39505k));
        } else {
            if (interfaceC0449d != null) {
                interfaceC0449d.a(null, new C2958g("session has not been initialized", -101));
            }
            C2961j.j("Warning: User session has not been initialized");
        }
    }

    protected String d() {
        if (this.f39504j == null) {
            return null;
        }
        return this.f39504j.J(new D(this.f39506l, this.f39500f, this.f39501g, this.f39502h, this.f39503i, this.f39496b, this.f39497c, this.f39498d, this.f39499e, this.f39495a, null, false, this.f39505k));
    }
}
