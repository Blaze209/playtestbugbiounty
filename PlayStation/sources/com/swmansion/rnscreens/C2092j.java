package com.swmansion.rnscreens;

import android.util.Log;
import android.view.View;
import androidx.core.view.C1382f0;
import androidx.core.view.H0;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.swmansion.rnscreens.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InsetsObserverProxy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u001dj\b\u0012\u0004\u0012\u00020\u0001`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010#R\u0016\u0010'\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0016\u0010+\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010&R\u0014\u0010.\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/swmansion/rnscreens/j;", "Landroidx/core/view/M;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "<init>", "()V", "Landroid/view/View;", "d", "()Landroid/view/View;", "v", "Landroidx/core/view/H0;", "insets", "a", "(Landroid/view/View;Landroidx/core/view/H0;)Landroidx/core/view/H0;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "context", "Lqc/E;", "f", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "onHostResume", "onHostPause", "onHostDestroy", "listener", "b", "(Landroidx/core/view/M;)V", "g", "view", "", "e", "(Landroid/view/View;)Z", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "u", "Ljava/util/HashSet;", "listeners", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "eventSourceView", "w", "Z", "hasBeenRegistered", "x", "isObservingContextLifetime", "y", "shouldForwardInsetsToView", "c", "()Z", "allowRegistration", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C2092j implements androidx.core.view.M, LifecycleEventListener {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private static boolean hasBeenRegistered;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private static boolean isObservingContextLifetime;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C2092j f30426q = new C2092j();

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private static final HashSet<androidx.core.view.M> listeners = new HashSet<>();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static WeakReference<View> eventSourceView = new WeakReference<>(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private static boolean shouldForwardInsetsToView = true;

    private C2092j() {
    }

    private final boolean c() {
        return !hasBeenRegistered || eventSourceView.get() == null;
    }

    private final View d() {
        return eventSourceView.get();
    }

    @Override // androidx.core.view.M
    public H0 a(View v10, H0 insets) {
        kotlin.jvm.internal.l.g(v10, "v");
        kotlin.jvm.internal.l.g(insets, "insets");
        H0 h0Z = shouldForwardInsetsToView ? C1382f0.Z(v10, insets) : insets;
        kotlin.jvm.internal.l.d(h0Z);
        Iterator<T> it = listeners.iterator();
        while (it.hasNext()) {
            h0Z = ((androidx.core.view.M) it.next()).a(v10, insets);
        }
        return h0Z;
    }

    public final void b(androidx.core.view.M listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        listeners.add(listener);
    }

    public final boolean e(View view) {
        kotlin.jvm.internal.l.g(view, "view");
        if (!c()) {
            return false;
        }
        C1382f0.B0(view, this);
        eventSourceView = new WeakReference<>(view);
        hasBeenRegistered = true;
        return true;
    }

    public final void f(ReactApplicationContext context) {
        kotlin.jvm.internal.l.g(context, "context");
        if (isObservingContextLifetime) {
            Log.w("[RNScreens]", "InsetObserverProxy registers on new context while it has not been invalidated on the old one. Please report this as issue at https://github.com/software-mansion/react-native-screens/issues");
        }
        isObservingContextLifetime = true;
        context.addLifecycleEventListener(this);
    }

    public final void g(androidx.core.view.M listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        listeners.remove(listener);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        View viewD = d();
        if (hasBeenRegistered && viewD != null) {
            C1382f0.B0(viewD, null);
            hasBeenRegistered = false;
            eventSourceView.clear();
        }
        isObservingContextLifetime = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }
}
