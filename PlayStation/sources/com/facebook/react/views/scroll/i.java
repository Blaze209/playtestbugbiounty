package com.facebook.react.views.scroll;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.OverScroller;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReactScrollViewHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\t\u0012\f\u0010\u0017\u0019\u001b5\u001c\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b\"\u000e\b\u0000\u0010\u0006*\u0004\u0018\u00010\u0004*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000e\u001a\u00020\u000b\"\u000e\b\u0000\u0010\u0006*\u0004\u0018\u00010\u0004*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0010\u001a\u00020\u000b\"\u000e\b\u0000\u0010\u0006*\u0004\u0018\u00010\u0004*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\rJ7\u0010\u0012\u001a\u00020\u000b\"\u000e\b\u0000\u0010\u0006*\u0004\u0018\u00010\u0004*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0014\u001a\u00020\u000b\"\u000e\b\u0000\u0010\u0006*\u0004\u0018\u00010\u0004*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u000fJ/\u0010\u0017\u001a\u00020\u000b\"\u000e\b\u0000\u0010\u0006*\u0004\u0018\u00010\u0004*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\u0019\u001a\u00020\u000b\"\u000e\b\u0000\u0010\u0006*\u0004\u0018\u00010\u0004*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001b\u0010\u000fJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001c\u0010\u000fJ\u0019\u0010\u001f\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b\"\u0010 J\u0019\u0010%\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b%\u0010&JC\u0010,\u001a\u00020\u000b\"\u001a\b\u0000\u0010\u0006*\u0004\u0018\u00010'*\u0004\u0018\u00010(*\u0004\u0018\u00010)*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0011H\u0007¢\u0006\u0004\b,\u0010\u0013JE\u00100\u001a\u00020\u0011\"\u0014\b\u0000\u0010\u0006*\u0004\u0018\u00010'*\u0004\u0018\u00010(*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0011H\u0007¢\u0006\u0004\b0\u00101J3\u00102\u001a\u00020\u000b\"\u001a\b\u0000\u0010\u0006*\u0004\u0018\u00010'*\u0004\u0018\u00010(*\u0004\u0018\u00010)*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0007¢\u0006\u0004\b2\u0010\u000fJ-\u00103\u001a\u00020\u000b\"\u0014\b\u0000\u0010\u0006*\u0004\u0018\u00010(*\u0004\u0018\u00010)*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0007¢\u0006\u0004\b3\u0010\u000fJI\u00104\u001a\u00020\u000b\" \b\u0000\u0010\u0006*\u0004\u0018\u00010'*\u0004\u0018\u00010\u0004*\u0004\u0018\u00010(*\u0004\u0018\u00010)*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0007¢\u0006\u0004\b4\u0010\rJ-\u00105\u001a\u00020\u000b\"\u0014\b\u0000\u0010\u0006*\u0004\u0018\u00010'*\u0004\u0018\u00010\u0004*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0007¢\u0006\u0004\b5\u0010\u000fJM\u0010;\u001a\u00020:\"\u0014\b\u0000\u0010\u0006*\u0004\u0018\u00010'*\u0004\u0018\u00010(*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u0011H\u0007¢\u0006\u0004\b;\u0010<J;\u0010?\u001a\u00020\u000b\"\u0014\b\u0000\u0010\u0006*\u0004\u0018\u00010(*\u0004\u0018\u00010)*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u0011¢\u0006\u0004\b?\u0010\u0013J1\u0010@\u001a\u00020\u000b\"\u001a\b\u0000\u0010\u0006*\u0004\u0018\u00010'*\u0004\u0018\u00010(*\u0004\u0018\u00010)*\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b@\u0010\u000fR\u001c\u0010C\u001a\n A*\u0004\u0018\u00010\u001d0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010BR\u0014\u0010F\u001a\u00020D8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010ER \u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010JR \u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010JR\u0016\u0010O\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010NR\u0016\u0010P\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010E¨\u0006Q"}, d2 = {"Lcom/facebook/react/views/scroll/i;", "", "<init>", "()V", "Lcom/facebook/react/views/scroll/i$b;", "Landroid/view/ViewGroup;", "T", "scrollView", "", "xVelocity", "yVelocity", "Lqc/E;", "f", "(Landroid/view/ViewGroup;FF)V", "d", "(Landroid/view/ViewGroup;)V", "e", "", "i", "(Landroid/view/ViewGroup;II)V", "j", "Lcom/facebook/react/views/scroll/k;", "scrollEventType", "g", "(Landroid/view/ViewGroup;Lcom/facebook/react/views/scroll/k;)V", "h", "(Landroid/view/ViewGroup;Lcom/facebook/react/views/scroll/k;FF)V", "c", "b", "", "jsOverScrollMode", "n", "(Ljava/lang/String;)I", "alignment", "o", "Landroid/content/Context;", "context", "l", "(Landroid/content/Context;)I", "Lcom/facebook/react/views/scroll/i$a;", "Lcom/facebook/react/views/scroll/i$c;", "Lcom/facebook/react/views/scroll/i$e;", "x", "y", "r", "currentValue", "postAnimationValue", "velocity", "m", "(Landroid/view/ViewGroup;III)I", "s", "k", "u", "a", "velocityX", "velocityY", "maximumOffsetX", "maximumOffsetY", "Landroid/graphics/Point;", "p", "(Landroid/view/ViewGroup;IIII)Landroid/graphics/Point;", "scrollX", "scrollY", "t", "q", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "", "Z", "DEBUG_MODE", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/lang/ref/WeakReference;", "Lcom/facebook/react/views/scroll/i$i;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "scrollListeners", "Lcom/facebook/react/views/scroll/i$f;", "layoutChangeListeners", "I", "SMOOTH_SCROLL_DURATION", "smoothScrollDurationInitialized", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final boolean DEBUG_MODE = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static boolean smoothScrollDurationInitialized;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f25786a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final String TAG = com.facebook.react.views.scroll.f.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final CopyOnWriteArrayList<WeakReference<InterfaceC0320i>> scrollListeners = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final CopyOnWriteArrayList<WeakReference<f>> layoutChangeListeners = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static int SMOOTH_SCROLL_DURATION = 250;

    /* JADX INFO: compiled from: ReactScrollViewHelper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/views/scroll/i$a;", "", "", "start", "end", "Lqc/E;", "a", "(II)V", "Landroid/animation/ValueAnimator;", "getFlingAnimator", "()Landroid/animation/ValueAnimator;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        void a(int start, int end);

        ValueAnimator getFlingAnimator();
    }

    /* JADX INFO: compiled from: ReactScrollViewHelper.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/views/scroll/i$b;", "", "", "getScrollEventThrottle", "()I", "setScrollEventThrottle", "(I)V", "scrollEventThrottle", "", "getLastScrollDispatchTime", "()J", "setLastScrollDispatchTime", "(J)V", "lastScrollDispatchTime", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
        long getLastScrollDispatchTime();

        int getScrollEventThrottle();

        void setLastScrollDispatchTime(long j10);
    }

    /* JADX INFO: compiled from: ReactScrollViewHelper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/facebook/react/views/scroll/i$c;", "", "Lcom/facebook/react/views/scroll/i$h;", "getReactScrollViewScrollState", "()Lcom/facebook/react/views/scroll/i$h;", "reactScrollViewScrollState", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface c {
        h getReactScrollViewScrollState();
    }

    /* JADX INFO: compiled from: ReactScrollViewHelper.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/views/scroll/i$d;", "", "", "x", "y", "Lqc/E;", "c", "(II)V", "b", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface d {
        void b(int x10, int y10);

        void c(int x10, int y10);
    }

    /* JADX INFO: compiled from: ReactScrollViewHelper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/facebook/react/views/scroll/i$e;", "", "Lcom/facebook/react/uimanager/C0;", "getStateWrapper", "()Lcom/facebook/react/uimanager/C0;", "stateWrapper", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface e {
        C0 getStateWrapper();
    }

    /* JADX INFO: compiled from: ReactScrollViewHelper.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/facebook/react/views/scroll/i$f;", "", "Landroid/view/ViewGroup;", "scrollView", "Lqc/E;", "a", "(Landroid/view/ViewGroup;)V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface f {
        void a(ViewGroup scrollView);
    }

    /* JADX INFO: compiled from: ReactScrollViewHelper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/facebook/react/views/scroll/i$g;", "Landroid/widget/OverScroller;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "startX", "startY", "dx", "dy", "duration", "Lqc/E;", "startScroll", "(IIIII)V", "a", "I", "currentScrollAnimationDuration", "()I", "scrollAnimationDuration", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class g extends OverScroller {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private int currentScrollAnimationDuration;

        public g(Context context) {
            super(context);
            this.currentScrollAnimationDuration = 250;
        }

        public final int a() {
            super.startScroll(0, 0, 0, 0);
            return this.currentScrollAnimationDuration;
        }

        @Override // android.widget.OverScroller
        public void startScroll(int startX, int startY, int dx, int dy, int duration) {
            this.currentScrollAnimationDuration = duration;
        }
    }

    /* JADX INFO: compiled from: ReactScrollViewHelper.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0018\u0010\u0010R\"\u0010 \u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010#\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\"\u0010)\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010%\u001a\u0004\b\r\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/facebook/react/views/scroll/i$h;", "", "<init>", "()V", "", "finalAnimatedPositionScrollX", "finalAnimatedPositionScrollY", "i", "(II)Lcom/facebook/react/views/scroll/i$h;", "lastStateUpdateScrollX", "lastStateUpdateScrollY", "k", "Landroid/graphics/Point;", "a", "Landroid/graphics/Point;", "b", "()Landroid/graphics/Point;", "finalAnimatedPositionScroll", "I", "d", "()I", "l", "(I)V", "scrollAwayPaddingTop", "c", "lastStateUpdateScroll", "", "Z", "e", "()Z", "g", "(Z)V", "isCanceled", "f", "j", "isFinished", "", "F", "()F", "h", "(F)V", "decelerationRate", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class h {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int scrollAwayPaddingTop;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean isCanceled;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Point finalAnimatedPositionScroll = new Point();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Point lastStateUpdateScroll = new Point(-1, -1);

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private boolean isFinished = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private float decelerationRate = 0.985f;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final float getDecelerationRate() {
            return this.decelerationRate;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Point getFinalAnimatedPositionScroll() {
            return this.finalAnimatedPositionScroll;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Point getLastStateUpdateScroll() {
            return this.lastStateUpdateScroll;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getScrollAwayPaddingTop() {
            return this.scrollAwayPaddingTop;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsCanceled() {
            return this.isCanceled;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsFinished() {
            return this.isFinished;
        }

        public final void g(boolean z10) {
            this.isCanceled = z10;
        }

        public final void h(float f10) {
            this.decelerationRate = f10;
        }

        public final h i(int finalAnimatedPositionScrollX, int finalAnimatedPositionScrollY) {
            this.finalAnimatedPositionScroll.set(finalAnimatedPositionScrollX, finalAnimatedPositionScrollY);
            return this;
        }

        public final void j(boolean z10) {
            this.isFinished = z10;
        }

        public final h k(int lastStateUpdateScrollX, int lastStateUpdateScrollY) {
            this.lastStateUpdateScroll.set(lastStateUpdateScrollX, lastStateUpdateScrollY);
            return this;
        }

        public final void l(int i10) {
            this.scrollAwayPaddingTop = i10;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ReactScrollViewHelper.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/views/scroll/i$i;", "", "Landroid/view/ViewGroup;", "scrollView", "Lcom/facebook/react/views/scroll/k;", "scrollEventType", "", "xVelocity", "yVelocity", "Lqc/E;", "b", "(Landroid/view/ViewGroup;Lcom/facebook/react/views/scroll/k;FF)V", "a", "(Landroid/view/ViewGroup;)V", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface InterfaceC0320i {
        void a(ViewGroup scrollView);

        void b(ViewGroup scrollView, com.facebook.react.views.scroll.k scrollEventType, float xVelocity, float yVelocity);
    }

    /* JADX INFO: compiled from: ReactScrollViewHelper.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/facebook/react/views/scroll/i$j", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lqc/E;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class j implements Animator.AnimatorListener {

        /* JADX INFO: Incorrect field signature: TT; */
        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f25800a;

        /* JADX WARN: Incorrect types in method signature: (TT;)V */
        j(ViewGroup viewGroup) {
            this.f25800a = viewGroup;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            kotlin.jvm.internal.l.g(animator, "animator");
            i.j(this.f25800a);
            animator.removeListener(this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            kotlin.jvm.internal.l.g(animator, "animator");
            i.j(this.f25800a);
            animator.removeListener(this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            kotlin.jvm.internal.l.g(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            kotlin.jvm.internal.l.g(animator, "animator");
        }
    }

    /* JADX INFO: compiled from: ReactScrollViewHelper.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/facebook/react/views/scroll/i$k", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lqc/E;", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class k implements Animator.AnimatorListener {

        /* JADX INFO: Incorrect field signature: TT; */
        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f25801a;

        /* JADX WARN: Incorrect types in method signature: (TT;)V */
        k(ViewGroup viewGroup) {
            this.f25801a = viewGroup;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            kotlin.jvm.internal.l.g(animator, "animator");
            ((c) this.f25801a).getReactScrollViewScrollState().g(true);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            kotlin.jvm.internal.l.g(animator, "animator");
            ((c) this.f25801a).getReactScrollViewScrollState().j(true);
            i.s(this.f25801a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            kotlin.jvm.internal.l.g(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            kotlin.jvm.internal.l.g(animator, "animator");
            h reactScrollViewScrollState = ((c) this.f25801a).getReactScrollViewScrollState();
            reactScrollViewScrollState.g(false);
            reactScrollViewScrollState.j(false);
        }
    }

    private i() {
    }

    public static final <T extends ViewGroup & a & b> void a(T scrollView) {
        scrollView.getFlingAnimator().addListener(new j(scrollView));
    }

    public static final void b(ViewGroup scrollView) {
        kotlin.jvm.internal.l.g(scrollView, "scrollView");
        Iterator<WeakReference<f>> it = layoutChangeListeners.iterator();
        kotlin.jvm.internal.l.f(it, "iterator(...)");
        while (it.hasNext()) {
            f fVar = it.next().get();
            if (fVar != null) {
                fVar.a(scrollView);
            }
        }
    }

    public static final void c(ViewGroup scrollView) {
        kotlin.jvm.internal.l.g(scrollView, "scrollView");
        Iterator<WeakReference<InterfaceC0320i>> it = scrollListeners.iterator();
        kotlin.jvm.internal.l.f(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC0320i interfaceC0320i = it.next().get();
            if (interfaceC0320i != null) {
                interfaceC0320i.a(scrollView);
            }
        }
    }

    public static final <T extends ViewGroup & b> void d(T scrollView) {
        f25786a.g(scrollView, com.facebook.react.views.scroll.k.BEGIN_DRAG);
    }

    public static final <T extends ViewGroup & b> void e(T scrollView, float xVelocity, float yVelocity) {
        f25786a.h(scrollView, com.facebook.react.views.scroll.k.END_DRAG, xVelocity, yVelocity);
    }

    public static final <T extends ViewGroup & b> void f(T scrollView, float xVelocity, float yVelocity) {
        f25786a.h(scrollView, com.facebook.react.views.scroll.k.SCROLL, xVelocity, yVelocity);
    }

    private final <T extends ViewGroup & b> void g(T scrollView, com.facebook.react.views.scroll.k scrollEventType) {
        h(scrollView, scrollEventType, 0.0f, 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T extends ViewGroup & b> void h(T scrollView, com.facebook.react.views.scroll.k scrollEventType, float xVelocity, float yVelocity) {
        View childAt;
        long jCurrentTimeMillis = System.currentTimeMillis();
        T t10 = scrollView;
        if (t10.getScrollEventThrottle() < Math.max(17L, jCurrentTimeMillis - t10.getLastScrollDispatchTime()) && (childAt = scrollView.getChildAt(0)) != null) {
            Iterator<WeakReference<InterfaceC0320i>> it = scrollListeners.iterator();
            kotlin.jvm.internal.l.f(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC0320i interfaceC0320i = it.next().get();
                if (interfaceC0320i != null) {
                    interfaceC0320i.b(scrollView, scrollEventType, xVelocity, yVelocity);
                }
            }
            Context context = scrollView.getContext();
            kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            ReactContext reactContext = (ReactContext) context;
            int iE = J0.e(reactContext);
            EventDispatcher eventDispatcherC = J0.c(reactContext, scrollView.getId());
            if (eventDispatcherC != null) {
                eventDispatcherC.c(com.facebook.react.views.scroll.j.INSTANCE.a(iE, scrollView.getId(), scrollEventType, scrollView.getScrollX(), scrollView.getScrollY(), xVelocity, yVelocity, childAt.getWidth(), childAt.getHeight(), scrollView.getWidth(), scrollView.getHeight()));
                scrollView.setLastScrollDispatchTime(jCurrentTimeMillis);
            }
        }
    }

    public static final <T extends ViewGroup & b> void i(T scrollView, int xVelocity, int yVelocity) {
        f25786a.h(scrollView, com.facebook.react.views.scroll.k.MOMENTUM_BEGIN, xVelocity, yVelocity);
    }

    public static final <T extends ViewGroup & b> void j(T scrollView) {
        f25786a.g(scrollView, com.facebook.react.views.scroll.k.MOMENTUM_END);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends ViewGroup & c & e> void k(T scrollView) {
        h reactScrollViewScrollState = scrollView.getReactScrollViewScrollState();
        int scrollAwayPaddingTop = reactScrollViewScrollState.getScrollAwayPaddingTop();
        Point lastStateUpdateScroll = reactScrollViewScrollState.getLastStateUpdateScroll();
        int i10 = lastStateUpdateScroll.x;
        int i11 = lastStateUpdateScroll.y;
        if (DEBUG_MODE) {
            M4.a.u(TAG, "updateFabricScrollState[%d] scrollX %d scrollY %d", Integer.valueOf(scrollView.getId()), Integer.valueOf(i10), Integer.valueOf(i11));
        }
        C0 stateWrapper = scrollView.getStateWrapper();
        if (stateWrapper != null) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("contentOffsetLeft", C1950e0.f(i10));
            writableNativeMap.putDouble("contentOffsetTop", C1950e0.f(i11));
            writableNativeMap.putDouble("scrollAwayPaddingTop", C1950e0.f(scrollAwayPaddingTop));
            stateWrapper.updateState(writableNativeMap);
        }
    }

    public static final int l(Context context) {
        if (!smoothScrollDurationInitialized) {
            smoothScrollDurationInitialized = true;
            try {
                SMOOTH_SCROLL_DURATION = new g(context).a();
            } catch (Throwable unused) {
            }
        }
        return SMOOTH_SCROLL_DURATION;
    }

    public static final <T extends ViewGroup & a & c> int m(T scrollView, int currentValue, int postAnimationValue, int velocity) {
        h reactScrollViewScrollState = scrollView.getReactScrollViewScrollState();
        return (!reactScrollViewScrollState.getIsFinished() || (reactScrollViewScrollState.getIsCanceled() && ((velocity != 0 ? velocity / Math.abs(velocity) : 0) * (postAnimationValue - currentValue) > 0))) ? postAnimationValue : currentValue;
    }

    public static final int n(String jsOverScrollMode) {
        if (jsOverScrollMode == null) {
            return 1;
        }
        int iHashCode = jsOverScrollMode.hashCode();
        if (iHashCode != -1414557169) {
            if (iHashCode != 3005871) {
                if (iHashCode == 104712844 && jsOverScrollMode.equals("never")) {
                    return 2;
                }
            } else if (jsOverScrollMode.equals("auto")) {
                return 1;
            }
        } else if (jsOverScrollMode.equals("always")) {
            return 0;
        }
        M4.a.J("ReactNative", "wrong overScrollMode: " + jsOverScrollMode);
        return 1;
    }

    public static final int o(String alignment) {
        if (alignment == null) {
            return 0;
        }
        if (Zd.l.t("start", alignment, true)) {
            return 1;
        }
        if (Zd.l.t("center", alignment, true)) {
            return 2;
        }
        if (kotlin.jvm.internal.l.c("end", alignment)) {
            return 3;
        }
        M4.a.J("ReactNative", "wrong snap alignment value: " + alignment);
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends ViewGroup & a & c> Point p(T scrollView, int velocityX, int velocityY, int maximumOffsetX, int maximumOffsetY) {
        h reactScrollViewScrollState = scrollView.getReactScrollViewScrollState();
        OverScroller overScroller = new OverScroller(scrollView.getContext());
        overScroller.setFriction(1.0f - reactScrollViewScrollState.getDecelerationRate());
        int width = (scrollView.getWidth() - scrollView.getPaddingStart()) - scrollView.getPaddingEnd();
        int height = (scrollView.getHeight() - scrollView.getPaddingBottom()) - scrollView.getPaddingTop();
        Point finalAnimatedPositionScroll = reactScrollViewScrollState.getFinalAnimatedPositionScroll();
        overScroller.fling(m(scrollView, scrollView.getScrollX(), finalAnimatedPositionScroll.x, velocityX), m(scrollView, scrollView.getScrollY(), finalAnimatedPositionScroll.y, velocityY), velocityX, velocityY, 0, maximumOffsetX, 0, maximumOffsetY, width / 2, height / 2);
        return new Point(overScroller.getFinalX(), overScroller.getFinalY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends ViewGroup & a & c & e> void r(T scrollView, int x10, int y10) {
        if (DEBUG_MODE) {
            M4.a.u(TAG, "smoothScrollTo[%d] x %d y %d", Integer.valueOf(scrollView.getId()), Integer.valueOf(x10), Integer.valueOf(y10));
        }
        T t10 = scrollView;
        ValueAnimator flingAnimator = t10.getFlingAnimator();
        if (flingAnimator.getListeners() == null || flingAnimator.getListeners().size() == 0) {
            f25786a.q(scrollView);
        }
        scrollView.getReactScrollViewScrollState().i(x10, y10);
        int scrollX = scrollView.getScrollX();
        int scrollY = scrollView.getScrollY();
        if (scrollX != x10) {
            t10.a(scrollX, x10);
        }
        if (scrollY != y10) {
            t10.a(scrollY, y10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends ViewGroup & a & c & e> void s(T scrollView) {
        f25786a.t(scrollView, scrollView.getScrollX(), scrollView.getScrollY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends ViewGroup & a & b & c & e> void u(T scrollView, float xVelocity, float yVelocity) {
        f25786a.t(scrollView, scrollView.getScrollX(), scrollView.getScrollY());
        f(scrollView, xVelocity, yVelocity);
    }

    public final <T extends ViewGroup & a & c & e> void q(T scrollView) {
        scrollView.getFlingAnimator().addListener(new k(scrollView));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends ViewGroup & c & e> void t(T scrollView, int scrollX, int scrollY) {
        if (DEBUG_MODE) {
            M4.a.u(TAG, "updateFabricScrollState[%d] scrollX %d scrollY %d", Integer.valueOf(scrollView.getId()), Integer.valueOf(scrollX), Integer.valueOf(scrollY));
        }
        if (G6.a.a(scrollView.getId()) == 1) {
            return;
        }
        h reactScrollViewScrollState = scrollView.getReactScrollViewScrollState();
        if (reactScrollViewScrollState.getLastStateUpdateScroll().equals(scrollX, scrollY)) {
            return;
        }
        reactScrollViewScrollState.k(scrollX, scrollY);
        k(scrollView);
    }
}
