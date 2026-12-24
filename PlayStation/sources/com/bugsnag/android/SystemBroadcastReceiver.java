package com.bugsnag.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.internal.ImmutableConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SystemBroadcastReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR#\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015¨\u0006 "}, d2 = {"Lcom/bugsnag/android/SystemBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "Lcom/bugsnag/android/Client;", "client", "Lcom/bugsnag/android/Logger;", "logger", "<init>", "(Lcom/bugsnag/android/Client;Lcom/bugsnag/android/Logger;)V", "Landroid/content/Intent;", "intent", "", "", "", "meta", "shortAction", "Lqc/E;", "addExtrasToMetadata", "(Landroid/content/Intent;Ljava/util/Map;Ljava/lang/String;)V", "", "Lcom/bugsnag/android/BreadcrumbType;", "buildActions", "()Ljava/util/Map;", "Landroid/content/Context;", "context", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/bugsnag/android/Client;", "Lcom/bugsnag/android/Logger;", "actions", "Ljava/util/Map;", "getActions", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class SystemBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String INTENT_ACTION_KEY = "Intent Action";
    private final Map<String, BreadcrumbType> actions = buildActions();
    private final Client client;
    private final Logger logger;

    /* JADX INFO: compiled from: SystemBroadcastReceiver.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/bugsnag/android/SystemBroadcastReceiver$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "ctx", "Lcom/bugsnag/android/SystemBroadcastReceiver;", "receiver", "Lcom/bugsnag/android/Logger;", "logger", "Lqc/E;", "register", "(Landroid/content/Context;Lcom/bugsnag/android/SystemBroadcastReceiver;Lcom/bugsnag/android/Logger;)V", "", "actionName", "", "isAndroidKey", "(Ljava/lang/String;)Z", "action", "shortenActionNameIfNeeded", "(Ljava/lang/String;)Ljava/lang/String;", "INTENT_ACTION_KEY", "Ljava/lang/String;", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isAndroidKey(String actionName) {
            return Zd.l.H(actionName, "android.", false, 2, null);
        }

        public final void register(Context ctx, SystemBroadcastReceiver receiver, Logger logger) {
            if (receiver.getActions().isEmpty()) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            Iterator<T> it = receiver.getActions().keySet().iterator();
            while (it.hasNext()) {
                intentFilter.addAction((String) it.next());
            }
            ContextExtensionsKt.registerReceiverSafe(ctx, receiver, intentFilter, logger);
        }

        public final String shortenActionNameIfNeeded(String action) {
            return isAndroidKey(action) ? Zd.l.Q0(action, '.', null, 2, null) : action;
        }

        private Companion() {
        }
    }

    public SystemBroadcastReceiver(Client client, Logger logger) {
        this.client = client;
        this.logger = logger;
    }

    private final void addExtrasToMetadata(Intent intent, Map<String, Object> meta, String shortAction) {
        Set<String> setKeySet;
        Bundle extras = intent.getExtras();
        if (extras == null || (setKeySet = extras.keySet()) == null) {
            return;
        }
        for (String str : setKeySet) {
            Object obj = extras.get(str);
            if (obj != null) {
                String string = obj.toString();
                if (INSTANCE.isAndroidKey(str)) {
                    meta.put("Extra", shortAction + ": " + string);
                } else {
                    meta.put(str, string);
                }
            }
        }
    }

    private final Map<String, BreadcrumbType> buildActions() {
        HashMap map = new HashMap();
        ImmutableConfig config = this.client.getConfig();
        BreadcrumbType breadcrumbType = BreadcrumbType.USER;
        if (!config.shouldDiscardBreadcrumb(breadcrumbType)) {
            map.put("android.appwidget.action.APPWIDGET_DELETED", breadcrumbType);
            map.put("android.appwidget.action.APPWIDGET_DISABLED", breadcrumbType);
            map.put("android.appwidget.action.APPWIDGET_ENABLED", breadcrumbType);
            map.put("android.intent.action.CAMERA_BUTTON", breadcrumbType);
            map.put("android.intent.action.CLOSE_SYSTEM_DIALOGS", breadcrumbType);
            map.put("android.intent.action.DOCK_EVENT", breadcrumbType);
        }
        BreadcrumbType breadcrumbType2 = BreadcrumbType.STATE;
        if (!config.shouldDiscardBreadcrumb(breadcrumbType2)) {
            map.put("android.appwidget.action.APPWIDGET_HOST_RESTORED", breadcrumbType2);
            map.put("android.appwidget.action.APPWIDGET_RESTORED", breadcrumbType2);
            map.put("android.appwidget.action.APPWIDGET_UPDATE", breadcrumbType2);
            map.put("android.appwidget.action.APPWIDGET_UPDATE_OPTIONS", breadcrumbType2);
            map.put("android.intent.action.ACTION_POWER_CONNECTED", breadcrumbType2);
            map.put("android.intent.action.ACTION_POWER_DISCONNECTED", breadcrumbType2);
            map.put("android.intent.action.ACTION_SHUTDOWN", breadcrumbType2);
            map.put("android.intent.action.AIRPLANE_MODE", breadcrumbType2);
            map.put("android.intent.action.BATTERY_LOW", breadcrumbType2);
            map.put("android.intent.action.BATTERY_OKAY", breadcrumbType2);
            map.put("android.intent.action.BOOT_COMPLETED", breadcrumbType2);
            map.put("android.intent.action.CONFIGURATION_CHANGED", breadcrumbType2);
            map.put("android.intent.action.CONTENT_CHANGED", breadcrumbType2);
            map.put("android.intent.action.DATE_CHANGED", breadcrumbType2);
            map.put("android.intent.action.DEVICE_STORAGE_LOW", breadcrumbType2);
            map.put("android.intent.action.DEVICE_STORAGE_OK", breadcrumbType2);
            map.put("android.intent.action.INPUT_METHOD_CHANGED", breadcrumbType2);
            map.put("android.intent.action.LOCALE_CHANGED", breadcrumbType2);
            map.put("android.intent.action.REBOOT", breadcrumbType2);
            map.put("android.intent.action.SCREEN_OFF", breadcrumbType2);
            map.put("android.intent.action.SCREEN_ON", breadcrumbType2);
            map.put("android.intent.action.TIMEZONE_CHANGED", breadcrumbType2);
            map.put("android.intent.action.TIME_SET", breadcrumbType2);
            map.put("android.os.action.DEVICE_IDLE_MODE_CHANGED", breadcrumbType2);
            map.put("android.os.action.POWER_SAVE_MODE_CHANGED", breadcrumbType2);
        }
        BreadcrumbType breadcrumbType3 = BreadcrumbType.NAVIGATION;
        if (!config.shouldDiscardBreadcrumb(breadcrumbType3)) {
            map.put("android.intent.action.DREAMING_STARTED", breadcrumbType3);
            map.put("android.intent.action.DREAMING_STOPPED", breadcrumbType3);
        }
        return map;
    }

    public static final void register(Context context, SystemBroadcastReceiver systemBroadcastReceiver, Logger logger) {
        INSTANCE.register(context, systemBroadcastReceiver, logger);
    }

    public final Map<String, BreadcrumbType> getActions() {
        return this.actions;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            HashMap map = new HashMap();
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            String strShortenActionNameIfNeeded = INSTANCE.shortenActionNameIfNeeded(action);
            map.put(INTENT_ACTION_KEY, action);
            addExtrasToMetadata(intent, map, strShortenActionNameIfNeeded);
            BreadcrumbType breadcrumbType = this.actions.get(action);
            if (breadcrumbType == null) {
                breadcrumbType = BreadcrumbType.STATE;
            }
            this.client.leaveBreadcrumb(strShortenActionNameIfNeeded, map, breadcrumbType);
        } catch (Exception e10) {
            this.logger.w(kotlin.jvm.internal.l.n("Failed to leave breadcrumb in SystemBroadcastReceiver: ", e10.getMessage()));
        }
    }
}
