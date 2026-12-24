package p355x0;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.internal.ImmutableConfigKt;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f48719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f48720b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48721c = -1;

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final a f48722A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static final a f48723B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public static final a f48724C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static final a f48725D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static final a f48726E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public static final a f48727F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public static final a f48728G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public static final a f48729H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public static final a f48730I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public static final a f48731J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public static final a f48732K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public static final a f48733L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public static final a f48734M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public static final a f48735N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public static final a f48736O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public static final a f48737P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public static final a f48738Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public static final a f48739R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public static final a f48740S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public static final a f48741T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public static final a f48742U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public static final a f48743V;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f48744e = new a(1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f48745f = new a(2, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f48746g = new a(4, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f48747h = new a(8, null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f48748i = new a(16, null);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f48749j = new a(32, null);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f48750k = new a(64, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f48751l = new a(128, null);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f48752m = new a(256, (CharSequence) null, (Class<? extends y.a>) y.b.class);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f48753n = new a(512, (CharSequence) null, (Class<? extends y.a>) y.b.class);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f48754o = new a(1024, (CharSequence) null, (Class<? extends y.a>) y.c.class);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f48755p = new a(2048, (CharSequence) null, (Class<? extends y.a>) y.c.class);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f48756q = new a(4096, null);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f48757r = new a(8192, null);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final a f48758s = new a(16384, null);

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f48759t = new a(32768, null);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f48760u = new a(65536, null);

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final a f48761v = new a(131072, (CharSequence) null, (Class<? extends y.a>) y.g.class);

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final a f48762w = new a(262144, null);

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final a f48763x = new a(524288, null);

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f48764y = new a(1048576, null);

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f48765z = new a(2097152, (CharSequence) null, (Class<? extends y.a>) y.h.class);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f48766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f48767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<? extends y.a> f48768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final y f48769d;

        static {
            int i10 = Build.VERSION.SDK_INT;
            f48722A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            f48723B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, y.e.class);
            f48724C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            f48725D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            f48726E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            f48727F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            f48728G = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            f48729H = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            f48730I = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            f48731J = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            f48732K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            f48733L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, y.f.class);
            f48734M = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, y.d.class);
            f48735N = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            f48736O = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            f48737P = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            f48738Q = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            f48739R = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f48740S = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f48741T = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f48742U = new a(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f48743V = new a(i10 >= 34 ? d.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }

        public a a(CharSequence charSequence, y yVar) {
            return new a(null, this.f48767b, charSequence, yVar, this.f48768c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f48766a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f48766a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f48769d == null) {
                return false;
            }
            Class<? extends y.a> cls = this.f48768c;
            y.a aVar = null;
            if (cls != null) {
                try {
                    y.a aVarNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    try {
                        aVarNewInstance.a(bundle);
                        aVar = aVarNewInstance;
                    } catch (Exception e10) {
                        e = e10;
                        aVar = aVarNewInstance;
                        Class<? extends y.a> cls2 = this.f48768c;
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e);
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            }
            return this.f48769d.a(view, aVar);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f48766a;
            if (obj2 == null) {
                return aVar.f48766a == null;
            }
            return obj2.equals(aVar.f48766a);
        }

        public int hashCode() {
            Object obj = this.f48766a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AccessibilityActionCompat: ");
            String strH = v.h(this.f48767b);
            if (strH.equals("ACTION_UNKNOWN") && c() != null) {
                strH = c().toString();
            }
            sb2.append(strH);
            return sb2.toString();
        }

        public a(int i10, CharSequence charSequence, y yVar) {
            this(null, i10, charSequence, yVar, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i10, CharSequence charSequence, Class<? extends y.a> cls) {
            this(null, i10, charSequence, null, cls);
        }

        a(Object obj, int i10, CharSequence charSequence, y yVar, Class<? extends y.a> cls) {
            this.f48767b = i10;
            this.f48769d = yVar;
            if (obj == null) {
                this.f48766a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
            } else {
                this.f48766a = obj;
            }
            this.f48768c = cls;
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    private static class b {
        public static Object a(int i10, float f10, float f11, float f12) {
            return new AccessibilityNodeInfo.RangeInfo(i10, f10, f11, f12);
        }

        public static CharSequence b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void c(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    private static class c {
        public static f a(boolean z10, int i10, int i11, int i12, int i13, boolean z11, String str, String str2) {
            return new f(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z10).setColumnIndex(i10).setRowIndex(i11).setColumnSpan(i12).setRowSpan(i13).setSelected(z11).setRowTitle(str).setColumnTitle(str2).build());
        }

        public static v b(AccessibilityNodeInfo accessibilityNodeInfo, int i10, int i11) {
            return v.S0(accessibilityNodeInfo.getChild(i10, i11));
        }

        public static String c(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
        }

        public static String d(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
        }

        public static AccessibilityNodeInfo.ExtraRenderingInfo e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExtraRenderingInfo();
        }

        public static v f(AccessibilityNodeInfo accessibilityNodeInfo, int i10) {
            return v.S0(accessibilityNodeInfo.getParent(i10));
        }

        public static String g(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean h(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }

        public static void i(AccessibilityNodeInfo accessibilityNodeInfo, boolean z10) {
            accessibilityNodeInfo.setTextSelectable(z10);
        }

        public static void j(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
            accessibilityNodeInfo.setUniqueId(str);
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    private static class d {
        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static long d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getMinDurationBetweenContentChanges().toMillis();
        }

        public static boolean e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.hasRequestInitialAccessibilityFocus();
        }

        public static boolean f(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }

        public static void g(AccessibilityNodeInfo accessibilityNodeInfo, boolean z10) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z10);
        }

        public static void h(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.setBoundsInWindow(rect);
        }

        public static void i(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setContainerTitle(charSequence);
        }

        public static void j(AccessibilityNodeInfo accessibilityNodeInfo, long j10) {
            accessibilityNodeInfo.setMinDurationBetweenContentChanges(Duration.ofMillis(j10));
        }

        public static void k(AccessibilityNodeInfo accessibilityNodeInfo, View view, boolean z10) {
            accessibilityNodeInfo.setQueryFromAppProcessEnabled(view, z10);
        }

        public static void l(AccessibilityNodeInfo accessibilityNodeInfo, boolean z10) {
            accessibilityNodeInfo.setRequestInitialAccessibilityFocus(z10);
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f48770a;

        e(Object obj) {
            this.f48770a = obj;
        }

        public static e a(int i10, int i11, boolean z10) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10));
        }

        public static e b(int i10, int i11, boolean z10, int i12) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f48771a;

        f(Object obj) {
            this.f48771a = obj;
        }

        public static f a(int i10, int i11, int i12, int i13, boolean z10) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10));
        }

        public static f b(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeInfoCompat.java */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f48772a;

        g(Object obj) {
            this.f48772a = obj;
        }

        public static g d(int i10, float f10, float f11, float f12) {
            return new g(AccessibilityNodeInfo.RangeInfo.obtain(i10, f10, f11, f12));
        }

        public float a() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f48772a).getCurrent();
        }

        public float b() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f48772a).getMax();
        }

        public float c() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f48772a).getMin();
        }
    }

    @Deprecated
    public v(Object obj) {
        this.f48719a = (AccessibilityNodeInfo) obj;
    }

    private boolean E() {
        return !f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    public static v R0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new v(accessibilityNodeInfo);
    }

    static v S0(Object obj) {
        if (obj != null) {
            return new v(obj);
        }
        return null;
    }

    public static v Y() {
        return R0(AccessibilityNodeInfo.obtain());
    }

    public static v Z(View view) {
        return R0(AccessibilityNodeInfo.obtain(view));
    }

    public static v a0(v vVar) {
        return R0(AccessibilityNodeInfo.obtain(vVar.f48719a));
    }

    private List<Integer> f(String str) {
        ArrayList<Integer> integerArrayList = this.f48719a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f48719a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    private void f0(int i10, boolean z10) {
        Bundle bundleU = u();
        if (bundleU != null) {
            int i11 = bundleU.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i10);
            if (!z10) {
                i10 = 0;
            }
            bundleU.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i10 | i11);
        }
    }

    static String h(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case 4:
                return "ACTION_SELECT";
            case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i10) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private boolean j(int i10) {
        Bundle bundleU = u();
        return bundleU != null && (bundleU.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10;
    }

    public static ClickableSpan[] p(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public CharSequence A() {
        if (!E()) {
            return this.f48719a.getText();
        }
        List<Integer> listF = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> listF2 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> listF3 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> listF4 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f48719a.getText(), 0, this.f48719a.getText().length()));
        for (int i10 = 0; i10 < listF.size(); i10++) {
            spannableString.setSpan(new p355x0.a(listF4.get(i10).intValue(), this, u().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listF.get(i10).intValue(), listF2.get(i10).intValue(), listF3.get(i10).intValue());
        }
        return spannableString;
    }

    public void A0(View view) {
        this.f48720b = -1;
        this.f48719a.setParent(view);
    }

    public CharSequence B() {
        return Build.VERSION.SDK_INT >= 28 ? this.f48719a.getTooltipText() : this.f48719a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    public void B0(View view, int i10) {
        this.f48720b = i10;
        this.f48719a.setParent(view, i10);
    }

    public String C() {
        return Build.VERSION.SDK_INT >= 33 ? c.g(this.f48719a) : this.f48719a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void C0(g gVar) {
        this.f48719a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) gVar.f48772a);
    }

    public String D() {
        return this.f48719a.getViewIdResourceName();
    }

    public void D0(CharSequence charSequence) {
        this.f48719a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public void E0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f48719a.setScreenReaderFocusable(z10);
        } else {
            f0(1, z10);
        }
    }

    public boolean F() {
        return Build.VERSION.SDK_INT >= 34 ? d.f(this.f48719a) : j(64);
    }

    public void F0(boolean z10) {
        this.f48719a.setScrollable(z10);
    }

    public boolean G() {
        return this.f48719a.isAccessibilityFocused();
    }

    public void G0(boolean z10) {
        this.f48719a.setSelected(z10);
    }

    public boolean H() {
        return this.f48719a.isCheckable();
    }

    public void H0(boolean z10) {
        this.f48719a.setShowingHintText(z10);
    }

    public boolean I() {
        return this.f48719a.isChecked();
    }

    public void I0(View view) {
        this.f48721c = -1;
        this.f48719a.setSource(view);
    }

    public boolean J() {
        return this.f48719a.isClickable();
    }

    public void J0(View view, int i10) {
        this.f48721c = i10;
        this.f48719a.setSource(view, i10);
    }

    public boolean K() {
        return this.f48719a.isContextClickable();
    }

    public void K0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.c(this.f48719a, charSequence);
        } else {
            this.f48719a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean L() {
        return this.f48719a.isEnabled();
    }

    public void L0(CharSequence charSequence) {
        this.f48719a.setText(charSequence);
    }

    public boolean M() {
        return this.f48719a.isFocusable();
    }

    public void M0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f48719a.setTooltipText(charSequence);
        } else {
            this.f48719a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY", charSequence);
        }
    }

    public boolean N() {
        return this.f48719a.isFocused();
    }

    public void N0(View view) {
        this.f48719a.setTraversalAfter(view);
    }

    public boolean O() {
        return j(67108864);
    }

    public void O0(String str) {
        this.f48719a.setViewIdResourceName(str);
    }

    public boolean P() {
        return this.f48719a.isImportantForAccessibility();
    }

    public void P0(boolean z10) {
        this.f48719a.setVisibleToUser(z10);
    }

    public boolean Q() {
        return this.f48719a.isLongClickable();
    }

    public AccessibilityNodeInfo Q0() {
        return this.f48719a;
    }

    public boolean R() {
        return this.f48719a.isPassword();
    }

    public boolean S() {
        return Build.VERSION.SDK_INT >= 28 ? this.f48719a.isScreenReaderFocusable() : j(1);
    }

    public boolean T() {
        return this.f48719a.isScrollable();
    }

    public boolean U() {
        return this.f48719a.isSelected();
    }

    public boolean V() {
        return this.f48719a.isShowingHintText();
    }

    public boolean W() {
        return Build.VERSION.SDK_INT >= 33 ? c.h(this.f48719a) : j(8388608);
    }

    public boolean X() {
        return this.f48719a.isVisibleToUser();
    }

    public void a(int i10) {
        this.f48719a.addAction(i10);
    }

    public void b(a aVar) {
        this.f48719a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f48766a);
    }

    public boolean b0(int i10, Bundle bundle) {
        return this.f48719a.performAction(i10, bundle);
    }

    public void c(View view) {
        this.f48719a.addChild(view);
    }

    public void d(View view, int i10) {
        this.f48719a.addChild(view, i10);
    }

    public boolean d0(a aVar) {
        return this.f48719a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f48766a);
    }

    public void e0(boolean z10) {
        this.f48719a.setAccessibilityFocused(z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f48719a;
        if (accessibilityNodeInfo == null) {
            if (vVar.f48719a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(vVar.f48719a)) {
            return false;
        }
        return this.f48721c == vVar.f48721c && this.f48720b == vVar.f48720b;
    }

    public List<a> g() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f48719a.getActionList();
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new a(actionList.get(i10)));
        }
        return arrayList;
    }

    @Deprecated
    public void g0(Rect rect) {
        this.f48719a.setBoundsInParent(rect);
    }

    public void h0(Rect rect) {
        this.f48719a.setBoundsInScreen(rect);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f48719a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f48719a.getActions();
    }

    public void i0(boolean z10) {
        this.f48719a.setCheckable(z10);
    }

    public void j0(boolean z10) {
        this.f48719a.setChecked(z10);
    }

    @Deprecated
    public void k(Rect rect) {
        this.f48719a.getBoundsInParent(rect);
    }

    public void k0(CharSequence charSequence) {
        this.f48719a.setClassName(charSequence);
    }

    public void l(Rect rect) {
        this.f48719a.getBoundsInScreen(rect);
    }

    public void l0(boolean z10) {
        this.f48719a.setClickable(z10);
    }

    public void m(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f48719a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f48719a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void m0(Object obj) {
        this.f48719a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((e) obj).f48770a);
    }

    public int n() {
        return this.f48719a.getChildCount();
    }

    public void n0(Object obj) {
        this.f48719a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((f) obj).f48771a);
    }

    public CharSequence o() {
        return this.f48719a.getClassName();
    }

    public void o0(CharSequence charSequence) {
        this.f48719a.setContentDescription(charSequence);
    }

    public void p0(boolean z10) {
        this.f48719a.setEnabled(z10);
    }

    public e q() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo = this.f48719a.getCollectionInfo();
        if (collectionInfo != null) {
            return new e(collectionInfo);
        }
        return null;
    }

    public void q0(CharSequence charSequence) {
        this.f48719a.setError(charSequence);
    }

    public CharSequence r() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f48719a) : this.f48719a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void r0(boolean z10) {
        this.f48719a.setFocusable(z10);
    }

    public CharSequence s() {
        return this.f48719a.getContentDescription();
    }

    public void s0(boolean z10) {
        this.f48719a.setFocused(z10);
    }

    public CharSequence t() {
        return this.f48719a.getError();
    }

    public void t0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f48719a.setHeading(z10);
        } else {
            f0(2, z10);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        k(rect);
        sb2.append("; boundsInParent: " + rect);
        l(rect);
        sb2.append("; boundsInScreen: " + rect);
        m(rect);
        sb2.append("; boundsInWindow: " + rect);
        sb2.append("; packageName: ");
        sb2.append(x());
        sb2.append("; className: ");
        sb2.append(o());
        sb2.append("; text: ");
        sb2.append(A());
        sb2.append("; error: ");
        sb2.append(t());
        sb2.append("; maxTextLength: ");
        sb2.append(w());
        sb2.append("; stateDescription: ");
        sb2.append(z());
        sb2.append("; contentDescription: ");
        sb2.append(s());
        sb2.append("; tooltipText: ");
        sb2.append(B());
        sb2.append("; viewIdResName: ");
        sb2.append(D());
        sb2.append("; uniqueId: ");
        sb2.append(C());
        sb2.append("; checkable: ");
        sb2.append(H());
        sb2.append("; checked: ");
        sb2.append(I());
        sb2.append("; focusable: ");
        sb2.append(M());
        sb2.append("; focused: ");
        sb2.append(N());
        sb2.append("; selected: ");
        sb2.append(U());
        sb2.append("; clickable: ");
        sb2.append(J());
        sb2.append("; longClickable: ");
        sb2.append(Q());
        sb2.append("; contextClickable: ");
        sb2.append(K());
        sb2.append("; enabled: ");
        sb2.append(L());
        sb2.append("; password: ");
        sb2.append(R());
        sb2.append("; scrollable: " + T());
        sb2.append("; containerTitle: ");
        sb2.append(r());
        sb2.append("; granularScrollingSupported: ");
        sb2.append(O());
        sb2.append("; importantForAccessibility: ");
        sb2.append(P());
        sb2.append("; visible: ");
        sb2.append(X());
        sb2.append("; isTextSelectable: ");
        sb2.append(W());
        sb2.append("; accessibilityDataSensitive: ");
        sb2.append(F());
        sb2.append("; [");
        List<a> listG = g();
        for (int i10 = 0; i10 < listG.size(); i10++) {
            a aVar = listG.get(i10);
            String strH = h(aVar.b());
            if (strH.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                strH = aVar.c().toString();
            }
            sb2.append(strH);
            if (i10 != listG.size() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public Bundle u() {
        return this.f48719a.getExtras();
    }

    public void u0(CharSequence charSequence) {
        this.f48719a.setHintText(charSequence);
    }

    public CharSequence v() {
        return this.f48719a.getHintText();
    }

    public void v0(View view) {
        this.f48719a.setLabelFor(view);
    }

    public int w() {
        return this.f48719a.getMaxTextLength();
    }

    public void w0(View view) {
        this.f48719a.setLabeledBy(view);
    }

    public CharSequence x() {
        return this.f48719a.getPackageName();
    }

    public void x0(int i10) {
        this.f48719a.setMaxTextLength(i10);
    }

    public g y() {
        AccessibilityNodeInfo.RangeInfo rangeInfo = this.f48719a.getRangeInfo();
        if (rangeInfo != null) {
            return new g(rangeInfo);
        }
        return null;
    }

    public void y0(CharSequence charSequence) {
        this.f48719a.setPackageName(charSequence);
    }

    public CharSequence z() {
        return Build.VERSION.SDK_INT >= 30 ? b.b(this.f48719a) : this.f48719a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void z0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f48719a.setPaneTitle(charSequence);
        } else {
            this.f48719a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    private v(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f48719a = accessibilityNodeInfo;
    }

    @Deprecated
    public void c0() {
    }

    public void e(CharSequence charSequence, View view) {
    }
}
