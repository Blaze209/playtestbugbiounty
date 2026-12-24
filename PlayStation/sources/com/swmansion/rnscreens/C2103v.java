package com.swmansion.rnscreens;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import p277rc.C3181o;

/* JADX INFO: renamed from: com.swmansion.rnscreens.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ScreenContainer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\nJ\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\u0010J7\u0010&\u001a\u00020\b2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"H\u0014¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u0010J\r\u0010-\u001a\u00020\b¢\u0006\u0004\b-\u0010\u0010J\u0017\u00100\u001a\u00020\u00182\u0006\u0010/\u001a\u00020.H\u0014¢\u0006\u0004\b0\u00101J\u001d\u00103\u001a\u00020\b2\u0006\u0010/\u001a\u00020.2\u0006\u00102\u001a\u00020\"¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\b2\u0006\u00102\u001a\u00020\"H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\bH\u0016¢\u0006\u0004\b7\u0010\u0010J\u0015\u0010#\u001a\u00020.2\u0006\u00102\u001a\u00020\"¢\u0006\u0004\b#\u00108J\u0015\u00109\u001a\u00020\u00182\u0006\u00102\u001a\u00020\"¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0011H\u0004¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\b¢\u0006\u0004\b=\u0010\u0010J\r\u0010>\u001a\u00020\b¢\u0006\u0004\b>\u0010\u0010J\r\u0010?\u001a\u00020\b¢\u0006\u0004\b?\u0010\u0010J\u0019\u0010@\u001a\u00020 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\bH\u0014¢\u0006\u0004\bB\u0010\u0010J\u000f\u0010C\u001a\u00020\bH\u0014¢\u0006\u0004\bC\u0010\u0010J\u001f\u0010F\u001a\u00020\b2\u0006\u0010D\u001a\u00020\"2\u0006\u0010E\u001a\u00020\"H\u0014¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\bH\u0004¢\u0006\u0004\bH\u0010\u0010J\r\u0010I\u001a\u00020\b¢\u0006\u0004\bI\u0010\u0010J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0010J\u000f\u0010J\u001a\u00020\bH\u0014¢\u0006\u0004\bJ\u0010\u0010R$\u0010N\u001a\u0012\u0012\u0004\u0012\u00020\u00180Kj\b\u0012\u0004\u0012\u00020\u0018`L8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b-\u0010MR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\bI\u0010OR\u0016\u0010Q\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010PR\u0016\u0010R\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010PR\u0016\u0010S\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010PR\u0014\u0010V\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010WR\u0011\u0010[\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0016\u0010^\u001a\u0004\u0018\u00010.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lcom/swmansion/rnscreens/v;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/fragment/app/q;", "fm", "Lqc/E;", "setFragmentManager", "(Landroidx/fragment/app/q;)V", "Lcom/facebook/react/Z;", "rootView", "j", "(Lcom/facebook/react/Z;)Landroidx/fragment/app/q;", "z", "()V", "Landroidx/fragment/app/x;", "transaction", "Landroidx/fragment/app/i;", "fragment", "f", "(Landroidx/fragment/app/x;Landroidx/fragment/app/i;)V", "i", "Lcom/swmansion/rnscreens/B;", "screenFragmentWrapper", "Lcom/swmansion/rnscreens/t$a;", "k", "(Lcom/swmansion/rnscreens/B;)Lcom/swmansion/rnscreens/t$a;", "fragmentManager", "x", "r", "", "changed", "", "l", "t", "b", "onLayout", "(ZIIII)V", "Landroid/view/View;", "view", "removeView", "(Landroid/view/View;)V", "requestLayout", "q", "Lcom/swmansion/rnscreens/t;", "screen", "c", "(Lcom/swmansion/rnscreens/t;)Lcom/swmansion/rnscreens/B;", "index", "d", "(Lcom/swmansion/rnscreens/t;I)V", "y", "(I)V", "w", "(I)Lcom/swmansion/rnscreens/t;", "m", "(I)Lcom/swmansion/rnscreens/B;", "g", "()Landroidx/fragment/app/x;", "e", "h", "p", "n", "(Lcom/swmansion/rnscreens/B;)Z", "onAttachedToWindow", "onDetachedFromWindow", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "v", "u", "o", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "screenWrappers", "Landroidx/fragment/app/q;", "Z", "isAttached", "needsUpdate", "isLayoutEnqueued", "Landroid/view/Choreographer$FrameCallback;", "Landroid/view/Choreographer$FrameCallback;", "layoutCallback", "Lcom/swmansion/rnscreens/B;", "parentScreenWrapper", "getScreenCount", "()I", "screenCount", "getTopScreen", "()Lcom/swmansion/rnscreens/t;", "topScreen", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class C2103v extends ViewGroup {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    protected final ArrayList<B> screenWrappers;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    protected androidx.fragment.app.q fragmentManager;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean isAttached;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean needsUpdate;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isLayoutEnqueued;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final Choreographer.FrameCallback layoutCallback;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private B parentScreenWrapper;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.v$a */
    /* JADX INFO: compiled from: ScreenContainer.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/swmansion/rnscreens/v$a", "Landroid/view/Choreographer$FrameCallback;", "", "frameTimeNanos", "Lqc/E;", "doFrame", "(J)V", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements Choreographer.FrameCallback {
        a() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long frameTimeNanos) {
            C2103v.this.isLayoutEnqueued = false;
            C2103v c2103v = C2103v.this;
            c2103v.measure(View.MeasureSpec.makeMeasureSpec(c2103v.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(C2103v.this.getHeight(), 1073741824));
            C2103v c2103v2 = C2103v.this;
            c2103v2.layout(c2103v2.getLeft(), C2103v.this.getTop(), C2103v.this.getRight(), C2103v.this.getBottom());
        }
    }

    public C2103v(Context context) {
        super(context);
        this.screenWrappers = new ArrayList<>();
        this.layoutCallback = new a();
    }

    private final void f(androidx.fragment.app.x transaction, androidx.fragment.app.i fragment) {
        transaction.b(getId(), fragment);
    }

    private final void i(androidx.fragment.app.x transaction, androidx.fragment.app.i fragment) {
        transaction.m(fragment);
    }

    private final androidx.fragment.app.q j(com.facebook.react.Z rootView) {
        boolean z10;
        Context context = rootView.getContext();
        while (true) {
            z10 = context instanceof androidx.fragment.app.j;
            if (z10 || !(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!z10) {
            throw new IllegalStateException("In order to use RNScreens components your app's activity need to extend ReactActivity");
        }
        androidx.fragment.app.j jVar = (androidx.fragment.app.j) context;
        if (!jVar.i0().u0().isEmpty()) {
            try {
                return androidx.fragment.app.q.g0(rootView).E();
            } catch (IllegalStateException unused) {
                return jVar.i0();
            }
        }
        androidx.fragment.app.q qVarI0 = jVar.i0();
        kotlin.jvm.internal.l.d(qVarI0);
        return qVarI0;
    }

    private final C2101t.a k(B screenFragmentWrapper) {
        return screenFragmentWrapper.j().getActivityState();
    }

    private final void r() {
        this.needsUpdate = true;
        Context context = getContext();
        kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ((D0) context).b().runOnUiQueueThread(new Runnable() { // from class: com.swmansion.rnscreens.u
            @Override // java.lang.Runnable
            public final void run() {
                C2103v.s(this.f30570q);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(C2103v c2103v) {
        c2103v.u();
    }

    private final void setFragmentManager(androidx.fragment.app.q fm) {
        this.fragmentManager = fm;
        v();
    }

    private final void x(androidx.fragment.app.q fragmentManager) {
        androidx.fragment.app.x xVarN = fragmentManager.n();
        kotlin.jvm.internal.l.f(xVarN, "beginTransaction(...)");
        boolean z10 = false;
        for (androidx.fragment.app.i iVar : fragmentManager.u0()) {
            if ((iVar instanceof A) && ((A) iVar).j().getContainer() == this) {
                xVarN.m(iVar);
                z10 = true;
            }
        }
        if (z10) {
            xVarN.j();
        }
    }

    private final void z() {
        boolean z10;
        p262qc.E e10;
        ViewParent parent = this;
        while (true) {
            z10 = parent instanceof com.facebook.react.Z;
            if (z10 || (parent instanceof Xb.b) || parent.getParent() == null) {
                break;
            } else {
                parent = parent.getParent();
            }
        }
        if (parent instanceof C2101t) {
            B fragmentWrapper = ((C2101t) parent).getFragmentWrapper();
            if (fragmentWrapper != null) {
                this.parentScreenWrapper = fragmentWrapper;
                fragmentWrapper.n(this);
                androidx.fragment.app.q qVarE = fragmentWrapper.f().E();
                kotlin.jvm.internal.l.f(qVarE, "getChildFragmentManager(...)");
                setFragmentManager(qVarE);
                e10 = p262qc.E.f45250a;
            } else {
                e10 = null;
            }
            if (e10 == null) {
                throw new IllegalStateException("Parent Screen does not have its Fragment attached");
            }
            return;
        }
        if (!(parent instanceof Xb.b)) {
            if (!z10) {
                throw new IllegalStateException("ScreenContainer is not attached under ReactRootView");
            }
            setFragmentManager(j((com.facebook.react.Z) parent));
            return;
        }
        androidx.fragment.app.i associatedFragment = ((Xb.b) parent).getAssociatedFragment();
        if (associatedFragment != null) {
            androidx.fragment.app.q qVarE2 = associatedFragment.E();
            kotlin.jvm.internal.l.f(qVarE2, "getChildFragmentManager(...)");
            setFragmentManager(qVarE2);
        } else {
            throw new IllegalStateException(("[RNScreens] Parent " + parent + " returned nullish fragment").toString());
        }
    }

    protected B c(C2101t screen) {
        kotlin.jvm.internal.l.g(screen, "screen");
        return new A(screen);
    }

    public final void d(C2101t screen, int index) {
        kotlin.jvm.internal.l.g(screen, "screen");
        B bC = c(screen);
        screen.setFragmentWrapper(bC);
        this.screenWrappers.add(index, bC);
        screen.setContainer(this);
        r();
    }

    public final void e() {
        if (this.screenWrappers.size() < 2) {
            throw new RuntimeException("[RNScreens] Unable to run transition for less than 2 screens.");
        }
        androidx.fragment.app.x xVarG = g();
        C2101t topScreen = getTopScreen();
        kotlin.jvm.internal.l.e(topScreen, "null cannot be cast to non-null type com.swmansion.rnscreens.Screen");
        androidx.fragment.app.i fragment = topScreen.getFragment();
        kotlin.jvm.internal.l.e(fragment, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        i(xVarG, fragment);
        ArrayList<B> arrayList = this.screenWrappers;
        f(xVarG, arrayList.get(arrayList.size() - 2).f());
        androidx.fragment.app.i fragment2 = topScreen.getFragment();
        kotlin.jvm.internal.l.e(fragment2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        f(xVarG, fragment2);
        xVarG.j();
    }

    protected final androidx.fragment.app.x g() {
        androidx.fragment.app.q qVar = this.fragmentManager;
        if (qVar == null) {
            throw new IllegalArgumentException("fragment manager is null when creating transaction");
        }
        androidx.fragment.app.x xVarS = qVar.n().s(true);
        kotlin.jvm.internal.l.f(xVarS, "setReorderingAllowed(...)");
        return xVarS;
    }

    public final int getScreenCount() {
        return this.screenWrappers.size();
    }

    public C2101t getTopScreen() {
        Object next;
        Iterator<T> it = this.screenWrappers.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (k((B) next) != C2101t.a.ON_TOP);
        B b10 = (B) next;
        if (b10 != null) {
            return b10.j();
        }
        return null;
    }

    public final void h() {
        if (this.screenWrappers.size() < 2) {
            throw new RuntimeException("[RNScreens] Unable to run transition for less than 2 screens.");
        }
        androidx.fragment.app.x xVarG = g();
        ArrayList<B> arrayList = this.screenWrappers;
        i(xVarG, arrayList.get(arrayList.size() - 2).f());
        xVarG.j();
    }

    public final C2101t l(int index) {
        return this.screenWrappers.get(index).j();
    }

    public final B m(int index) {
        B b10 = this.screenWrappers.get(index);
        kotlin.jvm.internal.l.f(b10, "get(...)");
        return b10;
    }

    public boolean n(B screenFragmentWrapper) {
        return C3181o.Y(this.screenWrappers, screenFragmentWrapper);
    }

    protected void o() {
        B fragmentWrapper;
        C2101t topScreen = getTopScreen();
        if (topScreen == null || (fragmentWrapper = topScreen.getFragmentWrapper()) == null) {
            return;
        }
        fragmentWrapper.q();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isAttached = true;
        z();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.fragment.app.q qVar = this.fragmentManager;
        if (qVar != null && !qVar.H0()) {
            x(qVar);
            qVar.d0();
        }
        B b10 = this.parentScreenWrapper;
        if (b10 != null) {
            b10.c(this);
        }
        this.parentScreenWrapper = null;
        super.onDetachedFromWindow();
        this.isAttached = false;
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                return;
            } else {
                removeViewAt(childCount);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l10, int t10, int r10, int b10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).layout(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).measure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public final void p() {
        C2101t topScreen = getTopScreen();
        kotlin.jvm.internal.l.e(topScreen, "null cannot be cast to non-null type com.swmansion.rnscreens.Screen");
        if (getContext() instanceof ReactContext) {
            int iE = J0.e(getContext());
            Context context = getContext();
            kotlin.jvm.internal.l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            EventDispatcher eventDispatcherC = J0.c((ReactContext) context, topScreen.getId());
            if (eventDispatcherC != null) {
                eventDispatcherC.c(new Vb.h(iE, topScreen.getId()));
            }
        }
    }

    public final void q() {
        v();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        kotlin.jvm.internal.l.g(view, "view");
        if (view == getFocusedChild()) {
            Object systemService = getContext().getSystemService("input_method");
            kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 2);
        }
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        if (this.isLayoutEnqueued || this.layoutCallback == null) {
            return;
        }
        this.isLayoutEnqueued = true;
        com.facebook.react.modules.core.b.INSTANCE.a().k(com.facebook.react.modules.core.b.a.NATIVE_ANIMATED_MODULE, this.layoutCallback);
    }

    public void t() {
        androidx.fragment.app.x xVarG = g();
        androidx.fragment.app.q qVar = this.fragmentManager;
        if (qVar == null) {
            throw new IllegalArgumentException("fragment manager is null when performing update in ScreenContainer");
        }
        HashSet hashSet = new HashSet(qVar.u0());
        Iterator<B> it = this.screenWrappers.iterator();
        kotlin.jvm.internal.l.f(it, "iterator(...)");
        while (it.hasNext()) {
            B next = it.next();
            kotlin.jvm.internal.l.f(next, "next(...)");
            B b10 = next;
            if (k(b10) == C2101t.a.INACTIVE && b10.f().s0()) {
                i(xVarG, b10.f());
            }
            hashSet.remove(b10.f());
        }
        boolean z10 = false;
        if (!hashSet.isEmpty()) {
            for (androidx.fragment.app.i iVar : (androidx.fragment.app.i[]) hashSet.toArray(new androidx.fragment.app.i[0])) {
                if ((iVar instanceof A) && ((A) iVar).j().getContainer() == null) {
                    i(xVarG, iVar);
                }
            }
        }
        boolean z11 = getTopScreen() == null;
        ArrayList arrayList = new ArrayList();
        Iterator<B> it2 = this.screenWrappers.iterator();
        kotlin.jvm.internal.l.f(it2, "iterator(...)");
        while (it2.hasNext()) {
            B next2 = it2.next();
            kotlin.jvm.internal.l.f(next2, "next(...)");
            B b11 = next2;
            C2101t.a aVarK = k(b11);
            C2101t.a aVar = C2101t.a.INACTIVE;
            if (aVarK != aVar && !b11.f().s0()) {
                f(xVarG, b11.f());
                z10 = true;
            } else if (aVarK != aVar && z10) {
                i(xVarG, b11.f());
                arrayList.add(b11);
            }
            b11.j().setTransitioning(z11);
        }
        Iterator it3 = arrayList.iterator();
        kotlin.jvm.internal.l.f(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next3 = it3.next();
            kotlin.jvm.internal.l.f(next3, "next(...)");
            f(xVarG, ((B) next3).f());
        }
        xVarG.j();
    }

    public final void u() {
        androidx.fragment.app.q qVar;
        if (this.needsUpdate && this.isAttached && (qVar = this.fragmentManager) != null) {
            if (qVar == null || !qVar.H0()) {
                this.needsUpdate = false;
                t();
                o();
            }
        }
    }

    protected final void v() {
        this.needsUpdate = true;
        u();
    }

    public void w() {
        Iterator<B> it = this.screenWrappers.iterator();
        kotlin.jvm.internal.l.f(it, "iterator(...)");
        while (it.hasNext()) {
            B next = it.next();
            kotlin.jvm.internal.l.f(next, "next(...)");
            next.j().setContainer(null);
        }
        this.screenWrappers.clear();
        r();
    }

    public void y(int index) {
        this.screenWrappers.get(index).j().setContainer(null);
        this.screenWrappers.remove(index);
        r();
    }
}
