package p092f8;

import java.util.Arrays;

/* JADX INFO: renamed from: f8.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:language-id-common@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2211f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E0 f32974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private E0 f32975c;

    /* synthetic */ C2211f1(String str, B b10) {
        E0 e10 = new E0(null);
        this.f32974b = e10;
        this.f32975c = e10;
        str.getClass();
        this.f32973a = str;
    }

    public final C2211f1 a(String str, float f10) {
        String strValueOf = String.valueOf(f10);
        C2198d0 c2198d0 = new C2198d0(null);
        this.f32975c.f32598c = c2198d0;
        this.f32975c = c2198d0;
        c2198d0.f32597b = strValueOf;
        c2198d0.f32596a = "confidence";
        return this;
    }

    public final C2211f1 b(String str, Object obj) {
        E0 e10 = new E0(null);
        this.f32975c.f32598c = e10;
        this.f32975c = e10;
        e10.f32597b = obj;
        e10.f32596a = "languageTag";
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f32973a);
        sb2.append('{');
        E0 e10 = this.f32974b.f32598c;
        String str = "";
        while (e10 != null) {
            Object obj = e10.f32597b;
            sb2.append(str);
            String str2 = e10.f32596a;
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
            e10 = e10.f32598c;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
