package com.facebook.react.devsupport;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: PerftestDevSupportManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/facebook/react/devsupport/O;", "Lcom/facebook/react/devsupport/W;", "Landroid/content/Context;", "applicationContext", "<init>", "(Landroid/content/Context;)V", "Lqc/E;", "A", "()V", "n", "Lw6/a;", "b", "Lw6/a;", "y", "()Lw6/a;", "devSettings", "Lcom/facebook/react/devsupport/f;", "c", "Lcom/facebook/react/devsupport/f;", "devServerHelper", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class O extends W {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p346w6.a devSettings;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C1905f devServerHelper;

    public O(Context applicationContext) {
        kotlin.jvm.internal.l.g(applicationContext, "applicationContext");
        this.devSettings = new SharedPreferencesOnSharedPreferenceChangeListenerC1904e(applicationContext, new a());
        this.devServerHelper = new C1905f(getDevSettings(), applicationContext, getDevSettings().getPackagerConnectionSettings());
    }

    @Override // com.facebook.react.devsupport.W, p151j6.d
    public void A() {
        this.devServerHelper.w();
    }

    @Override // com.facebook.react.devsupport.W, p151j6.d
    public void n() {
        this.devServerHelper.i();
    }

    @Override // com.facebook.react.devsupport.W, p151j6.d
    /* JADX INFO: renamed from: y, reason: from getter */
    public p346w6.a getDevSettings() {
        return this.devSettings;
    }

    /* JADX INFO: compiled from: PerftestDevSupportManager.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/facebook/react/devsupport/O$a", "Lcom/facebook/react/devsupport/e$b;", "Lqc/E;", "a", "()V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements SharedPreferencesOnSharedPreferenceChangeListenerC1904e.b {
        a() {
        }

        @Override // com.facebook.react.devsupport.SharedPreferencesOnSharedPreferenceChangeListenerC1904e.b
        public void a() {
        }
    }
}
