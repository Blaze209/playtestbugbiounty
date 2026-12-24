package O7;

import M7.C0854d;
import android.util.Log;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0854d f6618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6619d;

    public a(String str, String... strArr) {
        String string;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            string = sb2.toString();
        }
        this.f6617b = string;
        this.f6616a = str;
        this.f6618c = new C0854d(str);
        int i10 = 2;
        while (i10 <= 7 && !Log.isLoggable(this.f6616a, i10)) {
            i10++;
        }
        this.f6619d = i10;
    }

    public void a(String str, Object... objArr) {
        if (d(3)) {
            Log.d(this.f6616a, c(str, objArr));
        }
    }

    public void b(String str, Object... objArr) {
        Log.e(this.f6616a, c(str, objArr));
    }

    protected String c(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f6617b.concat(str);
    }

    public boolean d(int i10) {
        return this.f6619d <= i10;
    }

    public void e(String str, Object... objArr) {
        Log.w(this.f6616a, c(str, objArr));
    }
}
