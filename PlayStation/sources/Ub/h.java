package Ub;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.H0;
import androidx.core.view.M;
import androidx.p018lifecycle.AbstractC1440j;
import androidx.p018lifecycle.InterfaceC1442l;
import androidx.p018lifecycle.InterfaceC1444n;
import com.facebook.react.uimanager.D0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.AbstractC2095m;
import com.swmansion.rnscreens.C2092j;
import com.swmansion.rnscreens.C2093k;
import com.swmansion.rnscreens.C2094l;
import com.swmansion.rnscreens.C2096n;
import com.swmansion.rnscreens.C2101t;
import com.swmansion.rnscreens.C2103v;
import com.swmansion.rnscreens.C2104w;
import com.swmansion.rnscreens.C2106y;
import com.swmansion.rnscreens.U;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: SheetDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 L2\u00020\u00012\u00020\u0002:\u0003MN)B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\u000fH\u0000¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020'2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00102R$\u00108\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R*\u0010<\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00105\u0012\u0004\b;\u0010\f\u001a\u0004\b:\u00107R\u0018\u0010@\u001a\u00060=R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u00060AR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001c\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006O"}, d2 = {"LUb/h;", "Landroidx/lifecycle/l;", "Landroidx/core/view/M;", "Lcom/swmansion/rnscreens/t;", "screen", "<init>", "(Lcom/swmansion/rnscreens/t;)V", "Landroid/view/View;", "m", "()Landroid/view/View;", "Lqc/E;", "k", "()V", "j", "i", "", "newState", "l", "(I)V", "state", "", "n", "(I)Z", "o", "()Ljava/lang/Integer;", "Landroidx/lifecycle/n;", "source", "Landroidx/lifecycle/j$a;", "event", "p", "(Landroidx/lifecycle/n;Landroidx/lifecycle/j$a;)V", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "Lcom/swmansion/rnscreens/m;", "keyboardState", "selectedDetentIndex", "d", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Lcom/swmansion/rnscreens/m;I)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "v", "Landroidx/core/view/H0;", "insets", "a", "(Landroid/view/View;Landroidx/core/view/H0;)Landroidx/core/view/H0;", "q", "Lcom/swmansion/rnscreens/t;", "f", "()Lcom/swmansion/rnscreens/t;", "u", "Z", "isKeyboardVisible", "Lcom/swmansion/rnscreens/m;", "value", "w", "I", "getLastStableDetentIndex", "()I", "lastStableDetentIndex", "x", "getLastStableState", "getLastStableState$annotations", "lastStableState", "LUb/h$c;", "y", "LUb/h$c;", "sheetStateObserver", "LUb/h$b;", "z", "LUb/h$b;", "keyboardHandlerCallback", "g", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "sheetBehavior", "Lcom/swmansion/rnscreens/U;", "h", "()Lcom/swmansion/rnscreens/U;", "stackFragment", "A", "b", "c", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h implements InterfaceC1442l, M {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final C2101t screen;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean isKeyboardVisible;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private AbstractC2095m keyboardState;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int lastStableDetentIndex;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int lastStableState;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final c sheetStateObserver;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final b keyboardHandlerCallback;

    /* JADX INFO: compiled from: SheetDelegate.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LUb/h$b;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "<init>", "(LUb/h;)V", "Landroid/view/View;", "bottomSheet", "", "newState", "Lqc/E;", "c", "(Landroid/view/View;I)V", "", "slideOffset", "b", "(Landroid/view/View;F)V", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class b extends BottomSheetBehavior.f {
        public b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View bottomSheet, float slideOffset) {
            l.g(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View bottomSheet, int newState) {
            l.g(bottomSheet, "bottomSheet");
            if (newState == 4 && H0.x(bottomSheet.getRootWindowInsets()).q(H0.m.b())) {
                bottomSheet.requestFocus();
                ((InputMethodManager) h.this.getScreen().getReactContext().getSystemService(InputMethodManager.class)).hideSoftInputFromWindow(bottomSheet.getWindowToken(), 0);
            }
        }
    }

    /* JADX INFO: compiled from: SheetDelegate.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LUb/h$c;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "<init>", "(LUb/h;)V", "Landroid/view/View;", "bottomSheet", "", "newState", "Lqc/E;", "c", "(Landroid/view/View;I)V", "", "slideOffset", "b", "(Landroid/view/View;F)V", "react-native-screens_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class c extends BottomSheetBehavior.f {
        public c() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View bottomSheet, float slideOffset) {
            l.g(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View bottomSheet, int newState) {
            l.g(bottomSheet, "bottomSheet");
            h.this.l(newState);
        }
    }

    /* JADX INFO: compiled from: SheetDelegate.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9565a;

        static {
            int[] iArr = new int[AbstractC1440j.a.values().length];
            try {
                iArr[AbstractC1440j.a.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC1440j.a.ON_RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC1440j.a.ON_PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9565a = iArr;
        }
    }

    public h(C2101t screen) {
        l.g(screen, "screen");
        this.screen = screen;
        this.keyboardState = C2094l.f30435a;
        this.lastStableDetentIndex = screen.getSheetInitialDetentIndex();
        this.lastStableState = i.f9566a.c(screen.getSheetInitialDetentIndex(), screen.getSheetDetents().size());
        c cVar = new c();
        this.sheetStateObserver = cVar;
        this.keyboardHandlerCallback = new b();
        boolean z10 = screen.getFragment() instanceof U;
        androidx.fragment.app.i fragment = screen.getFragment();
        l.d(fragment);
        fragment.p().a(this);
        BottomSheetBehavior<C2101t> bottomSheetBehaviorG = g();
        if (bottomSheetBehaviorG == null) {
            throw new IllegalStateException("[RNScreens] Sheet delegate accepts screen with initialized sheet behaviour only.");
        }
        bottomSheetBehaviorG.Y(cVar);
    }

    public static /* synthetic */ BottomSheetBehavior e(h hVar, BottomSheetBehavior bottomSheetBehavior, AbstractC2095m abstractC2095m, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            abstractC2095m = C2094l.f30435a;
        }
        if ((i11 & 4) != 0) {
            i10 = hVar.lastStableDetentIndex;
        }
        return hVar.d(bottomSheetBehavior, abstractC2095m, i10);
    }

    private final BottomSheetBehavior<C2101t> g() {
        return this.screen.getSheetBehavior();
    }

    private final U h() {
        androidx.fragment.app.i fragment = this.screen.getFragment();
        l.e(fragment, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragment");
        return (U) fragment;
    }

    private final void i() {
        C2092j.f30426q.g(this);
    }

    private final void j() {
        C2092j.f30426q.b(this);
    }

    private final void k() {
        C2092j.f30426q.e(m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(int newState) {
        i iVar = i.f9566a;
        boolean zB = iVar.b(newState);
        if (zB) {
            this.lastStableState = newState;
            this.lastStableDetentIndex = iVar.a(newState, this.screen.getSheetDetents().size());
        }
        this.screen.t(this.lastStableDetentIndex, zB);
        if (n(newState)) {
            h().J2();
        }
    }

    private final View m() {
        Activity currentActivity = this.screen.getReactContext().getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("[RNScreens] Attempt to access activity on detached context");
        }
        View decorView = currentActivity.getWindow().getDecorView();
        l.f(decorView, "getDecorView(...)");
        return decorView;
    }

    private final boolean n(int state) {
        return state == 5;
    }

    private final Integer o() {
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        DisplayMetrics displayMetrics;
        C2103v container = this.screen.getContainer();
        if (container != null) {
            return Integer.valueOf(container.getHeight());
        }
        D0 reactContext = this.screen.getReactContext();
        Resources resources = reactContext.getResources();
        if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return Integer.valueOf(displayMetrics.heightPixels);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Object systemService = reactContext.getSystemService("window");
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            if (windowManager != null && (currentWindowMetrics = windowManager.getCurrentWindowMetrics()) != null && (bounds = currentWindowMetrics.getBounds()) != null) {
                return Integer.valueOf(bounds.height());
            }
        }
        return null;
    }

    @Override // androidx.core.view.M
    public H0 a(View v10, H0 insets) {
        l.g(v10, "v");
        l.g(insets, "insets");
        boolean zQ = insets.q(H0.m.b());
        androidx.core.graphics.d dVarF = insets.f(H0.m.b());
        l.f(dVarF, "getInsets(...)");
        if (zQ) {
            this.isKeyboardVisible = true;
            this.keyboardState = new C2096n(dVarF.f16214d);
            BottomSheetBehavior<C2101t> bottomSheetBehaviorG = g();
            if (bottomSheetBehaviorG != null) {
                e(this, bottomSheetBehaviorG, this.keyboardState, 0, 4, null);
            }
            androidx.core.graphics.d dVarF2 = insets.f(H0.m.e());
            l.f(dVarF2, "getInsets(...)");
            H0 h0A = new H0.b(insets).b(H0.m.e(), androidx.core.graphics.d.c(dVarF2.f16211a, dVarF2.f16212b, dVarF2.f16213c, 0)).a();
            l.f(h0A, "build(...)");
            return h0A;
        }
        BottomSheetBehavior<C2101t> bottomSheetBehaviorG2 = g();
        if (bottomSheetBehaviorG2 != null) {
            if (this.isKeyboardVisible) {
                e(this, bottomSheetBehaviorG2, C2093k.f30433a, 0, 4, null);
            } else {
                AbstractC2095m abstractC2095m = this.keyboardState;
                C2094l c2094l = C2094l.f30435a;
                if (!l.c(abstractC2095m, c2094l)) {
                    e(this, bottomSheetBehaviorG2, c2094l, 0, 4, null);
                }
            }
        }
        this.keyboardState = C2094l.f30435a;
        this.isKeyboardVisible = false;
        androidx.core.graphics.d dVarF3 = insets.f(H0.m.e());
        l.f(dVarF3, "getInsets(...)");
        H0 h0A2 = new H0.b(insets).b(H0.m.e(), androidx.core.graphics.d.c(dVarF3.f16211a, dVarF3.f16212b, dVarF3.f16213c, 0)).a();
        l.f(h0A2, "build(...)");
        return h0A2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x014c  */
    public final BottomSheetBehavior<C2101t> d(BottomSheetBehavior<C2101t> behavior, AbstractC2095m keyboardState, int selectedDetentIndex) {
        Integer numValueOf;
        l.g(behavior, "behavior");
        l.g(keyboardState, "keyboardState");
        Integer numO = o();
        if (numO == null) {
            throw new IllegalStateException("[RNScreens] Failed to find window height during bottom sheet behaviour configuration");
        }
        behavior.K0(true);
        behavior.F0(true);
        behavior.Y(this.sheetStateObserver);
        C2106y footer = this.screen.getFooter();
        if (footer != null) {
            footer.x(behavior);
        }
        if (keyboardState instanceof C2094l) {
            int size = this.screen.getSheetDetents().size();
            if (size != 1) {
                if (size == 2) {
                    return a.e(behavior, Integer.valueOf(i.f9566a.c(selectedDetentIndex, this.screen.getSheetDetents().size())), Integer.valueOf((int) (this.screen.getSheetDetents().get(0).doubleValue() * ((double) numO.intValue()))), Integer.valueOf((int) (this.screen.getSheetDetents().get(1).doubleValue() * ((double) numO.intValue()))));
                }
                if (size == 3) {
                    return a.c(behavior, Integer.valueOf(i.f9566a.c(selectedDetentIndex, this.screen.getSheetDetents().size())), Integer.valueOf((int) (this.screen.getSheetDetents().get(0).doubleValue() * ((double) numO.intValue()))), Float.valueOf((float) (this.screen.getSheetDetents().get(1).doubleValue() / this.screen.getSheetDetents().get(2).doubleValue())), Integer.valueOf((int) ((((double) 1) - this.screen.getSheetDetents().get(2).doubleValue()) * ((double) numO.intValue()))));
                }
                throw new IllegalStateException("[RNScreens] Invalid detent count " + this.screen.getSheetDetents().size() + ". Expected at most 3.");
            }
            if (j.b(this.screen)) {
                C2104w contentWrapper = this.screen.getContentWrapper();
                if (contentWrapper != null) {
                    numValueOf = Integer.valueOf(contentWrapper.getHeight());
                    if (!j.a(contentWrapper)) {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = Integer.valueOf((int) (((Number) C3181o.g0(this.screen.getSheetDetents())).doubleValue() * ((double) numO.intValue())));
            }
            a.b(behavior, numValueOf, false, 2, null);
        } else {
            if (!(keyboardState instanceof C2096n)) {
                if (!(keyboardState instanceof C2093k)) {
                    throw new p262qc.l();
                }
                behavior.A0(this.keyboardHandlerCallback);
                int size2 = this.screen.getSheetDetents().size();
                if (size2 == 1) {
                    return a.a(behavior, Integer.valueOf((int) (((Number) C3181o.g0(this.screen.getSheetDetents())).doubleValue() * ((double) numO.intValue()))), false);
                }
                if (size2 == 2) {
                    return a.f(behavior, null, Integer.valueOf((int) (this.screen.getSheetDetents().get(0).doubleValue() * ((double) numO.intValue()))), Integer.valueOf((int) (this.screen.getSheetDetents().get(1).doubleValue() * ((double) numO.intValue()))), 1, null);
                }
                if (size2 == 3) {
                    return a.d(behavior, null, Integer.valueOf((int) (this.screen.getSheetDetents().get(0).doubleValue() * ((double) numO.intValue()))), Float.valueOf((float) (this.screen.getSheetDetents().get(1).doubleValue() / this.screen.getSheetDetents().get(2).doubleValue())), Integer.valueOf((int) ((((double) 1) - this.screen.getSheetDetents().get(2).doubleValue()) * ((double) numO.intValue()))), 1, null);
                }
                throw new IllegalStateException("[RNScreens] Invalid detent count " + this.screen.getSheetDetents().size() + ". Expected at most 3.");
            }
            int size3 = this.screen.getSheetDetents().size();
            if (size3 == 1) {
                behavior.Y(this.keyboardHandlerCallback);
            } else if (size3 == 2) {
                a.f(behavior, 3, null, null, 6, null);
                behavior.Y(this.keyboardHandlerCallback);
            } else {
                if (size3 != 3) {
                    throw new IllegalStateException("[RNScreens] Invalid detent count " + this.screen.getSheetDetents().size() + ". Expected at most 3.");
                }
                a.d(behavior, 3, null, null, null, 14, null);
                behavior.Y(this.keyboardHandlerCallback);
            }
        }
        return behavior;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final C2101t getScreen() {
        return this.screen;
    }

    @Override // androidx.p018lifecycle.InterfaceC1442l
    public void p(InterfaceC1444n source, AbstractC1440j.a event) {
        l.g(source, "source");
        l.g(event, "event");
        int i10 = d.f9565a[event.ordinal()];
        if (i10 == 1) {
            k();
        } else if (i10 == 2) {
            j();
        } else {
            if (i10 != 3) {
                return;
            }
            i();
        }
    }
}
