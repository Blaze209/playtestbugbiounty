package com.sony.sie.metropolis.deeplink;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import p271r6.a;

/* JADX INFO: loaded from: classes2.dex */
@a(name = InComingDeepLinkModule.NAME)
public class InComingDeepLinkModule extends ReactContextBaseJavaModule implements ActivityEventListener {
    public static final String NAME = "InComingDeepLinkModule";
    private static final String SHARED_DEEP_LINK_PREFIX = "scepsapp://v2/ShareMessage/?";
    private static final String SHARED_Error = "error=";
    private static final String SHARED_IMAGE_URI = "sharedImageUri=";
    private static final String SHARED_MIME_TYPE = "sharedMIMEType=";
    private static final String SHARED_TEXT = "sharedText=";
    private static Intent shareIntent;
    private final ReactApplicationContext reactContext;
    private static final String CHECKOUT_DEEP_LINK_PREFIX = "scepsapp://v2/./Checkout";
    private static final String CHECKOUT_DEEP_LINK_PREFIX_ALTERNATE = "scepsapp://v2/Checkout";
    private static final String SHARED_PARTY_DEEP_LINK_PREFIX = "scepsapp://v2/./Party";
    private static final List<String> DEEP_LINK_NAVIGATION_PREFIX_WHITE_LIST = Arrays.asList(CHECKOUT_DEEP_LINK_PREFIX, CHECKOUT_DEEP_LINK_PREFIX_ALTERNATE, SHARED_PARTY_DEEP_LINK_PREFIX);
    private static boolean noUseWhiteList = false;

    public InComingDeepLinkModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    public static void noUseWhiteList() {
        noUseWhiteList = true;
    }

    public static void setParam(Intent intent) {
        shareIntent = (Intent) intent.clone();
    }

    @ReactMethod
    public void clear() {
        shareIntent = null;
    }

    @ReactMethod
    public void clearNotificationLaunchIntent() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null || currentActivity.getIntent() == null) {
            return;
        }
        currentActivity.getIntent().removeExtra("notification");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d6  */
    @ReactMethod
    public void getDeepLink(Promise promise) {
        final String string;
        Intent intent = shareIntent;
        if (intent == null) {
            promise.resolve(null);
            return;
        }
        String action = intent.getAction();
        String type = shareIntent.getType();
        Uri data = shareIntent.getData();
        try {
            if ("android.intent.action.SEND".equals(action) && type != null && type.startsWith("image/")) {
                Uri uri = (Uri) shareIntent.getParcelableExtra("android.intent.extra.STREAM");
                string = "scepsapp://v2/ShareMessage/?sharedImageUri=" + URLEncoder.encode(uri.toString(), "UTF-8") + "&" + SHARED_MIME_TYPE + URLEncoder.encode(this.reactContext.getContentResolver().getType(uri), "UTF-8") + "&" + SHARED_TEXT;
            } else if ("android.intent.action.SEND".equals(action) && type != null && type.startsWith("text/")) {
                string = "scepsapp://v2/ShareMessage/?sharedText=" + URLEncoder.encode(shareIntent.getStringExtra("android.intent.extra.TEXT"), "UTF-8") + "&" + SHARED_IMAGE_URI;
            } else if (data != null) {
                string = data.toString();
                if (!noUseWhiteList && !DEEP_LINK_NAVIGATION_PREFIX_WHITE_LIST.stream().anyMatch(new Predicate() { // from class: Pa.a
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return string.startsWith((String) obj);
                    }
                })) {
                    string = "";
                } else if (!string.contains("Checkout")) {
                    string = URLDecoder.decode(string, "UTF-8");
                }
            } else {
                string = "";
            }
        } catch (Exception e10) {
            string = "scepsapp://v2/ShareMessage/?error=" + e10.toString();
        }
        promise.resolve(string);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
        setParam(intent);
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
    }
}
