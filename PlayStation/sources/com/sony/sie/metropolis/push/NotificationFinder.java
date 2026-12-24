package com.sony.sie.metropolis.push;

import android.app.Notification;
import android.app.NotificationManager;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.service.notification.StatusBarNotification;
import androidx.core.app.m;
import app.notifee.core.event.LogEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.playstation.assets.AssetsLoaderReactModule;
import com.playstation.telemetry.NativeTelemetryEventEmitter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p262qc.t;
import p277rc.I;

/* JADX INFO: compiled from: NotificationFinder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 '2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010%¨\u0006)"}, d2 = {"Lcom/sony/sie/metropolis/push/NotificationFinder;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "errorType", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "Lqc/E;", "sendActiveNotificationsFetchError", "(Ljava/lang/String;Ljava/lang/Exception;)V", "Landroid/service/notification/StatusBarNotification;", "notification", "Lcom/facebook/react/bridge/WritableMap;", "notificationToWritableMap", "(Landroid/service/notification/StatusBarNotification;)Lcom/facebook/react/bridge/WritableMap;", "Landroid/os/Bundle;", "bundle", "bundleToMap", "(Landroid/os/Bundle;)Lcom/facebook/react/bridge/WritableMap;", "", "notifications", "Lcom/facebook/react/bridge/WritableArray;", "notificationsToWriteableArray", "([Landroid/service/notification/StatusBarNotification;)Lcom/facebook/react/bridge/WritableArray;", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "getAll", "(Lcom/facebook/react/bridge/Promise;)V", "groupId", "findGroup", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "()[Landroid/service/notification/StatusBarNotification;", "all", "Companion", "a", "app_productionRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationFinder extends ReactContextBaseJavaModule {
    private static final String TAG = AssetsLoaderReactModule.class.getSimpleName();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationFinder(ReactApplicationContext reactContext) {
        super(reactContext);
        l.g(reactContext, "reactContext");
    }

    private final WritableMap bundleToMap(Bundle bundle) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (String str : bundle.keySet()) {
            l.d(str);
            if (!Zd.l.H(str, "android.", false, 2, null)) {
                Object obj = bundle.get(str);
                if (obj == null) {
                    writableMapCreateMap.putNull(str);
                } else if (obj.getClass().isArray()) {
                    writableMapCreateMap.putArray(str, Arguments.fromArray(obj));
                } else if (obj instanceof String) {
                    writableMapCreateMap.putString(str, (String) obj);
                } else if (obj instanceof Number) {
                    if (obj instanceof Integer) {
                        writableMapCreateMap.putInt(str, ((Number) obj).intValue());
                    } else {
                        writableMapCreateMap.putDouble(str, ((Number) obj).doubleValue());
                    }
                } else if (obj instanceof Boolean) {
                    writableMapCreateMap.putBoolean(str, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Bundle) {
                    writableMapCreateMap.putMap(str, Arguments.fromBundle((Bundle) obj));
                } else if (obj instanceof List) {
                    writableMapCreateMap.putArray(str, Arguments.fromList((List) obj));
                } else {
                    new NativeTelemetryEventEmitter(getReactApplicationContext()).sendApplicationError(I.l(t.a("severity", LogEvent.LEVEL_INFO), t.a("errorMessage", "NotificationFinder.bundleToMap non-serializable types: " + obj.getClass())));
                }
            }
        }
        l.d(writableMapCreateMap);
        return writableMapCreateMap;
    }

    private final StatusBarNotification[] getAll() {
        Object systemService = getReactApplicationContext().getSystemService("notification");
        l.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        try {
            return ((NotificationManager) systemService).getActiveNotifications();
        } catch (BadParcelableException e10) {
            sendActiveNotificationsFetchError("BadParcelableException", e10);
            return new StatusBarNotification[0];
        } catch (DeadObjectException e11) {
            sendActiveNotificationsFetchError("DeadObjectException", e11);
            return new StatusBarNotification[0];
        } catch (Exception e12) {
            sendActiveNotificationsFetchError("Exception", e12);
            return new StatusBarNotification[0];
        }
    }

    private final WritableMap notificationToWritableMap(StatusBarNotification notification) {
        Bundle bundle;
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", notification.getId());
        writableMapCreateMap.putString("tag", notification.getTag());
        Notification notification2 = notification.getNotification();
        if (notification2 != null && (bundle = notification2.extras) != null) {
            writableMapCreateMap.putMap("data", bundleToMap(bundle));
        }
        writableMapCreateMap.putBoolean("isGroupSummary", m.b(notification.getNotification()));
        l.d(writableMapCreateMap);
        return writableMapCreateMap;
    }

    private final WritableArray notificationsToWriteableArray(StatusBarNotification[] notifications) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (StatusBarNotification statusBarNotification : notifications) {
            writableArrayCreateArray.pushMap(notificationToWritableMap(statusBarNotification));
        }
        l.d(writableArrayCreateArray);
        return writableArrayCreateArray;
    }

    private final void sendActiveNotificationsFetchError(String errorType, Exception exception) {
        new NativeTelemetryEventEmitter(getReactApplicationContext()).sendApplicationError(I.l(t.a("severity", LogEvent.LEVEL_INFO), t.a("errorMessage", "NotificationFinder.getActiveNotifications failed. " + errorType + " - " + exception.getMessage())));
    }

    @ReactMethod
    public final void findGroup(String groupId, Promise promise) {
        l.g(groupId, "groupId");
        l.g(promise, "promise");
        StatusBarNotification[] all = getAll();
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : all) {
            if (l.c(statusBarNotification.getNotification().getGroup(), groupId)) {
                arrayList.add(statusBarNotification);
            }
        }
        if (arrayList.isEmpty()) {
            promise.resolve(null);
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("id", groupId);
        writableMapCreateMap.putArray("notifications", notificationsToWriteableArray((StatusBarNotification[]) arrayList.toArray(new StatusBarNotification[0])));
        promise.resolve(writableMapCreateMap);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NotificationFinder";
    }

    @ReactMethod
    public final void getAll(Promise promise) {
        l.g(promise, "promise");
        promise.resolve(notificationsToWriteableArray(getAll()));
    }
}
