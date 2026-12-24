package com.swmansion.rnscreens.gamma.tabs;

import Ic.ObservableProperty;
import android.content.res.Configuration;
import android.view.Choreographer;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.x;
import com.facebook.react.uimanager.D0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.D;
import p277rc.C3181o;

/* JADX INFO: compiled from: TabsHost.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00072\u00020\u00012\u00020\u0002:\u0002,.B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0014¢\u0006\u0004\b!\u0010\u000eJ\u001f\u0010#\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0011H\u0000¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0011H\u0000¢\u0006\u0004\b%\u0010\u0014J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u001cH\u0000¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0000¢\u0006\u0004\b)\u0010\u000eJ\u001f\u0010,\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b.\u0010(J\u0019\u0010/\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u0010\u000eJ\u0019\u00107\u001a\u00020\n2\b\u00106\u001a\u0004\u0018\u000101H\u0014¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\nH\u0000¢\u0006\u0004\b9\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010:\u001a\u0004\b;\u0010<R\u0018\u0010@\u001a\u00060=R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010FR\u0014\u0010J\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010IR\"\u0010Q\u001a\u00020K8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u0010\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0018\u0010T\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010SR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00170U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\\R\u0014\u0010`\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010_R/\u0010f\u001a\u0004\u0018\u00010\u00112\b\u0010a\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010b\u001a\u0004\bc\u0010\u001b\"\u0004\bd\u0010eR/\u0010j\u001a\u0004\u0018\u00010\u00112\b\u0010a\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010b\u001a\u0004\bh\u0010\u001b\"\u0004\bi\u0010eR+\u0010n\u001a\u00020*2\u0006\u0010a\u001a\u00020*8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010b\u001a\u0004\b>\u0010k\"\u0004\bl\u0010mR/\u0010q\u001a\u0004\u0018\u00010\u00112\b\u0010a\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010b\u001a\u0004\bo\u0010\u001b\"\u0004\bp\u0010eR/\u0010x\u001a\u0004\u0018\u00010r2\b\u0010a\u001a\u0004\u0018\u00010r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bs\u0010b\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR/\u0010|\u001a\u0004\u0018\u00010\u00112\b\u0010a\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\by\u0010b\u001a\u0004\bz\u0010\u001b\"\u0004\b{\u0010eR0\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00112\b\u0010a\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b}\u0010b\u001a\u0004\b~\u0010\u001b\"\u0004\b\u007f\u0010eR3\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00112\b\u0010a\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010b\u001a\u0005\b\u0082\u0001\u0010\u001b\"\u0005\b\u0083\u0001\u0010eR7\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0085\u00012\t\u0010a\u001a\u0005\u0018\u00010\u0085\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0086\u0001\u0010b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R7\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0085\u00012\t\u0010a\u001a\u0005\u0018\u00010\u0085\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u008c\u0001\u0010b\u001a\u0006\b\u008d\u0001\u0010\u0088\u0001\"\u0006\b\u008e\u0001\u0010\u008a\u0001R3\u0010\u0093\u0001\u001a\u0004\u0018\u00010r2\b\u0010a\u001a\u0004\u0018\u00010r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0090\u0001\u0010b\u001a\u0005\b\u0091\u0001\u0010u\"\u0005\b\u0092\u0001\u0010wR3\u0010\u0097\u0001\u001a\u0004\u0018\u00010r2\b\u0010a\u001a\u0004\u0018\u00010r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010b\u001a\u0005\b\u0095\u0001\u0010u\"\u0005\b\u0096\u0001\u0010wR3\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00112\b\u0010a\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010b\u001a\u0005\b\u0099\u0001\u0010\u001b\"\u0005\b\u009a\u0001\u0010eR3\u0010\u009f\u0001\u001a\u0004\u0018\u00010r2\b\u0010a\u001a\u0004\u0018\u00010r8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u009c\u0001\u0010b\u001a\u0005\b\u009d\u0001\u0010u\"\u0005\b\u009e\u0001\u0010wR\u0018\u0010£\u0001\u001a\u00030 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0017\u0010¦\u0001\u001a\u00020R8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001¨\u0006§\u0001"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/m;", "Landroid/widget/LinearLayout;", "Lcom/swmansion/rnscreens/gamma/tabs/b;", "Lcom/facebook/react/uimanager/D0;", "reactContext", "<init>", "(Lcom/facebook/react/uimanager/D0;)V", "T", "oldValue", "newValue", "Lqc/E;", "G", "(Ljava/lang/Object;Ljava/lang/Object;)V", "E", "()V", "H", "y", "", "uiMode", "p", "(I)V", "q", "itemId", "Lcom/swmansion/rnscreens/gamma/tabs/e;", "r", "(I)Lcom/swmansion/rnscreens/gamma/tabs/e;", "getSelectedTabScreenFragmentId", "()Ljava/lang/Integer;", "Lcom/swmansion/rnscreens/gamma/tabs/a;", "tabScreen", "Landroid/view/MenuItem;", "t", "(Lcom/swmansion/rnscreens/gamma/tabs/a;)Landroid/view/MenuItem;", "onAttachedToWindow", "index", "w", "(Lcom/swmansion/rnscreens/gamma/tabs/a;I)V", "D", "reactSubview", "C", "(Lcom/swmansion/rnscreens/gamma/tabs/a;)V", "z", "", "isFocused", "b", "(Lcom/swmansion/rnscreens/gamma/tabs/a;Z)V", "a", "s", "(Lcom/swmansion/rnscreens/gamma/tabs/a;)Lcom/swmansion/rnscreens/gamma/tabs/e;", "Landroid/content/res/Configuration;", "config", "d", "(Lcom/swmansion/rnscreens/gamma/tabs/a;Landroid/content/res/Configuration;)V", "requestLayout", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "x", "Lcom/facebook/react/uimanager/D0;", "getReactContext", "()Lcom/facebook/react/uimanager/D0;", "Lcom/swmansion/rnscreens/gamma/tabs/m$b;", "u", "Lcom/swmansion/rnscreens/gamma/tabs/m$b;", "containerUpdateCoordinator", "Landroidx/appcompat/view/d;", "v", "Landroidx/appcompat/view/d;", "wrappedContext", "Lcom/google/android/material/bottomnavigation/c;", "Lcom/google/android/material/bottomnavigation/c;", "bottomNavigationView", "Landroid/widget/FrameLayout;", "Landroid/widget/FrameLayout;", "contentView", "Lcom/swmansion/rnscreens/gamma/tabs/r;", "Lcom/swmansion/rnscreens/gamma/tabs/r;", "getEventEmitter$react_native_screens_release", "()Lcom/swmansion/rnscreens/gamma/tabs/r;", "setEventEmitter$react_native_screens_release", "(Lcom/swmansion/rnscreens/gamma/tabs/r;)V", "eventEmitter", "Landroidx/fragment/app/q;", "Landroidx/fragment/app/q;", "fragmentManager", "", "A", "Ljava/util/List;", "tabScreenFragments", "B", "Ljava/lang/Integer;", "lastAppliedUiMode", "Z", "isLayoutEnqueued", "Lcom/swmansion/rnscreens/gamma/tabs/p;", "Lcom/swmansion/rnscreens/gamma/tabs/p;", "appearanceCoordinator", "<set-?>", "LIc/d;", "getTabBarBackgroundColor", "setTabBarBackgroundColor", "(Ljava/lang/Integer;)V", "tabBarBackgroundColor", "F", "getTabBarItemActiveIndicatorColor", "setTabBarItemActiveIndicatorColor", "tabBarItemActiveIndicatorColor", "()Z", "setTabBarItemActiveIndicatorEnabled", "(Z)V", "isTabBarItemActiveIndicatorEnabled", "getTabBarItemIconColor", "setTabBarItemIconColor", "tabBarItemIconColor", "", "I", "getTabBarItemTitleFontFamily", "()Ljava/lang/String;", "setTabBarItemTitleFontFamily", "(Ljava/lang/String;)V", "tabBarItemTitleFontFamily", "J", "getTabBarItemIconColorActive", "setTabBarItemIconColorActive", "tabBarItemIconColorActive", "K", "getTabBarItemTitleFontColor", "setTabBarItemTitleFontColor", "tabBarItemTitleFontColor", "L", "getTabBarItemTitleFontColorActive", "setTabBarItemTitleFontColorActive", "tabBarItemTitleFontColorActive", "", "M", "getTabBarItemTitleFontSize", "()Ljava/lang/Float;", "setTabBarItemTitleFontSize", "(Ljava/lang/Float;)V", "tabBarItemTitleFontSize", "N", "getTabBarItemTitleFontSizeActive", "setTabBarItemTitleFontSizeActive", "tabBarItemTitleFontSizeActive", "O", "getTabBarItemTitleFontWeight", "setTabBarItemTitleFontWeight", "tabBarItemTitleFontWeight", "P", "getTabBarItemTitleFontStyle", "setTabBarItemTitleFontStyle", "tabBarItemTitleFontStyle", "Q", "getTabBarItemRippleColor", "setTabBarItemRippleColor", "tabBarItemRippleColor", "R", "getTabBarItemLabelVisibilityMode", "setTabBarItemLabelVisibilityMode", "tabBarItemLabelVisibilityMode", "Landroid/view/Choreographer$FrameCallback;", "S", "Landroid/view/Choreographer$FrameCallback;", "layoutCallback", "getRequireFragmentManager", "()Landroidx/fragment/app/q;", "requireFragmentManager", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m extends LinearLayout implements com.swmansion.rnscreens.gamma.tabs.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final List<com.swmansion.rnscreens.gamma.tabs.e> tabScreenFragments;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private Integer lastAppliedUiMode;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private boolean isLayoutEnqueued;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final com.swmansion.rnscreens.gamma.tabs.p appearanceCoordinator;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarBackgroundColor;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemActiveIndicatorColor;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final Ic.d isTabBarItemActiveIndicatorEnabled;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemIconColor;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemTitleFontFamily;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemIconColorActive;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemTitleFontColor;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemTitleFontColorActive;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemTitleFontSize;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemTitleFontSizeActive;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemTitleFontWeight;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemTitleFontStyle;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemRippleColor;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemLabelVisibilityMode;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private final Choreographer.FrameCallback layoutCallback;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final D0 reactContext;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final b containerUpdateCoordinator;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final androidx.appcompat.view.d wrappedContext;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final com.google.android.material.bottomnavigation.c bottomNavigationView;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final FrameLayout contentView;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public r eventEmitter;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private androidx.fragment.app.q fragmentManager;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f30369U = {D.f(new kotlin.jvm.internal.r(m.class, "tabBarBackgroundColor", "getTabBarBackgroundColor()Ljava/lang/Integer;", 0)), D.f(new kotlin.jvm.internal.r(m.class, "tabBarItemActiveIndicatorColor", "getTabBarItemActiveIndicatorColor()Ljava/lang/Integer;", 0)), D.f(new kotlin.jvm.internal.r(m.class, "isTabBarItemActiveIndicatorEnabled", "isTabBarItemActiveIndicatorEnabled()Z", 0)), D.f(new kotlin.jvm.internal.r(m.class, "tabBarItemIconColor", "getTabBarItemIconColor()Ljava/lang/Integer;", 0)), D.f(new kotlin.jvm.internal.r(m.class, "tabBarItemTitleFontFamily", "getTabBarItemTitleFontFamily()Ljava/lang/String;", 0)), D.f(new kotlin.jvm.internal.r(m.class, "tabBarItemIconColorActive", "getTabBarItemIconColorActive()Ljava/lang/Integer;", 0)), D.f(new kotlin.jvm.internal.r(m.class, "tabBarItemTitleFontColor", "getTabBarItemTitleFontColor()Ljava/lang/Integer;", 0)), D.f(new kotlin.jvm.internal.r(m.class, "tabBarItemTitleFontColorActive", "getTabBarItemTitleFontColorActive()Ljava/lang/Integer;", 0)), D.f(new kotlin.jvm.internal.r(m.class, "tabBarItemTitleFontSize", "getTabBarItemTitleFontSize()Ljava/lang/Float;", 0)), D.f(new kotlin.jvm.internal.r(m.class, "tabBarItemTitleFontSizeActive", "getTabBarItemTitleFontSizeActive()Ljava/lang/Float;", 0)), D.f(new kotlin.jvm.internal.r(m.class, "tabBarItemTitleFontWeight", "getTabBarItemTitleFontWeight()Ljava/lang/String;", 0)), D.f(new kotlin.jvm.internal.r(m.class, "tabBarItemTitleFontStyle", "getTabBarItemTitleFontStyle()Ljava/lang/String;", 0)), D.f(new kotlin.jvm.internal.r(m.class, "tabBarItemRippleColor", "getTabBarItemRippleColor()Ljava/lang/Integer;", 0)), D.f(new kotlin.jvm.internal.r(m.class, "tabBarItemLabelVisibilityMode", "getTabBarItemLabelVisibilityMode()Ljava/lang/String;", 0))};

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TabsHost.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0006J\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0006J\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0006J\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0006R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/m$b;", "", "<init>", "(Lcom/swmansion/rnscreens/gamma/tabs/m;)V", "Lqc/E;", "i", "()V", "d", "c", "b", "g", "e", "h", "", "a", "Z", "isUpdatePending", "isSelectedTabInvalidated", "isBottomNavigationMenuInvalidated", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean isUpdatePending;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean isSelectedTabInvalidated;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private boolean isBottomNavigationMenuInvalidated;

        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(b bVar) {
            bVar.i();
        }

        private final void i() {
            if (this.isUpdatePending) {
                h();
            }
        }

        public final void b() {
            d();
            c();
        }

        public final void c() {
            this.isBottomNavigationMenuInvalidated = true;
        }

        public final void d() {
            this.isSelectedTabInvalidated = true;
        }

        public final void e() {
            this.isUpdatePending = true;
            m.this.post(new Runnable() { // from class: com.swmansion.rnscreens.gamma.tabs.n
                @Override // java.lang.Runnable
                public final void run() {
                    m.b.f(this.f30414q);
                }
            });
        }

        public final void g() {
            if (this.isUpdatePending) {
                return;
            }
            e();
        }

        public final void h() {
            this.isUpdatePending = false;
            if (this.isSelectedTabInvalidated) {
                this.isSelectedTabInvalidated = false;
                m.this.H();
            }
            if (this.isBottomNavigationMenuInvalidated) {
                this.isBottomNavigationMenuInvalidated = false;
                m.this.E();
            }
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$c", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends ObservableProperty<Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30400b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj, m mVar) {
            super(obj);
            this.f30400b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, Float oldValue, Float newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            m mVar = this.f30400b;
            mVar.G(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$d", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends ObservableProperty<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30401b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, m mVar) {
            super(obj);
            this.f30401b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, String oldValue, String newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            m mVar = this.f30401b;
            mVar.G(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$e", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e extends ObservableProperty<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30402b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj, m mVar) {
            super(obj);
            this.f30402b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, String oldValue, String newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            m mVar = this.f30402b;
            mVar.G(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$f", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class f extends ObservableProperty<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30403b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Object obj, m mVar) {
            super(obj);
            this.f30403b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, Integer oldValue, Integer newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            m mVar = this.f30403b;
            mVar.G(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$g", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class g extends ObservableProperty<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30404b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Object obj, m mVar) {
            super(obj);
            this.f30404b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, String oldValue, String newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            m mVar = this.f30404b;
            mVar.G(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$h", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class h extends ObservableProperty<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30405b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Object obj, m mVar) {
            super(obj);
            this.f30405b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, Integer oldValue, Integer newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            m mVar = this.f30405b;
            mVar.G(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$i", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class i extends ObservableProperty<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30406b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Object obj, m mVar) {
            super(obj);
            this.f30406b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, Integer oldValue, Integer newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            m mVar = this.f30406b;
            mVar.G(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$j", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class j extends ObservableProperty<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30407b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Object obj, m mVar) {
            super(obj);
            this.f30407b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, Boolean oldValue, Boolean newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            Boolean bool = newValue;
            bool.booleanValue();
            Boolean bool2 = oldValue;
            bool2.booleanValue();
            this.f30407b.G(bool2, bool);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$k", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class k extends ObservableProperty<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30408b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Object obj, m mVar) {
            super(obj);
            this.f30408b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, Integer oldValue, Integer newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            m mVar = this.f30408b;
            mVar.G(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$l", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class l extends ObservableProperty<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30409b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Object obj, m mVar) {
            super(obj);
            this.f30409b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, String oldValue, String newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            m mVar = this.f30409b;
            mVar.G(oldValue, newValue);
        }
    }

    /* JADX INFO: renamed from: com.swmansion.rnscreens.gamma.tabs.m$m, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$m", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0368m extends ObservableProperty<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30410b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0368m(Object obj, m mVar) {
            super(obj);
            this.f30410b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, Integer oldValue, Integer newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            m mVar = this.f30410b;
            mVar.G(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$n", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class n extends ObservableProperty<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30411b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Object obj, m mVar) {
            super(obj);
            this.f30411b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, Integer oldValue, Integer newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            m mVar = this.f30411b;
            mVar.G(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$o", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class o extends ObservableProperty<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30412b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Object obj, m mVar) {
            super(obj);
            this.f30412b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, Integer oldValue, Integer newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            m mVar = this.f30412b;
            mVar.G(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/m$p", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class p extends ObservableProperty<Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f30413b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Object obj, m mVar) {
            super(obj);
            this.f30413b = mVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, Float oldValue, Float newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            m mVar = this.f30413b;
            mVar.G(oldValue, newValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(D0 reactContext) {
        super(reactContext);
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        this.reactContext = reactContext;
        this.containerUpdateCoordinator = new b();
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(reactContext, p243p8.k.f42738e);
        this.wrappedContext = dVar;
        com.google.android.material.bottomnavigation.c cVar = new com.google.android.material.bottomnavigation.c(dVar);
        cVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.bottomNavigationView = cVar;
        FrameLayout frameLayout = new FrameLayout(reactContext);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.weight = 1.0f;
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setId(Yb.e.f11368a.a());
        this.contentView = frameLayout;
        ArrayList arrayList = new ArrayList();
        this.tabScreenFragments = arrayList;
        this.appearanceCoordinator = new com.swmansion.rnscreens.gamma.tabs.p(dVar, cVar, arrayList);
        Ic.a aVar = Ic.a.f3933a;
        this.tabBarBackgroundColor = new h(null, this);
        this.tabBarItemActiveIndicatorColor = new i(null, this);
        this.isTabBarItemActiveIndicatorEnabled = new j(Boolean.TRUE, this);
        this.tabBarItemIconColor = new k(null, this);
        this.tabBarItemTitleFontFamily = new l(null, this);
        this.tabBarItemIconColorActive = new C0368m(null, this);
        this.tabBarItemTitleFontColor = new n(null, this);
        this.tabBarItemTitleFontColorActive = new o(null, this);
        this.tabBarItemTitleFontSize = new p(null, this);
        this.tabBarItemTitleFontSizeActive = new c(null, this);
        this.tabBarItemTitleFontWeight = new d(null, this);
        this.tabBarItemTitleFontStyle = new e(null, this);
        this.tabBarItemRippleColor = new f(null, this);
        this.tabBarItemLabelVisibilityMode = new g(null, this);
        setOrientation(1);
        addView(frameLayout);
        addView(cVar);
        cVar.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.swmansion.rnscreens.gamma.tabs.g
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                m.k(view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        });
        cVar.setOnItemSelectedListener(new com.google.android.material.navigation.e.c() { // from class: com.swmansion.rnscreens.gamma.tabs.h
            @Override // com.google.android.material.navigation.e.c
            public final boolean a(MenuItem menuItem) {
                return m.l(this.f30363a, menuItem);
            }
        });
        this.layoutCallback = new Choreographer.FrameCallback() { // from class: com.swmansion.rnscreens.gamma.tabs.i
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                m.v(this.f30364q, j10);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A(a aVar, com.swmansion.rnscreens.gamma.tabs.e it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it.getTabScreen() == aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        p064dc.f.f31201a.a("TabsHost", "updateBottomNavigationViewAppearance");
        this.appearanceCoordinator.c(this);
        com.google.android.material.bottomnavigation.c cVar = this.bottomNavigationView;
        Integer selectedTabScreenFragmentId = getSelectedTabScreenFragmentId();
        if (selectedTabScreenFragmentId == null) {
            throw new IllegalStateException("[RNScreens] A single selected tab must be present");
        }
        cVar.setSelectedItemId(selectedTabScreenFragmentId.intValue());
        post(new Runnable() { // from class: com.swmansion.rnscreens.gamma.tabs.l
            @Override // java.lang.Runnable
            public final void run() {
                m.F(this.f30367q);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(m mVar) {
        mVar.y();
        p064dc.f.f31201a.a("TabsHost", "BottomNavigationView request layout");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void G(T oldValue, T newValue) {
        if (kotlin.jvm.internal.l.c(newValue, oldValue)) {
            return;
        }
        b bVar = this.containerUpdateCoordinator;
        bVar.c();
        bVar.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H() {
        Object next;
        Iterator<T> it = this.tabScreenFragments.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((com.swmansion.rnscreens.gamma.tabs.e) next).getTabScreen().getIsFocusedTab());
        if (next == null) {
            throw new IllegalStateException("[RNScreens] No focused tab present");
        }
        com.swmansion.rnscreens.gamma.tabs.e eVar = (com.swmansion.rnscreens.gamma.tabs.e) next;
        if (getRequireFragmentManager().u0().size() > 1) {
            throw new IllegalStateException("[RNScreens] There can be only a single focused tab");
        }
        List<androidx.fragment.app.i> listU0 = getRequireFragmentManager().u0();
        kotlin.jvm.internal.l.f(listU0, "getFragments(...)");
        androidx.fragment.app.i iVar = (androidx.fragment.app.i) C3181o.i0(listU0);
        if (eVar == iVar) {
            return;
        }
        x xVarS = getRequireFragmentManager().n().s(true);
        if (iVar != null) {
            xVarS.m(iVar);
        }
        xVarS.b(this.contentView.getId(), eVar);
        xVarS.j();
    }

    private final androidx.fragment.app.q getRequireFragmentManager() {
        androidx.fragment.app.q qVar = this.fragmentManager;
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException("[RNScreens] Nullish fragment manager");
    }

    private final Integer getSelectedTabScreenFragmentId() {
        if (this.tabScreenFragments.isEmpty()) {
            return null;
        }
        Iterator<com.swmansion.rnscreens.gamma.tabs.e> it = this.tabScreenFragments.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next().getTabScreen().getIsFocusedTab()) {
                return Integer.valueOf(i10);
            }
            i10++;
        }
        i10 = -1;
        return Integer.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        p064dc.f.f31201a.a("TabsHost", "BottomNavigationView layout changed {" + i10 + ", " + i11 + "} {" + (i12 - i10) + ", " + (i13 - i11) + "}");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(m mVar, MenuItem item) {
        String tabKey;
        a tabScreen;
        kotlin.jvm.internal.l.g(item, "item");
        p064dc.f.f31201a.a("TabsHost", "Item selected " + item);
        com.swmansion.rnscreens.gamma.tabs.e eVarR = mVar.r(item.getItemId());
        if (eVarR == null || (tabScreen = eVarR.getTabScreen()) == null || (tabKey = tabScreen.getTabKey()) == null) {
            tabKey = "undefined";
        }
        mVar.getEventEmitter$react_native_screens_release().d(tabKey);
        return true;
    }

    private final void p(int uiMode) {
        Integer num = this.lastAppliedUiMode;
        if (num != null && uiMode == num.intValue()) {
            return;
        }
        if (uiMode == 16) {
            this.wrappedContext.setTheme(p243p8.k.f42739f);
        } else if (uiMode != 32) {
            this.wrappedContext.setTheme(p243p8.k.f42738e);
        } else {
            this.wrappedContext.setTheme(p243p8.k.f42737d);
        }
        this.appearanceCoordinator.c(this);
        this.lastAppliedUiMode = Integer.valueOf(uiMode);
    }

    private final void q() {
        measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
        layout(getLeft(), getTop(), getRight(), getBottom());
    }

    private final com.swmansion.rnscreens.gamma.tabs.e r(int itemId) {
        return (com.swmansion.rnscreens.gamma.tabs.e) C3181o.j0(this.tabScreenFragments, itemId);
    }

    private final MenuItem t(a tabScreen) {
        Iterator<com.swmansion.rnscreens.gamma.tabs.e> it = this.tabScreenFragments.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (it.next().getTabScreen() == tabScreen) {
                break;
            }
            i10++;
        }
        Integer numValueOf = Integer.valueOf(i10);
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        return this.bottomNavigationView.getMenu().findItem(numValueOf.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(m mVar, long j10) {
        mVar.isLayoutEnqueued = false;
        mVar.q();
    }

    private final void y() {
        if (this.isLayoutEnqueued || this.layoutCallback == null) {
            return;
        }
        this.isLayoutEnqueued = true;
        com.facebook.react.modules.core.b.INSTANCE.a().k(com.facebook.react.modules.core.b.a.NATIVE_ANIMATED_MODULE, this.layoutCallback);
    }

    public final void C(final a reactSubview) {
        kotlin.jvm.internal.l.g(reactSubview, "reactSubview");
        List<com.swmansion.rnscreens.gamma.tabs.e> list = this.tabScreenFragments;
        final Function1 function1 = new Function1() { // from class: com.swmansion.rnscreens.gamma.tabs.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(m.A(reactSubview, (e) obj));
            }
        };
        boolean zRemoveIf = list.removeIf(new Predicate() { // from class: com.swmansion.rnscreens.gamma.tabs.k
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return m.B(function1, obj);
            }
        });
        Boolean boolValueOf = Boolean.valueOf(zRemoveIf);
        if (!zRemoveIf) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            reactSubview.setTabScreenDelegate$react_native_screens_release(null);
            b bVar = this.containerUpdateCoordinator;
            bVar.b();
            bVar.g();
        }
    }

    public final void D(int index) {
        this.tabScreenFragments.remove(index).getTabScreen().setTabScreenDelegate$react_native_screens_release(null);
        b bVar = this.containerUpdateCoordinator;
        bVar.b();
        bVar.g();
    }

    @Override // com.swmansion.rnscreens.gamma.tabs.b
    public void a(a tabScreen) {
        kotlin.jvm.internal.l.g(tabScreen, "tabScreen");
        MenuItem menuItemT = t(tabScreen);
        if (menuItemT != null) {
            this.appearanceCoordinator.a(menuItemT, tabScreen);
        }
    }

    @Override // com.swmansion.rnscreens.gamma.tabs.b
    public void b(a tabScreen, boolean isFocused) {
        kotlin.jvm.internal.l.g(tabScreen, "tabScreen");
        b bVar = this.containerUpdateCoordinator;
        bVar.b();
        bVar.g();
    }

    @Override // com.swmansion.rnscreens.gamma.tabs.b
    public void d(a tabScreen, Configuration config) {
        kotlin.jvm.internal.l.g(tabScreen, "tabScreen");
        kotlin.jvm.internal.l.g(config, "config");
        onConfigurationChanged(config);
    }

    public final r getEventEmitter$react_native_screens_release() {
        r rVar = this.eventEmitter;
        if (rVar != null) {
            return rVar;
        }
        kotlin.jvm.internal.l.u("eventEmitter");
        return null;
    }

    public final D0 getReactContext() {
        return this.reactContext;
    }

    public final Integer getTabBarBackgroundColor() {
        return (Integer) this.tabBarBackgroundColor.a(this, f30369U[0]);
    }

    public final Integer getTabBarItemActiveIndicatorColor() {
        return (Integer) this.tabBarItemActiveIndicatorColor.a(this, f30369U[1]);
    }

    public final Integer getTabBarItemIconColor() {
        return (Integer) this.tabBarItemIconColor.a(this, f30369U[3]);
    }

    public final Integer getTabBarItemIconColorActive() {
        return (Integer) this.tabBarItemIconColorActive.a(this, f30369U[5]);
    }

    public final String getTabBarItemLabelVisibilityMode() {
        return (String) this.tabBarItemLabelVisibilityMode.a(this, f30369U[13]);
    }

    public final Integer getTabBarItemRippleColor() {
        return (Integer) this.tabBarItemRippleColor.a(this, f30369U[12]);
    }

    public final Integer getTabBarItemTitleFontColor() {
        return (Integer) this.tabBarItemTitleFontColor.a(this, f30369U[6]);
    }

    public final Integer getTabBarItemTitleFontColorActive() {
        return (Integer) this.tabBarItemTitleFontColorActive.a(this, f30369U[7]);
    }

    public final String getTabBarItemTitleFontFamily() {
        return (String) this.tabBarItemTitleFontFamily.a(this, f30369U[4]);
    }

    public final Float getTabBarItemTitleFontSize() {
        return (Float) this.tabBarItemTitleFontSize.a(this, f30369U[8]);
    }

    public final Float getTabBarItemTitleFontSizeActive() {
        return (Float) this.tabBarItemTitleFontSizeActive.a(this, f30369U[9]);
    }

    public final String getTabBarItemTitleFontStyle() {
        return (String) this.tabBarItemTitleFontStyle.a(this, f30369U[11]);
    }

    public final String getTabBarItemTitleFontWeight() {
        return (String) this.tabBarItemTitleFontWeight.a(this, f30369U[10]);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        p064dc.f.f31201a.a("TabsHost", "TabsHost [" + getId() + "] attached to window");
        super.onAttachedToWindow();
        androidx.fragment.app.q qVarA = Yb.b.f11366a.a(this);
        if (qVarA == null) {
            throw new IllegalStateException("[RNScreens] Nullish fragment manager - can't run container operations");
        }
        this.fragmentManager = qVarA;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (newConfig != null) {
            p(newConfig.uiMode & 48);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        y();
    }

    @Override // com.swmansion.rnscreens.gamma.tabs.b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public com.swmansion.rnscreens.gamma.tabs.e c(a tabScreen) {
        Object next;
        kotlin.jvm.internal.l.g(tabScreen, "tabScreen");
        Iterator<T> it = this.tabScreenFragments.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((com.swmansion.rnscreens.gamma.tabs.e) next).getTabScreen() == tabScreen) {
                return (com.swmansion.rnscreens.gamma.tabs.e) next;
            }
        }
        next = null;
        return (com.swmansion.rnscreens.gamma.tabs.e) next;
    }

    public final void setEventEmitter$react_native_screens_release(r rVar) {
        kotlin.jvm.internal.l.g(rVar, "<set-?>");
        this.eventEmitter = rVar;
    }

    public final void setTabBarBackgroundColor(Integer num) {
        this.tabBarBackgroundColor.b(this, f30369U[0], num);
    }

    public final void setTabBarItemActiveIndicatorColor(Integer num) {
        this.tabBarItemActiveIndicatorColor.b(this, f30369U[1], num);
    }

    public final void setTabBarItemActiveIndicatorEnabled(boolean z10) {
        this.isTabBarItemActiveIndicatorEnabled.b(this, f30369U[2], Boolean.valueOf(z10));
    }

    public final void setTabBarItemIconColor(Integer num) {
        this.tabBarItemIconColor.b(this, f30369U[3], num);
    }

    public final void setTabBarItemIconColorActive(Integer num) {
        this.tabBarItemIconColorActive.b(this, f30369U[5], num);
    }

    public final void setTabBarItemLabelVisibilityMode(String str) {
        this.tabBarItemLabelVisibilityMode.b(this, f30369U[13], str);
    }

    public final void setTabBarItemRippleColor(Integer num) {
        this.tabBarItemRippleColor.b(this, f30369U[12], num);
    }

    public final void setTabBarItemTitleFontColor(Integer num) {
        this.tabBarItemTitleFontColor.b(this, f30369U[6], num);
    }

    public final void setTabBarItemTitleFontColorActive(Integer num) {
        this.tabBarItemTitleFontColorActive.b(this, f30369U[7], num);
    }

    public final void setTabBarItemTitleFontFamily(String str) {
        this.tabBarItemTitleFontFamily.b(this, f30369U[4], str);
    }

    public final void setTabBarItemTitleFontSize(Float f10) {
        this.tabBarItemTitleFontSize.b(this, f30369U[8], f10);
    }

    public final void setTabBarItemTitleFontSizeActive(Float f10) {
        this.tabBarItemTitleFontSizeActive.b(this, f30369U[9], f10);
    }

    public final void setTabBarItemTitleFontStyle(String str) {
        this.tabBarItemTitleFontStyle.b(this, f30369U[11], str);
    }

    public final void setTabBarItemTitleFontWeight(String str) {
        this.tabBarItemTitleFontWeight.b(this, f30369U[10], str);
    }

    public final boolean u() {
        return ((Boolean) this.isTabBarItemActiveIndicatorEnabled.a(this, f30369U[2])).booleanValue();
    }

    public final void w(a tabScreen, int index) {
        kotlin.jvm.internal.l.g(tabScreen, "tabScreen");
        if (index < this.bottomNavigationView.getMaxItemCount()) {
            this.tabScreenFragments.add(index, new com.swmansion.rnscreens.gamma.tabs.e(tabScreen));
            tabScreen.setTabScreenDelegate$react_native_screens_release(this);
            b bVar = this.containerUpdateCoordinator;
            bVar.b();
            bVar.g();
            return;
        }
        throw new IllegalArgumentException(("[RNScreens] Attempt to insert TabScreen at index " + index + "; BottomNavigationView supports at most " + this.bottomNavigationView.getMaxItemCount() + " items").toString());
    }

    public final void x() {
        if (getId() == -1) {
            throw new IllegalStateException("[RNScreens] TabsHost must have its tag set when registering event emitters");
        }
        setEventEmitter$react_native_screens_release(new r(this.reactContext, getId()));
    }

    public final void z() {
        Iterator<T> it = this.tabScreenFragments.iterator();
        while (it.hasNext()) {
            ((com.swmansion.rnscreens.gamma.tabs.e) it.next()).getTabScreen().setTabScreenDelegate$react_native_screens_release(null);
        }
        this.tabScreenFragments.clear();
        b bVar = this.containerUpdateCoordinator;
        bVar.b();
        bVar.g();
    }
}
