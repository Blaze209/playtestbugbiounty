package com.swmansion.rnscreens;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ScreenFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010!\n\u0002\b\u0017\b\u0016\u0018\u0000 X2\u00020\u00012\u00020\u0002:\u0003\u00150YB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u0004J-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b&\u0010\"J\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0004J\u001f\u0010+\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0014H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\b2\u0006\u0010\r\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\b2\u0006\u0010\r\u001a\u00020-H\u0016¢\u0006\u0004\b0\u0010/J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0004J\u000f\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\u0004J\u000f\u00105\u001a\u00020\bH\u0002¢\u0006\u0004\b5\u0010\u0004J\u000f\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u0010\u0004J\u000f\u00108\u001a\u00020\bH\u0002¢\u0006\u0004\b8\u0010\u0004J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020\u0014H\u0002¢\u0006\u0004\b:\u0010;R(\u0010B\u001a\u00020\u00058\u0016@\u0016X\u0096.¢\u0006\u0018\n\u0004\b<\u0010=\u0012\u0004\bA\u0010\u0004\u001a\u0004\b>\u0010?\"\u0004\b@\u0010\u0007R \u0010H\u001a\b\u0012\u0004\u0012\u00020-0C8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010JR\u0016\u0010R\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010JR\u0016\u0010T\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010JR\u0014\u0010W\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006Z"}, d2 = {"Lcom/swmansion/rnscreens/A;", "Landroidx/fragment/app/i;", "Lcom/swmansion/rnscreens/B;", "<init>", "()V", "Lcom/swmansion/rnscreens/t;", "screenView", "(Lcom/swmansion/rnscreens/t;)V", "Lqc/E;", "g1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "P0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "q", "", "b", "()Z", "Landroid/app/Activity;", "e", "()Landroid/app/Activity;", "Lcom/facebook/react/bridge/ReactContext;", "i", "()Lcom/facebook/react/bridge/ReactContext;", "Lcom/swmansion/rnscreens/A$b;", "event", "l2", "(Lcom/swmansion/rnscreens/A$b;)Z", "d", "(Lcom/swmansion/rnscreens/A$b;)V", "fragmentWrapper", "n2", "(Lcom/swmansion/rnscreens/A$b;Lcom/swmansion/rnscreens/B;)V", "l", "m2", "", "alpha", "closing", "s2", "(FZ)V", "Lcom/swmansion/rnscreens/v;", "n", "(Lcom/swmansion/rnscreens/v;)V", "c", "w2", "v2", "Q0", "y2", "q2", "o2", "r2", "p2", "animationEnd", "t2", "(Z)V", "w0", "Lcom/swmansion/rnscreens/t;", "j", "()Lcom/swmansion/rnscreens/t;", "x2", "getScreen$annotations", "screen", "", "x0", "Ljava/util/List;", "m", "()Ljava/util/List;", "childScreenContainers", "y0", "Z", "shouldUpdateOnResume", "z0", "F", "transitionProgress", "A0", "canDispatchWillAppear", "B0", "canDispatchAppear", "C0", "isTransitioning", "f", "()Landroidx/fragment/app/i;", "fragment", "D0", "a", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class A extends androidx.fragment.app.i implements B {

    /* JADX INFO: renamed from: D0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A0, reason: collision with root package name and from kotlin metadata */
    private boolean canDispatchWillAppear;

    /* JADX INFO: renamed from: B0, reason: collision with root package name and from kotlin metadata */
    private boolean canDispatchAppear;

    /* JADX INFO: renamed from: C0, reason: collision with root package name and from kotlin metadata */
    private boolean isTransitioning;

    /* JADX INFO: renamed from: w0, reason: collision with root package name and from kotlin metadata */
    public C2101t screen;

    /* JADX INFO: renamed from: x0, reason: collision with root package name and from kotlin metadata */
    private final List<C2103v> childScreenContainers;

    /* JADX INFO: renamed from: y0, reason: collision with root package name and from kotlin metadata */
    private boolean shouldUpdateOnResume;

    /* JADX INFO: renamed from: z0, reason: collision with root package name and from kotlin metadata */
    private float transitionProgress;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.A$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ScreenFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swmansion/rnscreens/A$a;", "", "<init>", "()V", "", ReactProgressBarViewManager.PROP_PROGRESS, "", "a", "(F)S", "", "TAG", "Ljava/lang/String;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final short a(float progress) {
            int i10;
            if (progress == 0.0f) {
                i10 = 1;
            } else {
                i10 = progress == 1.0f ? 2 : 3;
            }
            return (short) i10;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ScreenFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/swmansion/rnscreens/A$b;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "v", "w", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum b {
        DID_APPEAR,
        WILL_APPEAR,
        DID_DISAPPEAR,
        WILL_DISAPPEAR;


        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f30215y = p382yc.a.a(b());
    }

    /* JADX INFO: compiled from: ScreenFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/swmansion/rnscreens/A$c;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lqc/E;", "clearFocus", "()V", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c extends FrameLayout {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(context);
            kotlin.jvm.internal.l.g(context, "context");
        }

        @Override // android.view.ViewGroup, android.view.View
        public void clearFocus() {
            if (getVisibility() != 4) {
                super.clearFocus();
            }
        }
    }

    /* JADX INFO: compiled from: ScreenFragment.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30216a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.WILL_APPEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.DID_APPEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.WILL_DISAPPEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.DID_DISAPPEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f30216a = iArr;
        }
    }

    public A() {
        this.childScreenContainers = new ArrayList();
        this.transitionProgress = -1.0f;
        this.canDispatchWillAppear = true;
        this.canDispatchAppear = true;
        throw new IllegalStateException("Screen fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }

    private final void o2() {
        n2(b.DID_APPEAR, this);
        s2(1.0f, false);
    }

    private final void p2() {
        n2(b.DID_DISAPPEAR, this);
        s2(1.0f, true);
    }

    private final void q2() {
        n2(b.WILL_APPEAR, this);
        s2(0.0f, false);
    }

    private final void r2() {
        n2(b.WILL_DISAPPEAR, this);
        s2(0.0f, true);
    }

    private final void t2(final boolean animationEnd) {
        this.isTransitioning = !animationEnd;
        androidx.fragment.app.i iVarT = T();
        if (iVarT == null || ((iVarT instanceof A) && !((A) iVarT).isTransitioning)) {
            if (A0()) {
                UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.rnscreens.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        A.u2(animationEnd, this);
                    }
                });
            } else if (animationEnd) {
                p2();
            } else {
                r2();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u2(boolean z10, A a10) {
        if (z10) {
            a10.o2();
        } else {
            a10.q2();
        }
    }

    private final void y2() {
        androidx.fragment.app.j jVarY = y();
        if (jVarY == null) {
            this.shouldUpdateOnResume = true;
        } else {
            e0.f30321a.x(j(), jVarY, i());
        }
    }

    @Override // androidx.fragment.app.i
    public View P0(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        j().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        Context contextF = F();
        if (contextF == null) {
            return null;
        }
        c cVar = new c(contextF);
        cVar.addView(Wb.c.b(j()));
        return cVar;
    }

    @Override // androidx.fragment.app.i
    public void Q0() {
        super.Q0();
        C2103v container = j().getContainer();
        if (container == null || !container.n(j().getFragmentWrapper())) {
            Context context = j().getContext();
            if (context instanceof ReactContext) {
                int iE = J0.e(context);
                EventDispatcher eventDispatcherC = J0.c((ReactContext) context, j().getId());
                if (eventDispatcherC != null) {
                    eventDispatcherC.c(new Vb.h(iE, j().getId()));
                }
            }
        }
        m().clear();
    }

    @Override // com.swmansion.rnscreens.B
    public boolean b() {
        return false;
    }

    @Override // com.swmansion.rnscreens.B
    public void c(C2103v container) {
        kotlin.jvm.internal.l.g(container, "container");
        m().remove(container);
    }

    @Override // com.swmansion.rnscreens.InterfaceC2105x
    public void d(b event) {
        kotlin.jvm.internal.l.g(event, "event");
        int i10 = d.f30216a[event.ordinal()];
        if (i10 == 1) {
            this.canDispatchWillAppear = false;
            return;
        }
        if (i10 == 2) {
            this.canDispatchAppear = false;
        } else if (i10 == 3) {
            this.canDispatchWillAppear = true;
        } else {
            if (i10 != 4) {
                throw new p262qc.l();
            }
            this.canDispatchAppear = true;
        }
    }

    @Override // com.swmansion.rnscreens.B
    public Activity e() {
        androidx.fragment.app.i fragment;
        androidx.fragment.app.j jVarY;
        androidx.fragment.app.j jVarY2 = y();
        if (jVarY2 != null) {
            return jVarY2;
        }
        Context context = j().getContext();
        if (context instanceof ReactContext) {
            ReactContext reactContext = (ReactContext) context;
            if (reactContext.getCurrentActivity() != null) {
                return reactContext.getCurrentActivity();
            }
        }
        for (ViewParent container = j().getContainer(); container != null; container = container.getParent()) {
            if ((container instanceof C2101t) && (fragment = ((C2101t) container).getFragment()) != null && (jVarY = fragment.y()) != null) {
                return jVarY;
            }
        }
        return null;
    }

    @Override // androidx.fragment.app.i
    public void g1() {
        super.g1();
        if (this.shouldUpdateOnResume) {
            this.shouldUpdateOnResume = false;
            e0.f30321a.x(j(), e(), i());
        }
    }

    @Override // com.swmansion.rnscreens.B
    public ReactContext i() {
        if (F() instanceof ReactContext) {
            Context contextF = F();
            kotlin.jvm.internal.l.e(contextF, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            return (ReactContext) contextF;
        }
        if (j().getContext() instanceof ReactContext) {
            Context context = j().getContext();
            kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            return (ReactContext) context;
        }
        for (ViewParent container = j().getContainer(); container != null; container = container.getParent()) {
            if (container instanceof C2101t) {
                C2101t c2101t = (C2101t) container;
                if (c2101t.getContext() instanceof ReactContext) {
                    Context context2 = c2101t.getContext();
                    kotlin.jvm.internal.l.e(context2, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                    return (ReactContext) context2;
                }
            }
        }
        return null;
    }

    @Override // com.swmansion.rnscreens.B
    public C2101t j() {
        C2101t c2101t = this.screen;
        if (c2101t != null) {
            return c2101t;
        }
        kotlin.jvm.internal.l.u("screen");
        return null;
    }

    @Override // com.swmansion.rnscreens.InterfaceC2105x
    public void l(b event) {
        B fragmentWrapper;
        kotlin.jvm.internal.l.g(event, "event");
        List<C2103v> listM = m();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM) {
            if (((C2103v) obj).getScreenCount() > 0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2101t topScreen = ((C2103v) it.next()).getTopScreen();
            if (topScreen != null && (fragmentWrapper = topScreen.getFragmentWrapper()) != null) {
                n2(event, fragmentWrapper);
            }
        }
    }

    public boolean l2(b event) {
        kotlin.jvm.internal.l.g(event, "event");
        int i10 = d.f30216a[event.ordinal()];
        if (i10 == 1) {
            return this.canDispatchWillAppear;
        }
        if (i10 == 2) {
            return this.canDispatchAppear;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                throw new p262qc.l();
            }
            if (!this.canDispatchAppear) {
                return true;
            }
        } else if (!this.canDispatchWillAppear) {
            return true;
        }
        return false;
    }

    @Override // com.swmansion.rnscreens.B
    public List<C2103v> m() {
        return this.childScreenContainers;
    }

    public void m2() {
        Context context = j().getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int iE = J0.e(reactContext);
        EventDispatcher eventDispatcherC = J0.c(reactContext, j().getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.c(new Vb.b(iE, j().getId()));
        }
    }

    @Override // com.swmansion.rnscreens.B
    public void n(C2103v container) {
        kotlin.jvm.internal.l.g(container, "container");
        m().add(container);
    }

    public void n2(b event, B fragmentWrapper) {
        com.facebook.react.uimanager.events.d kVar;
        kotlin.jvm.internal.l.g(event, "event");
        kotlin.jvm.internal.l.g(fragmentWrapper, "fragmentWrapper");
        androidx.fragment.app.i iVarF = fragmentWrapper.f();
        if (iVarF instanceof U) {
            U u10 = (U) iVarF;
            if (u10.l2(event)) {
                C2101t c2101tJ = u10.j();
                fragmentWrapper.d(event);
                int iF = J0.f(c2101tJ);
                int i10 = d.f30216a[event.ordinal()];
                if (i10 == 1) {
                    kVar = new Vb.k(iF, c2101tJ.getId());
                } else if (i10 == 2) {
                    kVar = new Vb.f(iF, c2101tJ.getId());
                } else if (i10 == 3) {
                    kVar = new Vb.l(iF, c2101tJ.getId());
                } else {
                    if (i10 != 4) {
                        throw new p262qc.l();
                    }
                    kVar = new Vb.g(iF, c2101tJ.getId());
                }
                Context context = j().getContext();
                kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                EventDispatcher eventDispatcherC = J0.c((ReactContext) context, j().getId());
                if (eventDispatcherC != null) {
                    eventDispatcherC.c(kVar);
                }
                fragmentWrapper.l(event);
            }
        }
    }

    @Override // com.swmansion.rnscreens.B
    public void q() {
        y2();
    }

    public void s2(float alpha, boolean closing) {
        if (!(this instanceof U) || this.transitionProgress == alpha) {
            return;
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, alpha));
        this.transitionProgress = fMax;
        short sA = INSTANCE.a(fMax);
        U u10 = (U) this;
        C2103v container = u10.j().getContainer();
        boolean goingForward = container instanceof M ? ((M) container).getGoingForward() : false;
        Context context = u10.j().getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        EventDispatcher eventDispatcherC = J0.c(reactContext, u10.j().getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.c(new Vb.j(J0.e(reactContext), u10.j().getId(), this.transitionProgress, closing, goingForward, sA));
        }
    }

    public void v2() {
        t2(true);
    }

    public void w2() {
        t2(false);
    }

    public void x2(C2101t c2101t) {
        kotlin.jvm.internal.l.g(c2101t, "<set-?>");
        this.screen = c2101t;
    }

    @SuppressLint({"ValidFragment"})
    public A(C2101t screenView) {
        kotlin.jvm.internal.l.g(screenView, "screenView");
        this.childScreenContainers = new ArrayList();
        this.transitionProgress = -1.0f;
        this.canDispatchWillAppear = true;
        this.canDispatchAppear = true;
        x2(screenView);
    }

    @Override // com.swmansion.rnscreens.InterfaceC2091i
    public androidx.fragment.app.i f() {
        return this;
    }
}
