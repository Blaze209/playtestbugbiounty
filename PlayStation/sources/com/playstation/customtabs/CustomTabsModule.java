package com.playstation.customtabs;

import android.app.Activity;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.d;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes2.dex */
public class CustomTabsModule extends ReactContextBaseJavaModule {
    private static final String KEY_ENABLE_URL_BAR_HIDING = "enableUrlBarHiding";
    private static final String KEY_SECONDARY_TOOL_BAR_COLOR = "secondaryToolBarColor";
    private static final String KEY_SET_TOOL_BAR_COLOR = "toolBarColor";
    private static final String KEY_SHOW_TITLE = "showTitle";
    private static final String RN_MODULE_NAME = "CustomTabsManager";

    public CustomTabsModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openURL$0(d dVar, Activity activity, String str, Promise promise) {
        try {
            dVar.a(activity, Uri.parse(str));
            promise.resolve(Boolean.TRUE);
        } catch (Exception e10) {
            promise.reject(new JSApplicationIllegalArgumentException(String.format("Could not open URL '%s': %s", str, e10.getMessage())));
        }
    }

    d buildIntent(d.C0189d c0189d, ReadableMap readableMap) {
        if (readableMap.hasKey(KEY_ENABLE_URL_BAR_HIDING) && readableMap.getBoolean(KEY_ENABLE_URL_BAR_HIDING)) {
            c0189d.b();
        }
        if (readableMap.hasKey(KEY_SECONDARY_TOOL_BAR_COLOR)) {
            String string = readableMap.getString(KEY_SECONDARY_TOOL_BAR_COLOR);
            try {
                c0189d.d(Color.parseColor(string));
            } catch (IllegalArgumentException e10) {
                throw new JSApplicationIllegalArgumentException(String.format("Invalid secondary tool bar color '%s': %s", string, e10.getMessage()));
            }
        }
        if (readableMap.hasKey(KEY_SHOW_TITLE)) {
            c0189d.g(readableMap.getBoolean(KEY_SHOW_TITLE));
        }
        if (readableMap.hasKey(KEY_SET_TOOL_BAR_COLOR)) {
            String string2 = readableMap.getString(KEY_SET_TOOL_BAR_COLOR);
            try {
                c0189d.h(Color.parseColor(string2));
            } catch (IllegalArgumentException e11) {
                throw new JSApplicationIllegalArgumentException(String.format("Invalid tool bar color '%s': %s", string2, e11.getMessage()));
            }
        }
        return c0189d.a();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return RN_MODULE_NAME;
    }

    @ReactMethod
    public void openURL(final String str, ReadableMap readableMap, final Promise promise) {
        if (TextUtils.isEmpty(str)) {
            promise.reject(new JSApplicationIllegalArgumentException("Invalid URL: " + str));
            return;
        }
        try {
            final d dVarBuildIntent = buildIntent(new d.C0189d(), readableMap);
            final Activity currentActivity = getCurrentActivity();
            if (currentActivity == null) {
                promise.resolve(Boolean.FALSE);
            } else {
                currentActivity.runOnUiThread(new Runnable() { // from class: com.playstation.customtabs.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        CustomTabsModule.lambda$openURL$0(dVarBuildIntent, currentActivity, str, promise);
                    }
                });
            }
        } catch (Exception e10) {
            promise.reject(new JSApplicationIllegalArgumentException(String.format("Could not open URL '%s': %s", str, e10.getMessage())));
        }
    }
}
