package com.playstation.ssowebview;

import android.net.Uri;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SsoWebViewCookieManager extends ReactContextBaseJavaModule {
    private static final String REACT_CLASS = "SsoWebViewCookieManager";

    class a implements ValueCallback<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f29636a;

        a(Promise promise) {
            this.f29636a = promise;
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(Boolean bool) {
            this.f29636a.resolve(bool);
        }
    }

    SsoWebViewCookieManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    private static boolean deleteCookie(String str, String str2) {
        CookieManager cookieManager = CookieManager.getInstance();
        p395za.a.e(str2);
        Uri uri = Uri.parse(str2);
        String host = uri.getHost();
        String path = uri.getPath();
        List<String> listA = p395za.a.a(host);
        List<String> listB = p395za.a.b(path);
        String[] strArr = {str2, uri.getScheme() + "://" + host + "/"};
        boolean z10 = false;
        for (int i10 = 0; i10 < 2; i10++) {
            String str3 = strArr[i10];
            for (String str4 : listA) {
                Iterator<String> it = listB.iterator();
                while (it.hasNext()) {
                    cookieManager.setCookie(str3, p395za.a.c(str, str4, it.next()), null);
                    z10 = true;
                }
            }
        }
        cookieManager.flush();
        return z10;
    }

    @ReactMethod
    public void clearAllCookies(Promise promise) {
        try {
            CookieManager.getInstance().removeAllCookies(new a(promise));
        } catch (Exception e10) {
            promise.reject("Failed to clear all cookies", e10);
        }
    }

    @ReactMethod
    public void clearCookies(ReadableArray readableArray, Promise promise) {
        try {
            CookieManager cookieManager = CookieManager.getInstance();
            for (int i10 = 0; i10 < readableArray.size(); i10++) {
                String string = readableArray.getString(i10);
                if (string != null) {
                    if (!string.startsWith("https://") && !string.startsWith("http://")) {
                        string = "https://" + string.replaceFirst("^\\.", "");
                    }
                    Iterator<Map<String, String>> it = p395za.a.d(cookieManager.getCookie(string)).iterator();
                    while (it.hasNext()) {
                        deleteCookie(it.next().get("name"), string);
                    }
                }
            }
            promise.resolve(Boolean.TRUE);
        } catch (Exception e10) {
            promise.reject("Failed to clear cookies", e10);
        }
    }

    @ReactMethod
    public void deleteCookieByName(String str, String str2, Promise promise) {
        try {
            String cookie = CookieManager.getInstance().getCookie(str2);
            if (cookie != null && !cookie.isEmpty()) {
                boolean zDeleteCookie = false;
                for (String str3 : cookie.split("; ")) {
                    String[] strArrSplit = str3.split("=", 2);
                    if (strArrSplit.length > 0 && strArrSplit[0].trim().equals(str)) {
                        zDeleteCookie = deleteCookie(str, str2);
                        break;
                    }
                }
                promise.resolve(Boolean.valueOf(zDeleteCookie));
                return;
            }
            promise.resolve(Boolean.FALSE);
        } catch (Exception e10) {
            promise.reject("COOKIE_DELETE_ERROR", e10);
        }
    }

    @ReactMethod
    public void getCookiesForUrls(ReadableArray readableArray, Promise promise) {
        promise.reject("E_UNSUPPORTED", "getCookiesForUrls is not available in production builds");
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }
}
