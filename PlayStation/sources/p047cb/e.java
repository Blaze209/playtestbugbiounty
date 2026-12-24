package p047cb;

import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: NpResponse.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<String>> f22807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f22809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final URL f22810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f22811f;

    public e(URL url, String str, int i10, Map<String, List<String>> map, String str2, String str3) {
        this.f22810e = url;
        this.f22811f = str;
        this.f22806a = i10;
        this.f22807b = map;
        this.f22808c = str2;
        this.f22809d = str3;
    }

    public String a() {
        return this.f22808c;
    }

    public String b() {
        return this.f22809d;
    }

    public Map<String, List<String>> c() {
        return this.f22807b;
    }

    public String d() {
        return this.f22811f;
    }

    public URL e() {
        return this.f22810e;
    }

    public int f() {
        return this.f22806a;
    }

    public boolean g() {
        int i10 = this.f22806a;
        return 200 <= i10 && i10 <= 299;
    }
}
