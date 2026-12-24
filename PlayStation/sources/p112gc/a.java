package p112gc;

import android.Manifest;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.SparseArray;
import androidx.core.app.q;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p331v6.f;
import p331v6.g;

/* JADX INFO: compiled from: RNPermissionsModuleImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f35327a;

    /* JADX INFO: renamed from: gc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RNPermissionsModuleImpl.java */
    class C0407a implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Promise f35328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f35329b;

        C0407a(Promise promise, String str) {
            this.f35328a = promise;
            this.f35329b = str;
        }

        @Override // com.facebook.react.bridge.Callback
        public void invoke(Object... objArr) {
            int[] iArr = (int[]) objArr[0];
            if (iArr.length > 0 && iArr[0] == 0) {
                this.f35328a.resolve("granted");
            } else if (((f) objArr[1]).shouldShowRequestPermissionRationale(this.f35329b)) {
                this.f35328a.resolve("denied");
            } else {
                this.f35328a.resolve("blocked");
            }
        }
    }

    /* JADX INFO: compiled from: RNPermissionsModuleImpl.java */
    class b implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f35330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WritableMap f35331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Promise f35332c;

        b(ArrayList arrayList, WritableMap writableMap, Promise promise) {
            this.f35330a = arrayList;
            this.f35331b = writableMap;
            this.f35332c = promise;
        }

        @Override // com.facebook.react.bridge.Callback
        public void invoke(Object... objArr) {
            int[] iArr = (int[]) objArr[0];
            f fVar = (f) objArr[1];
            for (int i10 = 0; i10 < this.f35330a.size(); i10++) {
                String str = (String) this.f35330a.get(i10);
                if (iArr.length > 0 && iArr[i10] == 0) {
                    this.f35331b.putString(str, "granted");
                } else if (fVar.shouldShowRequestPermissionRationale(str)) {
                    this.f35331b.putString(str, "denied");
                } else {
                    this.f35331b.putString(str, "blocked");
                }
            }
            this.f35332c.resolve(this.f35331b);
        }
    }

    public static void a(ReactApplicationContext reactApplicationContext, String str, Promise promise) {
        if (str == null || h(str)) {
            promise.resolve("unavailable");
        } else if (reactApplicationContext.getBaseContext().checkSelfPermission(str) == 0) {
            promise.resolve("granted");
        } else {
            promise.resolve("denied");
        }
    }

    public static void b(Promise promise) {
        promise.reject("Permissions:checkLocationAccuracy", "checkLocationAccuracy is not supported on Android");
    }

    public static void c(ReactApplicationContext reactApplicationContext, ReadableArray readableArray, Promise promise) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        Context baseContext = reactApplicationContext.getBaseContext();
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            String string = readableArray.getString(i10);
            if (h(string)) {
                writableNativeMap.putString(string, "unavailable");
            } else if (baseContext.checkSelfPermission(string) == 0) {
                writableNativeMap.putString(string, "granted");
            } else {
                writableNativeMap.putString(string, "denied");
            }
        }
        promise.resolve(writableNativeMap);
    }

    public static void d(ReactApplicationContext reactApplicationContext, Promise promise) {
        promise.resolve(f(reactApplicationContext, "denied"));
    }

    public static Map<String, Object> e() {
        HashMap map = new HashMap();
        map.put("available", Arguments.createArray());
        return map;
    }

    private static WritableMap f(ReactApplicationContext reactApplicationContext, String str) {
        boolean zA = q.i(reactApplicationContext).a();
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        if (zA) {
            str = "granted";
        }
        writableMapCreateMap.putString("status", str);
        writableMapCreateMap.putMap("settings", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    private static f g(ReactApplicationContext reactApplicationContext) {
        ComponentCallbacks2 currentActivity = reactApplicationContext.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("Tried to use permissions API while not attached to an Activity.");
        }
        if (currentActivity instanceof f) {
            return (f) currentActivity;
        }
        throw new IllegalStateException("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
    }

    private static boolean h(String str) {
        try {
            Manifest.permission.class.getField(str.replace("android.permission.", "").replace("com.android.voicemail.permission.", ""));
            return false;
        } catch (NoSuchFieldException unused) {
            return true;
        }
    }

    public static boolean i(ReactApplicationContext reactApplicationContext, SparseArray<Callback> sparseArray, int i10, int[] iArr) {
        try {
            sparseArray.get(i10).invoke(iArr, g(reactApplicationContext));
            sparseArray.remove(i10);
            return sparseArray.size() == 0;
        } catch (Exception e10) {
            M4.a.p("PermissionsModule", e10, "Unexpected invocation of `onRequestPermissionsResult`", new Object[0]);
            return false;
        }
    }

    public static void j(Promise promise) {
        promise.reject("Permissions:openPhotoPicker", "openPhotoPicker is not supported on Android");
    }

    public static void k(ReactApplicationContext reactApplicationContext, Promise promise) {
        try {
            Intent intent = new Intent();
            String packageName = reactApplicationContext.getPackageName();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.addFlags(268435456);
            intent.setData(Uri.fromParts("package", packageName, null));
            reactApplicationContext.startActivity(intent);
            promise.resolve(Boolean.TRUE);
        } catch (Exception e10) {
            promise.reject("E_INVALID_ACTIVITY", e10);
        }
    }

    public static void l(ReactApplicationContext reactApplicationContext, g gVar, SparseArray<Callback> sparseArray, String str, Promise promise) {
        if (str == null || h(str)) {
            promise.resolve("unavailable");
            return;
        }
        if (reactApplicationContext.getBaseContext().checkSelfPermission(str) == 0) {
            promise.resolve("granted");
            return;
        }
        try {
            f fVarG = g(reactApplicationContext);
            sparseArray.put(f35327a, new C0407a(promise, str));
            fVarG.l(new String[]{str}, f35327a, gVar);
            f35327a++;
        } catch (IllegalStateException e10) {
            promise.reject("E_INVALID_ACTIVITY", e10);
        }
    }

    public static void m(Promise promise) {
        promise.reject("Permissions:requestLocationAccuracy", "requestLocationAccuracy is not supported on Android");
    }

    public static void n(ReactApplicationContext reactApplicationContext, g gVar, SparseArray<Callback> sparseArray, ReadableArray readableArray, Promise promise) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        ArrayList arrayList = new ArrayList();
        Context baseContext = reactApplicationContext.getBaseContext();
        int i10 = 0;
        for (int i11 = 0; i11 < readableArray.size(); i11++) {
            String string = readableArray.getString(i11);
            if (h(string)) {
                writableNativeMap.putString(string, "unavailable");
            } else {
                if (baseContext.checkSelfPermission(string) == 0) {
                    writableNativeMap.putString(string, "granted");
                } else {
                    arrayList.add(string);
                }
            }
            i10++;
        }
        if (readableArray.size() == i10) {
            promise.resolve(writableNativeMap);
            return;
        }
        try {
            f fVarG = g(reactApplicationContext);
            sparseArray.put(f35327a, new b(arrayList, writableNativeMap, promise));
            fVarG.l((String[]) arrayList.toArray(new String[0]), f35327a, gVar);
            f35327a++;
        } catch (IllegalStateException e10) {
            promise.reject("E_INVALID_ACTIVITY", e10);
        }
    }

    public static void o(ReactApplicationContext reactApplicationContext, Promise promise) {
        promise.resolve(f(reactApplicationContext, "blocked"));
    }

    public static void p(ReactApplicationContext reactApplicationContext, String str, Promise promise) {
        if (str == null) {
            promise.resolve(Boolean.FALSE);
            return;
        }
        try {
            promise.resolve(Boolean.valueOf(g(reactApplicationContext).shouldShowRequestPermissionRationale(str)));
        } catch (IllegalStateException e10) {
            promise.reject("E_INVALID_ACTIVITY", e10);
        }
    }
}
