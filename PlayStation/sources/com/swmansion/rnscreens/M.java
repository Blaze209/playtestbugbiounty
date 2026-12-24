package com.swmansion.rnscreens;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277rc.C3181o;

/* JADX INFO: compiled from: ScreenStack.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 e2\u00020\u0001:\u0002fgB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u001b\u0010\u0010\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u000eR\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00060\u000eR\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ\r\u0010!\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\bJ\u0015\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\bJ\u0019\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\bJ\u000f\u00100\u001a\u00020\u0006H\u0014¢\u0006\u0004\b0\u0010\bJ\u0017\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u000201H\u0014¢\u0006\u0004\b3\u00104J'\u00108\u001a\u00020,2\u0006\u00102\u001a\u0002012\u0006\u00105\u001a\u00020\u001c2\u0006\u00107\u001a\u000206H\u0014¢\u0006\u0004\b8\u00109R$\u0010>\u001a\u0012\u0012\u0004\u0012\u00020\u00140:j\b\u0012\u0004\u0012\u00020\u0014`;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00140?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001c\u0010E\u001a\b\u0012\u0004\u0012\u00020\t0\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001e\u0010H\u001a\f\u0012\b\u0012\u00060\u000eR\u00020\u00000F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010DR \u0010J\u001a\f\u0012\b\u0012\u00060\u000eR\u00020\u00000F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010DR\u0018\u0010M\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010P\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010T\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001c\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001c0F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010DR\"\u0010\\\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010O\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0016\u0010_\u001a\u0004\u0018\u00010\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R!\u0010b\u001a\u0012\u0012\u0004\u0012\u00020\u00140:j\b\u0012\u0004\u0012\u00020\u0014`;8F¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0011\u0010d\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\bc\u0010^¨\u0006h"}, d2 = {"Lcom/swmansion/rnscreens/M;", "Lcom/swmansion/rnscreens/v;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lqc/E;", "N", "()V", "Lcom/swmansion/rnscreens/B;", "visibleBottom", "c0", "(Lcom/swmansion/rnscreens/B;)V", "O", "Lcom/swmansion/rnscreens/M$b;", "op", "b0", "(Lcom/swmansion/rnscreens/M$b;)V", "P", "()Lcom/swmansion/rnscreens/M$b;", "Lcom/swmansion/rnscreens/V;", "screenFragment", "M", "(Lcom/swmansion/rnscreens/V;)V", "Lcom/swmansion/rnscreens/t;", "screen", "L", "(Lcom/swmansion/rnscreens/t;)Lcom/swmansion/rnscreens/V;", "Landroid/view/View;", "view", "startViewTransition", "(Landroid/view/View;)V", "endViewTransition", "a0", "", "", "getScreenIds", "()Ljava/util/List;", "", "index", "y", "(I)V", "w", "screenFragmentWrapper", "", "n", "(Lcom/swmansion/rnscreens/B;)Z", "t", "o", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "child", "", "drawingTime", "drawChild", "(Landroid/graphics/Canvas;Landroid/view/View;J)Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "A", "Ljava/util/ArrayList;", "stack", "", "B", "Ljava/util/Set;", "dismissedWrappers", "C", "Ljava/util/List;", "preloadedWrappers", "", "D", "drawingOpPool", "E", "drawingOps", "F", "Lcom/swmansion/rnscreens/V;", "topScreenWrapper", "G", "Z", "removalTransitionStarted", "Lbc/a;", "H", "Lbc/a;", "childrenDrawingOrderStrategy", "I", "disappearingTransitioningChildren", "J", "getGoingForward", "()Z", "setGoingForward", "(Z)V", "goingForward", "getTopScreen", "()Lcom/swmansion/rnscreens/t;", "topScreen", "getFragments", "()Ljava/util/ArrayList;", "fragments", "getRootScreen", "rootScreen", "K", "b", "a", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class M extends C2103v {

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<V> stack;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final Set<V> dismissedWrappers;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private List<? extends B> preloadedWrappers;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private final List<b> drawingOpPool;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private List<b> drawingOps;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private V topScreenWrapper;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private boolean removalTransitionStarted;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private p032bc.a childrenDrawingOrderStrategy;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private List<View> disappearingTransitioningChildren;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private boolean goingForward;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.M$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ScreenStack.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/swmansion/rnscreens/M$a;", "", "<init>", "()V", "Lcom/swmansion/rnscreens/B;", "fragmentWrapper", "Lcom/swmansion/rnscreens/t$d;", "resolvedStackAnimation", "", "b", "(Lcom/swmansion/rnscreens/B;Lcom/swmansion/rnscreens/t$d;)Z", "", "TAG", "Ljava/lang/String;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(B fragmentWrapper, C2101t.d resolvedStackAnimation) {
            if (resolvedStackAnimation == null) {
                resolvedStackAnimation = fragmentWrapper.j().getStackAnimation();
            }
            return (Build.VERSION.SDK_INT >= 33 || resolvedStackAnimation == C2101t.d.SLIDE_FROM_BOTTOM || resolvedStackAnimation == C2101t.d.FADE_FROM_BOTTOM || resolvedStackAnimation == C2101t.d.IOS_FROM_RIGHT || resolvedStackAnimation == C2101t.d.IOS_FROM_LEFT) && resolvedStackAnimation != C2101t.d.NONE;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ScreenStack.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/swmansion/rnscreens/M$b;", "", "<init>", "(Lcom/swmansion/rnscreens/M;)V", "Lqc/E;", "a", "()V", "Landroid/graphics/Canvas;", "Landroid/graphics/Canvas;", "b", "()Landroid/graphics/Canvas;", "e", "(Landroid/graphics/Canvas;)V", "canvas", "Landroid/view/View;", "Landroid/view/View;", "c", "()Landroid/view/View;", "f", "(Landroid/view/View;)V", "child", "", "J", "d", "()J", "g", "(J)V", "drawingTime", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private Canvas canvas;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private View child;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private long drawingTime;

        public b() {
        }

        public final void a() {
            M.this.b0(this);
            this.canvas = null;
            this.child = null;
            this.drawingTime = 0L;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Canvas getCanvas() {
            return this.canvas;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final View getChild() {
            return this.child;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getDrawingTime() {
            return this.drawingTime;
        }

        public final void e(Canvas canvas) {
            this.canvas = canvas;
        }

        public final void f(View view) {
            this.child = view;
        }

        public final void g(long j10) {
            this.drawingTime = j10;
        }
    }

    /* JADX INFO: compiled from: ScreenStack.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30240a;

        static {
            int[] iArr = new int[C2101t.e.values().length];
            try {
                iArr[C2101t.e.FORM_SHEET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f30240a = iArr;
        }
    }

    public M(Context context) {
        super(context);
        this.stack = new ArrayList<>();
        this.dismissedWrappers = new HashSet();
        this.preloadedWrappers = new ArrayList();
        this.drawingOpPool = new ArrayList();
        this.drawingOps = new ArrayList();
        this.disappearingTransitioningChildren = new ArrayList();
    }

    private final void N() {
        int iF = J0.f(this);
        Context context = getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherC = J0.c((ReactContext) context, getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.c(new Vb.t(iF, getId()));
        }
    }

    private final void O() {
        List<b> list = this.drawingOps;
        this.drawingOps = new ArrayList();
        for (b bVar : list) {
            bVar.a();
            this.drawingOpPool.add(bVar);
        }
    }

    private final b P() {
        if (this.drawingOpPool.isEmpty()) {
            return new b();
        }
        List<b> list = this.drawingOpPool;
        return list.remove(C3181o.n(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Q(kotlin.jvm.internal.C c10, B it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it != c10.f38641q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R(kotlin.jvm.internal.C c10, M m10, B it) {
        kotlin.jvm.internal.l.g(it, "it");
        return !(it == c10.f38641q || C3181o.Y(m10.dismissedWrappers, it)) || it.j().getActivityState() == C2101t.a.INACTIVE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S(kotlin.jvm.internal.C c10, B it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it != c10.f38641q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(B b10) {
        C2101t c2101tJ;
        if (b10 == null || (c2101tJ = b10.j()) == null) {
            return;
        }
        c2101tJ.bringToFront();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final V U(B it) {
        kotlin.jvm.internal.l.g(it, "it");
        return (V) it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V(B it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it.j().getActivityState() == C2101t.a.INACTIVE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W(M m10, V wrapper) {
        kotlin.jvm.internal.l.g(wrapper, "wrapper");
        return !m10.screenWrappers.contains(wrapper) || m10.dismissedWrappers.contains(wrapper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X(M m10, B it) {
        kotlin.jvm.internal.l.g(it, "it");
        return (C3181o.Y(m10.dismissedWrappers, it) || it.j().getActivityState() == C2101t.a.INACTIVE) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Y(B it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z(kotlin.jvm.internal.C c10, V it) {
        kotlin.jvm.internal.l.g(it, "it");
        return it != c10.f38641q && it.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0(b op) {
        Canvas canvas = op.getCanvas();
        kotlin.jvm.internal.l.d(canvas);
        super.drawChild(canvas, op.getChild(), op.getDrawingTime());
    }

    private final void c0(B visibleBottom) {
        V v10;
        if (this.screenWrappers.size() > 1 && visibleBottom != null && (v10 = this.topScreenWrapper) != null && v10.b()) {
            ArrayList<B> arrayList = this.screenWrappers;
            for (B b10 : C3181o.P(C3181o.G0(arrayList, Lc.g.p(0, arrayList.size() - 1)))) {
                b10.j().b(4);
                if (kotlin.jvm.internal.l.c(b10, visibleBottom)) {
                    break;
                }
            }
        }
        C2101t topScreen = getTopScreen();
        if (topScreen != null) {
            topScreen.b(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.rnscreens.C2103v
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public V c(C2101t screen) {
        kotlin.jvm.internal.l.g(screen, "screen");
        return c.f30240a[screen.getStackPresentation().ordinal()] == 1 ? new U(screen) : new U(screen);
    }

    public final void M(V screenFragment) {
        kotlin.jvm.internal.l.g(screenFragment, "screenFragment");
        this.dismissedWrappers.add(screenFragment);
        v();
    }

    public final void a0() {
        if (this.removalTransitionStarted) {
            return;
        }
        N();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.l.g(canvas, "canvas");
        super.dispatchDraw(canvas);
        p032bc.a aVar = this.childrenDrawingOrderStrategy;
        if (aVar != null) {
            aVar.a(this.drawingOps);
        }
        O();
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View child, long drawingTime) {
        kotlin.jvm.internal.l.g(canvas, "canvas");
        kotlin.jvm.internal.l.g(child, "child");
        List<b> list = this.drawingOps;
        b bVarP = P();
        bVarP.e(canvas);
        bVarP.f(child);
        bVarP.g(drawingTime);
        list.add(bVarP);
        return true;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        p032bc.a aVar;
        kotlin.jvm.internal.l.g(view, "view");
        super.endViewTransition(view);
        this.disappearingTransitioningChildren.remove(view);
        if (this.disappearingTransitioningChildren.isEmpty() && (aVar = this.childrenDrawingOrderStrategy) != null) {
            aVar.disable();
        }
        if (this.removalTransitionStarted) {
            this.removalTransitionStarted = false;
            N();
        }
    }

    public final ArrayList<V> getFragments() {
        return this.stack;
    }

    public final boolean getGoingForward() {
        return this.goingForward;
    }

    public final C2101t getRootScreen() {
        Object next;
        C2101t c2101tJ;
        Iterator<T> it = this.screenWrappers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (C3181o.Y(this.dismissedWrappers, (B) next));
        B b10 = (B) next;
        if (b10 == null || (c2101tJ = b10.j()) == null) {
            throw new IllegalStateException("[RNScreens] Stack has no root screen set");
        }
        return c2101tJ;
    }

    public final List<String> getScreenIds() {
        ArrayList<B> arrayList = this.screenWrappers;
        ArrayList arrayList2 = new ArrayList(C3181o.w(arrayList, 10));
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((B) it.next()).j().getScreenId());
        }
        return arrayList2;
    }

    @Override // com.swmansion.rnscreens.C2103v
    public C2101t getTopScreen() {
        V v10 = this.topScreenWrapper;
        if (v10 != null) {
            return v10.j();
        }
        return null;
    }

    @Override // com.swmansion.rnscreens.C2103v
    public boolean n(B screenFragmentWrapper) {
        return super.n(screenFragmentWrapper) && !C3181o.Y(this.dismissedWrappers, screenFragmentWrapper);
    }

    @Override // com.swmansion.rnscreens.C2103v
    protected void o() {
        Iterator<T> it = this.stack.iterator();
        while (it.hasNext()) {
            ((V) it.next()).q();
        }
    }

    public final void setGoingForward(boolean z10) {
        this.goingForward = z10;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        p032bc.a aVar;
        kotlin.jvm.internal.l.g(view, "view");
        if (!(view instanceof p032bc.e)) {
            throw new IllegalStateException(("[RNScreens] Unexpected type of ScreenStack direct subview " + view.getClass()).toString());
        }
        super.startViewTransition(view);
        if (((p032bc.e) view).getFragment().z0()) {
            this.disappearingTransitioningChildren.add(view);
        }
        if (!this.disappearingTransitioningChildren.isEmpty() && (aVar = this.childrenDrawingOrderStrategy) != null) {
            aVar.enable();
        }
        this.removalTransitionStarted = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Object] */
    @Override // com.swmansion.rnscreens.C2103v
    public void t() {
        T t10;
        C2101t.d stackAnimation;
        boolean z10;
        C2101t c2101tJ;
        V v10;
        int iN;
        T t11;
        C2101t c2101tJ2;
        final kotlin.jvm.internal.C c10 = new kotlin.jvm.internal.C();
        final kotlin.jvm.internal.C c11 = new kotlin.jvm.internal.C();
        this.childrenDrawingOrderStrategy = null;
        Yd.i iVarQ = Yd.l.q(C3181o.W(C3181o.Q(this.screenWrappers)), new Function1() { // from class: com.swmansion.rnscreens.C
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(M.X(this.f30217q, (B) obj));
            }
        });
        c10.f38641q = Yd.l.t(iVarQ);
        B b10 = (B) Yd.l.t(Yd.l.p(iVarQ, new Function1() { // from class: com.swmansion.rnscreens.D
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(M.Y((B) obj));
            }
        }));
        if (b10 == null || b10 == c10.f38641q) {
            t10 = b10;
            t10 = 0;
        }
        t10 = b10;
        c11.f38641q = t10;
        boolean z11 = C3181o.Y(this.stack, c10.f38641q) && !C3181o.Y(this.preloadedWrappers, c10.f38641q);
        T t12 = c10.f38641q;
        V v11 = this.topScreenWrapper;
        boolean z12 = t12 != v11;
        if (t12 == 0 || z11) {
            if (t12 == 0 || v11 == null || !z12) {
                stackAnimation = null;
                z10 = true;
            } else {
                stackAnimation = (v11 == null || (c2101tJ = v11.j()) == null) ? null : c2101tJ.getStackAnimation();
                z10 = false;
            }
        } else if (v11 != null) {
            z10 = (v11 != null && this.screenWrappers.contains(v11)) || (((B) c10.f38641q).j().getReplaceAnimation() == C2101t.c.PUSH);
            if (z10) {
                c2101tJ2 = ((B) c10.f38641q).j();
            } else {
                V v12 = this.topScreenWrapper;
                if (v12 == null || (c2101tJ2 = v12.j()) == null) {
                    stackAnimation = null;
                }
            }
            stackAnimation = c2101tJ2.getStackAnimation();
        } else {
            stackAnimation = C2101t.d.NONE;
            this.goingForward = true;
            z10 = true;
        }
        this.goingForward = z10;
        if (z10 && (t11 = c10.f38641q) != 0 && INSTANCE.b((B) t11, stackAnimation) && c11.f38641q == 0) {
            this.childrenDrawingOrderStrategy = new p032bc.d();
        } else if (c10.f38641q != 0 && z11 && (v10 = this.topScreenWrapper) != null && v10.b() && !((B) c10.f38641q).b() && (iN = Yd.l.n(Yd.l.G(C3181o.W(C3181o.Q(this.stack)), new Function1() { // from class: com.swmansion.rnscreens.E
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(M.Z(c10, (V) obj));
            }
        }))) > 1) {
            this.childrenDrawingOrderStrategy = new p032bc.c(Math.max((C3181o.n(this.stack) - iN) + 1, 0));
        }
        androidx.fragment.app.x xVarG = g();
        if (stackAnimation != null) {
            p064dc.c.a(xVarG, stackAnimation, z10);
        }
        Iterator it = Yd.l.q(C3181o.W(this.stack), new Function1() { // from class: com.swmansion.rnscreens.F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(M.W(this.f30219q, (V) obj));
            }
        }).iterator();
        while (it.hasNext()) {
            xVarG.m(((V) it.next()).f());
        }
        Iterator it2 = Yd.l.q(Yd.l.G(C3181o.W(this.screenWrappers), new Function1() { // from class: com.swmansion.rnscreens.G
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(M.Q(c11, (B) obj));
            }
        }), new Function1() { // from class: com.swmansion.rnscreens.H
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(M.R(c10, this, (B) obj));
            }
        }).iterator();
        while (it2.hasNext()) {
            xVarG.m(((B) it2.next()).f());
        }
        T t13 = c11.f38641q;
        if (t13 == 0 || ((B) t13).f().s0()) {
            T t14 = c10.f38641q;
            if (t14 != 0 && !((B) t14).f().s0()) {
                if (Ub.j.c(((B) c10.f38641q).j())) {
                    ((B) c10.f38641q).f().K1();
                }
                xVarG.b(getId(), ((B) c10.f38641q).f());
            }
        } else {
            final B b11 = (B) c10.f38641q;
            Iterator it3 = Yd.l.p(C3181o.W(this.screenWrappers), new Function1() { // from class: com.swmansion.rnscreens.I
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(M.S(c11, (B) obj));
                }
            }).iterator();
            while (it3.hasNext()) {
                xVarG.b(getId(), ((B) it3.next()).f()).p(new Runnable() { // from class: com.swmansion.rnscreens.J
                    @Override // java.lang.Runnable
                    public final void run() {
                        M.T(b11);
                    }
                });
            }
        }
        T t15 = c10.f38641q;
        this.topScreenWrapper = t15 instanceof V ? (V) t15 : null;
        this.stack.clear();
        C3181o.B(this.stack, Yd.l.A(C3181o.W(this.screenWrappers), new Function1() { // from class: com.swmansion.rnscreens.K
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return M.U((B) obj);
            }
        }));
        this.preloadedWrappers = Yd.l.I(Yd.l.q(C3181o.W(this.screenWrappers), new Function1() { // from class: com.swmansion.rnscreens.L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(M.V((B) obj));
            }
        }));
        c0((B) c11.f38641q);
        xVarG.j();
    }

    @Override // com.swmansion.rnscreens.C2103v
    public void w() {
        this.dismissedWrappers.clear();
        super.w();
    }

    @Override // com.swmansion.rnscreens.C2103v
    public void y(int index) {
        Set<V> set = this.dismissedWrappers;
        kotlin.jvm.internal.I.a(set).remove(m(index));
        super.y(index);
    }
}
