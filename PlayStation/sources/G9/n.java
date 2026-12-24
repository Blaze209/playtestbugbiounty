package G9;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;
import p029b9.C1738c;
import p029b9.InterfaceC1739d;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1738c<?> f3401b = C1738c.e(n.class).b(p029b9.q.k(C0728i.class)).b(p029b9.q.k(Context.class)).e(new p029b9.g() { // from class: G9.F
        @Override // p029b9.g
        public final Object a(InterfaceC1739d interfaceC1739d) {
            return new n((Context) interfaceC1739d.a(Context.class));
        }
    }).d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f3402a;

    public n(Context context) {
        this.f3402a = context;
    }

    public synchronized String a() {
        String string = b().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        b().edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }

    protected final SharedPreferences b() {
        return this.f3402a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
