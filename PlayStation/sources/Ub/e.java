package Ub;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.D0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.C2101t;
import com.swmansion.rnscreens.U;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: DimmingViewManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010&\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010,\u001a\u00020'8\u0000X\u0080D¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010-¨\u0006/"}, d2 = {"LUb/e;", "", "Lcom/facebook/react/uimanager/D0;", "reactContext", "Lcom/swmansion/rnscreens/t;", "screen", "<init>", "(Lcom/facebook/react/uimanager/D0;Lcom/swmansion/rnscreens/t;)V", "LUb/b;", "b", "(Lcom/swmansion/rnscreens/t;)LUb/b;", "", "forceCreation", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "i", "(Lcom/swmansion/rnscreens/t;Z)Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "Landroid/view/ViewGroup;", "root", "Lqc/E;", "h", "(Lcom/swmansion/rnscreens/t;Landroid/view/ViewGroup;)V", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "g", "(Lcom/swmansion/rnscreens/t;Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "", "index", "j", "(Lcom/swmansion/rnscreens/t;I)Z", "f", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "a", "Lcom/facebook/react/uimanager/D0;", "getReactContext", "()Lcom/facebook/react/uimanager/D0;", "LUb/b;", "d", "()LUb/b;", "dimmingView", "", "c", "F", "e", "()F", "maxAlpha", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "dimmingViewCallback", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final D0 reactContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b dimmingView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float maxAlpha;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private BottomSheetBehavior.f dimmingViewCallback;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DimmingViewManager.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001dR\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001dR\u001c\u0010)\u001a\n &*\u0004\u0018\u00010%0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"LUb/e$a;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "Lcom/swmansion/rnscreens/t;", "screen", "Landroid/view/View;", "viewToAnimate", "", "maxAlpha", "<init>", "(Lcom/swmansion/rnscreens/t;Landroid/view/View;F)V", "", "index", "f", "(I)F", "bottomSheet", "newState", "Lqc/E;", "c", "(Landroid/view/View;I)V", "slideOffset", "b", "(Landroid/view/View;F)V", "a", "Lcom/swmansion/rnscreens/t;", "getScreen", "()Lcom/swmansion/rnscreens/t;", "Landroid/view/View;", "getViewToAnimate", "()Landroid/view/View;", "F", "getMaxAlpha", "()F", "d", "largestUndimmedOffset", "e", "firstDimmedOffset", "intervalLength", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "g", "Landroid/animation/ValueAnimator;", "animator", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class a extends BottomSheetBehavior.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final C2101t screen;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final View viewToAnimate;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final float maxAlpha;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private float largestUndimmedOffset;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private float firstDimmedOffset;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private float intervalLength;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final ValueAnimator animator;

        public a(C2101t screen, View viewToAnimate, float f10) {
            l.g(screen, "screen");
            l.g(viewToAnimate, "viewToAnimate");
            this.screen = screen;
            this.viewToAnimate = viewToAnimate;
            this.maxAlpha = f10;
            this.largestUndimmedOffset = f(screen.getSheetLargestUndimmedDetentIndex());
            float f11 = f(Lc.g.k(screen.getSheetLargestUndimmedDetentIndex() + 1, 0, screen.getSheetDetents().size() - 1));
            this.firstDimmedOffset = f11;
            this.intervalLength = f11 - this.largestUndimmedOffset;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f10);
            valueAnimatorOfFloat.setDuration(1L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Ub.d
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    e.a.e(this.f9541a, valueAnimator);
                }
            });
            this.animator = valueAnimatorOfFloat;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(a aVar, ValueAnimator it) {
            l.g(it, "it");
            View view = aVar.viewToAnimate;
            Object animatedValue = it.getAnimatedValue();
            l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }

        private final float f(int index) {
            int size = this.screen.getSheetDetents().size();
            if (size != 1) {
                if (size != 2) {
                    if (size == 3 && index != -1) {
                        if (index != 0) {
                            if (index == 1) {
                                BottomSheetBehavior<C2101t> sheetBehavior = this.screen.getSheetBehavior();
                                l.d(sheetBehavior);
                                return sheetBehavior.o0();
                            }
                            if (index == 2) {
                                return 1.0f;
                            }
                        }
                        return 0.0f;
                    }
                } else if (index != -1) {
                    if (index != 0) {
                        if (index == 1) {
                            return 1.0f;
                        }
                    }
                    return 0.0f;
                }
            } else if (index != -1 && index == 0) {
                return 1.0f;
            }
            return -1.0f;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View bottomSheet, float slideOffset) {
            l.g(bottomSheet, "bottomSheet");
            float f10 = this.largestUndimmedOffset;
            if (f10 >= slideOffset || slideOffset >= this.firstDimmedOffset) {
                return;
            }
            this.animator.setCurrentFraction((slideOffset - f10) / this.intervalLength);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View bottomSheet, int newState) {
            l.g(bottomSheet, "bottomSheet");
            if (newState == 1 || newState == 2) {
                this.largestUndimmedOffset = f(this.screen.getSheetLargestUndimmedDetentIndex());
                float f10 = f(Lc.g.k(this.screen.getSheetLargestUndimmedDetentIndex() + 1, 0, this.screen.getSheetDetents().size() - 1));
                this.firstDimmedOffset = f10;
                this.intervalLength = f10 - this.largestUndimmedOffset;
            }
        }
    }

    public e(D0 reactContext, C2101t screen) {
        l.g(reactContext, "reactContext");
        l.g(screen, "screen");
        this.reactContext = reactContext;
        this.dimmingView = b(screen);
        this.maxAlpha = 0.3f;
    }

    private final b b(final C2101t screen) {
        b bVar = new b(this.reactContext, this.maxAlpha);
        bVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        bVar.setOnClickListener(new View.OnClickListener() { // from class: Ub.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.c(screen, view);
            }
        });
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(C2101t c2101t, View view) {
        if (c2101t.getSheetClosesOnTouchOutside()) {
            androidx.fragment.app.i fragment = c2101t.getFragment();
            l.e(fragment, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragment");
            ((U) fragment).J2();
        }
    }

    private final BottomSheetBehavior.f i(C2101t screen, boolean forceCreation) {
        if (this.dimmingViewCallback == null || forceCreation) {
            this.dimmingViewCallback = new a(screen, this.dimmingView, this.maxAlpha);
        }
        BottomSheetBehavior.f fVar = this.dimmingViewCallback;
        l.d(fVar);
        return fVar;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final b getDimmingView() {
        return this.dimmingView;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getMaxAlpha() {
        return this.maxAlpha;
    }

    public final void f(BottomSheetBehavior<C2101t> behavior) {
        BottomSheetBehavior.f fVar = this.dimmingViewCallback;
        if (fVar == null || behavior == null) {
            return;
        }
        behavior.A0(fVar);
    }

    public final void g(C2101t screen, BottomSheetBehavior<C2101t> behavior) {
        l.g(screen, "screen");
        l.g(behavior, "behavior");
        behavior.Y(i(screen, true));
    }

    public final void h(C2101t screen, ViewGroup root) {
        l.g(screen, "screen");
        l.g(root, "root");
        root.addView(this.dimmingView, 0);
        if (j(screen, screen.getSheetInitialDetentIndex())) {
            this.dimmingView.setAlpha(this.maxAlpha);
        } else {
            this.dimmingView.setAlpha(0.0f);
        }
    }

    public final boolean j(C2101t screen, int index) {
        l.g(screen, "screen");
        return index > screen.getSheetLargestUndimmedDetentIndex();
    }
}
