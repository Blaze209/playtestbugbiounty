package M7;

import android.util.Log;

/* JADX INFO: renamed from: M7.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0854d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5946b;

    public C0854d(String str) {
        this(str, null);
    }

    private final String g(String str) {
        String str2 = this.f5946b;
        return str2 == null ? str : str2.concat(str);
    }

    public boolean a(int i10) {
        return Log.isLoggable(this.f5945a, i10);
    }

    public void b(String str, String str2) {
        if (a(3)) {
            Log.d(str, g(str2));
        }
    }

    public void c(String str, String str2) {
        if (a(6)) {
            Log.e(str, g(str2));
        }
    }

    public void d(String str, String str2, Throwable th) {
        if (a(6)) {
            Log.e(str, g(str2), th);
        }
    }

    public void e(String str, String str2) {
        if (a(2)) {
            Log.v(str, g(str2));
        }
    }

    public void f(String str, String str2) {
        if (a(5)) {
            Log.w(str, g(str2));
        }
    }

    public C0854d(String str, String str2) {
        C0860j.m(str, "log tag cannot be null");
        C0860j.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f5945a = str;
        this.f5946b = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
