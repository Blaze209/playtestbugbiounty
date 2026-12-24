package G1;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: GaplessInfoHolder.java */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f2688c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2689a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2690b = -1;

    private boolean b(String str) {
        Matcher matcher = f2688c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i10 = Integer.parseInt((String) p037c1.S.l(matcher.group(1)), 16);
            int i11 = Integer.parseInt((String) p037c1.S.l(matcher.group(2)), 16);
            if (i10 <= 0 && i11 <= 0) {
                return false;
            }
            this.f2689a = i10;
            this.f2690b = i11;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean a() {
        return (this.f2689a == -1 || this.f2690b == -1) ? false : true;
    }

    public boolean c(Z0.H h10) {
        for (int i10 = 0; i10 < h10.i(); i10++) {
            Z0.H.b bVarG = h10.g(i10);
            if (bVarG instanceof U1.e) {
                U1.e eVar = (U1.e) bVarG;
                if ("iTunSMPB".equals(eVar.f9375v) && b(eVar.f9376w)) {
                    return true;
                }
            } else if (bVarG instanceof U1.k) {
                U1.k kVar = (U1.k) bVarG;
                if ("com.apple.iTunes".equals(kVar.f9388u) && "iTunSMPB".equals(kVar.f9389v) && b(kVar.f9390w)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}
