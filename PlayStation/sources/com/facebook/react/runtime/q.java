package com.facebook.react.runtime;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.Z;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.O;
import com.facebook.react.uimanager.P;
import com.facebook.react.uimanager.Q;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReactSurfaceView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 L2\u00020\u0001:\u0001MB\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010\u0018J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u001bH\u0014¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u000eH\u0014¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000eH\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000eH\u0016¢\u0006\u0004\b3\u00102J\u0011\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000eH\u0016¢\u0006\u0004\b7\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010FR\u0014\u0010K\u001a\u00020H8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006N"}, d2 = {"Lcom/facebook/react/runtime/q;", "Lcom/facebook/react/Z;", "Landroid/content/Context;", "context", "Lcom/facebook/react/runtime/p;", "surface", "<init>", "(Landroid/content/Context;Lcom/facebook/react/runtime/p;)V", "", "widthMeasureSpec", "heightMeasureSpec", "Lqc/E;", "onMeasure", "(II)V", "", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "disallowIntercept", "requestDisallowInterceptTouchEvent", "(Z)V", "Landroid/view/View;", "childView", "Landroid/view/MotionEvent;", "ev", "b", "(Landroid/view/View;Landroid/view/MotionEvent;)V", "d", "", "t", "h", "(Ljava/lang/Throwable;)V", "isFabric", "setIsFabric", "getUIManagerType", "()I", "", "getJSModuleName", "()Ljava/lang/String;", "event", "g", "(Landroid/view/MotionEvent;)V", "isCapture", "f", "(Landroid/view/MotionEvent;Z)V", "i", "()Z", "j", "Lcom/facebook/react/bridge/ReactContext;", "getCurrentReactContext", "()Lcom/facebook/react/bridge/ReactContext;", "o", "M", "Lcom/facebook/react/runtime/p;", "Lcom/facebook/react/uimanager/Q;", "N", "Lcom/facebook/react/uimanager/Q;", "jsTouchDispatcher", "Lcom/facebook/react/uimanager/P;", "O", "Lcom/facebook/react/uimanager/P;", "jsPointerDispatcher", "P", "Z", "wasMeasured", "Q", "I", "R", "Landroid/graphics/Point;", "getViewportOffset", "()Landroid/graphics/Point;", "viewportOffset", "S", "a", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class q extends Z {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final a f25081S = new a(null);

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private final p surface;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private final Q jsTouchDispatcher;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private P jsPointerDispatcher;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private boolean wasMeasured;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private int widthMeasureSpec;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private int heightMeasureSpec;

    /* JADX INFO: compiled from: ReactSurfaceView.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/facebook/react/runtime/q$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, p surface) {
        super(context);
        kotlin.jvm.internal.l.g(surface, "surface");
        this.surface = surface;
        this.jsTouchDispatcher = new Q(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.jsPointerDispatcher = new P(this);
        }
    }

    private final Point getViewportOffset() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        iArr[0] = iArr[0] - rect.left;
        iArr[1] = iArr[1] - rect.top;
        return new Point(iArr[0], iArr[1]);
    }

    @Override // com.facebook.react.Z, com.facebook.react.uimanager.InterfaceC1989y0
    public void b(View childView, MotionEvent ev) {
        P p10;
        kotlin.jvm.internal.l.g(ev, "ev");
        EventDispatcher eventDispatcherF = this.surface.f();
        if (eventDispatcherF == null) {
            return;
        }
        this.jsTouchDispatcher.f(ev, eventDispatcherF);
        if (childView == null || (p10 = this.jsPointerDispatcher) == null) {
            return;
        }
        p10.p(childView, ev, eventDispatcherF);
    }

    @Override // com.facebook.react.Z, com.facebook.react.uimanager.InterfaceC1989y0
    public void d(View childView, MotionEvent ev) {
        kotlin.jvm.internal.l.g(childView, "childView");
        kotlin.jvm.internal.l.g(ev, "ev");
        EventDispatcher eventDispatcherF = this.surface.f();
        if (eventDispatcherF == null) {
            return;
        }
        this.jsTouchDispatcher.e(ev, eventDispatcherF);
        P p10 = this.jsPointerDispatcher;
        if (p10 != null) {
            p10.o();
        }
    }

    @Override // com.facebook.react.Z
    protected void f(MotionEvent event, boolean isCapture) {
        kotlin.jvm.internal.l.g(event, "event");
        if (this.jsPointerDispatcher == null) {
            if (ReactFeatureFlags.dispatchPointerEvents) {
                M4.a.J("ReactSurfaceView", "Unable to dispatch pointer events to JS before the dispatcher is available");
                return;
            }
            return;
        }
        EventDispatcher eventDispatcherF = this.surface.f();
        if (eventDispatcherF == null) {
            M4.a.J("ReactSurfaceView", "Unable to dispatch pointer events to JS as the React instance has not been attached");
            return;
        }
        P p10 = this.jsPointerDispatcher;
        if (p10 != null) {
            p10.k(event, eventDispatcherF, isCapture);
        }
    }

    @Override // com.facebook.react.Z
    protected void g(MotionEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        EventDispatcher eventDispatcherF = this.surface.f();
        if (eventDispatcherF != null) {
            this.jsTouchDispatcher.c(event, eventDispatcherF, this.surface.i().j());
        } else {
            M4.a.J("ReactSurfaceView", "Unable to dispatch touch events to JS as the React instance has not been attached");
        }
    }

    @Override // com.facebook.react.Z
    public ReactContext getCurrentReactContext() {
        if (this.surface.l()) {
            return this.surface.i().j();
        }
        return null;
    }

    @Override // com.facebook.react.Z, com.facebook.react.uimanager.InterfaceC1972p0
    public String getJSModuleName() {
        String strG = this.surface.g();
        kotlin.jvm.internal.l.f(strG, "<get-moduleName>(...)");
        return strG;
    }

    @Override // com.facebook.react.Z, com.facebook.react.uimanager.InterfaceC1972p0
    public int getUIManagerType() {
        return 2;
    }

    @Override // com.facebook.react.Z
    public void h(Throwable t10) {
        kotlin.jvm.internal.l.g(t10, "t");
        ReactHostImpl reactHostImplI = this.surface.i();
        kotlin.jvm.internal.l.f(reactHostImplI, "getReactHost(...)");
        String string = Objects.toString(t10.getMessage(), "");
        kotlin.jvm.internal.l.d(string);
        reactHostImplI.Q(new O(string, this, t10));
    }

    @Override // com.facebook.react.Z
    public boolean i() {
        return this.surface.l() && this.surface.i().j() != null;
    }

    @Override // com.facebook.react.Z
    public boolean j() {
        return this.surface.l() && this.surface.i().S();
    }

    @Override // com.facebook.react.Z
    public boolean o() {
        return this.surface.l();
    }

    @Override // com.facebook.react.Z, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        if (this.wasMeasured && changed) {
            Point viewportOffset = getViewportOffset();
            this.surface.o(this.widthMeasureSpec, this.heightMeasureSpec, viewportOffset.x, viewportOffset.y);
        }
    }

    @Override // com.facebook.react.Z, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size;
        int size2;
        X6.a.c(0L, "ReactSurfaceView.onMeasure");
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                iMax = Math.max(iMax, childAt.getLeft() + childAt.getMeasuredWidth() + childAt.getPaddingLeft() + childAt.getPaddingRight());
            }
            size = iMax;
        } else {
            size = View.MeasureSpec.getSize(widthMeasureSpec);
        }
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            int childCount2 = getChildCount();
            int iMax2 = 0;
            for (int i11 = 0; i11 < childCount2; i11++) {
                View childAt2 = getChildAt(i11);
                iMax2 = Math.max(iMax2, childAt2.getTop() + childAt2.getMeasuredHeight() + childAt2.getPaddingTop() + childAt2.getPaddingBottom());
            }
            size2 = iMax2;
        } else {
            size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        }
        setMeasuredDimension(size, size2);
        this.wasMeasured = true;
        this.widthMeasureSpec = widthMeasureSpec;
        this.heightMeasureSpec = heightMeasureSpec;
        Point viewportOffset = getViewportOffset();
        this.surface.o(widthMeasureSpec, heightMeasureSpec, viewportOffset.x, viewportOffset.y);
        X6.a.i(0L);
    }

    @Override // com.facebook.react.Z, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(disallowIntercept);
        }
    }

    @Override // com.facebook.react.Z
    public void setIsFabric(boolean isFabric) {
        super.setIsFabric(true);
    }
}
