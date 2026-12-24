package com.swmansion.rnscreens.gamma.tabs;

import N6.A;
import N6.B;
import V2.u;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.T0;
import com.facebook.react.uimanager.ViewGroupManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p133i3.ErrorResult;
import p133i3.ImageRequest;
import p133i3.SuccessResult;
import p262qc.E;
import p277rc.I;

/* JADX INFO: compiled from: TabScreenViewManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = TabScreenViewManager.REACT_CLASS)
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 O2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002PQB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010'J!\u0010*\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010)H\u0017¢\u0006\u0004\b*\u0010+J#\u0010,\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b,\u0010-J#\u0010/\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010%\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b/\u00100J#\u00101\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b1\u0010-J#\u00102\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010%\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b2\u00100J#\u00103\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b3\u0010-J\u001f\u00105\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010%\u001a\u000204H\u0017¢\u0006\u0004\b5\u00106J!\u00107\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b7\u0010-J!\u00108\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b8\u0010-J!\u00109\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b9\u0010-J!\u0010:\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b:\u00100J\u001f\u0010;\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010%\u001a\u000204H\u0016¢\u0006\u0004\b;\u00106J!\u0010<\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010)H\u0017¢\u0006\u0004\b<\u0010+J!\u0010=\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b=\u0010-J!\u0010>\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b>\u0010-J!\u0010?\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b?\u0010-J!\u0010@\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010.H\u0017¢\u0006\u0004\b@\u00100R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR$\u0010D\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010\u0007\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010N¨\u0006R"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/swmansion/rnscreens/gamma/tabs/a;", "LN6/B;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$b;", "source", "Lkotlin/Function1;", "Landroid/graphics/drawable/Drawable;", "Lqc/E;", "onLoad", "loadUsingCoil", "(Landroid/content/Context;Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$b;Lkotlin/jvm/functions/Function1;)V", "", "uri", "resolveSource", "(Landroid/content/Context;Ljava/lang/String;)Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$b;", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/D0;", "reactContext", "createViewInstance", "(Lcom/facebook/react/uimanager/D0;)Lcom/swmansion/rnscreens/gamma/tabs/a;", "Lcom/facebook/react/uimanager/T0;", "getDelegate", "()Lcom/facebook/react/uimanager/T0;", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "view", "addEventEmitters", "(Lcom/facebook/react/uimanager/D0;Lcom/swmansion/rnscreens/gamma/tabs/a;)V", "Lcom/facebook/react/bridge/Dynamic;", "value", "setStandardAppearance", "(Lcom/swmansion/rnscreens/gamma/tabs/a;Lcom/facebook/react/bridge/Dynamic;)V", "setScrollEdgeAppearance", "", "setTabBarItemBadgeBackgroundColor", "(Lcom/swmansion/rnscreens/gamma/tabs/a;Ljava/lang/Integer;)V", "setIconType", "(Lcom/swmansion/rnscreens/gamma/tabs/a;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableMap;", "setIconImageSource", "(Lcom/swmansion/rnscreens/gamma/tabs/a;Lcom/facebook/react/bridge/ReadableMap;)V", "setIconSfSymbolName", "setSelectedIconImageSource", "setSelectedIconSfSymbolName", "", "setIsFocused", "(Lcom/swmansion/rnscreens/gamma/tabs/a;Z)V", "setTabKey", "setBadgeValue", "setTitle", "setSpecialEffects", "setOverrideScrollViewContentInsetAdjustmentBehavior", "setTabBarItemBadgeTextColor", "setIconResourceName", "setOrientation", "setSystemItem", "setIconResource", "delegate", "Lcom/facebook/react/uimanager/T0;", "LV2/r;", "imageLoader", "LV2/r;", "getImageLoader", "()LV2/r;", "setImageLoader", "(LV2/r;)V", "Lcom/facebook/react/uimanager/D0;", "getContext", "()Lcom/facebook/react/uimanager/D0;", "setContext", "(Lcom/facebook/react/uimanager/D0;)V", "Companion", "b", "a", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabScreenViewManager extends ViewGroupManager<a> implements B<a> {
    public static final String REACT_CLASS = "RNSBottomTabsScreen";
    private D0 context;
    private final T0<a> delegate = new A(this);
    private V2.r imageLoader;

    /* JADX INFO: compiled from: TabScreenViewManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$b;", "", "<init>", "()V", "a", "b", "Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$b$a;", "Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$b$b;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static abstract class b {

        /* JADX INFO: renamed from: com.swmansion.rnscreens.gamma.tabs.TabScreenViewManager$b$a, reason: from toString */
        /* JADX INFO: compiled from: TabScreenViewManager.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$b$a;", "Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$b;", "", "resId", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class DrawableRes extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final int resId;

            public DrawableRes(int i10) {
                super(null);
                this.resId = i10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getResId() {
                return this.resId;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DrawableRes) && this.resId == ((DrawableRes) other).resId;
            }

            public int hashCode() {
                return Integer.hashCode(this.resId);
            }

            public String toString() {
                return "DrawableRes(resId=" + this.resId + ")";
            }
        }

        /* JADX INFO: renamed from: com.swmansion.rnscreens.gamma.tabs.TabScreenViewManager$b$b, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: TabScreenViewManager.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$b$b;", "Lcom/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$b;", "", "uri", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class UriString extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
            private final String uri;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UriString(String uri) {
                super(null);
                kotlin.jvm.internal.l.g(uri, "uri");
                this.uri = uri;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getUri() {
                return this.uri;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UriString) && kotlin.jvm.internal.l.c(this.uri, ((UriString) other).uri);
            }

            public int hashCode() {
                return this.uri.hashCode();
            }

            public String toString() {
                return "UriString(uri=" + this.uri + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    private final void loadUsingCoil(Context context, b source, Function1<? super Drawable, E> onLoad) {
        Object uri;
        if (source instanceof b.DrawableRes) {
            uri = Integer.valueOf(((b.DrawableRes) source).getResId());
        } else {
            if (!(source instanceof b.UriString)) {
                throw new p262qc.l();
            }
            uri = ((b.UriString) source).getUri();
        }
        ImageRequest imageRequestA = new ImageRequest.a(context).b(uri).h(new d(context, onLoad)).d(new c(uri, uri)).a();
        V2.r rVar = this.imageLoader;
        if (rVar != null) {
            rVar.b(imageRequestA);
        }
    }

    private final b resolveSource(Context context, String uri) {
        if (!Zd.l.H(uri, "_", false, 2, null)) {
            return new b.UriString(uri);
        }
        int identifier = context.getResources().getIdentifier(uri, "drawable", context.getPackageName());
        if (identifier != 0) {
            return new b.DrawableRes(identifier);
        }
        int identifier2 = context.getResources().getIdentifier(uri, "raw", context.getPackageName());
        if (identifier2 != 0) {
            return new b.DrawableRes(identifier2);
        }
        Log.e("[RNScreens]", "Resource not found in drawable or raw: " + uri);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E setIconResource$lambda$1(a aVar, Drawable it) {
        kotlin.jvm.internal.l.g(it, "it");
        aVar.setIcon(it);
        return E.f45250a;
    }

    public final D0 getContext() {
        return this.context;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected T0<a> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return I.m(Yb.a.a(Zb.c.INSTANCE), Yb.a.a(Zb.a.INSTANCE), Yb.a.a(Zb.d.INSTANCE), Yb.a.a(Zb.b.INSTANCE));
    }

    public final V2.r getImageLoader() {
        return this.imageLoader;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.M
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public final void setContext(D0 d10) {
        this.context = d10;
    }

    @Override // N6.B
    public void setIconImageSource(a view, ReadableMap value) {
    }

    @Override // N6.B
    public void setIconSfSymbolName(a view, String value) {
    }

    @Override // N6.B
    public void setIconType(a view, String value) {
    }

    public final void setImageLoader(V2.r rVar) {
        this.imageLoader = rVar;
    }

    @Override // N6.B
    public void setOrientation(a view, String value) {
        kotlin.jvm.internal.l.g(view, "view");
    }

    @Override // N6.B
    public void setOverrideScrollViewContentInsetAdjustmentBehavior(a view, boolean value) {
        kotlin.jvm.internal.l.g(view, "view");
    }

    @Override // N6.B
    public void setScrollEdgeAppearance(a view, Dynamic value) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(value, "value");
    }

    @Override // N6.B
    public void setSelectedIconImageSource(a view, ReadableMap value) {
    }

    @Override // N6.B
    public void setSelectedIconSfSymbolName(a view, String value) {
    }

    @Override // N6.B
    public void setSpecialEffects(a view, ReadableMap value) {
        kotlin.jvm.internal.l.g(view, "view");
    }

    @Override // N6.B
    public void setStandardAppearance(a view, Dynamic value) {
        kotlin.jvm.internal.l.g(view, "view");
        kotlin.jvm.internal.l.g(value, "value");
    }

    @Override // N6.B
    public void setSystemItem(a view, String value) {
        kotlin.jvm.internal.l.g(view, "view");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(D0 reactContext, a view) {
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        kotlin.jvm.internal.l.g(view, "view");
        super.addEventEmitters(reactContext, view);
        view.f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public a createViewInstance(D0 reactContext) {
        kotlin.jvm.internal.l.g(reactContext, "reactContext");
        V2.r.a aVar = new V2.r.a(reactContext);
        V2.h.a aVar2 = new V2.h.a();
        aVar2.g(new k3.d.a(false, false, false, 7, null));
        E e10 = E.f45250a;
        this.imageLoader = aVar.f(aVar2.p()).c();
        this.context = reactContext;
        p064dc.f.f31201a.a(REACT_CLASS, "createViewInstance");
        return new a(reactContext);
    }

    @Override // N6.B
    @F6.a(name = "badgeValue")
    public void setBadgeValue(a view, String value) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setBadgeValue(value);
    }

    @Override // N6.B
    @F6.a(name = "iconResource")
    public void setIconResource(final a view, ReadableMap value) {
        kotlin.jvm.internal.l.g(view, "view");
        String string = value != null ? value.getString("uri") : null;
        if (string != null) {
            Context context = view.getContext();
            kotlin.jvm.internal.l.d(context);
            b bVarResolveSource = resolveSource(context, string);
            if (bVarResolveSource != null) {
                loadUsingCoil(context, bVarResolveSource, new Function1() { // from class: com.swmansion.rnscreens.gamma.tabs.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TabScreenViewManager.setIconResource$lambda$1(view, (Drawable) obj);
                    }
                });
            }
        }
    }

    @Override // N6.B
    @F6.a(name = "iconResourceName")
    public void setIconResourceName(a view, String value) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setIconResourceName(value);
    }

    @Override // N6.B
    @F6.a(name = "isFocused")
    public void setIsFocused(a view, boolean value) {
        kotlin.jvm.internal.l.g(view, "view");
        p064dc.f.f31201a.a(REACT_CLASS, "TabScreen [" + view.getId() + "] setIsFocused " + value);
        view.setFocusedTab(value);
    }

    @Override // N6.B
    @F6.a(customType = "Color", name = "tabBarItemBadgeBackgroundColor")
    public void setTabBarItemBadgeBackgroundColor(a view, Integer value) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setTabBarItemBadgeBackgroundColor(value);
    }

    @Override // N6.B
    @F6.a(customType = "Color", name = "tabBarItemBadgeTextColor")
    public void setTabBarItemBadgeTextColor(a view, Integer value) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setTabBarItemBadgeTextColor(value);
    }

    @Override // N6.B
    @F6.a(name = "tabKey")
    public void setTabKey(a view, String value) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setTabKey(value);
    }

    @Override // N6.B
    @F6.a(name = "title")
    public void setTitle(a view, String value) {
        kotlin.jvm.internal.l.g(view, "view");
        view.setTabTitle(value);
    }

    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$c", "Li3/f$d;", "Li3/f;", "request", "Lqc/E;", "c", "(Li3/f;)V", "b", "Li3/e;", "result", "a", "(Li3/f;Li3/e;)V", "Li3/r;", "d", "(Li3/f;Li3/r;)V", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements ImageRequest.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f30337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f30338b;

        public c(Object obj, Object obj2) {
            this.f30337a = obj;
            this.f30338b = obj2;
        }

        @Override // p133i3.ImageRequest.d
        public void a(ImageRequest request, ErrorResult result) {
            Log.e("[RNScreens]", "Error loading image: " + this.f30338b, result.getThrowable());
        }

        @Override // p133i3.ImageRequest.d
        public void b(ImageRequest request) {
            Log.w("[RNScreens]", "Image loading request cancelled: " + this.f30337a);
        }

        @Override // p133i3.ImageRequest.d
        public void c(ImageRequest request) {
        }

        @Override // p133i3.ImageRequest.d
        public void d(ImageRequest request, SuccessResult result) {
        }
    }

    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"com/swmansion/rnscreens/gamma/tabs/TabScreenViewManager$d", "Lm3/a;", "LV2/n;", "placeholder", "Lqc/E;", "a", "(LV2/n;)V", "error", "d", "result", "c", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements p193m3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f30339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f30340b;

        public d(Context context, Function1 function1) {
            this.f30339a = context;
            this.f30340b = function1;
        }

        @Override // p193m3.a
        public void c(V2.n result) {
            Resources resources = this.f30339a.getResources();
            kotlin.jvm.internal.l.f(resources, "getResources(...)");
            this.f30340b.invoke(u.a(result, resources));
        }

        @Override // p193m3.a
        public void a(V2.n placeholder) {
        }

        @Override // p193m3.a
        public void d(V2.n error) {
        }
    }
}
