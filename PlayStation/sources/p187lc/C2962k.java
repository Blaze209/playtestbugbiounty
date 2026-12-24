package p187lc;

import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: lc.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BranchPartnerParameters.java */
/* JADX INFO: loaded from: classes2.dex */
public class C2962k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f39462b = Pattern.compile("\\p{XDigit}+");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, ConcurrentHashMap<String, String>> f39463a = new ConcurrentHashMap<>();

    private void b(String str, String str2, String str3) {
        h(str3).put(str, str2);
    }

    void a(String str, String str2) {
        if (g(str2)) {
            b(str, str2, "fb");
        } else {
            C2961j.j("Invalid partner parameter passed. Value must be a SHA 256 hash.");
        }
    }

    void c(String str, String str2) {
        if (g(str2)) {
            b(str, str2, "snap");
        } else {
            C2961j.j("Invalid partner parameter passed. Value must be a SHA 256 hash.");
        }
    }

    ConcurrentHashMap<String, ConcurrentHashMap<String, String>> d() {
        return this.f39463a;
    }

    void e() {
        this.f39463a.clear();
    }

    boolean f(String str) {
        if (str == null) {
            return false;
        }
        if (str.length() == 0) {
            return true;
        }
        return f39462b.matcher(str).matches();
    }

    boolean g(String str) {
        return str != null && str.length() == 64 && f(str);
    }

    ConcurrentHashMap<String, String> h(String str) {
        ConcurrentHashMap<String, String> concurrentHashMap = this.f39463a.get(str);
        if (concurrentHashMap != null) {
            return concurrentHashMap;
        }
        ConcurrentHashMap<String, String> concurrentHashMap2 = new ConcurrentHashMap<>();
        this.f39463a.put(str, concurrentHashMap2);
        return concurrentHashMap2;
    }
}
