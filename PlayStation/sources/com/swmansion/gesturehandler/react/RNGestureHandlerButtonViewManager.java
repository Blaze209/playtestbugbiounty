package com.swmansion.gesturehandler.react;

import N6.C0953v;
import N6.InterfaceC0955w;
import Sb.C1069d;
import Sb.q;
import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.C1394l0;
import app.notifee.core.event.LogEvent;
import com.facebook.react.C1934n;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.T0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: compiled from: RNGestureHandlerButtonViewManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = RNGestureHandlerButtonViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002?@B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0018\u0010\u0012J\u001f\u0010\u001a\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u001a\u0010\u0012J\u001f\u0010\u001d\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001bH\u0017¢\u0006\u0004\b \u0010\u001eJ\u001f\u0010\"\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\"\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u001bH\u0017¢\u0006\u0004\b$\u0010\u001eJ\u001f\u0010&\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u001bH\u0017¢\u0006\u0004\b&\u0010\u001eJ\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u001bH\u0017¢\u0006\u0004\b(\u0010\u001eJ!\u0010*\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b0\u0010+J\u001f\u00102\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u0013H\u0017¢\u0006\u0004\b2\u0010\u0016J\u001f\u00104\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u000eH\u0017¢\u0006\u0004\b4\u0010\u0012J\u001f\u00106\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u000eH\u0017¢\u0006\u0004\b6\u0010\u0012J\u0017\u00107\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000109H\u0014¢\u0006\u0004\b:\u0010;R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;", "LN6/w;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/D0;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/D0;)Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;", "view", "", "useDrawableOnForeground", "Lqc/E;", "setForeground", "(Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;Z)V", "", "backgroundColor", "setBackgroundColor", "(Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;I)V", "useBorderlessDrawable", "setBorderless", "enabled", "setEnabled", "", Snapshot.BORDER_RADIUS, "setBorderRadius", "(Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;F)V", Snapshot.BORDER_TOP_LEFT_RADIUS, "setBorderTopLeftRadius", Snapshot.BORDER_TOP_RIGHT_RADIUS, "setBorderTopRightRadius", Snapshot.BORDER_BOTTOM_LEFT_RADIUS, "setBorderBottomLeftRadius", Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, "setBorderBottomRightRadius", "borderWidth", "setBorderWidth", "borderColor", "setBorderColor", "(Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;Ljava/lang/Integer;)V", "borderStyle", "setBorderStyle", "(Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;Ljava/lang/String;)V", "rippleColor", "setRippleColor", "rippleRadius", "setRippleRadius", "exclusive", "setExclusive", "touchSoundDisabled", "setTouchSoundDisabled", "onAfterUpdateTransaction", "(Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;)V", "Lcom/facebook/react/uimanager/T0;", "getDelegate", "()Lcom/facebook/react/uimanager/T0;", "mDelegate", "Lcom/facebook/react/uimanager/T0;", "Companion", "a", "b", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RNGestureHandlerButtonViewManager extends ViewGroupManager<a> implements InterfaceC0955w<a> {
    public static final String REACT_CLASS = "RNGestureHandlerButton";
    private final T0<a> mDelegate = new C0953v(this);

    @Override // com.facebook.react.uimanager.ViewManager
    protected T0<a> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.M
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public a createViewInstance(D0 context) {
        kotlin.jvm.internal.l.g(context, "context");
        return new a(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(a view) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onAfterUpdateTransaction(view);
        view.t();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @F6.a(name = "backgroundColor")
    public void setBackgroundColor(a view, int backgroundColor) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setBackgroundColor(backgroundColor);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @F6.a(name = Snapshot.BORDER_BOTTOM_LEFT_RADIUS)
    public void setBorderBottomLeftRadius(a view, float borderBottomLeftRadius) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setBorderBottomLeftRadius(borderBottomLeftRadius);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @F6.a(name = Snapshot.BORDER_BOTTOM_RIGHT_RADIUS)
    public void setBorderBottomRightRadius(a view, float borderBottomRightRadius) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setBorderBottomRightRadius(borderBottomRightRadius);
    }

    @Override // N6.InterfaceC0955w
    @F6.a(name = "borderColor")
    public void setBorderColor(a view, Integer borderColor) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setBorderColor(borderColor);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @F6.a(name = Snapshot.BORDER_RADIUS)
    public void setBorderRadius(a view, float borderRadius) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setBorderRadius(borderRadius);
    }

    @Override // N6.InterfaceC0955w
    @F6.a(name = "borderStyle")
    public void setBorderStyle(a view, String borderStyle) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setBorderStyle(borderStyle);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @F6.a(name = Snapshot.BORDER_TOP_LEFT_RADIUS)
    public void setBorderTopLeftRadius(a view, float borderTopLeftRadius) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setBorderTopLeftRadius(borderTopLeftRadius);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @F6.a(name = Snapshot.BORDER_TOP_RIGHT_RADIUS)
    public void setBorderTopRightRadius(a view, float borderTopRightRadius) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setBorderTopRightRadius(borderTopRightRadius);
    }

    @Override // N6.InterfaceC0955w
    @F6.a(name = "borderWidth")
    public void setBorderWidth(a view, float borderWidth) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setBorderWidth(borderWidth);
    }

    @Override // N6.InterfaceC0955w
    @F6.a(name = "borderless")
    public void setBorderless(a view, boolean useBorderlessDrawable) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setUseBorderlessDrawable(useBorderlessDrawable);
    }

    @Override // N6.InterfaceC0955w
    @F6.a(name = "enabled")
    public void setEnabled(a view, boolean enabled) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setEnabled(enabled);
    }

    @Override // N6.InterfaceC0955w
    @F6.a(name = "exclusive")
    public void setExclusive(a view, boolean exclusive) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setExclusive(exclusive);
    }

    @Override // N6.InterfaceC0955w
    @F6.a(name = "foreground")
    @TargetApi(23)
    public void setForeground(a view, boolean useDrawableOnForeground) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setUseDrawableOnForeground(useDrawableOnForeground);
    }

    @Override // N6.InterfaceC0955w
    @F6.a(name = "rippleColor")
    public void setRippleColor(a view, Integer rippleColor) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setRippleColor(rippleColor);
    }

    @Override // N6.InterfaceC0955w
    @F6.a(name = "rippleRadius")
    public void setRippleRadius(a view, int rippleRadius) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setRippleRadius(Integer.valueOf(rippleRadius));
    }

    @Override // N6.InterfaceC0955w
    @F6.a(name = "touchSoundDisabled")
    public void setTouchSoundDisabled(a view, boolean touchSoundDisabled) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setSoundEffectsEnabled(!touchSoundDisabled);
    }

    /* JADX INFO: compiled from: RNGestureHandlerButtonViewManager.kt */
    @Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\r\u0018\u0000 \u0096\u00012\u00020\u00012\u00020\u0002:\u0002\u0097\u0001B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001a2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\rH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u001a2\u0006\u00100\u001a\u00020,H\u0017¢\u0006\u0004\b1\u0010/J\r\u00102\u001a\u00020\u0012¢\u0006\u0004\b2\u0010\u0019J7\u00105\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u00104\u001a\u00020\rH\u0014¢\u0006\u0004\b5\u00106J\u001f\u0010:\u001a\u00020\u00122\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u00104\u001a\u00020\u001a2\u0006\u00100\u001a\u00020,H\u0016¢\u0006\u0004\b4\u0010/J\u0017\u0010<\u001a\u00020\u00122\u0006\u00100\u001a\u00020,H\u0016¢\u0006\u0004\b<\u0010=J!\u0010@\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u001aH\u0016¢\u0006\u0004\bB\u0010\u001cJ\u0017\u0010D\u001a\u00020\u00122\u0006\u0010C\u001a\u00020\u001aH\u0016¢\u0006\u0004\bD\u0010EJ\u001f\u0010F\u001a\u00020\u00122\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0016¢\u0006\u0004\bF\u0010;R.\u0010M\u001a\u0004\u0018\u00010\r2\b\u0010%\u001a\u0004\u0018\u00010\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR.\u0010Q\u001a\u0004\u0018\u00010\r2\b\u0010N\u001a\u0004\u0018\u00010\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010H\u001a\u0004\bO\u0010J\"\u0004\bP\u0010LR*\u0010W\u001a\u00020\u001a2\u0006\u0010R\u001a\u00020\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010\u001c\"\u0004\bV\u0010ER\"\u0010[\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010T\u001a\u0004\bY\u0010\u001c\"\u0004\bZ\u0010ER*\u0010a\u001a\u0002072\u0006\u0010N\u001a\u0002078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R*\u0010d\u001a\u0002072\u0006\u0010N\u001a\u0002078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010\\\u001a\u0004\bb\u0010^\"\u0004\bc\u0010`R*\u0010h\u001a\u0002072\u0006\u0010N\u001a\u0002078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010\\\u001a\u0004\bf\u0010^\"\u0004\bg\u0010`R*\u0010l\u001a\u0002072\u0006\u0010N\u001a\u0002078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010\\\u001a\u0004\bj\u0010^\"\u0004\bk\u0010`R*\u0010p\u001a\u0002072\u0006\u0010N\u001a\u0002078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010\\\u001a\u0004\bn\u0010^\"\u0004\bo\u0010`R*\u0010u\u001a\u0002072\u0006\u0010q\u001a\u0002078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010\\\u001a\u0004\bs\u0010^\"\u0004\bt\u0010`R.\u0010y\u001a\u0004\u0018\u00010\r2\b\u0010%\u001a\u0004\u0018\u00010\r8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010H\u001a\u0004\bw\u0010J\"\u0004\bx\u0010LR1\u0010\u0082\u0001\u001a\u0004\u0018\u00010z2\b\u0010{\u001a\u0004\u0018\u00010z8\u0006@FX\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R%\u0010\u0085\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\\\u0010T\u001a\u0005\b\u0083\u0001\u0010\u001c\"\u0005\b\u0084\u0001\u0010ER\u0019\u0010\u0088\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u008a\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010TR\u001a\u0010\u008d\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u008c\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0087\u0001R\u0018\u0010\u0090\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010TR&\u0010\u0092\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010T\u001a\u0005\b\u0092\u0001\u0010\u001c\"\u0005\b\u0093\u0001\u0010ER\u0016\u0010\u0095\u0001\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010\u001c¨\u0006\u0098\u0001"}, d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager$a;", "Landroid/view/ViewGroup;", "LSb/q$d;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "j", "()[F", "Landroid/graphics/PathEffect;", "k", "()Landroid/graphics/PathEffect;", "", "backgroundColor", "Landroid/graphics/drawable/Drawable;", "borderDrawable", "selectable", "Lqc/E;", "u", "(ILandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "l", "()Landroid/graphics/drawable/Drawable;", "m", "r", "()V", "", "s", "()Z", "LYd/i;", "Landroid/view/View;", "children", "p", "(LYd/i;)Z", "Lcom/swmansion/gesturehandler/react/k;", "o", "()Lcom/swmansion/gesturehandler/react/k;", "color", "setBackgroundColor", "(I)V", "Landroid/view/accessibility/AccessibilityNodeInfo;", LogEvent.LEVEL_INFO, "onInitializeAccessibilityNodeInfo", "(Landroid/view/accessibility/AccessibilityNodeInfo;)V", "Landroid/view/MotionEvent;", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "event", "onTouchEvent", "t", "changed", "b", "onLayout", "(ZIIII)V", "", "x", "y", "drawableHotspotChanged", "(FF)V", "g", "(Landroid/view/MotionEvent;)V", "keyCode", "Landroid/view/KeyEvent;", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "performClick", "pressed", "setPressed", "(Z)V", "dispatchDrawableHotspotChanged", "q", "Ljava/lang/Integer;", "getRippleColor", "()Ljava/lang/Integer;", "setRippleColor", "(Ljava/lang/Integer;)V", "rippleColor", "radius", "getRippleRadius", "setRippleRadius", "rippleRadius", "useForeground", "v", "Z", "getUseDrawableOnForeground", "setUseDrawableOnForeground", "useDrawableOnForeground", "w", "getUseBorderlessDrawable", "setUseBorderlessDrawable", "useBorderlessDrawable", "F", "getBorderRadius", "()F", "setBorderRadius", "(F)V", Snapshot.BORDER_RADIUS, "getBorderTopLeftRadius", "setBorderTopLeftRadius", Snapshot.BORDER_TOP_LEFT_RADIUS, "z", "getBorderTopRightRadius", "setBorderTopRightRadius", Snapshot.BORDER_TOP_RIGHT_RADIUS, "A", "getBorderBottomLeftRadius", "setBorderBottomLeftRadius", Snapshot.BORDER_BOTTOM_LEFT_RADIUS, "B", "getBorderBottomRightRadius", "setBorderBottomRightRadius", Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.WIDTH, "C", "getBorderWidth", "setBorderWidth", "borderWidth", "D", "getBorderColor", "setBorderColor", "borderColor", "", "style", "E", "Ljava/lang/String;", "getBorderStyle", "()Ljava/lang/String;", "setBorderStyle", "(Ljava/lang/String;)V", "borderStyle", "getExclusive", "setExclusive", "exclusive", "G", "I", "_backgroundColor", "H", "needBackgroundUpdate", "", "J", "lastEventTime", "lastAction", "K", "receivedKeyEvent", "L", "isTouched", "setTouched", "getHasBorderRadii", "hasBorderRadii", "M", "a", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends ViewGroup implements q.d {

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        private static a f30095O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        private static a f30096P;

        /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
        private float borderBottomLeftRadius;

        /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
        private float borderBottomRightRadius;

        /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
        private float borderWidth;

        /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
        private Integer borderColor;

        /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
        private String borderStyle;

        /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
        private boolean exclusive;

        /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
        private int _backgroundColor;

        /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
        private boolean needBackgroundUpdate;

        /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
        private long lastEventTime;

        /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
        private int lastAction;

        /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
        private boolean receivedKeyEvent;

        /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
        private boolean isTouched;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private Integer rippleColor;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private Integer rippleRadius;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private boolean useDrawableOnForeground;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private boolean useBorderlessDrawable;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private float borderRadius;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        private float borderTopLeftRadius;

        /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
        private float borderTopRightRadius;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        private static TypedValue f30094N = new TypedValue();

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        private static View.OnClickListener f30097Q = new View.OnClickListener() { // from class: com.swmansion.gesturehandler.react.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RNGestureHandlerButtonViewManager.a.n(view);
            }
        };

        public a(Context context) {
            super(context);
            this.borderStyle = "solid";
            this.exclusive = true;
            this.lastEventTime = -1L;
            this.lastAction = -1;
            setOnClickListener(f30097Q);
            setClickable(true);
            setFocusable(true);
            this.needBackgroundUpdate = true;
            setClipChildren(false);
        }

        private final boolean getHasBorderRadii() {
            return (this.borderRadius == 0.0f && this.borderTopLeftRadius == 0.0f && this.borderTopRightRadius == 0.0f && this.borderBottomLeftRadius == 0.0f && this.borderBottomRightRadius == 0.0f) ? false : true;
        }

        private final float[] j() {
            float f10 = this.borderTopLeftRadius;
            float f11 = this.borderTopRightRadius;
            float f12 = this.borderBottomRightRadius;
            float f13 = this.borderBottomLeftRadius;
            float[] fArr = {f10, f10, f11, f11, f12, f12, f13, f13};
            ArrayList arrayList = new ArrayList(8);
            for (int i10 = 0; i10 < 8; i10++) {
                float f14 = fArr[i10];
                if (f14 == 0.0f) {
                    f14 = this.borderRadius;
                }
                arrayList.add(Float.valueOf(f14));
            }
            return C3181o.N0(arrayList);
        }

        private final PathEffect k() {
            String str = this.borderStyle;
            if (kotlin.jvm.internal.l.c(str, "dotted")) {
                float f10 = this.borderWidth;
                return new DashPathEffect(new float[]{f10, f10, f10, f10}, 0.0f);
            }
            if (!kotlin.jvm.internal.l.c(str, "dashed")) {
                return null;
            }
            float f11 = this.borderWidth;
            float f12 = 3;
            return new DashPathEffect(new float[]{f11 * f12, f11 * f12, f11 * f12, f11 * f12}, 0.0f);
        }

        private final Drawable l() {
            PaintDrawable paintDrawable = new PaintDrawable(0);
            if (getHasBorderRadii()) {
                paintDrawable.setCornerRadii(j());
            }
            if (this.borderWidth > 0.0f) {
                Paint paint = paintDrawable.getPaint();
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(this.borderWidth);
                Integer num = this.borderColor;
                paint.setColor(num != null ? num.intValue() : -16777216);
                paint.setPathEffect(k());
            }
            return paintDrawable;
        }

        private final Drawable m() {
            ColorStateList colorStateList;
            Integer num = this.rippleColor;
            if (num != null && num.intValue() == 0) {
                return null;
            }
            int[][] iArr = {new int[]{R.attr.state_enabled}};
            Integer num2 = this.rippleRadius;
            Integer num3 = this.rippleColor;
            if (num3 != null) {
                kotlin.jvm.internal.l.d(num3);
                colorStateList = new ColorStateList(iArr, new int[]{num3.intValue()});
            } else {
                getContext().getTheme().resolveAttribute(R.attr.colorControlHighlight, f30094N, true);
                colorStateList = new ColorStateList(iArr, new int[]{f30094N.data});
            }
            RippleDrawable rippleDrawable = new RippleDrawable(colorStateList, null, this.useBorderlessDrawable ? null : new ShapeDrawable(new RectShape()));
            if (num2 != null) {
                rippleDrawable.setRadius((int) C1950e0.h(num2.intValue()));
            }
            return rippleDrawable;
        }

        private final k o() {
            k kVar = null;
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof k) {
                    kVar = (k) parent;
                }
            }
            return kVar;
        }

        private final boolean p(Yd.i<? extends View> children) {
            for (View view : children) {
                if (view instanceof a) {
                    a aVar = (a) view;
                    if (aVar.isTouched || aVar.isPressed()) {
                        return true;
                    }
                }
                if ((view instanceof ViewGroup) && p(C1394l0.a((ViewGroup) view))) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ boolean q(a aVar, Yd.i iVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                iVar = C1394l0.a(aVar);
            }
            return aVar.p(iVar);
        }

        private final void r() {
            if (f30095O == this) {
                f30095O = null;
                f30096P = this;
            }
        }

        private final boolean s() {
            if (q(this, null, 1, null)) {
                return false;
            }
            a aVar = f30095O;
            if (aVar == null) {
                f30095O = this;
                return true;
            }
            if (!this.exclusive) {
                if (!(aVar != null ? aVar.exclusive : false)) {
                    return true;
                }
            } else if (aVar == this) {
                return true;
            }
            return false;
        }

        private final void u(int backgroundColor, Drawable borderDrawable, Drawable selectable) {
            PaintDrawable paintDrawable = new PaintDrawable(backgroundColor);
            if (getHasBorderRadii()) {
                paintDrawable.setCornerRadii(j());
            }
            setBackground(new LayerDrawable(selectable != null ? new Drawable[]{paintDrawable, selectable, borderDrawable} : new Drawable[]{paintDrawable, borderDrawable}));
        }

        @Override // Sb.q.d
        public boolean a() {
            return q.d.a.f(this);
        }

        @Override // Sb.q.d
        public boolean b(MotionEvent event) {
            kotlin.jvm.internal.l.g(event, "event");
            if (event.getAction() == 3 || event.getAction() == 1 || event.getActionMasked() == 6) {
                return false;
            }
            boolean zS = s();
            if (zS) {
                this.isTouched = true;
            }
            return zS;
        }

        @Override // Sb.q.d
        public boolean c() {
            return q.d.a.h(this);
        }

        @Override // Sb.q.d
        public boolean d(View view) {
            return q.d.a.b(this, view);
        }

        @Override // android.view.View
        public void drawableHotspotChanged(float x10, float y10) {
            a aVar = f30095O;
            if (aVar == null || aVar == this) {
                super.drawableHotspotChanged(x10, y10);
            }
        }

        @Override // Sb.q.d
        public void e(MotionEvent motionEvent) {
            q.d.a.d(this, motionEvent);
        }

        @Override // Sb.q.d
        public Boolean f(View view, MotionEvent motionEvent) {
            return q.d.a.e(this, view, motionEvent);
        }

        @Override // Sb.q.d
        public void g(MotionEvent event) {
            kotlin.jvm.internal.l.g(event, "event");
            r();
            this.isTouched = false;
        }

        public final float getBorderBottomLeftRadius() {
            return this.borderBottomLeftRadius;
        }

        public final float getBorderBottomRightRadius() {
            return this.borderBottomRightRadius;
        }

        public final Integer getBorderColor() {
            return this.borderColor;
        }

        public final float getBorderRadius() {
            return this.borderRadius;
        }

        public final String getBorderStyle() {
            return this.borderStyle;
        }

        public final float getBorderTopLeftRadius() {
            return this.borderTopLeftRadius;
        }

        public final float getBorderTopRightRadius() {
            return this.borderTopRightRadius;
        }

        public final float getBorderWidth() {
            return this.borderWidth;
        }

        public final boolean getExclusive() {
            return this.exclusive;
        }

        public final Integer getRippleColor() {
            return this.rippleColor;
        }

        public final Integer getRippleRadius() {
            return this.rippleRadius;
        }

        public final boolean getUseBorderlessDrawable() {
            return this.useBorderlessDrawable;
        }

        public final boolean getUseDrawableOnForeground() {
            return this.useDrawableOnForeground;
        }

        @Override // Sb.q.d
        public Boolean h(C1069d<?> c1069d) {
            return q.d.a.g(this, c1069d);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
            kotlin.jvm.internal.l.g(info, "info");
            super.onInitializeAccessibilityNodeInfo(info);
            Object tag = super.getTag(C1934n.f24967r);
            if (tag instanceof String) {
                info.setViewIdResourceName((String) tag);
            }
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent ev) {
            kotlin.jvm.internal.l.g(ev, "ev");
            if (super.onInterceptTouchEvent(ev)) {
                return true;
            }
            onTouchEvent(ev);
            return isPressed();
        }

        @Override // android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyUp(int keyCode, KeyEvent event) {
            this.receivedKeyEvent = true;
            return super.onKeyUp(keyCode, event);
        }

        @Override // android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent event) {
            kotlin.jvm.internal.l.g(event, "event");
            long eventTime = event.getEventTime();
            int action = event.getAction();
            a aVar = f30095O;
            if (aVar != null && aVar != this) {
                kotlin.jvm.internal.l.d(aVar);
                if (aVar.exclusive) {
                    if (isPressed()) {
                        setPressed(false);
                    }
                    this.lastEventTime = eventTime;
                    this.lastAction = action;
                    return false;
                }
            }
            if (event.getAction() == 3) {
                r();
            }
            if (this.lastEventTime == eventTime && this.lastAction == action && action != 3) {
                return false;
            }
            this.lastEventTime = eventTime;
            this.lastAction = action;
            return super.onTouchEvent(event);
        }

        @Override // android.view.View
        public boolean performClick() {
            if (q(this, null, 1, null)) {
                return false;
            }
            Context context = getContext();
            kotlin.jvm.internal.l.f(context, "getContext(...)");
            if (com.swmansion.gesturehandler.react.a.c(context)) {
                k kVarO = o();
                if (kVarO != null) {
                    kVarO.f(this);
                }
            } else if (this.receivedKeyEvent) {
                k kVarO2 = o();
                if (kVarO2 != null) {
                    kVarO2.f(this);
                }
                this.receivedKeyEvent = false;
            }
            if (f30096P != this) {
                return false;
            }
            r();
            f30096P = null;
            return super.performClick();
        }

        @Override // android.view.View
        public void setBackgroundColor(int color) {
            this._backgroundColor = color;
            this.needBackgroundUpdate = true;
        }

        public final void setBorderBottomLeftRadius(float f10) {
            this.borderBottomLeftRadius = f10 * getResources().getDisplayMetrics().density;
            this.needBackgroundUpdate = true;
        }

        public final void setBorderBottomRightRadius(float f10) {
            this.borderBottomRightRadius = f10 * getResources().getDisplayMetrics().density;
            this.needBackgroundUpdate = true;
        }

        public final void setBorderColor(Integer num) {
            this.borderColor = num;
            this.needBackgroundUpdate = true;
        }

        public final void setBorderRadius(float f10) {
            this.borderRadius = f10 * getResources().getDisplayMetrics().density;
            this.needBackgroundUpdate = true;
        }

        public final void setBorderStyle(String str) {
            this.borderStyle = str;
            this.needBackgroundUpdate = true;
        }

        public final void setBorderTopLeftRadius(float f10) {
            this.borderTopLeftRadius = f10 * getResources().getDisplayMetrics().density;
            this.needBackgroundUpdate = true;
        }

        public final void setBorderTopRightRadius(float f10) {
            this.borderTopRightRadius = f10 * getResources().getDisplayMetrics().density;
            this.needBackgroundUpdate = true;
        }

        public final void setBorderWidth(float f10) {
            this.borderWidth = f10 * getResources().getDisplayMetrics().density;
            this.needBackgroundUpdate = true;
        }

        public final void setExclusive(boolean z10) {
            this.exclusive = z10;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0021  */
        @Override // android.view.View
        public void setPressed(boolean pressed) {
            boolean z10;
            if (pressed && s()) {
                f30096P = this;
            }
            if (!this.exclusive) {
                a aVar = f30095O;
                z10 = (aVar == null || !aVar.exclusive) && !q(this, null, 1, null);
            }
            if (!pressed || f30095O == this || z10) {
                this.isTouched = pressed;
                super.setPressed(pressed);
            }
            if (pressed || f30095O != this) {
                return;
            }
            this.isTouched = false;
        }

        public final void setRippleColor(Integer num) {
            this.rippleColor = num;
            this.needBackgroundUpdate = true;
        }

        public final void setRippleRadius(Integer num) {
            this.rippleRadius = num;
            this.needBackgroundUpdate = true;
        }

        public final void setTouched(boolean z10) {
            this.isTouched = z10;
        }

        public final void setUseBorderlessDrawable(boolean z10) {
            this.useBorderlessDrawable = z10;
        }

        public final void setUseDrawableOnForeground(boolean z10) {
            this.useDrawableOnForeground = z10;
            this.needBackgroundUpdate = true;
        }

        public final void t() {
            if (this.needBackgroundUpdate) {
                this.needBackgroundUpdate = false;
                if (this._backgroundColor == 0) {
                    setBackground(null);
                }
                setForeground(null);
                Drawable drawableM = m();
                Drawable drawableL = l();
                if (getHasBorderRadii() && (drawableM instanceof RippleDrawable)) {
                    PaintDrawable paintDrawable = new PaintDrawable(-1);
                    paintDrawable.setCornerRadii(j());
                    ((RippleDrawable) drawableM).setDrawableByLayerId(R.id.mask, paintDrawable);
                }
                if (this.useDrawableOnForeground) {
                    setForeground(drawableM);
                    int i10 = this._backgroundColor;
                    if (i10 != 0) {
                        u(i10, drawableL, null);
                        return;
                    }
                    return;
                }
                int i11 = this._backgroundColor;
                if (i11 == 0 && this.rippleColor == null) {
                    setBackground(new LayerDrawable(new Drawable[]{drawableM, drawableL}));
                } else {
                    u(i11, drawableL, drawableM);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void n(View view) {
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDrawableHotspotChanged(float x10, float y10) {
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
        }
    }
}
