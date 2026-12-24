package p366xb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: SsoServicePersistentStorage.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f49654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p306tb.a f49655b;

    public a(Context context) {
        this.f49654a = context;
        this.f49655b = new p306tb.a(context);
    }

    @SuppressLint({"ApplySharedPref"})
    private void e(Set<String> set) {
        if (set == null) {
            return;
        }
        f().edit().putStringSet("2R1", set).commit();
    }

    private SharedPreferences f() {
        return Mb.a.f(this.f49654a, "edl", 0);
    }

    public String a() {
        return f().getString("zIa", "");
    }

    @SuppressLint({"ApplySharedPref"})
    public void b(int i10) {
        String strA = a();
        f().edit().remove("zIa").commit();
        e(this.f49655b.b(g(), i10, strA, null));
    }

    @SuppressLint({"ApplySharedPref"})
    public void c(int i10, String str) {
        String strA = a();
        f().edit().putString("zIa", str).commit();
        e(this.f49655b.b(g(), i10, strA, str));
    }

    @SuppressLint({"ApplySharedPref"})
    public void d(String str) {
        HashSet hashSet = new HashSet(g());
        hashSet.add(str);
        f().edit().putStringSet("2R1", hashSet).commit();
    }

    public Set<String> g() {
        return f().getStringSet("2R1", new HashSet());
    }
}
