package p358x3;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TextDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C3295j f49384b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f49383a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f49386d = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final L f49385c = null;

    public d0(C3295j c3295j) {
        this.f49384b = c3295j;
    }

    private void d() {
        C3295j c3295j = this.f49384b;
        if (c3295j != null) {
            c3295j.invalidate();
        }
        L l10 = this.f49385c;
        if (l10 != null) {
            l10.invalidateSelf();
        }
    }

    public String b(String str, String str2) {
        return a(str2);
    }

    public final String c(String str, String str2) {
        if (this.f49386d && this.f49383a.containsKey(str2)) {
            return this.f49383a.get(str2);
        }
        String strB = b(str, str2);
        if (this.f49386d) {
            this.f49383a.put(str2, strB);
        }
        return strB;
    }

    public void e(String str, String str2) {
        this.f49383a.put(str, str2);
        d();
    }

    public String a(String str) {
        return str;
    }
}
