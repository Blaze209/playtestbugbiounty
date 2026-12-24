package com.swmansion.rnscreens;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1382f0;
import androidx.core.view.C1411u0;
import androidx.core.view.H0;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ScreenStackFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010\u0014J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0007J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u0012H\u0016¢\u0006\u0004\b-\u0010+J\u000f\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010\u0007J\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\u0007J\u000f\u00100\u001a\u00020\bH\u0000¢\u0006\u0004\b0\u0010\u0007J\u0019\u00103\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J+\u00109\u001a\u00020\u00192\u0006\u00106\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001072\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u00192\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b<\u0010=J)\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010>\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u000eH\u0016¢\u0006\u0004\bB\u0010CJ)\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010>\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u000eH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\bH\u0016¢\u0006\u0004\bG\u0010\u0007J\u000f\u0010H\u001a\u00020\bH\u0016¢\u0006\u0004\bH\u0010\u0007J\u0017\u0010I\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\bI\u0010\u0018J\u001f\u0010K\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u00106\u001a\u00020JH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0012H\u0016¢\u0006\u0004\bM\u0010\u0014J\u000f\u0010N\u001a\u00020\bH\u0016¢\u0006\u0004\bN\u0010\u0007R\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010VR\u0018\u0010\\\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010d\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR0\u0010l\u001a\u0010\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020\b\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0016\u0010o\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010pR$\u0010v\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bE\u0010r\u001a\u0004\bs\u0010\"\"\u0004\bt\u0010uR\u0014\u0010z\u001a\u00020w8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bx\u0010y¨\u0006{"}, d2 = {"Lcom/swmansion/rnscreens/U;", "Lcom/swmansion/rnscreens/A;", "Lcom/swmansion/rnscreens/V;", "Lcom/swmansion/rnscreens/t;", "screenView", "<init>", "(Lcom/swmansion/rnscreens/t;)V", "()V", "Lqc/E;", "O2", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "H2", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "screen", "", "Z2", "(Lcom/swmansion/rnscreens/t;)Ljava/lang/Integer;", "F2", "", "e3", "()Z", "Landroid/view/Menu;", "menu", "f3", "(Landroid/view/Menu;)V", "Landroid/view/View;", "K2", "()Landroid/view/View;", "forceCreation", "LUb/e;", "W2", "(Z)LUb/e;", "LUb/h;", "Y2", "()LUb/h;", "b", "V2", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "b3", "(Landroidx/appcompat/widget/Toolbar;)V", "hidden", "c3", "(Z)V", "translucent", "d3", "q", "v2", "J2", "Landroid/os/Bundle;", "savedInstanceState", "L0", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "P0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "k1", "(Landroid/view/View;Landroid/os/Bundle;)V", "transit", "enter", "nextAnim", "Landroid/view/animation/Animation;", "M0", "(IZI)Landroid/view/animation/Animation;", "Landroid/animation/Animator;", "N0", "(IZI)Landroid/animation/Animator;", "i1", "j1", "d1", "Landroid/view/MenuInflater;", "O0", "(Landroid/view/Menu;Landroid/view/MenuInflater;)V", "G2", "I2", "Lcom/google/android/material/appbar/AppBarLayout;", "E0", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "F0", "Landroidx/appcompat/widget/Toolbar;", "G0", "Z", "isToolbarShadowHidden", "H0", "isToolbarTranslucent", "I0", "Landroid/view/View;", "lastFocusedChild", "Lcom/swmansion/rnscreens/c;", "J0", "Lcom/swmansion/rnscreens/c;", "M2", "()Lcom/swmansion/rnscreens/c;", "setSearchView", "(Lcom/swmansion/rnscreens/c;)V", "searchView", "Lkotlin/Function1;", "K0", "Lkotlin/jvm/functions/Function1;", "getOnSearchViewCreate", "()Lkotlin/jvm/functions/Function1;", "a3", "(Lkotlin/jvm/functions/Function1;)V", "onSearchViewCreate", "Lbc/e;", "Lbc/e;", "coordinatorLayout", "LUb/e;", "dimmingDelegate", "LUb/h;", "N2", "setSheetDelegate$react_native_screens_release", "(LUb/h;)V", "sheetDelegate", "Lcom/swmansion/rnscreens/M;", "L2", "()Lcom/swmansion/rnscreens/M;", "screenStack", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class U extends A implements V {

    /* JADX INFO: renamed from: E0, reason: collision with root package name and from kotlin metadata */
    private AppBarLayout appBarLayout;

    /* JADX INFO: renamed from: F0, reason: collision with root package name and from kotlin metadata */
    private Toolbar toolbar;

    /* JADX INFO: renamed from: G0, reason: collision with root package name and from kotlin metadata */
    private boolean isToolbarShadowHidden;

    /* JADX INFO: renamed from: H0, reason: collision with root package name and from kotlin metadata */
    private boolean isToolbarTranslucent;

    /* JADX INFO: renamed from: I0, reason: collision with root package name and from kotlin metadata */
    private View lastFocusedChild;

    /* JADX INFO: renamed from: J0, reason: collision with root package name and from kotlin metadata */
    private C2085c searchView;

    /* JADX INFO: renamed from: K0, reason: collision with root package name and from kotlin metadata */
    private Function1<? super C2085c, p262qc.E> onSearchViewCreate;

    /* JADX INFO: renamed from: L0, reason: collision with root package name and from kotlin metadata */
    private p032bc.e coordinatorLayout;

    /* JADX INFO: renamed from: M0, reason: collision with root package name and from kotlin metadata */
    private Ub.e dimmingDelegate;

    /* JADX INFO: renamed from: N0, reason: collision with root package name and from kotlin metadata */
    private Ub.h sheetDelegate;

    /* JADX INFO: compiled from: ScreenStackFragment.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/swmansion/rnscreens/U$a", "Landroidx/core/view/u0$b;", "Landroidx/core/view/H0;", "insets", "", "Landroidx/core/view/u0;", "runningAnimations", "onProgress", "(Landroidx/core/view/H0;Ljava/util/List;)Landroidx/core/view/H0;", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends C1411u0.b {
        a() {
            super(0);
        }

        @Override // androidx.core.view.C1411u0.b
        public H0 onProgress(H0 insets, List<C1411u0> runningAnimations) {
            kotlin.jvm.internal.l.g(insets, "insets");
            kotlin.jvm.internal.l.g(runningAnimations, "runningAnimations");
            return insets;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"ValidFragment"})
    public U(C2101t screenView) {
        super(screenView);
        kotlin.jvm.internal.l.g(screenView, "screenView");
    }

    private final void F2(C2101t screen) {
        float fH = C1950e0.h(screen.getSheetCornerRadius());
        J8.k.b bVar = new J8.k.b();
        bVar.y(0, fH);
        bVar.D(0, fH);
        J8.k kVarM = bVar.m();
        kotlin.jvm.internal.l.f(kVarM, "build(...)");
        J8.g gVar = new J8.g(kVarM);
        Integer numZ2 = Z2(screen);
        gVar.setTint(numZ2 != null ? numZ2.intValue() : 0);
        screen.setBackground(gVar);
    }

    private final BottomSheetBehavior<C2101t> H2() {
        return new BottomSheetBehavior<>();
    }

    private final View K2() {
        View viewJ = j();
        while (viewJ != null) {
            if (viewJ.isFocused()) {
                return viewJ;
            }
            viewJ = viewJ instanceof ViewGroup ? ((ViewGroup) viewJ).getFocusedChild() : null;
        }
        return null;
    }

    private final M L2() {
        C2103v container = j().getContainer();
        if (container instanceof M) {
            return (M) container;
        }
        throw new IllegalStateException("ScreenStackFragment added into a non-stack container");
    }

    private final void O2() {
        View viewN0 = n0();
        ViewParent parent = viewN0 != null ? viewN0.getParent() : null;
        if (parent instanceof M) {
            ((M) parent).a0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P2(Ub.e eVar, ValueAnimator anim) {
        kotlin.jvm.internal.l.g(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f10 != null) {
            eVar.getDimmingView().setAlpha(f10.floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float Q2(U u10, Number number) {
        return u10.j().getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float R2(Number number) {
        return Float.valueOf(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S2(U u10, ValueAnimator anim) {
        kotlin.jvm.internal.l.g(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f10 != null) {
            u10.j().setTranslationY(f10.floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T2(Ub.e eVar, ValueAnimator anim) {
        kotlin.jvm.internal.l.g(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f10 != null) {
            eVar.getDimmingView().setAlpha(f10.floatValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U2(U u10, ValueAnimator anim) {
        kotlin.jvm.internal.l.g(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Float f10 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f10 != null) {
            u10.j().setTranslationY(f10.floatValue());
        }
    }

    private final Ub.e W2(boolean forceCreation) {
        Ub.e eVar = this.dimmingDelegate;
        if (eVar == null || forceCreation) {
            if (eVar != null) {
                eVar.f(j().getSheetBehavior());
            }
            this.dimmingDelegate = new Ub.e(j().getReactContext(), j());
        }
        Ub.e eVar2 = this.dimmingDelegate;
        kotlin.jvm.internal.l.d(eVar2);
        return eVar2;
    }

    static /* synthetic */ Ub.e X2(U u10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return u10.W2(z10);
    }

    private final Ub.h Y2() {
        if (this.sheetDelegate == null) {
            this.sheetDelegate = new Ub.h(j());
        }
        Ub.h hVar = this.sheetDelegate;
        kotlin.jvm.internal.l.d(hVar);
        return hVar;
    }

    private final Integer Z2(C2101t screen) {
        Integer numValueOf;
        ColorStateList colorStateListG;
        Drawable background = screen.getBackground();
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        if (colorDrawable != null) {
            numValueOf = Integer.valueOf(colorDrawable.getColor());
        } else {
            Drawable background2 = screen.getBackground();
            J8.g gVar = background2 instanceof J8.g ? (J8.g) background2 : null;
            numValueOf = (gVar == null || (colorStateListG = gVar.G()) == null) ? null : Integer.valueOf(colorStateListG.getDefaultColor());
        }
        if (numValueOf != null) {
            return numValueOf;
        }
        C2104w contentWrapper = screen.getContentWrapper();
        if (contentWrapper == null) {
            return null;
        }
        return p064dc.j.a(contentWrapper);
    }

    private final boolean e3() {
        X headerConfig = j().getHeaderConfig();
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() : 0;
        if (headerConfig != null && configSubviewsCount > 0) {
            for (int i10 = 0; i10 < configSubviewsCount; i10++) {
                if (headerConfig.g(i10).getType() == Z.a.SEARCH_BAR) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void f3(Menu menu) {
        menu.clear();
        if (e3()) {
            Context contextF = F();
            if (this.searchView == null && contextF != null) {
                C2085c c2085c = new C2085c(contextF, this);
                this.searchView = c2085c;
                Function1<? super C2085c, p262qc.E> function1 = this.onSearchViewCreate;
                if (function1 != null) {
                    function1.invoke(c2085c);
                }
            }
            MenuItem menuItemAdd = menu.add("");
            menuItemAdd.setShowAsAction(2);
            menuItemAdd.setActionView(this.searchView);
        }
    }

    public boolean G2() {
        C2103v container = j().getContainer();
        if (!(container instanceof M)) {
            throw new IllegalStateException("ScreenStackFragment added into a non-stack container");
        }
        if (!kotlin.jvm.internal.l.c(((M) container).getRootScreen(), j())) {
            return true;
        }
        androidx.fragment.app.i iVarT = T();
        if (iVarT instanceof U) {
            return ((U) iVarT).G2();
        }
        return false;
    }

    public void I2() {
        L2().M(this);
    }

    public final void J2() {
        if (z0() && t0()) {
            return;
        }
        D0 reactContext = j().getReactContext();
        int iE = J0.e(reactContext);
        EventDispatcher eventDispatcherC = J0.c(reactContext, j().getId());
        if (eventDispatcherC != null) {
            eventDispatcherC.c(new Vb.h(iE, j().getId()));
        }
    }

    @Override // androidx.fragment.app.i
    public void L0(Bundle savedInstanceState) {
        super.L0(savedInstanceState);
    }

    @Override // androidx.fragment.app.i
    public Animation M0(int transit, boolean enter, int nextAnim) {
        return null;
    }

    /* JADX INFO: renamed from: M2, reason: from getter */
    public final C2085c getSearchView() {
        return this.searchView;
    }

    @Override // androidx.fragment.app.i
    public Animator N0(int transit, boolean enter, int nextAnim) {
        p032bc.e eVar = null;
        if (!Ub.j.d(j())) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        final Ub.e eVarX2 = X2(this, false, 1, null);
        if (enter) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, eVarX2.getMaxAlpha());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.N
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    U.P2(eVarX2, valueAnimator);
                }
            });
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new p048cc.a(new Function1() { // from class: com.swmansion.rnscreens.O
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Float.valueOf(U.Q2(this.f30242q, (Number) obj));
                }
            }, new Function1() { // from class: com.swmansion.rnscreens.P
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return U.R2((Number) obj);
                }
            }), Float.valueOf(j().getHeight()), Float.valueOf(0.0f));
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.Q
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    U.S2(this.f30243a, valueAnimator);
                }
            });
            AnimatorSet.Builder builderPlay = eVarX2.j(j(), j().getSheetInitialDetentIndex()) ? animatorSet.play(valueAnimatorOfObject) : null;
            if (builderPlay != null) {
                builderPlay.with(valueAnimatorOfFloat);
            }
        } else {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(eVarX2.getDimmingView().getAlpha(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.S
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    U.T2(eVarX2, valueAnimator);
                }
            });
            p032bc.e eVar2 = this.coordinatorLayout;
            if (eVar2 == null) {
                kotlin.jvm.internal.l.u("coordinatorLayout");
            } else {
                eVar = eVar2;
            }
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, eVar.getBottom() - j().getTop());
            valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.swmansion.rnscreens.T
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    U.U2(this.f30245a, valueAnimator);
                }
            });
            animatorSet.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat3);
        }
        animatorSet.addListener(new Vb.e(this, new Vb.i(j()), enter ? Vb.e.a.ENTER : Vb.e.a.EXIT));
        return animatorSet;
    }

    /* JADX INFO: renamed from: N2, reason: from getter */
    public final Ub.h getSheetDelegate() {
        return this.sheetDelegate;
    }

    @Override // androidx.fragment.app.i
    public void O0(Menu menu, MenuInflater inflater) {
        kotlin.jvm.internal.l.g(menu, "menu");
        kotlin.jvm.internal.l.g(inflater, "inflater");
        f3(menu);
        super.O0(menu, inflater);
    }

    @Override // com.swmansion.rnscreens.A, androidx.fragment.app.i
    public View P0(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        CoordinatorLayout.c scrollingViewBehavior;
        AppBarLayout appBarLayout;
        AppBarLayout appBarLayout2;
        AppBarLayout appBarLayout3;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        Context contextP1 = P1();
        kotlin.jvm.internal.l.f(contextP1, "requireContext(...)");
        this.coordinatorLayout = new p032bc.e(contextP1, this);
        C2101t c2101tJ = j();
        CoordinatorLayout.f fVar = new CoordinatorLayout.f(-1, -1);
        if (Ub.j.d(j())) {
            scrollingViewBehavior = H2();
        } else {
            scrollingViewBehavior = this.isToolbarTranslucent ? null : new AppBarLayout.ScrollingViewBehavior();
        }
        fVar.o(scrollingViewBehavior);
        c2101tJ.setLayoutParams(fVar);
        p032bc.e eVar = this.coordinatorLayout;
        if (eVar == null) {
            kotlin.jvm.internal.l.u("coordinatorLayout");
            eVar = null;
        }
        eVar.addView(Wb.c.b(j()));
        if (Ub.j.d(j())) {
            j().setClipToOutline(true);
            F2(j());
            j().setElevation(j().getSheetElevation());
            Ub.h hVarY2 = Y2();
            BottomSheetBehavior<C2101t> sheetBehavior = j().getSheetBehavior();
            kotlin.jvm.internal.l.d(sheetBehavior);
            Ub.h.e(hVarY2, sheetBehavior, null, 0, 6, null);
            Ub.e eVarW2 = W2(true);
            C2101t c2101tJ2 = j();
            p032bc.e eVar2 = this.coordinatorLayout;
            if (eVar2 == null) {
                kotlin.jvm.internal.l.u("coordinatorLayout");
                eVar2 = null;
            }
            eVarW2.h(c2101tJ2, eVar2);
            C2101t c2101tJ3 = j();
            BottomSheetBehavior<C2101t> sheetBehavior2 = j().getSheetBehavior();
            kotlin.jvm.internal.l.d(sheetBehavior2);
            eVarW2.g(c2101tJ3, sheetBehavior2);
            C2103v container2 = j().getContainer();
            kotlin.jvm.internal.l.d(container2);
            p032bc.e eVar3 = this.coordinatorLayout;
            if (eVar3 == null) {
                kotlin.jvm.internal.l.u("coordinatorLayout");
                eVar3 = null;
            }
            eVar3.measure(View.MeasureSpec.makeMeasureSpec(container2.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(container2.getHeight(), 1073741824));
            p032bc.e eVar4 = this.coordinatorLayout;
            if (eVar4 == null) {
                kotlin.jvm.internal.l.u("coordinatorLayout");
                eVar4 = null;
            }
            eVar4.layout(0, 0, container2.getWidth(), container2.getHeight());
            C1382f0.J0(j(), new a());
        } else {
            Context contextF = F();
            if (contextF != null) {
                appBarLayout = new AppBarLayout(contextF);
                appBarLayout.setBackgroundColor(0);
                appBarLayout.setLayoutParams(new AppBarLayout.e(-1, -2));
            } else {
                appBarLayout = null;
            }
            this.appBarLayout = appBarLayout;
            p032bc.e eVar5 = this.coordinatorLayout;
            if (eVar5 == null) {
                kotlin.jvm.internal.l.u("coordinatorLayout");
                eVar5 = null;
            }
            eVar5.addView(this.appBarLayout);
            if (this.isToolbarShadowHidden && (appBarLayout3 = this.appBarLayout) != null) {
                appBarLayout3.setTargetElevation(0.0f);
            }
            Toolbar toolbar = this.toolbar;
            if (toolbar != null && (appBarLayout2 = this.appBarLayout) != null) {
                appBarLayout2.addView(Wb.c.b(toolbar));
            }
            X1(true);
        }
        p032bc.e eVar6 = this.coordinatorLayout;
        if (eVar6 != null) {
            return eVar6;
        }
        kotlin.jvm.internal.l.u("coordinatorLayout");
        return null;
    }

    public void V2() {
        Toolbar toolbar;
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout != null && (toolbar = this.toolbar) != null && toolbar.getParent() == appBarLayout) {
            appBarLayout.removeView(toolbar);
        }
        this.toolbar = null;
    }

    public final void a3(Function1<? super C2085c, p262qc.E> function1) {
        this.onSearchViewCreate = function1;
    }

    @Override // com.swmansion.rnscreens.A, com.swmansion.rnscreens.B
    public boolean b() {
        return j().o();
    }

    public void b3(Toolbar toolbar) {
        kotlin.jvm.internal.l.g(toolbar, "toolbar");
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout != null) {
            appBarLayout.addView(toolbar);
        }
        AppBarLayout.e eVar = new AppBarLayout.e(-1, -2);
        eVar.g(0);
        toolbar.setLayoutParams(eVar);
        this.toolbar = toolbar;
    }

    public void c3(boolean hidden) {
        if (this.isToolbarShadowHidden != hidden) {
            AppBarLayout appBarLayout = this.appBarLayout;
            if (appBarLayout != null) {
                appBarLayout.setElevation(hidden ? 0.0f : C1950e0.h(4.0f));
            }
            AppBarLayout appBarLayout2 = this.appBarLayout;
            if (appBarLayout2 != null) {
                appBarLayout2.setStateListAnimator(null);
            }
            this.isToolbarShadowHidden = hidden;
        }
    }

    @Override // androidx.fragment.app.i
    public void d1(Menu menu) {
        X headerConfig;
        kotlin.jvm.internal.l.g(menu, "menu");
        if (!j().o() || ((headerConfig = j().getHeaderConfig()) != null && !headerConfig.getIsHeaderHidden())) {
            f3(menu);
        }
        super.d1(menu);
    }

    public void d3(boolean translucent) {
        if (this.isToolbarTranslucent != translucent) {
            ViewGroup.LayoutParams layoutParams = j().getLayoutParams();
            kotlin.jvm.internal.l.e(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            ((CoordinatorLayout.f) layoutParams).o(translucent ? null : new AppBarLayout.ScrollingViewBehavior());
            this.isToolbarTranslucent = translucent;
        }
    }

    @Override // androidx.fragment.app.i
    public void i1() {
        View view = this.lastFocusedChild;
        if (view != null) {
            view.requestFocus();
        }
        super.i1();
    }

    @Override // androidx.fragment.app.i
    public void j1() {
        if (p064dc.a.f31194a.a(F())) {
            this.lastFocusedChild = K2();
        }
        super.j1();
    }

    @Override // androidx.fragment.app.i
    public void k1(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.g(view, "view");
        super.k1(view, savedInstanceState);
    }

    @Override // com.swmansion.rnscreens.A, com.swmansion.rnscreens.B
    public void q() {
        super.q();
        X headerConfig = j().getHeaderConfig();
        if (headerConfig != null) {
            headerConfig.l();
        }
    }

    @Override // com.swmansion.rnscreens.A
    public void v2() {
        super.v2();
        O2();
        j().e();
    }

    public U() {
        throw new IllegalStateException("ScreenStack fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }
}
