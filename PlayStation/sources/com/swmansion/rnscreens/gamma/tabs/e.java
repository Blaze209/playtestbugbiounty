package com.swmansion.rnscreens.gamma.tabs;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;

/* JADX INFO: compiled from: TabScreenFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/e;", "Landroidx/fragment/app/i;", "Lcom/swmansion/rnscreens/gamma/tabs/a;", "tabScreen", "<init>", "(Lcom/swmansion/rnscreens/gamma/tabs/a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "P0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lqc/E;", "i1", "()V", "g1", "b1", "j1", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "w0", "Lcom/swmansion/rnscreens/gamma/tabs/a;", "k2", "()Lcom/swmansion/rnscreens/gamma/tabs/a;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e extends androidx.fragment.app.i {

    /* JADX INFO: renamed from: w0, reason: collision with root package name and from kotlin metadata */
    private final a tabScreen;

    public e(a tabScreen) {
        kotlin.jvm.internal.l.g(tabScreen, "tabScreen");
        this.tabScreen = tabScreen;
    }

    @Override // androidx.fragment.app.i
    public View P0(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        return this.tabScreen;
    }

    @Override // androidx.fragment.app.i
    public void b1() {
        this.tabScreen.getEventEmitter$react_native_screens_release().g();
        super.b1();
    }

    @Override // androidx.fragment.app.i
    public void g1() {
        this.tabScreen.getEventEmitter$react_native_screens_release().d();
        super.g1();
    }

    @Override // androidx.fragment.app.i
    public void i1() {
        this.tabScreen.getEventEmitter$react_native_screens_release().f();
        super.i1();
    }

    @Override // androidx.fragment.app.i
    public void j1() {
        this.tabScreen.getEventEmitter$react_native_screens_release().e();
        super.j1();
    }

    /* JADX INFO: renamed from: k2, reason: from getter */
    public final a getTabScreen() {
        return this.tabScreen;
    }

    @Override // androidx.fragment.app.i, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.l.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        this.tabScreen.c(this, newConfig);
    }
}
