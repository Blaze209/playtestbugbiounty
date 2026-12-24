package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: OneShotPreDrawListener.java */
/* JADX INFO: loaded from: classes.dex */
public final class P implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f16355q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ViewTreeObserver f16356u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f16357v;

    private P(View view, Runnable runnable) {
        this.f16355q = view;
        this.f16356u = view.getViewTreeObserver();
        this.f16357v = runnable;
    }

    public static P a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        P p10 = new P(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(p10);
        view.addOnAttachStateChangeListener(p10);
        return p10;
    }

    public void b() {
        if (this.f16356u.isAlive()) {
            this.f16356u.removeOnPreDrawListener(this);
        } else {
            this.f16355q.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f16355q.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f16357v.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f16356u = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
