package p328v3;

import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: A11yOrderLinking.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f47790b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, b> f47791a = new HashMap();

    private a() {
    }

    public static synchronized a b() {
        try {
            if (f47790b == null) {
                f47790b = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f47790b;
    }

    public void a(View view, String str, int i10) {
        b bVar = this.f47791a.get(str);
        if (bVar == null) {
            bVar = new b();
            this.f47791a.put(str, bVar);
        }
        bVar.a(view, i10);
    }

    public void c(View view, String str, int i10) {
        b bVar = this.f47791a.get(str);
        if (bVar != null) {
            bVar.e(view, i10);
        }
    }

    public void d(String str, int i10) {
        b bVar = this.f47791a.get(str);
        if (bVar == null) {
            return;
        }
        bVar.f(i10);
    }
}
