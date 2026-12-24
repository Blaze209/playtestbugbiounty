package U2;

import android.annotation.TargetApi;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.os.Build;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: TargetChosenReceiver.java */
/* JADX INFO: loaded from: classes.dex */
public class p extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f9411a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f9412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static p f9413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Promise f9414d;

    public static void a(String str) {
        Promise promise = f9414d;
        if (promise != null) {
            promise.reject(str);
        }
        f9414d = null;
    }

    public static void b(Object obj) {
        Promise promise = f9414d;
        if (promise != null) {
            promise.resolve(obj);
        }
        f9414d = null;
    }

    @TargetApi(22)
    public static IntentSender c(ReactContext reactContext) {
        synchronized (f9411a) {
            try {
                if (f9412b == null) {
                    f9412b = reactContext.getPackageName() + "/" + p.class.getName() + "_ACTION";
                }
                Context applicationContext = reactContext.getApplicationContext();
                p pVar = f9413c;
                if (pVar != null) {
                    applicationContext.unregisterReceiver(pVar);
                }
                f9413c = new p();
                if (Build.VERSION.SDK_INT < 34 || applicationContext.getApplicationInfo().targetSdkVersion < 34) {
                    applicationContext.registerReceiver(f9413c, new IntentFilter(f9412b));
                } else {
                    applicationContext.registerReceiver(f9413c, new IntentFilter(f9412b), 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Intent intent = new Intent(f9412b);
        intent.setPackage(reactContext.getPackageName());
        intent.setClass(reactContext.getApplicationContext(), p.class);
        intent.putExtra("receiver_token", f9413c.hashCode());
        return PendingIntent.getBroadcast(reactContext, 0, intent, 1409286144).getIntentSender();
    }

    public static boolean d() {
        return true;
    }

    public static void e(Promise promise) {
        f9414d = promise;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        synchronized (f9411a) {
            try {
                if (f9413c != this) {
                    return;
                }
                context.getApplicationContext().unregisterReceiver(f9413c);
                f9413c = null;
                if (intent.hasExtra("receiver_token") && intent.getIntExtra("receiver_token", 0) == hashCode()) {
                    ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT");
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putBoolean("success", true);
                    if (componentName != null) {
                        writableMapCreateMap.putString("message", componentName.flattenToString());
                    } else {
                        writableMapCreateMap.putString("message", "OK");
                    }
                    b(writableMapCreateMap);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
