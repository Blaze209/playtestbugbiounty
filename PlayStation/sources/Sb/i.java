package Sb;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p262qc.E;
import p277rc.C3181o;

/* JADX INFO: compiled from: GestureHandlerOrchestrator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 j2\u00020\u0001:\u0001NB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\n2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u001b\u0010\u0018\u001a\u00020\n2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\fJ#\u0010\u001f\u001a\u00020\n2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010%\u001a\u00020\n2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002¢\u0006\u0004\b%\u0010\u0016J#\u0010&\u001a\u00020\n2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b(\u0010$J'\u0010-\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J#\u00100\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010/\u001a\u00020+H\u0002¢\u0006\u0004\b0\u00101J/\u00102\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b4\u0010\u001cJ/\u00106\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b6\u00107J/\u00108\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b8\u00103J\u0017\u00109\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b9\u0010$J\u0017\u0010:\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b:\u0010$J\u0015\u0010;\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b;\u0010<J!\u0010>\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0018\u00010=2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b>\u0010?J)\u0010B\u001a\u00020\n2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010@\u001a\u00020+2\u0006\u0010A\u001a\u00020+¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0010¢\u0006\u0004\bD\u0010EJ\u001f\u0010F\u001a\u00020\u00192\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\bF\u0010GJ\u001f\u0010J\u001a\u00020H2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\u0015\u0010L\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\bL\u0010MR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\"\u0010Z\u001a\u00020T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bV\u0010YR,\u0010^\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0=j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e`[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R,\u0010_\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0=j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e`[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010]R,\u0010a\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0=j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e`[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010]R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020+0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010cR\u0016\u0010f\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010eR\u0016\u0010g\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00100R\u0016\u0010h\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010eR\u0016\u0010i\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00100¨\u0006k"}, d2 = {"LSb/i;", "", "Landroid/view/ViewGroup;", "wrapperView", "LSb/j;", "handlerRegistry", "LSb/D;", "viewConfigHelper", "<init>", "(Landroid/view/ViewGroup;LSb/j;LSb/D;)V", "Lqc/E;", "E", "()V", "l", "LSb/d;", "handler", "", "u", "(LSb/d;)Z", "H", "G", "M", "(LSb/d;)V", "k", "z", "Landroid/view/MotionEvent;", "event", "o", "(Landroid/view/MotionEvent;)V", "j", "sourceEvent", "n", "(LSb/d;Landroid/view/MotionEvent;)V", "Landroid/view/View;", "view", "x", "(Landroid/view/View;)Z", "h", "C", "(LSb/d;Landroid/view/View;)V", "y", "", "coords", "", "pointerId", "p", "(Landroid/view/View;[FI)Z", "action", "I", "(LSb/d;I)Z", "D", "(Landroid/view/View;[FILandroid/view/MotionEvent;)Z", "q", "viewGroup", "r", "(Landroid/view/ViewGroup;[FILandroid/view/MotionEvent;)Z", "L", "i", "w", "B", "(Landroid/view/MotionEvent;)Z", "Ljava/util/ArrayList;", "s", "(Landroid/view/View;)Ljava/util/ArrayList;", "newState", "prevState", "A", "(LSb/d;II)V", "v", "()Z", "J", "(Landroid/view/View;Landroid/view/MotionEvent;)Landroid/view/MotionEvent;", "Landroid/graphics/PointF;", "point", "K", "(Landroid/view/View;Landroid/graphics/PointF;)Landroid/graphics/PointF;", "f", "(Landroid/view/View;)V", "a", "Landroid/view/ViewGroup;", "b", "LSb/j;", "c", "LSb/D;", "", "d", "F", "getMinimumAlphaForTraversal", "()F", "(F)V", "minimumAlphaForTraversal", "Lkotlin/collections/ArrayList;", "e", "Ljava/util/ArrayList;", "gestureHandlers", "awaitingHandlers", "g", "preparedHandlers", "Ljava/util/HashSet;", "Ljava/util/HashSet;", "awaitingHandlersTags", "Z", "isHandlingTouch", "handlingChangeSemaphore", "finishedHandlersCleanupScheduled", "activationIndex", "m", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final PointF f8083n = new PointF();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float[] f8084o = new float[2];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Matrix f8085p = new Matrix();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float[] f8086q = new float[2];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Comparator<C1069d<?>> f8087r = new Comparator() { // from class: Sb.f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return i.t((C1069d) obj, (C1069d) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup wrapperView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final j handlerRegistry;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final D viewConfigHelper;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float minimumAlphaForTraversal;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<C1069d<?>> gestureHandlers;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<C1069d<?>> awaitingHandlers;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<C1069d<?>> preparedHandlers;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final HashSet<Integer> awaitingHandlersTags;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isHandlingTouch;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int handlingChangeSemaphore;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean finishedHandlersCleanupScheduled;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int activationIndex;

    /* JADX INFO: renamed from: Sb.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GestureHandlerOrchestrator.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\u00020\b2\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00182\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\b2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u00182\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001cJ'\u0010 \u001a\u00020\b2\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00182\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0002¢\u0006\u0004\b \u0010\u001cJ\u0017\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010*R\u001e\u00100\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"LSb/i$a;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "coords", "", "m", "(Landroid/view/View;[F)Z", "", "x", "y", "Landroid/view/ViewGroup;", "parent", "child", "Landroid/graphics/PointF;", "outLocalPoint", "Lqc/E;", "n", "(FFLandroid/view/ViewGroup;Landroid/view/View;Landroid/graphics/PointF;)V", "j", "(FFLandroid/view/View;)Z", "LSb/d;", "handler", "other", "l", "(LSb/d;LSb/d;)Z", "a", "b", "h", "k", "", "state", "i", "(I)Z", "DEFAULT_MIN_ALPHA_FOR_TRAVERSAL", "F", "tempPoint", "Landroid/graphics/PointF;", "matrixTransformCoords", "[F", "Landroid/graphics/Matrix;", "inverseMatrix", "Landroid/graphics/Matrix;", "tempCoords", "Ljava/util/Comparator;", "handlersComparator", "Ljava/util/Comparator;", "react-native-gesture-handler_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean h(C1069d<?> a10, C1069d<?> b10) {
            return a10 == b10 || a10.J0(b10) || b10.J0(a10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean i(int state) {
            return state == 3 || state == 1 || state == 5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean j(float x10, float y10, View child) {
            return 0.0f <= x10 && x10 <= ((float) child.getWidth()) && 0.0f <= y10 && y10 <= ((float) child.getHeight());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean k(C1069d<?> handler, C1069d<?> other) {
            if (!handler.W(other) || h(handler, other)) {
                return false;
            }
            if (handler == other || !(handler.getIsAwaiting() || handler.getState() == 4)) {
                return true;
            }
            return handler.I0(other);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean l(C1069d<?> handler, C1069d<?> other) {
            return handler != other && (handler.L0(other) || other.K0(handler));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean m(View view, float[] coords) {
            return !((view instanceof ViewGroup) && view.getBackground() == null) && j(coords[0], coords[1], view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void n(float x10, float y10, ViewGroup parent, View child, PointF outLocalPoint) {
            float scrollX = (x10 + parent.getScrollX()) - child.getLeft();
            float scrollY = (y10 + parent.getScrollY()) - child.getTop();
            Matrix matrix = child.getMatrix();
            if (!matrix.isIdentity()) {
                float[] fArr = i.f8084o;
                fArr[0] = scrollX;
                fArr[1] = scrollY;
                matrix.invert(i.f8085p);
                i.f8085p.mapPoints(fArr);
                float f10 = fArr[0];
                scrollY = fArr[1];
                scrollX = f10;
            }
            outLocalPoint.set(scrollX, scrollY);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: GestureHandlerOrchestrator.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8100a;

        static {
            int[] iArr = new int[v.values().length];
            try {
                iArr[v.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[v.BOX_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[v.BOX_NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[v.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f8100a = iArr;
        }
    }

    public i(ViewGroup wrapperView, j handlerRegistry, D viewConfigHelper) {
        kotlin.jvm.internal.l.g(wrapperView, "wrapperView");
        kotlin.jvm.internal.l.g(handlerRegistry, "handlerRegistry");
        kotlin.jvm.internal.l.g(viewConfigHelper, "viewConfigHelper");
        this.wrapperView = wrapperView;
        this.handlerRegistry = handlerRegistry;
        this.viewConfigHelper = viewConfigHelper;
        this.gestureHandlers = new ArrayList<>();
        this.awaitingHandlers = new ArrayList<>();
        this.preparedHandlers = new ArrayList<>();
        this.awaitingHandlersTags = new HashSet<>();
    }

    private final void C(C1069d<?> handler, View view) {
        if (this.gestureHandlers.contains(handler)) {
            return;
        }
        this.gestureHandlers.add(handler);
        handler.t0(false);
        handler.u0(false);
        handler.s0(Integer.MAX_VALUE);
        handler.m0(view, this);
    }

    private final boolean D(View view, float[] coords, int pointerId, MotionEvent event) {
        boolean z10;
        ArrayList<C1069d<?>> arrayListA = this.handlerRegistry.a(view);
        if (arrayListA != null) {
            synchronized (arrayListA) {
                try {
                    Iterator<C1069d<?>> it = arrayListA.iterator();
                    kotlin.jvm.internal.l.f(it, "iterator(...)");
                    z10 = false;
                    while (it.hasNext()) {
                        C1069d<?> next = it.next();
                        if (next.getIsEnabled() && next.d0(view, coords[0], coords[1]) && !I(next, event.getAction())) {
                            C(next, view);
                            next.M0(pointerId);
                            z10 = true;
                        }
                    }
                    E e10 = E.f45250a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            z10 = false;
        }
        float width = view.getWidth();
        float f10 = coords[0];
        if (0.0f <= f10 && f10 <= width) {
            float height = view.getHeight();
            float f11 = coords[1];
            if (0.0f <= f11 && f11 <= height && y(view) && p(view, coords, pointerId)) {
                return true;
            }
        }
        return z10;
    }

    private final void E() {
        if (this.isHandlingTouch || this.handlingChangeSemaphore != 0) {
            this.finishedHandlersCleanupScheduled = true;
        } else {
            l();
        }
    }

    private final boolean G(C1069d<?> handler) {
        ArrayList<C1069d<?>> arrayList = this.gestureHandlers;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (C1069d<?> c1069d : arrayList) {
            if (handler.W(c1069d) && c1069d.getState() == 4 && !INSTANCE.h(handler, c1069d) && handler.a0(c1069d)) {
                return true;
            }
        }
        return false;
    }

    private final boolean H(C1069d<?> handler) {
        ArrayList<C1069d<?>> arrayList = this.gestureHandlers;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            C1069d c1069d = (C1069d) it.next();
            if (INSTANCE.l(handler, c1069d) && c1069d.getState() == 5) {
                return true;
            }
        }
        return false;
    }

    private final boolean I(C1069d<?> handler, int action) {
        return ((handler instanceof m) || (handler instanceof com.swmansion.gesturehandler.react.j.b) || !C3181o.o(10, 9, 7).contains(Integer.valueOf(action))) ? false : true;
    }

    private final boolean L(View view, float[] coords, int pointerId, MotionEvent event) {
        int i10 = b.f8100a[this.viewConfigHelper.a(view).ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        throw new p262qc.l();
                    }
                    boolean zR = view instanceof ViewGroup ? r((ViewGroup) view, coords, pointerId, event) : false;
                    if (D(view, coords, pointerId, event) || zR || INSTANCE.m(view, coords)) {
                        return true;
                    }
                } else {
                    if (view instanceof ViewGroup) {
                        boolean zR2 = r((ViewGroup) view, coords, pointerId, event);
                        if (!zR2) {
                            return zR2;
                        }
                        D(view, coords, pointerId, event);
                        return zR2;
                    }
                    if (view instanceof EditText) {
                        return D(view, coords, pointerId, event);
                    }
                }
            } else if (D(view, coords, pointerId, event) || INSTANCE.m(view, coords)) {
                return true;
            }
        }
        return false;
    }

    private final void M(C1069d<?> handler) {
        if (H(handler) || G(handler)) {
            handler.o();
        } else if (u(handler)) {
            h(handler);
        } else {
            z(handler);
            handler.u0(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E g(C1069d c1069d) {
        q qVar = (q) c1069d;
        qVar.n();
        qVar.i();
        qVar.z();
        return E.f45250a;
    }

    private final void h(C1069d<?> handler) {
        if (this.awaitingHandlers.contains(handler)) {
            return;
        }
        this.awaitingHandlers.add(handler);
        this.awaitingHandlersTags.add(Integer.valueOf(handler.getTag()));
        handler.u0(true);
        int i10 = this.activationIndex;
        this.activationIndex = i10 + 1;
        handler.s0(i10);
    }

    private final boolean i(View view) {
        return view.getVisibility() == 0 && view.getAlpha() >= this.minimumAlphaForTraversal;
    }

    private final void j() {
        Iterator it = C3181o.B0(this.awaitingHandlers).iterator();
        while (it.hasNext()) {
            ((C1069d) it.next()).o();
        }
        this.preparedHandlers.clear();
        this.preparedHandlers.addAll(this.gestureHandlers);
        Iterator it2 = C3181o.B0(this.gestureHandlers).iterator();
        while (it2.hasNext()) {
            ((C1069d) it2.next()).o();
        }
    }

    private final void k() {
        for (C1069d c1069d : C3181o.P0(this.awaitingHandlers)) {
            if (!c1069d.getIsAwaiting()) {
                this.awaitingHandlers.remove(c1069d);
                this.awaitingHandlersTags.remove(Integer.valueOf(c1069d.getTag()));
            }
        }
    }

    private final void l() {
        for (C1069d c1069d : C3181o.Q(this.gestureHandlers)) {
            if (INSTANCE.i(c1069d.getState()) && !c1069d.getIsAwaiting()) {
                c1069d.n0();
                c1069d.t0(false);
                c1069d.u0(false);
                c1069d.s0(Integer.MAX_VALUE);
            }
        }
        C3181o.H(this.gestureHandlers, new Function1() { // from class: Sb.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(i.m((C1069d) obj));
            }
        });
        this.finishedHandlersCleanupScheduled = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(C1069d it) {
        kotlin.jvm.internal.l.g(it, "it");
        return INSTANCE.i(it.getState()) && !it.getIsAwaiting();
    }

    private final void n(C1069d<?> handler, MotionEvent sourceEvent) {
        if (!x(handler.getView())) {
            handler.o();
            return;
        }
        if (handler.Q0()) {
            int actionMasked = sourceEvent.getActionMasked();
            View view = handler.getView();
            MotionEvent motionEventObtain = MotionEvent.obtain(sourceEvent);
            kotlin.jvm.internal.l.f(motionEventObtain, "obtain(...)");
            MotionEvent motionEventJ = J(view, motionEventObtain);
            if (handler.getNeedsPointerData() && handler.getState() != 0) {
                handler.P0(motionEventJ, sourceEvent);
            }
            if (!handler.getIsAwaiting() || actionMasked != 2) {
                boolean z10 = handler.getState() == 0;
                handler.V(motionEventJ, sourceEvent);
                if (handler.getIsActive()) {
                    if (handler.getShouldResetProgress()) {
                        handler.F0(false);
                        handler.p0();
                    }
                    handler.t(motionEventJ);
                }
                if (handler.getNeedsPointerData() && z10) {
                    handler.P0(motionEventJ, sourceEvent);
                }
                if (actionMasked == 1 || actionMasked == 6 || actionMasked == 10) {
                    handler.N0(motionEventJ.getPointerId(motionEventJ.getActionIndex()));
                }
            }
            motionEventJ.recycle();
        }
    }

    private final void o(MotionEvent event) {
        this.preparedHandlers.clear();
        this.preparedHandlers.addAll(this.gestureHandlers);
        C3181o.A(this.preparedHandlers, f8087r);
        Iterator<C1069d<?>> it = this.preparedHandlers.iterator();
        kotlin.jvm.internal.l.f(it, "iterator(...)");
        while (it.hasNext()) {
            n(it.next(), event);
        }
    }

    private final boolean p(View view, float[] coords, int pointerId) {
        boolean z10 = false;
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                ArrayList<C1069d<?>> arrayListA = this.handlerRegistry.a((View) parent);
                if (arrayListA != null) {
                    synchronized (arrayListA) {
                        try {
                            Iterator<C1069d<?>> it = arrayListA.iterator();
                            kotlin.jvm.internal.l.f(it, "iterator(...)");
                            while (it.hasNext()) {
                                C1069d<?> next = it.next();
                                if (next.getIsEnabled() && next.d0(view, coords[0], coords[1])) {
                                    C(next, viewGroup);
                                    next.M0(pointerId);
                                    z10 = true;
                                }
                            }
                            E e10 = E.f45250a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return z10;
    }

    private final void q(MotionEvent event) {
        int actionIndex = event.getActionIndex();
        int pointerId = event.getPointerId(actionIndex);
        float[] fArr = f8086q;
        fArr[0] = event.getX(actionIndex);
        fArr[1] = event.getY(actionIndex);
        L(this.wrapperView, fArr, pointerId, event);
        r(this.wrapperView, fArr, pointerId, event);
    }

    private final boolean r(ViewGroup viewGroup, float[] coords, int pointerId, MotionEvent event) {
        for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
            View viewC = this.viewConfigHelper.c(viewGroup, childCount);
            if (i(viewC)) {
                PointF pointF = f8083n;
                Companion companion = INSTANCE;
                companion.n(coords[0], coords[1], viewGroup, viewC, pointF);
                float f10 = coords[0];
                float f11 = coords[1];
                coords[0] = pointF.x;
                coords[1] = pointF.y;
                boolean zL = (!w(viewC) || companion.j(coords[0], coords[1], viewC)) ? L(viewC, coords, pointerId, event) : false;
                coords[0] = f10;
                coords[1] = f11;
                if (zL) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int t(C1069d c1069d, C1069d c1069d2) {
        if ((c1069d.getIsActive() && c1069d2.getIsActive()) || (c1069d.getIsAwaiting() && c1069d2.getIsAwaiting())) {
            return Integer.signum(c1069d2.getActivationIndex() - c1069d.getActivationIndex());
        }
        if (!c1069d.getIsActive()) {
            if (!c1069d2.getIsActive()) {
                if (!c1069d.getIsAwaiting()) {
                    if (!c1069d2.getIsAwaiting()) {
                        return 0;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    private final boolean u(C1069d<?> handler) {
        ArrayList<C1069d<?>> arrayList = this.gestureHandlers;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            C1069d c1069d = (C1069d) it.next();
            Companion companion = INSTANCE;
            if (!companion.i(c1069d.getState()) && companion.l(handler, c1069d)) {
                return true;
            }
        }
        return false;
    }

    private final boolean w(View view) {
        return !(view instanceof ViewGroup) || this.viewConfigHelper.b((ViewGroup) view);
    }

    private final boolean x(View view) {
        if (view == null) {
            return false;
        }
        if (view == this.wrapperView) {
            return true;
        }
        ViewParent parent = view.getParent();
        while (parent != null && parent != this.wrapperView) {
            parent = parent.getParent();
        }
        return parent == this.wrapperView;
    }

    private final boolean y(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return false;
        }
        Matrix matrix = view.getMatrix();
        float[] fArr = f8084o;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        matrix.mapPoints(fArr);
        float left = fArr[0] + view.getLeft();
        float top = fArr[1] + view.getTop();
        return left < 0.0f || left + ((float) view.getWidth()) > ((float) viewGroup.getWidth()) || top < 0.0f || top + ((float) view.getHeight()) > ((float) viewGroup.getHeight());
    }

    private final void z(C1069d<?> handler) {
        int state = handler.getState();
        handler.u0(false);
        handler.t0(true);
        handler.F0(true);
        int i10 = this.activationIndex;
        this.activationIndex = i10 + 1;
        handler.s0(i10);
        for (C1069d c1069d : C3181o.Q(this.gestureHandlers)) {
            if (INSTANCE.k(c1069d, handler)) {
                c1069d.o();
            }
        }
        for (C1069d c1069d2 : C3181o.B0(this.awaitingHandlers)) {
            if (INSTANCE.k(c1069d2, handler)) {
                c1069d2.u0(false);
            }
        }
        k();
        if (state == 1 || state == 3) {
            return;
        }
        handler.u(4, 2);
        if (state != 4) {
            handler.u(5, 4);
            if (state != 5) {
                handler.u(0, 5);
            }
        }
    }

    public final void A(C1069d<?> handler, int newState, int prevState) {
        kotlin.jvm.internal.l.g(handler, "handler");
        this.handlingChangeSemaphore++;
        if (INSTANCE.i(newState)) {
            for (C1069d<?> c1069d : C3181o.P0(this.awaitingHandlers)) {
                if (INSTANCE.l(c1069d, handler) && this.awaitingHandlersTags.contains(Integer.valueOf(c1069d.getTag()))) {
                    if (newState == 5) {
                        c1069d.o();
                        if (c1069d.getState() == 5) {
                            c1069d.u(3, 2);
                        }
                        c1069d.u0(false);
                    } else {
                        M(c1069d);
                    }
                }
            }
            k();
        }
        if (newState == 4) {
            M(handler);
        } else if (prevState == 4 || prevState == 5) {
            if (handler.getIsActive()) {
                handler.u(newState, prevState);
            } else if (prevState == 4 && (newState == 3 || newState == 1)) {
                handler.u(newState, 2);
            }
        } else if (prevState != 0 || newState != 3) {
            handler.u(newState, prevState);
        }
        this.handlingChangeSemaphore--;
        E();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    public final boolean B(MotionEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        this.isHandlingTouch = true;
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            q(event);
        } else if (actionMasked == 3) {
            j();
        } else if (actionMasked == 5 || actionMasked == 7) {
            q(event);
        }
        o(event);
        this.isHandlingTouch = false;
        if (this.finishedHandlersCleanupScheduled && this.handlingChangeSemaphore == 0) {
            l();
        }
        return true;
    }

    public final void F(float f10) {
        this.minimumAlphaForTraversal = f10;
    }

    public final MotionEvent J(View view, MotionEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        if (view == null) {
            return event;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (!kotlin.jvm.internal.l.c(viewGroup, this.wrapperView)) {
            J(viewGroup, event);
        }
        if (viewGroup != null) {
            event.setLocation((event.getX() + viewGroup.getScrollX()) - view.getLeft(), (event.getY() + viewGroup.getScrollY()) - view.getTop());
        }
        if (!view.getMatrix().isIdentity()) {
            Matrix matrix = view.getMatrix();
            Matrix matrix2 = f8085p;
            matrix.invert(matrix2);
            event.transform(matrix2);
        }
        return event;
    }

    public final PointF K(View view, PointF point) {
        kotlin.jvm.internal.l.g(point, "point");
        if (view == null) {
            return point;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (!kotlin.jvm.internal.l.c(viewGroup, this.wrapperView)) {
            K(viewGroup, point);
        }
        if (viewGroup != null) {
            point.x += viewGroup.getScrollX() - view.getLeft();
            point.y += viewGroup.getScrollY() - view.getTop();
        }
        if (!view.getMatrix().isIdentity()) {
            Matrix matrix = view.getMatrix();
            Matrix matrix2 = f8085p;
            matrix.invert(matrix2);
            float[] fArr = f8086q;
            fArr[0] = point.x;
            fArr[1] = point.y;
            matrix2.mapPoints(fArr);
            point.x = fArr[0];
            point.y = fArr[1];
        }
        return point;
    }

    public final void f(View view) {
        kotlin.jvm.internal.l.g(view, "view");
        ArrayList<C1069d<?>> arrayListA = this.handlerRegistry.a(view);
        if (arrayListA != null) {
            for (final C1069d<?> c1069d : arrayListA) {
                if (c1069d instanceof q) {
                    C(c1069d, view);
                    ((q) c1069d).R0(new Fc.a() { // from class: Sb.h
                        @Override // Fc.a
                        public final Object invoke() {
                            return i.g(c1069d);
                        }
                    });
                }
            }
        }
    }

    public final ArrayList<C1069d<?>> s(View view) {
        kotlin.jvm.internal.l.g(view, "view");
        return this.handlerRegistry.a(view);
    }

    public final boolean v() {
        ArrayList<C1069d<?>> arrayList = this.gestureHandlers;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            if (((C1069d) it.next()).getState() == 4) {
                return true;
            }
        }
        return false;
    }
}
