package p169k9;

import Y8.e;
import android.content.Context;
import android.util.Base64OutputStream;
import androidx.core.os.m;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p012a9.a;
import p029b9.C1738c;
import p029b9.D;
import p029b9.InterfaceC1739d;
import p029b9.g;
import p029b9.q;
import p199m9.b;
import p213n8.AbstractC3022l;
import p213n8.C3025o;
import p334v9.i;

/* JADX INFO: compiled from: DefaultHeartBeatController.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements i, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<k> f38160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f38161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b<i> f38162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<g> f38163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f38164e;

    private f(final Context context, final String str, Set<g> set, b<i> bVar, Executor executor) {
        this((b<k>) new b() { // from class: k9.d
            @Override // p199m9.b
            public final Object get() {
                return f.j(context, str);
            }
        }, set, executor, bVar, context);
    }

    public static C1738c<f> g() {
        final D dA = D.a(a.class, Executor.class);
        return C1738c.f(f.class, i.class, j.class).b(q.k(Context.class)).b(q.k(e.class)).b(q.m(g.class)).b(q.l(i.class)).b(q.j(dA)).e(new g() { // from class: k9.c
            @Override // p029b9.g
            public final Object a(InterfaceC1739d interfaceC1739d) {
                return f.h(dA, interfaceC1739d);
            }
        }).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f h(D d10, InterfaceC1739d interfaceC1739d) {
        return new f((Context) interfaceC1739d.a(Context.class), ((e) interfaceC1739d.a(e.class)).r(), (Set<g>) interfaceC1739d.e(g.class), (b<i>) interfaceC1739d.d(i.class), (Executor) interfaceC1739d.c(d10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String i() {
        String string;
        synchronized (this) {
            try {
                k kVar = this.f38160a.get();
                List<l> listC = kVar.c();
                kVar.b();
                JSONArray jSONArray = new JSONArray();
                for (int i10 = 0; i10 < listC.size(); i10++) {
                    l lVar = listC.get(i10);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", lVar.c());
                    jSONObject.put("dates", new JSONArray((Collection) lVar.b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k j(Context context, String str) {
        return new k(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void k() {
        synchronized (this) {
            this.f38160a.get().k(System.currentTimeMillis(), this.f38162c.get().a());
        }
        return null;
    }

    @Override // p169k9.i
    public AbstractC3022l<String> a() {
        return !m.a(this.f38161b) ? C3025o.f("") : C3025o.c(this.f38164e, new Callable() { // from class: k9.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f38159a.i();
            }
        });
    }

    @Override // p169k9.j
    public synchronized j.a b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        k kVar = this.f38160a.get();
        if (!kVar.i(jCurrentTimeMillis)) {
            return j.a.NONE;
        }
        kVar.g();
        return j.a.GLOBAL;
    }

    public AbstractC3022l<Void> l() {
        if (this.f38163d.size() <= 0) {
            return C3025o.f(null);
        }
        return !m.a(this.f38161b) ? C3025o.f(null) : C3025o.c(this.f38164e, new Callable() { // from class: k9.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f38155a.k();
            }
        });
    }

    f(b<k> bVar, Set<g> set, Executor executor, b<i> bVar2, Context context) {
        this.f38160a = bVar;
        this.f38163d = set;
        this.f38164e = executor;
        this.f38162c = bVar2;
        this.f38161b = context;
    }
}
