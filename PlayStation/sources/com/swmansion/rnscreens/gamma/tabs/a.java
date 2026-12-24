package com.swmansion.rnscreens.gamma.tabs;

import Ic.ObservableProperty;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.facebook.react.uimanager.D0;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.D;

/* JADX INFO: compiled from: TabScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001hB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ7\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0019\u0010\u000eJ\u0019\u0010\u001e\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0000¢\u0006\u0004\b\"\u0010\u000eJ\u001f\u0010'\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\u001a0-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R.\u0010A\u001a\u0004\u0018\u0001092\b\u0010:\u001a\u0004\u0018\u0001098\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R/\u0010G\u001a\u0004\u0018\u0001092\b\u0010B\u001a\u0004\u0018\u0001098F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010>\"\u0004\bF\u0010@R/\u0010K\u001a\u0004\u0018\u0001092\b\u0010B\u001a\u0004\u0018\u0001098F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010D\u001a\u0004\bI\u0010>\"\u0004\bJ\u0010@R/\u0010Q\u001a\u0004\u0018\u00010\u00122\b\u0010B\u001a\u0004\u0018\u00010\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bL\u0010D\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR/\u0010U\u001a\u0004\u0018\u00010\u00122\b\u0010B\u001a\u0004\u0018\u00010\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bR\u0010D\u001a\u0004\bS\u0010N\"\u0004\bT\u0010PR/\u0010Y\u001a\u0004\u0018\u0001092\b\u0010B\u001a\u0004\u0018\u0001098F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010D\u001a\u0004\bW\u0010>\"\u0004\bX\u0010@R/\u0010`\u001a\u0004\u0018\u00010Z2\b\u0010B\u001a\u0004\u0018\u00010Z8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b[\u0010D\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R*\u0010f\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\b\u0016\u0010c\"\u0004\bd\u0010e¨\u0006i"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/a;", "Landroid/view/ViewGroup;", "LXb/b;", "Lcom/facebook/react/uimanager/D0;", "reactContext", "<init>", "(Lcom/facebook/react/uimanager/D0;)V", "T", "oldValue", "newValue", "Lqc/E;", "g", "(Ljava/lang/Object;Ljava/lang/Object;)V", "e", "()V", "d", "", "changed", "", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "onAttachedToWindow", "Lcom/swmansion/rnscreens/gamma/tabs/b;", "delegate", "setTabScreenDelegate$react_native_screens_release", "(Lcom/swmansion/rnscreens/gamma/tabs/b;)V", "setTabScreenDelegate", "Landroidx/fragment/app/i;", "getAssociatedFragment", "()Landroidx/fragment/app/i;", "f", "Lcom/swmansion/rnscreens/gamma/tabs/e;", "fragment", "Landroid/content/res/Configuration;", "config", "c", "(Lcom/swmansion/rnscreens/gamma/tabs/e;Landroid/content/res/Configuration;)V", "q", "Lcom/facebook/react/uimanager/D0;", "getReactContext", "()Lcom/facebook/react/uimanager/D0;", "Ljava/lang/ref/WeakReference;", "u", "Ljava/lang/ref/WeakReference;", "tabScreenDelegate", "Lcom/swmansion/rnscreens/gamma/tabs/c;", "v", "Lcom/swmansion/rnscreens/gamma/tabs/c;", "getEventEmitter$react_native_screens_release", "()Lcom/swmansion/rnscreens/gamma/tabs/c;", "setEventEmitter$react_native_screens_release", "(Lcom/swmansion/rnscreens/gamma/tabs/c;)V", "eventEmitter", "", "value", "w", "Ljava/lang/String;", "getTabKey", "()Ljava/lang/String;", "setTabKey", "(Ljava/lang/String;)V", "tabKey", "<set-?>", "x", "LIc/d;", "getTabTitle", "setTabTitle", "tabTitle", "y", "getBadgeValue", "setBadgeValue", "badgeValue", "z", "getTabBarItemBadgeTextColor", "()Ljava/lang/Integer;", "setTabBarItemBadgeTextColor", "(Ljava/lang/Integer;)V", "tabBarItemBadgeTextColor", "A", "getTabBarItemBadgeBackgroundColor", "setTabBarItemBadgeBackgroundColor", "tabBarItemBadgeBackgroundColor", "B", "getIconResourceName", "setIconResourceName", "iconResourceName", "Landroid/graphics/drawable/Drawable;", "C", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "icon", "D", "Z", "()Z", "setFocusedTab", "(Z)V", "isFocusedTab", "E", "a", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a extends ViewGroup implements Xb.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemBadgeBackgroundColor;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final Ic.d iconResourceName;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private final Ic.d icon;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private boolean isFocusedTab;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final D0 reactContext;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private WeakReference<com.swmansion.rnscreens.gamma.tabs.b> tabScreenDelegate;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public com.swmansion.rnscreens.gamma.tabs.c eventEmitter;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private String tabKey;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabTitle;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final Ic.d badgeValue;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final Ic.d tabBarItemBadgeTextColor;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    static final /* synthetic */ Mc.l<Object>[] f30342F = {D.f(new kotlin.jvm.internal.r(a.class, "tabTitle", "getTabTitle()Ljava/lang/String;", 0)), D.f(new kotlin.jvm.internal.r(a.class, "badgeValue", "getBadgeValue()Ljava/lang/String;", 0)), D.f(new kotlin.jvm.internal.r(a.class, "tabBarItemBadgeTextColor", "getTabBarItemBadgeTextColor()Ljava/lang/Integer;", 0)), D.f(new kotlin.jvm.internal.r(a.class, "tabBarItemBadgeBackgroundColor", "getTabBarItemBadgeBackgroundColor()Ljava/lang/Integer;", 0)), D.f(new kotlin.jvm.internal.r(a.class, "iconResourceName", "getIconResourceName()Ljava/lang/String;", 0)), D.f(new kotlin.jvm.internal.r(a.class, "icon", "getIcon()Landroid/graphics/drawable/Drawable;", 0))};

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/a$b", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends ObservableProperty<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f30354b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, a aVar) {
            super(obj);
            this.f30354b = aVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, String oldValue, String newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            a aVar = this.f30354b;
            aVar.g(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/a$c", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends ObservableProperty<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f30355b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj, a aVar) {
            super(obj);
            this.f30355b = aVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, String oldValue, String newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            a aVar = this.f30355b;
            aVar.g(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/a$d", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends ObservableProperty<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f30356b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, a aVar) {
            super(obj);
            this.f30356b = aVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, Integer oldValue, Integer newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            a aVar = this.f30356b;
            aVar.g(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/a$e", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e extends ObservableProperty<Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f30357b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj, a aVar) {
            super(obj);
            this.f30357b = aVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, Integer oldValue, Integer newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            a aVar = this.f30357b;
            aVar.g(oldValue, newValue);
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/a$f", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class f extends ObservableProperty<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f30358b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Object obj, a aVar) {
            super(obj);
            this.f30358b = aVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, String oldValue, String newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            String str = newValue;
            if (kotlin.jvm.internal.l.c(str, oldValue)) {
                return;
            }
            a aVar = this.f30358b;
            aVar.setIcon(Yb.d.a(aVar.getReactContext(), str));
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/a$g", "LIc/b;", "LMc/l;", "property", "oldValue", "newValue", "Lqc/E;", "c", "(LMc/l;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class g extends ObservableProperty<Drawable> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f30359b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Object obj, a aVar) {
            super(obj);
            this.f30359b = aVar;
        }

        @Override // Ic.ObservableProperty
        protected void c(Mc.l<?> property, Drawable oldValue, Drawable newValue) {
            kotlin.jvm.internal.l.g(property, "property");
            a aVar = this.f30359b;
            aVar.g(oldValue, newValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(D0 reactContext) {
        super(reactContext);
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        this.reactContext = reactContext;
        this.tabScreenDelegate = new WeakReference<>(null);
        Ic.a aVar = Ic.a.f3933a;
        this.tabTitle = new b(null, this);
        this.badgeValue = new c(null, this);
        this.tabBarItemBadgeTextColor = new d(null, this);
        this.tabBarItemBadgeBackgroundColor = new e(null, this);
        this.iconResourceName = new f(null, this);
        this.icon = new g(null, this);
    }

    private final void d() {
        com.swmansion.rnscreens.gamma.tabs.b bVar = this.tabScreenDelegate.get();
        if (bVar != null) {
            bVar.a(this);
        }
    }

    private final void e() {
        com.swmansion.rnscreens.gamma.tabs.b bVar = this.tabScreenDelegate.get();
        if (bVar != null) {
            bVar.b(this, this.isFocusedTab);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void g(T oldValue, T newValue) {
        if (kotlin.jvm.internal.l.c(newValue, oldValue)) {
            return;
        }
        d();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsFocusedTab() {
        return this.isFocusedTab;
    }

    public final void c(com.swmansion.rnscreens.gamma.tabs.e fragment, Configuration config) {
        kotlin.jvm.internal.l.g(fragment, "fragment");
        kotlin.jvm.internal.l.g(config, "config");
        com.swmansion.rnscreens.gamma.tabs.b bVar = this.tabScreenDelegate.get();
        if (bVar != null) {
            bVar.d(this, config);
        }
    }

    public final void f() {
        if (getId() == -1) {
            throw new IllegalStateException("[RNScreens] TabScreen must have its tag set when registering event emitters");
        }
        setEventEmitter$react_native_screens_release(new com.swmansion.rnscreens.gamma.tabs.c(this.reactContext, getId()));
    }

    @Override // Xb.b
    public androidx.fragment.app.i getAssociatedFragment() {
        com.swmansion.rnscreens.gamma.tabs.b bVar = this.tabScreenDelegate.get();
        if (bVar != null) {
            return bVar.c(this);
        }
        return null;
    }

    public final String getBadgeValue() {
        return (String) this.badgeValue.a(this, f30342F[1]);
    }

    public final com.swmansion.rnscreens.gamma.tabs.c getEventEmitter$react_native_screens_release() {
        com.swmansion.rnscreens.gamma.tabs.c cVar = this.eventEmitter;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.l.u("eventEmitter");
        return null;
    }

    public final Drawable getIcon() {
        return (Drawable) this.icon.a(this, f30342F[5]);
    }

    public final String getIconResourceName() {
        return (String) this.iconResourceName.a(this, f30342F[4]);
    }

    public final D0 getReactContext() {
        return this.reactContext;
    }

    public final Integer getTabBarItemBadgeBackgroundColor() {
        return (Integer) this.tabBarItemBadgeBackgroundColor.a(this, f30342F[3]);
    }

    public final Integer getTabBarItemBadgeTextColor() {
        return (Integer) this.tabBarItemBadgeTextColor.a(this, f30342F[2]);
    }

    public final String getTabKey() {
        return this.tabKey;
    }

    public final String getTabTitle() {
        return (String) this.tabTitle.a(this, f30342F[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        p064dc.f.f31201a.a("TabScreen", "TabScreen [" + getId() + "] attached to window");
        super.onAttachedToWindow();
    }

    public final void setBadgeValue(String str) {
        this.badgeValue.b(this, f30342F[1], str);
    }

    public final void setEventEmitter$react_native_screens_release(com.swmansion.rnscreens.gamma.tabs.c cVar) {
        kotlin.jvm.internal.l.g(cVar, "<set-?>");
        this.eventEmitter = cVar;
    }

    public final void setFocusedTab(boolean z10) {
        if (this.isFocusedTab != z10) {
            this.isFocusedTab = z10;
            e();
        }
    }

    public final void setIcon(Drawable drawable) {
        this.icon.b(this, f30342F[5], drawable);
    }

    public final void setIconResourceName(String str) {
        this.iconResourceName.b(this, f30342F[4], str);
    }

    public final void setTabBarItemBadgeBackgroundColor(Integer num) {
        this.tabBarItemBadgeBackgroundColor.b(this, f30342F[3], num);
    }

    public final void setTabBarItemBadgeTextColor(Integer num) {
        this.tabBarItemBadgeTextColor.b(this, f30342F[2], num);
    }

    public final void setTabKey(String str) {
        if (str != null && Zd.l.b0(str)) {
            str = null;
        }
        this.tabKey = str;
    }

    public final void setTabScreenDelegate$react_native_screens_release(com.swmansion.rnscreens.gamma.tabs.b delegate) {
        this.tabScreenDelegate = new WeakReference<>(delegate);
    }

    public final void setTabTitle(String str) {
        this.tabTitle.b(this, f30342F[0], str);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
    }
}
