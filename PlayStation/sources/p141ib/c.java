package p141ib;

import Ob.o;
import android.app.Activity;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ActivityClassResolver.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f37063b = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<? extends Activity>, Class<? extends Activity>> f37064a;

    public c(p291sb.c cVar, List<Class<? extends Activity>> list) {
        this.f37064a = cVar.c(list);
        c();
    }

    private void c() {
        for (Map.Entry<Class<? extends Activity>, Class<? extends Activity>> entry : this.f37064a.entrySet()) {
            Class<? extends Activity> key = entry.getKey();
            Class<? extends Activity> value = entry.getValue();
            if (value == null) {
                o.i(f37063b, "[NG] %s --> (not found)", key.getSimpleName());
            } else {
                o.i(f37063b, "[OK] %s --> %s", key.getSimpleName(), value.getSimpleName());
            }
        }
    }

    public Class<? extends Activity> a(Class<? extends Activity> cls) {
        return this.f37064a.get(cls);
    }

    public boolean b() {
        if (!this.f37064a.containsValue(null)) {
            return true;
        }
        o.i(f37063b, "Dependent activity is not found.", new Object[0]);
        return false;
    }
}
