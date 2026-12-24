package com.swmansion.rnscreens;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.EnumC1952f0;
import com.facebook.react.uimanager.InterfaceC1970o0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ScreenStackHeaderConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u009b\u00012\u00020\u00012\u00020\u0002:\u0002\u009c\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001b\u0010\u000bJ\u000f\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001c\u0010\u000bJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u000bJ\u001d\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010'¢\u0006\u0004\b,\u0010*J\u0017\u0010.\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010'¢\u0006\u0004\b.\u0010*J\u0015\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\u00020\t2\u0006\u00103\u001a\u00020\u0014¢\u0006\u0004\b4\u0010\"J\u0015\u00105\u001a\u00020\t2\u0006\u00103\u001a\u00020\u0014¢\u0006\u0004\b5\u0010\"J\u0015\u00107\u001a\u00020\t2\u0006\u00106\u001a\u00020\u000f¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u000f¢\u0006\u0004\b<\u00108J\u0015\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u000f¢\u0006\u0004\b>\u00108J\u0015\u0010@\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u000f¢\u0006\u0004\b@\u00108J\u0015\u0010B\u001a\u00020\t2\u0006\u0010A\u001a\u00020\u000f¢\u0006\u0004\bB\u00108J\u0015\u0010D\u001a\u00020\t2\u0006\u0010C\u001a\u00020\u000f¢\u0006\u0004\bD\u00108J\u0017\u0010F\u001a\u00020\t2\b\u0010E\u001a\u0004\u0018\u00010'¢\u0006\u0004\bF\u0010*J\u0018\u0010I\u001a\n H*\u0004\u0018\u00010G0GH\u0096\u0001¢\u0006\u0004\bI\u0010JR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR$\u0010Q\u001a\u0012\u0012\u0004\u0012\u00020\u001e0Mj\b\u0012\u0004\u0012\u00020\u001e`N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0017\u0010\u000e\u001a\u00020R8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\"\u0010\\\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u00108R\"\u0010^\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010X\u001a\u0004\b^\u0010Z\"\u0004\b_\u00108R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010+\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010aR\u0018\u0010E\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010aR\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010fR\u0016\u0010i\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010cR\u0018\u0010k\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010jR\u0016\u0010m\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010XR\u0016\u0010o\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010XR\u0016\u0010q\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010XR\u0016\u0010C\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010XR$\u0010v\u001a\u00020\u000f2\u0006\u0010s\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bt\u0010X\u001a\u0004\bu\u0010ZR\u0016\u0010x\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010cR\u0016\u0010z\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010XR\u0014\u0010|\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010cR\u0014\u0010~\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010cR\u0017\u0010\u0082\u0001\u001a\u00020\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R&\u0010\u0084\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010X\u001a\u0005\b\u0084\u0001\u0010Z\"\u0005\b\u0085\u0001\u00108R\u001a\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0086\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001a\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0014\u0010\u0090\u0001\u001a\u00020\u00148F¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0014\u0010\u0092\u0001\u001a\u00020\u00148F¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u008f\u0001R\u0014\u0010\u0094\u0001\u001a\u00020\u00148F¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u008f\u0001R\u0017\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00018F¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0014\u0010\u009a\u0001\u001a\u00020\u00148F¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u008f\u0001¨\u0006\u009d\u0001"}, d2 = {"Lcom/swmansion/rnscreens/X;", "Lcom/swmansion/rnscreens/e;", "Lcom/facebook/react/uimanager/o0;", "Landroid/content/Context;", "context", "pointerEventsImpl", "<init>", "(Landroid/content/Context;Lcom/facebook/react/uimanager/o0;)V", "(Landroid/content/Context;)V", "Lqc/E;", "j", "()V", "f", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "", "shouldUpdateShadowStateHint", "k", "(Landroidx/appcompat/widget/Toolbar;Z)V", "changed", "", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "onAttachedToWindow", "onDetachedFromWindow", "index", "Lcom/swmansion/rnscreens/Z;", "g", "(I)Lcom/swmansion/rnscreens/Z;", "n", "(I)V", "m", "child", "d", "(Lcom/swmansion/rnscreens/Z;I)V", "", "title", "setTitle", "(Ljava/lang/String;)V", "titleFontFamily", "setTitleFontFamily", "fontWeightString", "setTitleFontWeight", "", "titleFontSize", "setTitleFontSize", "(F)V", "color", "setTitleColor", "setTintColor", "topInsetEnabled", "setTopInsetEnabled", "(Z)V", "setBackgroundColor", "(Ljava/lang/Integer;)V", "hideShadow", "setHideShadow", "hideBackButton", "setHideBackButton", "hidden", "setHidden", "translucent", "setTranslucent", "backButtonInCustomView", "setBackButtonInCustomView", "direction", "setDirection", "Lcom/facebook/react/uimanager/f0;", "kotlin.jvm.PlatformType", "getPointerEvents", "()Lcom/facebook/react/uimanager/f0;", "x", "Lcom/facebook/react/uimanager/o0;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "y", "Ljava/util/ArrayList;", "configSubviews", "Lcom/swmansion/rnscreens/d;", "z", "Lcom/swmansion/rnscreens/d;", "getToolbar", "()Lcom/swmansion/rnscreens/d;", "A", "Z", "h", "()Z", "setHeaderHidden", "isHeaderHidden", "B", "isHeaderTranslucent", "setHeaderTranslucent", "C", "Ljava/lang/String;", "D", "I", "titleColor", "E", "F", "G", "H", "titleFontWeight", "Ljava/lang/Integer;", "backgroundColor", "J", "isBackButtonHidden", "K", "isShadowHidden", "L", "isDestroyed", "M", "value", "N", "i", "isTopInsetEnabled", "O", "tintColor", "P", "isAttachedToWindow", "Q", "defaultStartInset", "R", "defaultStartInsetWithNavigation", "Landroid/view/View$OnClickListener;", "S", "Landroid/view/View$OnClickListener;", "backClickListener", "T", "isTitleEmpty", "setTitleEmpty", "Lcom/swmansion/rnscreens/t;", "getScreen", "()Lcom/swmansion/rnscreens/t;", "screen", "Lcom/swmansion/rnscreens/M;", "getScreenStack", "()Lcom/swmansion/rnscreens/M;", "screenStack", "getPreferredContentInsetStart", "()I", "preferredContentInsetStart", "getPreferredContentInsetEnd", "preferredContentInsetEnd", "getPreferredContentInsetStartWithNavigation", "preferredContentInsetStartWithNavigation", "Lcom/swmansion/rnscreens/U;", "getScreenFragment", "()Lcom/swmansion/rnscreens/U;", "screenFragment", "getConfigSubviewsCount", "configSubviewsCount", "U", "a", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class X extends AbstractC2087e implements InterfaceC1970o0 {

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private boolean isHeaderHidden;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private boolean isHeaderTranslucent;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private int titleColor;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private String titleFontFamily;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private String direction;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private float titleFontSize;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private int titleFontWeight;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private Integer backgroundColor;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private boolean isBackButtonHidden;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private boolean isShadowHidden;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private boolean isDestroyed;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private boolean backButtonInCustomView;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private boolean isTopInsetEnabled;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private int tintColor;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private boolean isAttachedToWindow;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private final int defaultStartInset;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private final int defaultStartInsetWithNavigation;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener backClickListener;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    private boolean isTitleEmpty;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC1970o0 pointerEventsImpl;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<Z> configSubviews;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final C2086d toolbar;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.X$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ScreenStackHeaderConfig.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/swmansion/rnscreens/X$a;", "", "<init>", "()V", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Landroid/widget/TextView;", "a", "(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/TextView;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TextView a(Toolbar toolbar) {
            kotlin.jvm.internal.l.g(toolbar, "toolbar");
            int childCount = toolbar.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = toolbar.getChildAt(i10);
                if (childAt instanceof TextView) {
                    TextView textView = (TextView) childAt;
                    if (TextUtils.equals(textView.getText(), toolbar.getTitle())) {
                        return textView;
                    }
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ScreenStackHeaderConfig.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30281a;

        static {
            int[] iArr = new int[Z.a.values().length];
            try {
                iArr[Z.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Z.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Z.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30281a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(Context context, InterfaceC1970o0 pointerEventsImpl) {
        super(context);
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(pointerEventsImpl, "pointerEventsImpl");
        this.pointerEventsImpl = pointerEventsImpl;
        this.configSubviews = new ArrayList<>(3);
        this.isTopInsetEnabled = true;
        this.backClickListener = new View.OnClickListener() { // from class: com.swmansion.rnscreens.W
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                X.e(this.f30256q, view);
            }
        };
        setVisibility(8);
        C2086d c2086d = new C2086d(context, this);
        this.toolbar = c2086d;
        this.defaultStartInset = c2086d.getContentInsetStart();
        this.defaultStartInsetWithNavigation = c2086d.getContentInsetStartWithNavigation();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            c2086d.setBackgroundColor(typedValue.data);
        }
        c2086d.setClipChildren(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(X x10, View view) {
        U screenFragment = x10.getScreenFragment();
        if (screenFragment != null) {
            M screenStack = x10.getScreenStack();
            if (screenStack == null || !kotlin.jvm.internal.l.c(screenStack.getRootScreen(), screenFragment.j())) {
                if (screenFragment.j().getNativeBackButtonDismissalEnabled()) {
                    screenFragment.I2();
                    return;
                } else {
                    screenFragment.m2();
                    return;
                }
            }
            androidx.fragment.app.i iVarT = screenFragment.T();
            if (iVarT instanceof U) {
                U u10 = (U) iVarT;
                if (u10.j().getNativeBackButtonDismissalEnabled()) {
                    u10.I2();
                } else {
                    u10.m2();
                }
            }
        }
    }

    private final C2101t getScreen() {
        ViewParent parent = getParent();
        if (parent instanceof C2101t) {
            return (C2101t) parent;
        }
        return null;
    }

    private final M getScreenStack() {
        C2101t screen = getScreen();
        C2103v container = screen != null ? screen.getContainer() : null;
        if (container instanceof M) {
            return (M) container;
        }
        return null;
    }

    private final void j() {
        C2101t screen;
        if (getParent() == null || this.isDestroyed || (screen = getScreen()) == null || screen.getIsBeingRemoved()) {
            return;
        }
        l();
    }

    public final void d(Z child, int index) {
        kotlin.jvm.internal.l.g(child, "child");
        this.configSubviews.add(index, child);
        j();
    }

    public final void f() {
        this.isDestroyed = true;
    }

    public final Z g(int index) {
        Z z10 = this.configSubviews.get(index);
        kotlin.jvm.internal.l.f(z10, "get(...)");
        return z10;
    }

    public final int getConfigSubviewsCount() {
        return this.configSubviews.size();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1970o0
    public EnumC1952f0 getPointerEvents() {
        return this.pointerEventsImpl.getPointerEvents();
    }

    /* JADX INFO: renamed from: getPreferredContentInsetEnd, reason: from getter */
    public final int getDefaultStartInset() {
        return this.defaultStartInset;
    }

    public final int getPreferredContentInsetStart() {
        return this.defaultStartInset;
    }

    public final int getPreferredContentInsetStartWithNavigation() {
        if (this.isTitleEmpty) {
            return 0;
        }
        return this.defaultStartInsetWithNavigation;
    }

    public final U getScreenFragment() {
        ViewParent parent = getParent();
        if (!(parent instanceof C2101t)) {
            return null;
        }
        androidx.fragment.app.i fragment = ((C2101t) parent).getFragment();
        if (fragment instanceof U) {
            return (U) fragment;
        }
        return null;
    }

    public final C2086d getToolbar() {
        return this.toolbar;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsHeaderHidden() {
        return this.isHeaderHidden;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsTopInsetEnabled() {
        return this.isTopInsetEnabled;
    }

    public final void k(Toolbar toolbar, boolean shouldUpdateShadowStateHint) {
        Object next;
        kotlin.jvm.internal.l.g(toolbar, "toolbar");
        if (shouldUpdateShadowStateHint) {
            int currentContentInsetStart = toolbar.getNavigationIcon() != null ? toolbar.getCurrentContentInsetStart() + toolbar.getPaddingStart() : Math.max(toolbar.getCurrentContentInsetStart(), toolbar.getPaddingStart());
            Iterator<T> it = this.configSubviews.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Z) next).getType() != Z.a.LEFT);
            Z z10 = (Z) next;
            if (z10 != null) {
                currentContentInsetStart = z10.getLeft();
            }
            a(toolbar.getWidth(), toolbar.getHeight(), currentContentInsetStart, toolbar.getCurrentContentInsetEnd() + toolbar.getPaddingEnd());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void l() {
        Drawable navigationIcon;
        U screenFragment;
        U screenFragment2;
        ReactContext reactContextI;
        M screenStack = getScreenStack();
        boolean z10 = screenStack == null || kotlin.jvm.internal.l.c(screenStack.getTopScreen(), getParent());
        if (this.isAttachedToWindow && z10 && !this.isDestroyed) {
            U screenFragment3 = getScreenFragment();
            androidx.appcompat.app.c cVar = (androidx.appcompat.app.c) (screenFragment3 != null ? screenFragment3.y() : null);
            if (cVar == null) {
                return;
            }
            String str = this.direction;
            if (str != null) {
                if (kotlin.jvm.internal.l.c(str, "rtl")) {
                    this.toolbar.setLayoutDirection(1);
                } else if (kotlin.jvm.internal.l.c(this.direction, "ltr")) {
                    this.toolbar.setLayoutDirection(0);
                }
            }
            C2101t screen = getScreen();
            if (screen != null) {
                if (getContext() instanceof ReactContext) {
                    Context context = getContext();
                    kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                    reactContextI = (ReactContext) context;
                } else {
                    B fragmentWrapper = screen.getFragmentWrapper();
                    reactContextI = fragmentWrapper != null ? fragmentWrapper.i() : null;
                }
                e0.f30321a.x(screen, cVar, reactContextI);
            }
            if (this.isHeaderHidden) {
                if (this.toolbar.getParent() == null || (screenFragment2 = getScreenFragment()) == null) {
                    return;
                }
                screenFragment2.V2();
                return;
            }
            if (this.toolbar.getParent() == null && (screenFragment = getScreenFragment()) != null) {
                screenFragment.b3(this.toolbar);
            }
            cVar.E0(this.toolbar);
            androidx.appcompat.app.a aVarU0 = cVar.u0();
            if (aVarU0 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            U screenFragment4 = getScreenFragment();
            aVarU0.s((screenFragment4 == null || !screenFragment4.G2() || this.isBackButtonHidden) ? false : true);
            aVarU0.v(this.title);
            if (TextUtils.isEmpty(this.title)) {
                this.isTitleEmpty = true;
            }
            this.toolbar.X();
            this.toolbar.setNavigationOnClickListener(this.backClickListener);
            U screenFragment5 = getScreenFragment();
            if (screenFragment5 != null) {
                screenFragment5.c3(this.isShadowHidden);
            }
            U screenFragment6 = getScreenFragment();
            if (screenFragment6 != null) {
                screenFragment6.d3(this.isHeaderTranslucent);
            }
            TextView textViewA = INSTANCE.a(this.toolbar);
            int i10 = this.titleColor;
            if (i10 != 0) {
                this.toolbar.setTitleTextColor(i10);
            }
            if (textViewA != null) {
                String str2 = this.titleFontFamily;
                if (str2 != null || this.titleFontWeight > 0) {
                    int i11 = this.titleFontWeight;
                    AssetManager assets = getContext().getAssets();
                    kotlin.jvm.internal.l.f(assets, "getAssets(...)");
                    textViewA.setTypeface(com.facebook.react.views.text.k.a(null, 0, i11, str2, assets));
                }
                float f10 = this.titleFontSize;
                if (f10 > 0.0f) {
                    textViewA.setTextSize(f10);
                }
            }
            Integer num = this.backgroundColor;
            if (num != null) {
                this.toolbar.setBackgroundColor(num.intValue());
            }
            if (this.tintColor != 0 && (navigationIcon = this.toolbar.getNavigationIcon()) != null) {
                navigationIcon.setColorFilter(new PorterDuffColorFilter(this.tintColor, PorterDuff.Mode.SRC_ATOP));
            }
            for (int childCount = this.toolbar.getChildCount() - 1; -1 < childCount; childCount--) {
                if (this.toolbar.getChildAt(childCount) instanceof Z) {
                    this.toolbar.removeViewAt(childCount);
                }
            }
            int size = this.configSubviews.size();
            for (int i12 = 0; i12 < size; i12++) {
                Z z11 = this.configSubviews.get(i12);
                kotlin.jvm.internal.l.f(z11, "get(...)");
                Z z12 = z11;
                Z.a type = z12.getType();
                if (type == Z.a.BACK) {
                    View childAt = z12.getChildAt(0);
                    ImageView imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
                    if (imageView == null) {
                        throw new JSApplicationIllegalArgumentException("Back button header config view should have Image as first child");
                    }
                    aVarU0.t(imageView.getDrawable());
                } else {
                    Toolbar.g gVar = new Toolbar.g(-2, -1);
                    int i13 = b.f30281a[type.ordinal()];
                    if (i13 == 1) {
                        if (!this.backButtonInCustomView) {
                            this.toolbar.setNavigationIcon((Drawable) null);
                        }
                        this.toolbar.setTitle((CharSequence) null);
                        gVar.f13766a = 8388611;
                    } else if (i13 == 2) {
                        gVar.f13766a = 8388613;
                    } else if (i13 == 3) {
                        ((ViewGroup.MarginLayoutParams) gVar).width = -1;
                        gVar.f13766a = 1;
                        this.toolbar.setTitle((CharSequence) null);
                    }
                    z12.setLayoutParams(gVar);
                    this.toolbar.addView(z12);
                }
            }
        }
    }

    public final void m() {
        this.configSubviews.clear();
        j();
    }

    public final void n(int index) {
        this.configSubviews.remove(index);
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isAttachedToWindow = true;
        int iF = J0.f(this);
        Context context = getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherC = J0.c((ReactContext) context, getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.c(new Vb.a(iF, getId()));
        }
        l();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isAttachedToWindow = false;
        int iF = J0.f(this);
        Context context = getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherC = J0.c((ReactContext) context, getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.c(new Vb.c(iF, getId()));
        }
    }

    public final void setBackButtonInCustomView(boolean backButtonInCustomView) {
        this.backButtonInCustomView = backButtonInCustomView;
    }

    public final void setBackgroundColor(Integer color) {
        this.backgroundColor = color;
    }

    public final void setDirection(String direction) {
        this.direction = direction;
    }

    public final void setHeaderHidden(boolean z10) {
        this.isHeaderHidden = z10;
    }

    public final void setHeaderTranslucent(boolean z10) {
        this.isHeaderTranslucent = z10;
    }

    public final void setHidden(boolean hidden) {
        this.isHeaderHidden = hidden;
    }

    public final void setHideBackButton(boolean hideBackButton) {
        this.isBackButtonHidden = hideBackButton;
    }

    public final void setHideShadow(boolean hideShadow) {
        this.isShadowHidden = hideShadow;
    }

    public final void setTintColor(int color) {
        this.tintColor = color;
    }

    public final void setTitle(String title) {
        this.title = title;
    }

    public final void setTitleColor(int color) {
        this.titleColor = color;
    }

    public final void setTitleEmpty(boolean z10) {
        this.isTitleEmpty = z10;
    }

    public final void setTitleFontFamily(String titleFontFamily) {
        this.titleFontFamily = titleFontFamily;
    }

    public final void setTitleFontSize(float titleFontSize) {
        this.titleFontSize = titleFontSize;
    }

    public final void setTitleFontWeight(String fontWeightString) {
        this.titleFontWeight = com.facebook.react.views.text.k.d(fontWeightString);
    }

    public final void setTopInsetEnabled(boolean topInsetEnabled) {
        this.isTopInsetEnabled = topInsetEnabled;
    }

    public final void setTranslucent(boolean translucent) {
        this.isHeaderTranslucent = translucent;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public X(Context context) {
        this(context, new C2098p());
        kotlin.jvm.internal.l.g(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
    }
}
