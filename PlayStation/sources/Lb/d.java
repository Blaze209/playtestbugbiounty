package Lb;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: VersaOAuthClientOption.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends Jb.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f5644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f5645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f5646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f5647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap<String, String> f5648h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HashMap<String, String> f5649i = new HashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final HashMap<String, String> f5650j = new HashMap<>();

    Map<String, String> c() {
        return this.f5648h;
    }

    Map<String, String> d() {
        return this.f5650j;
    }

    Map<String, String> e() {
        return this.f5649i;
    }

    public boolean f(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return str2.equals(this.f5648h.get(str));
    }

    public String g() {
        return this.f5647g;
    }

    public String h() {
        return this.f5645e;
    }

    public String i() {
        return this.f5646f;
    }

    public String j() {
        return this.f5644d;
    }

    public void k(String str) {
        this.f5647g = str;
    }

    public void l(Bundle bundle) {
        this.f5648h.clear();
        this.f5648h.putAll(Ob.b.a(bundle));
    }

    public void m(Map<String, String> map) {
        this.f5648h.clear();
        this.f5648h.putAll(map);
    }

    public void n(String str) {
        this.f5645e = str;
    }

    public void o(String str) {
        this.f5646f = str;
    }

    public void p(Map<String, String> map) {
        this.f5650j.clear();
        this.f5650j.putAll(map);
    }

    public void q(Bundle bundle) {
        if (bundle != null) {
            Bundle bundle2 = bundle.getBundle("3OC");
            if (bundle2 != null) {
                l(bundle2);
            }
            Bundle bundle3 = bundle.getBundle("k0m");
            if (bundle3 != null) {
                s(bundle3);
            }
        }
    }

    public void r(String str) {
        this.f5644d = str;
    }

    public void s(Bundle bundle) {
        this.f5649i.clear();
        this.f5649i.putAll(Ob.b.a(bundle));
    }

    public void t(Map<String, String> map) {
        this.f5649i.clear();
        this.f5649i.putAll(map);
    }
}
