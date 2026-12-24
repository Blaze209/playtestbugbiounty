package com.thebylito.navigationbarcolor;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.view.Window;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.O;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationBarColorModule extends ReactContextBaseJavaModule {
    private static final String ERROR_API_LEVEL = "API_LEVEl";
    private static final String ERROR_API_LEVEL_MESSAGE = "Only Android Oreo and above is supported";
    private static final String ERROR_NO_ACTIVITY = "E_NO_ACTIVITY";
    private static final String ERROR_NO_ACTIVITY_MESSAGE = "Tried to change the navigation bar while not attached to an Activity";
    public static final String REACT_CLASS = "NavigationBarColor";
    private static final int UI_FLAG_HIDE_NAV_BAR = 4866;
    private static ReactApplicationContext reactContext;

    class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f30665q;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Window f30666u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Boolean f30667v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ WritableMap f30668w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Promise f30669x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Boolean f30670y;

        /* JADX INFO: renamed from: com.thebylito.navigationbarcolor.NavigationBarColorModule$a$a, reason: collision with other inner class name */
        class C0371a implements ValueAnimator.AnimatorUpdateListener {
            C0371a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                a.this.f30666u.setNavigationBarColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        a(String str, Window window, Boolean bool, WritableMap writableMap, Promise promise, Boolean bool2) {
            this.f30665q = str;
            this.f30666u = window;
            this.f30667v = bool;
            this.f30668w = writableMap;
            this.f30669x = promise;
            this.f30670y = bool2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f30665q.equals("transparent") || this.f30665q.equals("translucent")) {
                this.f30666u.clearFlags(512);
                this.f30666u.clearFlags(134217728);
                if (this.f30665q.equals("transparent")) {
                    this.f30666u.setFlags(512, 512);
                } else {
                    this.f30666u.setFlags(134217728, 134217728);
                }
                NavigationBarColorModule navigationBarColorModule = NavigationBarColorModule.this;
                navigationBarColorModule.setNavigationBarTheme(navigationBarColorModule.getCurrentActivity(), this.f30667v);
                this.f30668w.putBoolean("success", true);
                this.f30669x.resolve(this.f30668w);
                return;
            }
            this.f30666u.clearFlags(512);
            this.f30666u.clearFlags(134217728);
            if (this.f30670y.booleanValue()) {
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.f30666u.getNavigationBarColor()), Integer.valueOf(Color.parseColor(String.valueOf(this.f30665q))));
                valueAnimatorOfObject.addUpdateListener(new C0371a());
                valueAnimatorOfObject.start();
            } else {
                this.f30666u.setNavigationBarColor(Color.parseColor(String.valueOf(this.f30665q)));
            }
            NavigationBarColorModule navigationBarColorModule2 = NavigationBarColorModule.this;
            navigationBarColorModule2.setNavigationBarTheme(navigationBarColorModule2.getCurrentActivity(), this.f30667v);
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putBoolean("success", true);
            this.f30669x.resolve(writableMapCreateMap);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NavigationBarColorModule.this.getCurrentActivity() != null) {
                NavigationBarColorModule.this.getCurrentActivity().getWindow().getDecorView().setSystemUiVisibility(NavigationBarColorModule.UI_FLAG_HIDE_NAV_BAR);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NavigationBarColorModule.this.getCurrentActivity() != null) {
                NavigationBarColorModule.this.getCurrentActivity().getWindow().getDecorView().setSystemUiVisibility(0);
            }
        }
    }

    public NavigationBarColorModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactContext = reactApplicationContext;
    }

    @ReactMethod
    public void changeNavigationBarColor(String str, Boolean bool, Boolean bool2, Promise promise) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (getCurrentActivity() == null) {
            promise.reject(ERROR_NO_ACTIVITY, new Throwable(ERROR_NO_ACTIVITY_MESSAGE));
            return;
        }
        try {
            UiThreadUtil.runOnUiThread(new a(str, getCurrentActivity().getWindow(), bool, writableMapCreateMap, promise, bool2));
        } catch (O e10) {
            writableMapCreateMap.putBoolean("success", false);
            promise.reject("error", e10);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("EXAMPLE_CONSTANT", "example");
        return map;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @ReactMethod
    public void hideNavigationBar(Promise promise) {
        try {
            UiThreadUtil.runOnUiThread(new b());
        } catch (O e10) {
            Arguments.createMap().putBoolean("success", false);
            promise.reject("error", e10);
        }
    }

    public void setNavigationBarTheme(Activity activity, Boolean bool) {
        if (activity != null) {
            Window window = activity.getWindow();
            int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
            window.getDecorView().setSystemUiVisibility(bool.booleanValue() ? systemUiVisibility | 16 : systemUiVisibility & (-17));
        }
    }

    @ReactMethod
    public void showNavigationBar(Promise promise) {
        try {
            UiThreadUtil.runOnUiThread(new c());
        } catch (O e10) {
            Arguments.createMap().putBoolean("success", false);
            promise.reject("error", e10);
        }
    }
}
