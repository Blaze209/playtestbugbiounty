package com.bugsnag.android.ndk;

import app.notifee.core.event.BlockStateEvent;
import com.bugsnag.android.Bugsnag;
import com.bugsnag.android.NdkPlugin;
import com.bugsnag.android.NdkPluginKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: BugsnagNDK.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/bugsnag/android/ndk/BugsnagNDK;", "", "<init>", "()V", "Lqc/E;", "refreshSymbolTable", "bugsnag-plugin-android-ndk_release"}, k = 1, mv = {1, BlockStateEvent.TYPE_CHANNEL_BLOCKED, 1}, xi = 48)
public final class BugsnagNDK {
    public static final BugsnagNDK INSTANCE = new BugsnagNDK();

    private BugsnagNDK() {
    }

    public static final void refreshSymbolTable() {
        NdkPlugin ndkPlugin;
        NativeBridge nativeBridge;
        if (!Bugsnag.isStarted() || (ndkPlugin = NdkPluginKt.getNdkPlugin(Bugsnag.getClient())) == null || (nativeBridge = ndkPlugin.getNativeBridge()) == null) {
            return;
        }
        nativeBridge.refreshSymbolTable();
    }
}
