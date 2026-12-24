package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: androidx.core.view.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ViewCompat.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class C1382f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakHashMap<View, C1402p0> f16395a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f16396b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f16397c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f16398d = {p265r0.e.f45482b, p265r0.e.f45484c, p265r0.e.f45497n, p265r0.e.f45508y, p265r0.e.f45455B, p265r0.e.f45456C, p265r0.e.f45457D, p265r0.e.f45458E, p265r0.e.f45459F, p265r0.e.f45460G, p265r0.e.f45486d, p265r0.e.f45488e, p265r0.e.f45489f, p265r0.e.f45490g, p265r0.e.f45491h, p265r0.e.f45492i, p265r0.e.f45493j, p265r0.e.f45494k, p265r0.e.f45495l, p265r0.e.f45496m, p265r0.e.f45498o, p265r0.e.f45499p, p265r0.e.f45500q, p265r0.e.f45501r, p265r0.e.f45502s, p265r0.e.f45503t, p265r0.e.f45504u, p265r0.e.f45505v, p265r0.e.f45506w, p265r0.e.f45507x, p265r0.e.f45509z, p265r0.e.f45454A};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final O f16399e = new O() { // from class: androidx.core.view.e0
        @Override // androidx.core.view.O
        public final C1377d a(C1377d c1377d) {
            return C1382f0.V(c1377d);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e f16400f = new e();

    /* JADX INFO: renamed from: androidx.core.view.f0$a */
    /* JADX INFO: compiled from: ViewCompat.java */
    class a extends f<Boolean> {
        a(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C1382f0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.d(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C1382f0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.j(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C1382f0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$b */
    /* JADX INFO: compiled from: ViewCompat.java */
    class b extends f<CharSequence> {
        b(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C1382f0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return l.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C1382f0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            l.h(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C1382f0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$c */
    /* JADX INFO: compiled from: ViewCompat.java */
    class c extends f<CharSequence> {
        c(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C1382f0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return n.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C1382f0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            n.f(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C1382f0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$d */
    /* JADX INFO: compiled from: ViewCompat.java */
    class d extends f<Boolean> {
        d(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C1382f0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C1382f0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.g(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.C1382f0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$f */
    /* JADX INFO: compiled from: ViewCompat.java */
    static abstract class f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f16402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<T> f16403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f16404c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f16405d;

        f(int i10, Class<T> cls, int i11) {
            this(i10, cls, 0, i11);
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f16404c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract T c(View view);

        abstract void d(View view, T t10);

        T e(View view) {
            if (b()) {
                return c(view);
            }
            T t10 = (T) view.getTag(this.f16402a);
            if (this.f16403b.isInstance(t10)) {
                return t10;
            }
            return null;
        }

        void f(View view, T t10) {
            if (b()) {
                d(view, t10);
            } else if (g(e(view), t10)) {
                C1382f0.j(view);
                view.setTag(this.f16402a, t10);
                C1382f0.W(view, this.f16405d);
            }
        }

        abstract boolean g(T t10, T t11);

        f(int i10, Class<T> cls, int i11, int i12) {
            this.f16402a = i10;
            this.f16403b = cls;
            this.f16405d = i11;
            this.f16404c = i12;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$g */
    /* JADX INFO: compiled from: ViewCompat.java */
    static class g {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$h */
    /* JADX INFO: compiled from: ViewCompat.java */
    private static class h {

        /* JADX INFO: renamed from: androidx.core.view.f0$h$a */
        /* JADX INFO: compiled from: ViewCompat.java */
        class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            H0 f16406a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f16407b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ M f16408c;

            a(View view, M m10) {
                this.f16407b = view;
                this.f16408c = m10;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                H0 h0Y = H0.y(windowInsets, view);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 30) {
                    h.a(windowInsets, this.f16407b);
                    if (h0Y.equals(this.f16406a)) {
                        return this.f16408c.a(view, h0Y).w();
                    }
                }
                this.f16406a = h0Y;
                H0 h0A = this.f16408c.a(view, h0Y);
                if (i10 >= 30) {
                    return h0A.w();
                }
                C1382f0.k0(view);
                return h0A.w();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(p265r0.e.f45479Z);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static H0 b(View view, H0 h10, Rect rect) {
            WindowInsets windowInsetsW = h10.w();
            if (windowInsetsW != null) {
                return H0.y(view.computeSystemWindowInsets(windowInsetsW, rect), view);
            }
            rect.setEmpty();
            return h10;
        }

        static boolean c(View view, float f10, float f11, boolean z10) {
            return view.dispatchNestedFling(f10, f11, z10);
        }

        static boolean d(View view, float f10, float f11) {
            return view.dispatchNestedPreFling(f10, f11);
        }

        static boolean e(View view, int i10, int i11, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i10, i11, iArr, iArr2);
        }

        static boolean f(View view, int i10, int i11, int i12, int i13, int[] iArr) {
            return view.dispatchNestedScroll(i10, i11, i12, i13, iArr);
        }

        static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        static float i(View view) {
            return view.getElevation();
        }

        public static H0 j(View view) {
            return H0.a.a(view);
        }

        static String k(View view) {
            return view.getTransitionName();
        }

        static float l(View view) {
            return view.getTranslationZ();
        }

        static float m(View view) {
            return view.getZ();
        }

        static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void s(View view, float f10) {
            view.setElevation(f10);
        }

        static void t(View view, boolean z10) {
            view.setNestedScrollingEnabled(z10);
        }

        static void u(View view, M m10) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(p265r0.e.f45472S, m10);
            }
            if (m10 == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(p265r0.e.f45479Z));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, m10));
            }
        }

        static void v(View view, String str) {
            view.setTransitionName(str);
        }

        static void w(View view, float f10) {
            view.setTranslationZ(f10);
        }

        static void x(View view, float f10) {
            view.setZ(f10);
        }

        static boolean y(View view, int i10) {
            return view.startNestedScroll(i10);
        }

        static void z(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$i */
    /* JADX INFO: compiled from: ViewCompat.java */
    private static class i {
        public static H0 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            H0 h0X = H0.x(rootWindowInsets);
            h0X.u(h0X);
            h0X.d(view.getRootView());
            return h0X;
        }

        static int b(View view) {
            return view.getScrollIndicators();
        }

        static void c(View view, int i10) {
            view.setScrollIndicators(i10);
        }

        static void d(View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$j */
    /* JADX INFO: compiled from: ViewCompat.java */
    static class j {
        static void a(View view) {
            view.cancelDragAndDrop();
        }

        static void b(View view) {
            view.dispatchFinishTemporaryDetach();
        }

        static void c(View view) {
            view.dispatchStartTemporaryDetach();
        }

        static void d(View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }

        static boolean e(View view, ClipData clipData, View.DragShadowBuilder dragShadowBuilder, Object obj, int i10) {
            return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i10);
        }

        static void f(View view, View.DragShadowBuilder dragShadowBuilder) {
            view.updateDragShadow(dragShadowBuilder);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$k */
    /* JADX INFO: compiled from: ViewCompat.java */
    static class k {
        static void a(View view, Collection<View> collection, int i10) {
            view.addKeyboardNavigationClusters(collection, i10);
        }

        public static AutofillId b(View view) {
            return view.getAutofillId();
        }

        static int c(View view) {
            return view.getImportantForAutofill();
        }

        static int d(View view) {
            return view.getNextClusterForwardId();
        }

        static boolean e(View view) {
            return view.hasExplicitFocusable();
        }

        static boolean f(View view) {
            return view.isFocusedByDefault();
        }

        static boolean g(View view) {
            return view.isImportantForAutofill();
        }

        static boolean h(View view) {
            return view.isKeyboardNavigationCluster();
        }

        static View i(View view, View view2, int i10) {
            return view.keyboardNavigationClusterSearch(view2, i10);
        }

        static boolean j(View view) {
            return view.restoreDefaultFocus();
        }

        static void k(View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        static void l(View view, boolean z10) {
            view.setFocusedByDefault(z10);
        }

        static void m(View view, int i10) {
            view.setImportantForAutofill(i10);
        }

        static void n(View view, boolean z10) {
            view.setKeyboardNavigationCluster(z10);
        }

        static void o(View view, int i10) {
            view.setNextClusterForwardId(i10);
        }

        static void p(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$l */
    /* JADX INFO: compiled from: ViewCompat.java */
    static class l {
        static void a(View view, final q qVar) {
            p145j0.k kVar = (p145j0.k) view.getTag(p265r0.e.f45478Y);
            if (kVar == null) {
                kVar = new p145j0.k();
                view.setTag(p265r0.e.f45478Y, kVar);
            }
            Objects.requireNonNull(qVar);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: androidx.core.view.g0
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return qVar.onUnhandledKeyEvent(view2, keyEvent);
                }
            };
            kVar.put(qVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        static void e(View view, q qVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            p145j0.k kVar = (p145j0.k) view.getTag(p265r0.e.f45478Y);
            if (kVar == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) kVar.get(qVar)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        static <T> T f(View view, int i10) {
            return (T) view.requireViewById(i10);
        }

        static void g(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        public static void i(View view, p370y0.a aVar) {
            view.setAutofillId(null);
        }

        static void j(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$m */
    /* JADX INFO: compiled from: ViewCompat.java */
    private static class m {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static ContentCaptureSession b(View view) {
            return view.getContentCaptureSession();
        }

        static List<Rect> c(View view) {
            return view.getSystemGestureExclusionRects();
        }

        static void d(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }

        static void e(View view, p385z0.a aVar) {
            view.setContentCaptureSession(null);
        }

        static void f(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$n */
    /* JADX INFO: compiled from: ViewCompat.java */
    private static class n {
        static int a(View view) {
            return view.getImportantForContentCapture();
        }

        static CharSequence b(View view) {
            return view.getStateDescription();
        }

        public static i1 c(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return i1.g(windowInsetsController);
            }
            return null;
        }

        static boolean d(View view) {
            return view.isImportantForContentCapture();
        }

        static void e(View view, int i10) {
            view.setImportantForContentCapture(i10);
        }

        static void f(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$o */
    /* JADX INFO: compiled from: ViewCompat.java */
    private static final class o {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static C1377d b(View view, C1377d c1377d) {
            ContentInfo contentInfoK = c1377d.k();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoK);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoK ? c1377d : C1377d.l(contentInfoPerformReceiveContent);
        }

        public static void c(View view, String[] strArr, N n10) {
            if (n10 == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new p(n10));
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$p */
    /* JADX INFO: compiled from: ViewCompat.java */
    private static final class p implements OnReceiveContentListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final N f16409a;

        p(N n10) {
            this.f16409a = n10;
        }

        public ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
            C1377d c1377dL = C1377d.l(contentInfo);
            C1377d c1377dA = this.f16409a.a(view, c1377dL);
            if (c1377dA == null) {
                return null;
            }
            return c1377dA == c1377dL ? contentInfo : c1377dA.k();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$q */
    /* JADX INFO: compiled from: ViewCompat.java */
    public interface q {
        boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$r */
    /* JADX INFO: compiled from: ViewCompat.java */
    static class r {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ArrayList<WeakReference<View>> f16410d = new ArrayList<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakHashMap<View, Boolean> f16411a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray<WeakReference<View>> f16412b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WeakReference<KeyEvent> f16413c = null;

        r() {
        }

        static r a(View view) {
            r rVar = (r) view.getTag(p265r0.e.f45477X);
            if (rVar != null) {
                return rVar;
            }
            r rVar2 = new r();
            view.setTag(p265r0.e.f45477X, rVar2);
            return rVar2;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f16411a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewC = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewC != null) {
                            return viewC;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray<WeakReference<View>> d() {
            if (this.f16412b == null) {
                this.f16412b = new SparseArray<>();
            }
            return this.f16412b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(p265r0.e.f45478Y);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((q) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        private void g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f16411a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f16410d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f16411a == null) {
                        this.f16411a = new WeakHashMap<>();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList<WeakReference<View>> arrayList2 = f16410d;
                        View view = arrayList2.get(size).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f16411a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f16411a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View viewC = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewC != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference<>(viewC));
                }
            }
            return viewC != null;
        }

        boolean f(KeyEvent keyEvent) {
            WeakReference<View> weakReferenceValueAt;
            int iIndexOfKey;
            WeakReference<KeyEvent> weakReference = this.f16413c;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.f16413c = new WeakReference<>(keyEvent);
            SparseArray<WeakReference<View>> sparseArrayD = d();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayD.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReferenceValueAt = null;
            } else {
                weakReferenceValueAt = sparseArrayD.valueAt(iIndexOfKey);
                sparseArrayD.removeAt(iIndexOfKey);
            }
            if (weakReferenceValueAt == null) {
                weakReferenceValueAt = sparseArrayD.get(keyEvent.getKeyCode());
            }
            if (weakReferenceValueAt == null) {
                return false;
            }
            View view = weakReferenceValueAt.get();
            if (view != null && view.isAttachedToWindow()) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    @Deprecated
    public static int A(View view) {
        return view.getMinimumHeight();
    }

    public static void A0(View view, boolean z10) {
        h.t(view, z10);
    }

    @Deprecated
    public static int B(View view) {
        return view.getMinimumWidth();
    }

    public static void B0(View view, M m10) {
        h.u(view, m10);
    }

    public static String[] C(View view) {
        return Build.VERSION.SDK_INT >= 31 ? o.a(view) : (String[]) view.getTag(p265r0.e.f45474U);
    }

    public static void C0(View view, String[] strArr, N n10) {
        if (Build.VERSION.SDK_INT >= 31) {
            o.c(view, strArr, n10);
            return;
        }
        if (strArr == null || strArr.length == 0) {
            strArr = null;
        }
        boolean z10 = false;
        if (n10 != null) {
            p340w0.f.b(strArr != null, "When the listener is set, MIME types must also be set");
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (str.startsWith("*")) {
                    z10 = true;
                    break;
                }
            }
            p340w0.f.b(!z10, "A MIME type set here must not start with *: " + Arrays.toString(strArr));
        }
        view.setTag(p265r0.e.f45474U, strArr);
        view.setTag(p265r0.e.f45473T, n10);
    }

    @Deprecated
    public static int D(View view) {
        return view.getPaddingEnd();
    }

    @Deprecated
    public static void D0(View view, int i10, int i11, int i12, int i13) {
        view.setPaddingRelative(i10, i11, i12, i13);
    }

    @Deprecated
    public static int E(View view) {
        return view.getPaddingStart();
    }

    public static void E0(View view, Q q10) {
        j.d(view, (PointerIcon) (q10 != null ? q10.a() : null));
    }

    @Deprecated
    public static ViewParent F(View view) {
        return view.getParentForAccessibility();
    }

    public static void F0(View view, boolean z10) {
        m0().f(view, Boolean.valueOf(z10));
    }

    public static H0 G(View view) {
        return i.a(view);
    }

    public static void G0(View view, int i10, int i11) {
        i.d(view, i10, i11);
    }

    public static CharSequence H(View view) {
        return K0().e(view);
    }

    public static void H0(View view, CharSequence charSequence) {
        K0().f(view, charSequence);
    }

    public static String I(View view) {
        return h.k(view);
    }

    public static void I0(View view, String str) {
        h.v(view, str);
    }

    @Deprecated
    public static i1 J(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return n.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return C1409t0.a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void J0(View view, C1411u0.b bVar) {
        C1411u0.d(view, bVar);
    }

    @Deprecated
    public static int K(View view) {
        return view.getWindowSystemUiVisibility();
    }

    private static f<CharSequence> K0() {
        return new c(p265r0.e.f45476W, CharSequence.class, 64, 30);
    }

    public static float L(View view) {
        return h.m(view);
    }

    public static void L0(View view) {
        h.z(view);
    }

    public static boolean M(View view) {
        return m(view) != null;
    }

    @Deprecated
    public static boolean N(View view) {
        return view.hasOnClickListeners();
    }

    @Deprecated
    public static boolean O(View view) {
        return view.hasTransientState();
    }

    public static boolean P(View view) {
        Boolean boolE = b().e(view);
        return boolE != null && boolE.booleanValue();
    }

    @Deprecated
    public static boolean Q(View view) {
        return view.isAttachedToWindow();
    }

    @Deprecated
    public static boolean R(View view) {
        return view.isLaidOut();
    }

    public static boolean S(View view) {
        return h.p(view);
    }

    @Deprecated
    public static boolean T(View view) {
        return view.isPaddingRelative();
    }

    public static boolean U(View view) {
        Boolean boolE = m0().e(view);
        return boolE != null && boolE.booleanValue();
    }

    static void W(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = o(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i10);
                if (z10) {
                    accessibilityEventObtain.getText().add(o(view));
                    x0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i10 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i10);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(o(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i10);
                } catch (AbstractMethodError e10) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e10);
                }
            }
        }
    }

    public static void X(View view, int i10) {
        view.offsetLeftAndRight(i10);
    }

    public static void Y(View view, int i10) {
        view.offsetTopAndBottom(i10);
    }

    public static H0 Z(View view, H0 h10) {
        WindowInsets windowInsetsW = h10.w();
        if (windowInsetsW != null) {
            WindowInsets windowInsetsB = g.b(view, windowInsetsW);
            if (!windowInsetsB.equals(windowInsetsW)) {
                return H0.y(windowInsetsB, view);
            }
        }
        return h10;
    }

    @Deprecated
    public static void a0(View view, p355x0.v vVar) {
        view.onInitializeAccessibilityNodeInfo(vVar.Q0());
    }

    private static f<Boolean> b() {
        return new d(p265r0.e.f45470Q, Boolean.class, 28);
    }

    private static f<CharSequence> b0() {
        return new b(p265r0.e.f45471R, CharSequence.class, 8, 28);
    }

    public static int c(View view, CharSequence charSequence, p355x0.y yVar) {
        int iQ = q(view, charSequence);
        if (iQ != -1) {
            d(view, new x0.v.a(iQ, charSequence, yVar));
        }
        return iQ;
    }

    @Deprecated
    public static boolean c0(View view, int i10, Bundle bundle) {
        return view.performAccessibilityAction(i10, bundle);
    }

    private static void d(View view, x0.v.a aVar) {
        j(view);
        i0(aVar.b(), view);
        p(view).add(aVar);
        W(view, 0);
    }

    public static C1377d d0(View view, C1377d c1377d) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c1377d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return o.b(view, c1377d);
        }
        N n10 = (N) view.getTag(p265r0.e.f45473T);
        if (n10 == null) {
            return v(view).a(c1377d);
        }
        C1377d c1377dA = n10.a(view, c1377d);
        if (c1377dA == null) {
            return null;
        }
        return v(view).a(c1377dA);
    }

    @Deprecated
    public static C1402p0 e(View view) {
        if (f16395a == null) {
            f16395a = new WeakHashMap<>();
        }
        C1402p0 c1402p0 = f16395a.get(view);
        if (c1402p0 != null) {
            return c1402p0;
        }
        C1402p0 c1402p1 = new C1402p0(view);
        f16395a.put(view, c1402p1);
        return c1402p1;
    }

    @Deprecated
    public static void e0(View view) {
        view.postInvalidateOnAnimation();
    }

    public static H0 f(View view, H0 h10, Rect rect) {
        return h.b(view, h10, rect);
    }

    @Deprecated
    public static void f0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static H0 g(View view, H0 h10) {
        WindowInsets windowInsetsW = h10.w();
        if (windowInsetsW != null) {
            WindowInsets windowInsetsA = g.a(view, windowInsetsW);
            if (!windowInsetsA.equals(windowInsetsW)) {
                return H0.y(windowInsetsA, view);
            }
        }
        return h10;
    }

    @SuppressLint({"LambdaLast"})
    @Deprecated
    public static void g0(View view, Runnable runnable, long j10) {
        view.postOnAnimationDelayed(runnable, j10);
    }

    static boolean h(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return r.a(view).b(view, keyEvent);
    }

    public static void h0(View view, int i10) {
        i0(i10, view);
        W(view, 0);
    }

    static boolean i(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return r.a(view).f(keyEvent);
    }

    private static void i0(int i10, View view) {
        List<x0.v.a> listP = p(view);
        for (int i11 = 0; i11 < listP.size(); i11++) {
            if (listP.get(i11).b() == i10) {
                listP.remove(i11);
                return;
            }
        }
    }

    static void j(View view) {
        C1371a c1371aL = l(view);
        if (c1371aL == null) {
            c1371aL = new C1371a();
        }
        n0(view, c1371aL);
    }

    public static void j0(View view, x0.v.a aVar, CharSequence charSequence, p355x0.y yVar) {
        if (yVar == null && charSequence == null) {
            h0(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, yVar));
        }
    }

    @Deprecated
    public static int k() {
        return View.generateViewId();
    }

    public static void k0(View view) {
        g.c(view);
    }

    public static C1371a l(View view) {
        View.AccessibilityDelegate accessibilityDelegateM = m(view);
        if (accessibilityDelegateM == null) {
            return null;
        }
        return accessibilityDelegateM instanceof C1371a.C0208a ? ((C1371a.C0208a) accessibilityDelegateM).f16367a : new C1371a(accessibilityDelegateM);
    }

    public static void l0(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            m.d(view, context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    private static View.AccessibilityDelegate m(View view) {
        return Build.VERSION.SDK_INT >= 29 ? m.a(view) : n(view);
    }

    private static f<Boolean> m0() {
        return new a(p265r0.e.f45475V, Boolean.class, 28);
    }

    private static View.AccessibilityDelegate n(View view) {
        if (f16397c) {
            return null;
        }
        if (f16396b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f16396b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f16397c = true;
                return null;
            }
        }
        try {
            Object obj = f16396b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f16397c = true;
            return null;
        }
    }

    public static void n0(View view, C1371a c1371a) {
        if (c1371a == null && (m(view) instanceof C1371a.C0208a)) {
            c1371a = new C1371a();
        }
        x0(view);
        view.setAccessibilityDelegate(c1371a == null ? null : c1371a.d());
    }

    public static CharSequence o(View view) {
        return b0().e(view);
    }

    public static void o0(View view, boolean z10) {
        b().f(view, Boolean.valueOf(z10));
    }

    private static List<x0.v.a> p(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(p265r0.e.f45468O);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(p265r0.e.f45468O, arrayList2);
        return arrayList2;
    }

    @Deprecated
    public static void p0(View view, int i10) {
        view.setAccessibilityLiveRegion(i10);
    }

    private static int q(View view, CharSequence charSequence) {
        List<x0.v.a> listP = p(view);
        for (int i10 = 0; i10 < listP.size(); i10++) {
            if (TextUtils.equals(charSequence, listP.get(i10).c())) {
                return listP.get(i10).b();
            }
        }
        int i11 = -1;
        int i12 = 0;
        while (true) {
            int[] iArr = f16398d;
            if (i12 >= iArr.length || i11 != -1) {
                break;
            }
            int i13 = iArr[i12];
            boolean z10 = true;
            for (int i14 = 0; i14 < listP.size(); i14++) {
                z10 &= listP.get(i14).b() != i13;
            }
            if (z10) {
                i11 = i13;
            }
            i12++;
        }
        return i11;
    }

    public static void q0(View view, CharSequence charSequence) {
        b0().f(view, charSequence);
        if (charSequence != null) {
            f16400f.a(view);
        } else {
            f16400f.d(view);
        }
    }

    public static ColorStateList r(View view) {
        return h.g(view);
    }

    @Deprecated
    public static void r0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static PorterDuff.Mode s(View view) {
        return h.h(view);
    }

    public static void s0(View view, ColorStateList colorStateList) {
        h.q(view, colorStateList);
    }

    @Deprecated
    public static Display t(View view) {
        return view.getDisplay();
    }

    public static void t0(View view, PorterDuff.Mode mode) {
        h.r(view, mode);
    }

    public static float u(View view) {
        return h.i(view);
    }

    @Deprecated
    public static void u0(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static O v(View view) {
        return view instanceof O ? (O) view : f16399e;
    }

    public static void v0(View view, float f10) {
        h.s(view, f10);
    }

    @Deprecated
    public static boolean w(View view) {
        return view.getFitsSystemWindows();
    }

    @Deprecated
    public static void w0(View view, int i10) {
        view.setImportantForAccessibility(i10);
    }

    @Deprecated
    public static int x(View view) {
        return view.getImportantForAccessibility();
    }

    private static void x0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @SuppressLint({"InlinedApi"})
    public static int y(View view) {
        return k.c(view);
    }

    public static void y0(View view, int i10) {
        k.m(view, i10);
    }

    @Deprecated
    public static int z(View view) {
        return view.getLayoutDirection();
    }

    @Deprecated
    public static void z0(View view, int i10) {
        view.setLabelFor(i10);
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$e */
    /* JADX INFO: compiled from: ViewCompat.java */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final WeakHashMap<View, Boolean> f16401q = new WeakHashMap<>();

        e() {
        }

        private void b(Map.Entry<View, Boolean> entry) {
            View key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            boolean z10 = key.isShown() && key.getWindowVisibility() == 0;
            if (zBooleanValue != z10) {
                C1382f0.W(key, z10 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z10));
            }
        }

        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f16401q.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                c(view);
            }
        }

        void d(View view) {
            this.f16401q.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator<Map.Entry<View, Boolean>> it = this.f16401q.entrySet().iterator();
                while (it.hasNext()) {
                    b(it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ C1377d V(C1377d c1377d) {
        return c1377d;
    }
}
