package U2;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import java.io.PrintStream;

/* JADX INFO: compiled from: SingleShareIntent.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f9409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f9410g;

    public n(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.f9409f = null;
        this.f9410g = null;
    }

    @Override // U2.m
    public void l(ReadableMap readableMap) {
        String strI;
        PrintStream printStream = System.out;
        printStream.println(h());
        if (h() != null || b() != null || i() != null) {
            if (m.k(h(), this.f9404a)) {
                printStream.println("INSTALLED");
                if (a() != null) {
                    f().setComponent(new ComponentName(h(), a()));
                } else {
                    f().setPackage(h());
                }
                super.l(readableMap);
                return;
            }
            printStream.println("NOT INSTALLED");
            if (b() != null) {
                strI = b().replace("{url}", m.o(readableMap.getString("url"))).replace("{message}", m.o(readableMap.getString("message")));
            } else {
                strI = i() != null ? i() : "";
            }
            n(new Intent(new Intent("android.intent.action.VIEW", Uri.parse(strI))));
        }
        super.l(readableMap);
    }

    @Override // U2.m
    protected void m() {
        p(null);
    }

    protected void p(ReadableMap readableMap) {
        if (!this.f9408e.hasKey("forceDialog") || !this.f9408e.getBoolean("forceDialog")) {
            f().addFlags(268435456);
            this.f9404a.startActivity(f());
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putBoolean("success", true);
            writableMapCreateMap.putString("message", f().getPackage());
            p.b(writableMapCreateMap);
            return;
        }
        Activity currentActivity = this.f9404a.getCurrentActivity();
        if (currentActivity == null) {
            p.a("Something went wrong");
            return;
        }
        if (readableMap != null && !m.j("social", readableMap)) {
            throw new IllegalArgumentException("social is empty");
        }
        if (p.d()) {
            Intent intentCreateChooser = Intent.createChooser(f(), this.f9406c, p.c(this.f9404a));
            intentCreateChooser.addFlags(1073741824);
            currentActivity.startActivityForResult(intentCreateChooser, 16845);
            return;
        }
        Intent intentCreateChooser2 = Intent.createChooser(f(), this.f9406c);
        intentCreateChooser2.addFlags(1073741824);
        currentActivity.startActivityForResult(intentCreateChooser2, 16845);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putBoolean("success", true);
        writableMapCreateMap2.putString("message", "OK");
        p.b(writableMapCreateMap2);
    }
}
