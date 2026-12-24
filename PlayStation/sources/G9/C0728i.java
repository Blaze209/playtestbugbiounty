package G9;

import M7.C0860j;
import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.concurrent.Executor;
import p029b9.C1738c;
import p213n8.C3024n;

/* JADX INFO: renamed from: G9.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public class C0728i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f3355b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C0728i f3356c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p029b9.n f3357a;

    private C0728i() {
    }

    public static C0728i c() {
        C0728i c0728i;
        synchronized (f3355b) {
            C0860j.p(f3356c != null, "MlKitContext has not been initialized");
            c0728i = (C0728i) C0860j.l(f3356c);
        }
        return c0728i;
    }

    public static C0728i d(Context context) {
        C0728i c0728iE;
        synchronized (f3355b) {
            c0728iE = e(context, C3024n.f40786a);
        }
        return c0728iE;
    }

    public static C0728i e(Context context, Executor executor) {
        C0728i c0728i;
        synchronized (f3355b) {
            C0860j.p(f3356c == null, "MlKitContext is already initialized");
            C0728i c0728i2 = new C0728i();
            f3356c = c0728i2;
            Context contextF = f(context);
            p029b9.n nVarE = p029b9.n.k(executor).d(p029b9.f.c(contextF, MlKitComponentDiscoveryService.class).b()).b(C1738c.s(contextF, Context.class, new Class[0])).b(C1738c.s(c0728i2, C0728i.class, new Class[0])).e();
            c0728i2.f3357a = nVarE;
            nVarE.n(true);
            c0728i = f3356c;
        }
        return c0728i;
    }

    private static Context f(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    public <T> T a(Class<T> cls) {
        C0860j.p(f3356c == this, "MlKitContext has been deleted");
        C0860j.l(this.f3357a);
        return (T) this.f3357a.a(cls);
    }

    public Context b() {
        return (Context) a(Context.class);
    }
}
