package com.facebook.react.devsupport;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.react.devsupport.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DevInternalSettings.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0000\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0002\u0012\u0010B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010&\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R$\u0010)\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!R$\u0010,\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001f\"\u0004\b+\u0010!R$\u0010-\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u001f\"\u0004\b\u0012\u0010!R$\u00100\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b.\u0010\u001f\"\u0004\b/\u0010!R$\u00103\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b2\u0010\u001f\"\u0004\b\u0016\u0010!¨\u00064"}, d2 = {"Lcom/facebook/react/devsupport/e;", "Lw6/a;", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "Landroid/content/Context;", "applicationContext", "Lcom/facebook/react/devsupport/e$b;", "listener", "<init>", "(Landroid/content/Context;Lcom/facebook/react/devsupport/e$b;)V", "Landroid/content/SharedPreferences;", "sharedPreferences", "", "key", "Lqc/E;", "onSharedPreferenceChanged", "(Landroid/content/SharedPreferences;Ljava/lang/String;)V", "a", "Lcom/facebook/react/devsupport/e$b;", "b", "Landroid/content/SharedPreferences;", "preferences", "LB6/d;", "c", "LB6/d;", "j", "()LB6/d;", "packagerConnectionSettings", "", "d", "Z", "k", "()Z", "setDeviceDebugEnabled", "(Z)V", "isDeviceDebugEnabled", "value", "e", "f", "isFpsDebugEnabled", "h", "l", "isJSDevModeEnabled", "_", "setJSMinifyEnabled", "isJSMinifyEnabled", "isElementInspectorEnabled", "m", "g", "isRemoteJSDebugEnabled", "enabled", "i", "isHotModuleReplacementEnabled", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SharedPreferencesOnSharedPreferenceChangeListenerC1904e implements p346w6.a, SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b listener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SharedPreferences preferences;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final B6.d packagerConnectionSettings;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isDeviceDebugEnabled;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.e$b */
    /* JADX INFO: compiled from: DevInternalSettings.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/facebook/react/devsupport/e$b;", "", "Lqc/E;", "a", "()V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
        void a();
    }

    public SharedPreferencesOnSharedPreferenceChangeListenerC1904e(Context applicationContext, b bVar) {
        kotlin.jvm.internal.l.g(applicationContext, "applicationContext");
        this.listener = bVar;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(applicationContext);
        kotlin.jvm.internal.l.f(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        this.preferences = defaultSharedPreferences;
        this.packagerConnectionSettings = new B6.d(applicationContext);
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        this.isDeviceDebugEnabled = p090f6.a.DEBUG;
    }

    @Override // p346w6.a
    public boolean a() {
        return this.preferences.getBoolean("inspector_debug", false);
    }

    @Override // p346w6.a
    public void b(boolean z10) {
        this.preferences.edit().putBoolean("inspector_debug", z10).apply();
    }

    @Override // p346w6.a
    public void c(boolean z10) {
        this.preferences.edit().putBoolean("hot_module_replacement", z10).apply();
    }

    @Override // p346w6.a
    public boolean d() {
        return this.preferences.getBoolean("js_minify_debug", false);
    }

    @Override // p346w6.a
    public boolean e() {
        return this.preferences.getBoolean("fps_debug", false);
    }

    @Override // p346w6.a
    public void f(boolean z10) {
        this.preferences.edit().putBoolean("fps_debug", z10).apply();
    }

    @Override // p346w6.a
    public void g(boolean z10) {
        this.preferences.edit().putBoolean("remote_js_debug", z10).apply();
    }

    @Override // p346w6.a
    public boolean h() {
        return this.preferences.getBoolean("js_dev_mode_debug", true);
    }

    @Override // p346w6.a
    public boolean i() {
        return this.preferences.getBoolean("hot_module_replacement", true);
    }

    @Override // p346w6.a
    /* JADX INFO: renamed from: j, reason: from getter */
    public B6.d getPackagerConnectionSettings() {
        return this.packagerConnectionSettings;
    }

    @Override // p346w6.a
    /* JADX INFO: renamed from: k, reason: from getter */
    public boolean getIsDeviceDebugEnabled() {
        return this.isDeviceDebugEnabled;
    }

    @Override // p346w6.a
    public void l(boolean z10) {
        this.preferences.edit().putBoolean("js_dev_mode_debug", z10).apply();
    }

    @Override // p346w6.a
    public boolean m() {
        return this.preferences.getBoolean("remote_js_debug", false);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
        kotlin.jvm.internal.l.g(sharedPreferences, "sharedPreferences");
        if (this.listener != null) {
            if (kotlin.jvm.internal.l.c("fps_debug", key) || kotlin.jvm.internal.l.c("js_dev_mode_debug", key) || kotlin.jvm.internal.l.c("js_minify_debug", key)) {
                this.listener.a();
            }
        }
    }
}
