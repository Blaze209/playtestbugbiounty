package com.facebook.react.devsupport;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;

/* JADX INFO: compiled from: LogBoxDialogSurfaceDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/facebook/react/devsupport/J;", "Ld6/g;", "Lj6/d;", "devSupportManager", "<init>", "(Lj6/d;)V", "", "appKey", "Lqc/E;", "f", "(Ljava/lang/String;)V", "", "d", "()Z", "e", "()V", "b", "c", "a", "Lj6/d;", "Landroid/view/View;", "Landroid/view/View;", "reactRootView", "Lcom/facebook/react/devsupport/I;", "Lcom/facebook/react/devsupport/I;", "dialog", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class J implements p058d6.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p151j6.d devSupportManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private View reactRootView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private I dialog;

    public J(p151j6.d devSupportManager) {
        kotlin.jvm.internal.l.g(devSupportManager, "devSupportManager");
        this.devSupportManager = devSupportManager;
    }

    @Override // p058d6.g
    public boolean a() {
        I i10 = this.dialog;
        if (i10 != null) {
            return i10.isShowing();
        }
        return false;
    }

    @Override // p058d6.g
    public void b() {
        if (a() || !d()) {
            return;
        }
        Activity activityK = this.devSupportManager.k();
        if (activityK == null || activityK.isFinishing()) {
            M6.c.a("Unable to launch logbox because react activity is not available, here is the error that logbox would've displayed: ");
            return;
        }
        I i10 = new I(activityK, this.reactRootView);
        this.dialog = i10;
        i10.setCancelable(false);
        i10.show();
    }

    @Override // p058d6.g
    public void c() {
        I i10;
        if (a() && (i10 = this.dialog) != null) {
            i10.dismiss();
        }
        View view = this.reactRootView;
        ViewGroup viewGroup = (ViewGroup) (view != null ? view.getParent() : null);
        if (viewGroup != null) {
            viewGroup.removeView(this.reactRootView);
        }
        this.dialog = null;
    }

    @Override // p058d6.g
    public boolean d() {
        return this.reactRootView != null;
    }

    @Override // p058d6.g
    public void e() {
        View view = this.reactRootView;
        if (view != null) {
            this.devSupportManager.e(view);
            this.reactRootView = null;
        }
    }

    @Override // p058d6.g
    public void f(String appKey) {
        kotlin.jvm.internal.l.g(appKey, "appKey");
        p009a6.a.b(kotlin.jvm.internal.l.c(appKey, "LogBox"), "This surface manager can only create LogBox React application");
        View viewB = this.devSupportManager.b("LogBox");
        this.reactRootView = viewB;
        if (viewB == null) {
            M6.c.a("Unable to launch logbox because react was unable to create the root view");
        }
    }
}
