package p060d8;

import java.util.Arrays;

/* JADX INFO: renamed from: d8.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2131y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f31083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2129w f31084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C2129w f31085c;

    /* synthetic */ C2131y(String str, C2130x c2130x) {
        C2129w c2129w = new C2129w();
        this.f31084b = c2129w;
        this.f31085c = c2129w;
        str.getClass();
        this.f31083a = str;
    }

    public final C2131y a(String str, Object obj) {
        C2129w c2129w = new C2129w();
        this.f31085c.f31082c = c2129w;
        this.f31085c = c2129w;
        c2129w.f31081b = obj;
        c2129w.f31080a = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f31083a);
        sb2.append('{');
        C2129w c2129w = this.f31084b.f31082c;
        String str = "";
        while (c2129w != null) {
            Object obj = c2129w.f31081b;
            sb2.append(str);
            String str2 = c2129w.f31080a;
            if (str2 != null) {
                sb2.append(str2);
                sb2.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            c2129w = c2129w.f31082c;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
