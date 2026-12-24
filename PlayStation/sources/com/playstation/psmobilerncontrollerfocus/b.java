package com.playstation.psmobilerncontrollerfocus;

import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.facebook.react.ReactActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import p350wa.i;

/* JADX INFO: compiled from: PSMControllerInterceptorReactActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/b;", "Lcom/facebook/react/ReactActivity;", "<init>", "()V", "Landroid/view/KeyEvent;", "event", "", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "Landroid/view/MotionEvent;", "ev", "dispatchGenericMotionEvent", "(Landroid/view/MotionEvent;)Z", "X", "Z", "loggingEnabled", "Y", "a", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class b extends ReactActivity {

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private static boolean f29552Z = true;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    private final boolean loggingEnabled;

    /* JADX INFO: renamed from: com.playstation.psmobilerncontrollerfocus.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PSMControllerInterceptorReactActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/b$a;", "", "<init>", "()V", "", "dispatchEnabled", "Z", "getDispatchEnabled", "()Z", "a", "(Z)V", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(boolean z10) {
            b.f29552Z = z10;
        }

        private Companion() {
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent ev) {
        if (ev == null) {
            return false;
        }
        if (!f29552Z) {
            return super.dispatchGenericMotionEvent(ev);
        }
        if (i.f48158a.h(ev)) {
            return true;
        }
        return super.dispatchGenericMotionEvent(ev);
    }

    @Override // androidx.appcompat.app.c, androidx.core.app.i, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        l.g(event, "event");
        if (f29552Z) {
            if (this.loggingEnabled) {
                Log.d("PSMControllerInterceptorReactActivity", "dispatching to CFM: " + event);
            }
            if (i.f48158a.g(event)) {
                if (!this.loggingEnabled) {
                    return true;
                }
                Log.d("PSMControllerInterceptorReactActivity", "success!");
                return true;
            }
            if (this.loggingEnabled) {
                Log.d("PSMControllerInterceptorReactActivity", "failed. Falling back to Android: " + event.getKeyCode());
            }
            return super.dispatchKeyEvent(event);
        }
        if (this.loggingEnabled) {
            Log.d("PSMControllerInterceptorReactActivity", "dispatching to Android: " + event);
        }
        if (super.dispatchKeyEvent(event)) {
            if (!this.loggingEnabled) {
                return true;
            }
            Log.d("PSMControllerInterceptorReactActivity", "success!");
            return true;
        }
        if (this.loggingEnabled) {
            Log.d("PSMControllerInterceptorReactActivity", "failed.  falling back to CFM: " + event.getKeyCode());
        }
        return i.f48158a.g(event);
    }
}
