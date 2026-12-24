package com.facebook.react.devsupport;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;

/* JADX INFO: renamed from: com.facebook.react.devsupport.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DebugOverlayController.java */
/* JADX INFO: loaded from: classes2.dex */
class C1902c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WindowManager f24628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReactContext f24629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FrameLayout f24630c;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.c$a */
    /* JADX INFO: compiled from: DebugOverlayController.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f24631q;

        a(boolean z10) {
            this.f24631q = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f24631q || C1902c.this.f24630c != null) {
                if (this.f24631q || C1902c.this.f24630c == null) {
                    return;
                }
                C1902c.this.f24630c.removeAllViews();
                C1902c.this.f24628a.removeView(C1902c.this.f24630c);
                C1902c.this.f24630c = null;
                return;
            }
            if (!C1902c.g(C1902c.this.f24629b)) {
                M4.a.b("ReactNative", "Wait for overlay permission to be set");
                return;
            }
            C1902c.this.f24630c = new D(C1902c.this.f24629b);
            C1902c.this.f24628a.addView(C1902c.this.f24630c, new WindowManager.LayoutParams(-1, -1, Z.TYPE_SYSTEM_OVERLAY, 24, -3));
        }
    }

    public C1902c(ReactContext reactContext) {
        this.f24629b = reactContext;
        this.f24628a = (WindowManager) reactContext.getSystemService("window");
    }

    private static boolean f(Context context, Intent intent) {
        return intent.resolveActivity(context.getPackageManager()) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g(Context context) {
        return Settings.canDrawOverlays(context);
    }

    public static void h(Context context) {
        if (Settings.canDrawOverlays(context)) {
            return;
        }
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName()));
        intent.setFlags(268435456);
        M4.a.J("ReactNative", "Overlay permissions needs to be granted in order for react native apps to run in dev mode");
        if (f(context, intent)) {
            context.startActivity(intent);
        }
    }

    public void i(boolean z10) {
        UiThreadUtil.runOnUiThread(new a(z10));
    }
}
