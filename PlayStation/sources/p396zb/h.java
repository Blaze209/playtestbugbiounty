package p396zb;

import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, Object> f50768a = new HashMap<>();

    /* JADX INFO: compiled from: Response.java */
    public interface a<T> {
    }

    public Integer a() {
        return (Integer) b("CW0", null);
    }

    public <T> T b(String str, T t10) {
        return this.f50768a.containsKey(str) ? (T) this.f50768a.get(str) : t10;
    }

    public void c(int i10) {
        e("CW0", Integer.valueOf(i10));
    }

    public Bundle d() {
        Bundle bundle = new Bundle();
        Integer numA = a();
        if (numA != null) {
            bundle.putInt("9qz", numA.intValue());
        }
        return bundle;
    }

    public <T> void e(String str, T t10) {
        this.f50768a.put(str, t10);
    }
}
