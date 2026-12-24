package com.bugsnag.android;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import app.notifee.core.event.BlockStateEvent;

/* JADX INFO: compiled from: SharedPrefMigrator.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/bugsnag/android/SharedPrefMigrator;", "Lcom/bugsnag/android/DeviceIdPersistence;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "requestCreateIfDoesNotExist", "", "loadDeviceId", "(Z)Ljava/lang/String;", "deviceId", "Lcom/bugsnag/android/User;", "loadUser", "(Ljava/lang/String;)Lcom/bugsnag/android/User;", "hasPrefs", "()Z", "Lqc/E;", "deleteLegacyPrefs", "()V", "Landroid/content/SharedPreferences;", "prefs", "Landroid/content/SharedPreferences;", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class SharedPrefMigrator implements DeviceIdPersistence {
    private static final String INSTALL_ID_KEY = "install.iud";
    private static final String USER_EMAIL_KEY = "user.email";
    private static final String USER_ID_KEY = "user.id";
    private static final String USER_NAME_KEY = "user.name";
    private final SharedPreferences prefs;

    public SharedPrefMigrator(Context context) {
        SharedPreferences sharedPreferences;
        try {
            sharedPreferences = context.getSharedPreferences("com.bugsnag.android", 0);
        } catch (RuntimeException unused) {
            sharedPreferences = null;
        }
        this.prefs = sharedPreferences;
    }

    @SuppressLint({"ApplySharedPref"})
    public final void deleteLegacyPrefs() {
        SharedPreferences.Editor editorClear;
        if (hasPrefs()) {
            SharedPreferences sharedPreferences = this.prefs;
            SharedPreferences.Editor editorEdit = sharedPreferences == null ? null : sharedPreferences.edit();
            if (editorEdit == null || (editorClear = editorEdit.clear()) == null) {
                return;
            }
            editorClear.commit();
        }
    }

    public final boolean hasPrefs() {
        SharedPreferences sharedPreferences = this.prefs;
        return kotlin.jvm.internal.l.c(sharedPreferences == null ? null : Boolean.valueOf(sharedPreferences.contains(INSTALL_ID_KEY)), Boolean.TRUE);
    }

    @Override // com.bugsnag.android.DeviceIdPersistence
    public String loadDeviceId(boolean requestCreateIfDoesNotExist) {
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences == null) {
            return null;
        }
        return sharedPreferences.getString(INSTALL_ID_KEY, null);
    }

    public final User loadUser(String deviceId) {
        SharedPreferences sharedPreferences = this.prefs;
        String string = sharedPreferences == null ? null : sharedPreferences.getString(USER_ID_KEY, deviceId);
        SharedPreferences sharedPreferences2 = this.prefs;
        String string2 = sharedPreferences2 == null ? null : sharedPreferences2.getString(USER_EMAIL_KEY, null);
        SharedPreferences sharedPreferences3 = this.prefs;
        return new User(string, string2, sharedPreferences3 != null ? sharedPreferences3.getString(USER_NAME_KEY, null) : null);
    }
}
