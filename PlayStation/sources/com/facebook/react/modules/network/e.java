package com.facebook.react.modules.network;

import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactContext;
import java.net.CookieHandler;
import java.net.URI;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ForwardingCookieHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends CookieHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactContext f24898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CookieManager f24899b;

    public e(ReactContext reactContext) {
        this.f24898a = reactContext;
    }

    private void b(String str, String str2) {
        CookieManager cookieManagerF = f();
        if (cookieManagerF != null) {
            cookieManagerF.setCookie(str, str2, null);
        }
    }

    private CookieManager f() {
        if (this.f24899b == null) {
            try {
                this.f24899b = CookieManager.getInstance();
            } catch (IllegalArgumentException | Exception unused) {
                return null;
            }
        }
        return this.f24899b;
    }

    private static boolean g(String str) {
        return str.equalsIgnoreCase("Set-cookie") || str.equalsIgnoreCase("Set-cookie2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(Callback callback, Boolean bool) {
        callback.invoke(bool);
    }

    public void c(String str, List<String> list) {
        CookieManager cookieManagerF = f();
        if (cookieManagerF == null) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            b(str, it.next());
        }
        cookieManagerF.flush();
    }

    public void d(final Callback callback) {
        CookieManager cookieManagerF = f();
        if (cookieManagerF != null) {
            cookieManagerF.removeAllCookies(new ValueCallback() { // from class: com.facebook.react.modules.network.d
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    e.h(callback, (Boolean) obj);
                }
            });
        }
    }

    @Override // java.net.CookieHandler
    public Map<String, List<String>> get(URI uri, Map<String, List<String>> map) {
        CookieManager cookieManagerF = f();
        if (cookieManagerF == null) {
            return Collections.emptyMap();
        }
        String cookie = cookieManagerF.getCookie(uri.toString());
        return TextUtils.isEmpty(cookie) ? Collections.emptyMap() : Collections.singletonMap("Cookie", Collections.singletonList(cookie));
    }

    @Override // java.net.CookieHandler
    public void put(URI uri, Map<String, List<String>> map) {
        String string = uri.toString();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null && g(key)) {
                c(string, entry.getValue());
            }
        }
    }

    public void e() {
    }
}
