package com.facebook.react;

import android.view.KeyEvent;
import android.view.View;
import app.notifee.core.event.LogEvent;
import com.facebook.react.bridge.WritableNativeMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.react.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactAndroidHWInputDeviceHelper.java */
/* JADX INFO: loaded from: classes2.dex */
class C2000w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Integer, String> f26093c = p058d6.d.a().b(23, "select").b(66, "select").b(62, "select").b(85, "playPause").b(89, "rewind").b(90, "fastForward").b(86, "stop").b(87, "next").b(88, "previous").b(19, "up").b(22, "right").b(20, "down").b(21, "left").b(165, LogEvent.LEVEL_INFO).b(82, "menu").a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26094a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Z f26095b;

    C2000w(Z z10) {
        this.f26095b = z10;
    }

    private void b(String str, int i10) {
        c(str, i10, -1);
    }

    private void c(String str, int i10, int i11) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("eventType", str);
        writableNativeMap.putInt("eventKeyAction", i11);
        if (i10 != -1) {
            writableNativeMap.putInt("tag", i10);
        }
        this.f26095b.r("onHWKeyEvent", writableNativeMap);
    }

    public void a() {
        int i10 = this.f26094a;
        if (i10 != -1) {
            b("blur", i10);
        }
        this.f26094a = -1;
    }

    public void d(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        int action = keyEvent.getAction();
        if (action == 1 || action == 0) {
            Map<Integer, String> map = f26093c;
            if (map.containsKey(Integer.valueOf(keyCode))) {
                c(map.get(Integer.valueOf(keyCode)), this.f26094a, action);
            }
        }
    }

    public void e(View view) {
        if (this.f26094a == view.getId()) {
            return;
        }
        int i10 = this.f26094a;
        if (i10 != -1) {
            b("blur", i10);
        }
        this.f26094a = view.getId();
        b("focus", view.getId());
    }
}
