package p044c8;

import java.util.Arrays;

/* JADX INFO: renamed from: c8.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1820n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1816l f22726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C1816l f22727c;

    /* synthetic */ C1820n(String str, C1818m c1818m) {
        C1816l c1816l = new C1816l(null);
        this.f22726b = c1816l;
        this.f22727c = c1816l;
        str.getClass();
        this.f22725a = str;
    }

    public final C1820n a(String str, int i10) {
        String strValueOf = String.valueOf(i10);
        C1812j c1812j = new C1812j(null);
        this.f22727c.f22724c = c1812j;
        this.f22727c = c1812j;
        c1812j.f22723b = strValueOf;
        c1812j.f22722a = "errorCode";
        return this;
    }

    public final C1820n b(String str, Object obj) {
        C1816l c1816l = new C1816l(null);
        this.f22727c.f22724c = c1816l;
        this.f22727c = c1816l;
        c1816l.f22723b = obj;
        c1816l.f22722a = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f22725a);
        sb2.append('{');
        C1816l c1816l = this.f22726b.f22724c;
        String str = "";
        while (c1816l != null) {
            Object obj = c1816l.f22723b;
            sb2.append(str);
            String str2 = c1816l.f22722a;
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
            c1816l = c1816l.f22724c;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
