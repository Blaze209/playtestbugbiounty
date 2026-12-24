package com.playstation.psmobilerncontrollerfocus;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.playstation.psmobilerncontrollerfocus.g;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p335va.PSMFocusHighlightStyle;
import p335va.j;

/* JADX INFO: compiled from: PSMFocusableView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u0004\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 ·\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0002¸\u0001B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0013\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0016\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0016\u0010\u0014J!\u0010\u0017\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0017\u0010\u0014J#\u0010\u001b\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0014¢\u0006\u0004\b \u0010\u000eJ\u000f\u0010!\u001a\u00020\fH\u0014¢\u0006\u0004\b!\u0010\u000eJ7\u0010(\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020#H\u0014¢\u0006\u0004\b(\u0010)J\u0018\u0010+\u001a\u00020#2\u0006\u0010*\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b+\u0010,R\u0017\u00100\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b\u0016\u0010-\u001a\u0004\b.\u0010/R*\u00107\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u00108\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u0010;\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u00108\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u00102\u001a\u0004\b9\u00104\"\u0004\b:\u00106R*\u0010@\u001a\u00020\u00102\u0006\u0010<\u001a\u00020\u00108\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00102\u001a\u0004\b>\u00104\"\u0004\b?\u00106R.\u0010H\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010A8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR.\u0010K\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010A8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR.\u0010N\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010A8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010C\u001a\u0004\bL\u0010E\"\u0004\bM\u0010GR.\u0010Q\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010A8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010C\u001a\u0004\bO\u0010E\"\u0004\bP\u0010GR.\u0010U\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010A8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010C\u001a\u0004\bS\u0010E\"\u0004\bT\u0010GR.\u0010Y\u001a\u0004\u0018\u00010\u00102\b\u0010B\u001a\u0004\u0018\u00010\u00108\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u00102\u001a\u0004\bW\u00104\"\u0004\bX\u00106R*\u0010`\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u001d8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R.\u0010d\u001a\u0004\u0018\u00010\u00102\b\u0010B\u001a\u0004\u0018\u00010\u00108\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u00102\u001a\u0004\bb\u00104\"\u0004\bc\u00106R.\u0010h\u001a\u0004\u0018\u00010\u00102\b\u0010B\u001a\u0004\u0018\u00010\u00108\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\be\u00102\u001a\u0004\bf\u00104\"\u0004\bg\u00106R.\u0010l\u001a\u0004\u0018\u00010\u00102\b\u0010B\u001a\u0004\u0018\u00010\u00108\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u00102\u001a\u0004\bj\u00104\"\u0004\bk\u00106R.\u0010p\u001a\u0004\u0018\u00010\u00102\b\u0010B\u001a\u0004\u0018\u00010\u00108\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u00102\u001a\u0004\bn\u00104\"\u0004\bo\u00106R*\u0010s\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u001d8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010[\u001a\u0004\bq\u0010]\"\u0004\br\u0010_R*\u0010w\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u001d8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010[\u001a\u0004\bu\u0010]\"\u0004\bv\u0010_R*\u0010{\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u001d8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010[\u001a\u0004\by\u0010]\"\u0004\bz\u0010_R2\u0010\u0083\u0001\u001a\u0004\u0018\u00010|2\b\u0010B\u001a\u0004\u0018\u00010|8\u0006@@X\u0086\u000e¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R5\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00182\b\u0010B\u001a\u0004\u0018\u00010\u00188\u0006@@X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R0\u0010\u0090\u0001\u001a\u00020\t2\u0006\u0010B\u001a\u00020\t8\u0006@@X\u0086\u000e¢\u0006\u0017\n\u0005\b\u008b\u0001\u0010e\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R0\u0010\u0094\u0001\u001a\u00020\t2\u0006\u0010B\u001a\u00020\t8\u0006@@X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0091\u0001\u0010e\u001a\u0006\b\u0092\u0001\u0010\u008d\u0001\"\u0006\b\u0093\u0001\u0010\u008f\u0001R0\u0010\u0098\u0001\u001a\u00020\t2\u0006\u0010B\u001a\u00020\t8\u0006@@X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0095\u0001\u0010e\u001a\u0006\b\u0096\u0001\u0010\u008d\u0001\"\u0006\b\u0097\u0001\u0010\u008f\u0001R.\u0010\u009c\u0001\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u001d8\u0006@@X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0099\u0001\u0010[\u001a\u0005\b\u009a\u0001\u0010]\"\u0005\b\u009b\u0001\u0010_R.\u0010 \u0001\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u001d8\u0006@@X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010[\u001a\u0005\b\u009e\u0001\u0010]\"\u0005\b\u009f\u0001\u0010_R.\u0010¤\u0001\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u001d8\u0006@@X\u0086\u000e¢\u0006\u0015\n\u0005\b¡\u0001\u0010[\u001a\u0005\b¢\u0001\u0010]\"\u0005\b£\u0001\u0010_R2\u0010¨\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010B\u001a\u0004\u0018\u00010\u00108\u0006@@X\u0086\u000e¢\u0006\u0015\n\u0005\b¥\u0001\u00102\u001a\u0005\b¦\u0001\u00104\"\u0005\b§\u0001\u00106R2\u0010¬\u0001\u001a\u0004\u0018\u00010\u00102\b\u0010B\u001a\u0004\u0018\u00010\u00108\u0006@@X\u0086\u000e¢\u0006\u0015\n\u0005\b©\u0001\u00102\u001a\u0005\bª\u0001\u00104\"\u0005\b«\u0001\u00106R\u0015\u0010°\u0001\u001a\u00030\u00ad\u00018F¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001R\u0015\u0010²\u0001\u001a\u00030\u00ad\u00018F¢\u0006\b\u001a\u0006\b±\u0001\u0010¯\u0001R\u0013\u0010´\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b³\u0001\u0010]R\u0016\u0010¶\u0001\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010]¨\u0006¹\u0001"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/g;", "Lcom/facebook/react/views/view/g;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/playstation/psmobilerncontrollerfocus/e$a;", "direction", "", "n", "(Lcom/playstation/psmobilerncontrollerfocus/e$a;)F", "Lqc/E;", "z", "()V", "A", "", "prevFocus", "nextFocus", "x", "(Ljava/lang/String;Ljava/lang/String;)V", "y", "q", "p", "Landroid/view/View;", "descendantScrollView", "sourceView", "v", "(Landroid/view/View;Lcom/playstation/psmobilerncontrollerfocus/g;)V", "", "u", "(Lcom/playstation/psmobilerncontrollerfocus/e$a;)Z", "onDetachedFromWindow", "onAttachedToWindow", "changed", "", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "other", "m", "(Lcom/playstation/psmobilerncontrollerfocus/g;)I", "I", "getInstanceId", "()I", "instanceId", "newFullPath", "Ljava/lang/String;", "getFullPath", "()Ljava/lang/String;", "setFullPath$ppr_mobile_ps_mobile_rn_controller_focus_release", "(Ljava/lang/String;)V", "fullPath", "newParentPath", "getParentPath", "setParentPath$ppr_mobile_ps_mobile_rn_controller_focus_release", "parentPath", "newFocusId", "w", "getFocusId", "setFocusId$ppr_mobile_ps_mobile_rn_controller_focus_release", "focusId", "", "value", "Ljava/lang/Number;", "getFieldOfView", "()Ljava/lang/Number;", "setFieldOfView$ppr_mobile_ps_mobile_rn_controller_focus_release", "(Ljava/lang/Number;)V", "fieldOfView", "getFieldOfViewUp", "setFieldOfViewUp$ppr_mobile_ps_mobile_rn_controller_focus_release", "fieldOfViewUp", "getFieldOfViewDown", "setFieldOfViewDown$ppr_mobile_ps_mobile_rn_controller_focus_release", "fieldOfViewDown", "getFieldOfViewLeft", "setFieldOfViewLeft$ppr_mobile_ps_mobile_rn_controller_focus_release", "fieldOfViewLeft", "B", "getFieldOfViewRight", "setFieldOfViewRight$ppr_mobile_ps_mobile_rn_controller_focus_release", "fieldOfViewRight", "C", "getDefaultChild", "setDefaultChild$ppr_mobile_ps_mobile_rn_controller_focus_release", "defaultChild", "D", "Z", "getFocusChild", "()Z", "setFocusChild", "(Z)V", "focusChild", "E", "getNextFocusUp", "setNextFocusUp$ppr_mobile_ps_mobile_rn_controller_focus_release", "nextFocusUp", "F", "getNextFocusDown", "setNextFocusDown$ppr_mobile_ps_mobile_rn_controller_focus_release", "nextFocusDown", "G", "getNextFocusLeft", "setNextFocusLeft$ppr_mobile_ps_mobile_rn_controller_focus_release", "nextFocusLeft", "H", "getNextFocusRight", "setNextFocusRight$ppr_mobile_ps_mobile_rn_controller_focus_release", "nextFocusRight", "getLockFocus", "setLockFocus$ppr_mobile_ps_mobile_rn_controller_focus_release", "lockFocus", "J", "getFocusDisabled", "setFocusDisabled$ppr_mobile_ps_mobile_rn_controller_focus_release", "focusDisabled", "K", "getIgnoreIntersectingContainers", "setIgnoreIntersectingContainers$ppr_mobile_ps_mobile_rn_controller_focus_release", "ignoreIntersectingContainers", "Lva/d;", "L", "Lva/d;", "getFocusHighlightStyle", "()Lva/d;", "setFocusHighlightStyle$ppr_mobile_ps_mobile_rn_controller_focus_release", "(Lva/d;)V", "focusHighlightStyle", "M", "Landroid/view/View;", "getScrollView", "()Landroid/view/View;", "setScrollView$ppr_mobile_ps_mobile_rn_controller_focus_release", "(Landroid/view/View;)V", "scrollView", "N", "getAutoScrollOffset", "()F", "setAutoScrollOffset$ppr_mobile_ps_mobile_rn_controller_focus_release", "(F)V", "autoScrollOffset", "O", "getAutoScrollInset", "setAutoScrollInset$ppr_mobile_ps_mobile_rn_controller_focus_release", "autoScrollInset", "P", "getAutoScrollPosition", "setAutoScrollPosition$ppr_mobile_ps_mobile_rn_controller_focus_release", "autoScrollPosition", "Q", "getAutoScrollDisabled", "setAutoScrollDisabled$ppr_mobile_ps_mobile_rn_controller_focus_release", "autoScrollDisabled", "R", "getAutoScrollToContainer", "setAutoScrollToContainer$ppr_mobile_ps_mobile_rn_controller_focus_release", "autoScrollToContainer", "S", "getScrollIfPossible", "setScrollIfPossible$ppr_mobile_ps_mobile_rn_controller_focus_release", "scrollIfPossible", "T", "getOnPressAcceptSound", "setOnPressAcceptSound$ppr_mobile_ps_mobile_rn_controller_focus_release", "onPressAcceptSound", "U", "getOnPressCancelSound", "setOnPressCancelSound$ppr_mobile_ps_mobile_rn_controller_focus_release", "onPressCancelSound", "Landroid/graphics/RectF;", "getBounds", "()Landroid/graphics/RectF;", "bounds", "getWindowFrame", "windowFrame", "getInDisabledSubtree", "inDisabledSubtree", "o", "isAttached", "V", "a", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g extends com.facebook.react.views.view.g implements Comparable<g> {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private static int f29588W;

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private Number fieldOfViewLeft;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private Number fieldOfViewRight;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private String defaultChild;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private boolean focusChild;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private String nextFocusUp;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private String nextFocusDown;

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private String nextFocusLeft;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private String nextFocusRight;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private boolean lockFocus;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private boolean focusDisabled;

    /* JADX INFO: renamed from: K, reason: collision with root package name and from kotlin metadata */
    private boolean ignoreIntersectingContainers;

    /* JADX INFO: renamed from: L, reason: collision with root package name and from kotlin metadata */
    private PSMFocusHighlightStyle focusHighlightStyle;

    /* JADX INFO: renamed from: M, reason: collision with root package name and from kotlin metadata */
    private View scrollView;

    /* JADX INFO: renamed from: N, reason: collision with root package name and from kotlin metadata */
    private float autoScrollOffset;

    /* JADX INFO: renamed from: O, reason: collision with root package name and from kotlin metadata */
    private float autoScrollInset;

    /* JADX INFO: renamed from: P, reason: collision with root package name and from kotlin metadata */
    private float autoScrollPosition;

    /* JADX INFO: renamed from: Q, reason: collision with root package name and from kotlin metadata */
    private boolean autoScrollDisabled;

    /* JADX INFO: renamed from: R, reason: collision with root package name and from kotlin metadata */
    private boolean autoScrollToContainer;

    /* JADX INFO: renamed from: S, reason: collision with root package name and from kotlin metadata */
    private boolean scrollIfPossible;

    /* JADX INFO: renamed from: T, reason: collision with root package name and from kotlin metadata */
    private String onPressAcceptSound;

    /* JADX INFO: renamed from: U, reason: collision with root package name and from kotlin metadata */
    private String onPressCancelSound;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int instanceId;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private String fullPath;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private String parentPath;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private String focusId;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private Number fieldOfView;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private Number fieldOfViewUp;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private Number fieldOfViewDown;

    /* JADX INFO: compiled from: PSMFocusableView.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29617a;

        static {
            int[] iArr = new int[e.a.values().length];
            try {
                iArr[e.a.up.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.a.down.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.a.left.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.a.right.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f29617a = iArr;
        }
    }

    public g(Context context) {
        super(context);
        int i10 = f29588W;
        f29588W = i10 + 1;
        this.instanceId = i10;
        this.fullPath = "";
        this.parentPath = "";
        this.focusId = "";
        this.autoScrollPosition = 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(g gVar) {
        d dVar = d.f29561a;
        if (l.c(dVar.c(), gVar)) {
            d.f(dVar, gVar, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(g gVar) {
        w(gVar, null, null, 2, null);
    }

    private final boolean o() {
        return getParent() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(g gVar) {
        d dVar = d.f29561a;
        if (l.c(dVar.c(), gVar)) {
            d.f(dVar, gVar, null, 2, null);
        }
    }

    public static /* synthetic */ void w(g gVar, View view, g gVar2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            gVar2 = null;
        }
        gVar.v(view, gVar2);
    }

    public final void A() {
        PSMFocusManager pSMFocusManagerA = PSMFocusManager.INSTANCE.a();
        if (pSMFocusManagerA == null || !pSMFocusManagerA.getFocusEnabled() || getInDisabledSubtree()) {
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        Context context = getContext();
        l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ((RCTEventEmitter) ((ReactContext) context).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onPressCancel", writableNativeMap);
        String str = this.onPressCancelSound;
        if (str != null) {
            j.f47867a.d(str);
        }
    }

    public final boolean getAutoScrollDisabled() {
        return this.autoScrollDisabled;
    }

    public final float getAutoScrollInset() {
        return this.autoScrollInset;
    }

    public final float getAutoScrollOffset() {
        return this.autoScrollOffset;
    }

    public final float getAutoScrollPosition() {
        return this.autoScrollPosition;
    }

    public final boolean getAutoScrollToContainer() {
        return this.autoScrollToContainer;
    }

    public final RectF getBounds() {
        return new RectF(0.0f, 0.0f, getWidth() + 0.0f, getHeight() + 0.0f);
    }

    public final String getDefaultChild() {
        return this.defaultChild;
    }

    public final Number getFieldOfView() {
        return this.fieldOfView;
    }

    public final Number getFieldOfViewDown() {
        return this.fieldOfViewDown;
    }

    public final Number getFieldOfViewLeft() {
        return this.fieldOfViewLeft;
    }

    public final Number getFieldOfViewRight() {
        return this.fieldOfViewRight;
    }

    public final Number getFieldOfViewUp() {
        return this.fieldOfViewUp;
    }

    public final boolean getFocusChild() {
        return this.focusChild;
    }

    public final boolean getFocusDisabled() {
        return this.focusDisabled;
    }

    public final PSMFocusHighlightStyle getFocusHighlightStyle() {
        return this.focusHighlightStyle;
    }

    public final String getFocusId() {
        return this.focusId;
    }

    public final String getFullPath() {
        return this.fullPath;
    }

    public final boolean getIgnoreIntersectingContainers() {
        return this.ignoreIntersectingContainers;
    }

    public final boolean getInDisabledSubtree() {
        for (g gVarZ = this; gVarZ != null; gVarZ = e.f29567a.z(gVarZ)) {
            if (gVarZ.focusDisabled) {
                return true;
            }
        }
        return false;
    }

    public final int getInstanceId() {
        return this.instanceId;
    }

    public final boolean getLockFocus() {
        return this.lockFocus;
    }

    public final String getNextFocusDown() {
        return this.nextFocusDown;
    }

    public final String getNextFocusLeft() {
        return this.nextFocusLeft;
    }

    public final String getNextFocusRight() {
        return this.nextFocusRight;
    }

    public final String getNextFocusUp() {
        return this.nextFocusUp;
    }

    public final String getOnPressAcceptSound() {
        return this.onPressAcceptSound;
    }

    public final String getOnPressCancelSound() {
        return this.onPressCancelSound;
    }

    public final String getParentPath() {
        return this.parentPath;
    }

    public final boolean getScrollIfPossible() {
        return this.scrollIfPossible;
    }

    public final View getScrollView() {
        return this.scrollView;
    }

    public final RectF getWindowFrame() {
        int[] iArr = {0, 0};
        getLocationInWindow(iArr);
        float f10 = iArr[0];
        float f11 = iArr[1];
        return new RectF(f10, f11, getWidth() + f10, getHeight() + f11);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public int compareTo(g other) {
        l.g(other, "other");
        return this.instanceId - other.instanceId;
    }

    public final float n(e.a direction) {
        Number number;
        l.g(direction, "direction");
        int i10 = b.f29617a[direction.ordinal()];
        if (i10 == 1) {
            number = this.fieldOfViewUp;
            if (number == null) {
                number = this.fieldOfView;
            }
        } else if (i10 == 2) {
            number = this.fieldOfViewDown;
            if (number == null) {
                number = this.fieldOfView;
            }
        } else if (i10 == 3) {
            number = this.fieldOfViewLeft;
            if (number == null) {
                number = this.fieldOfView;
            }
        } else {
            if (i10 != 4) {
                throw new p262qc.l();
            }
            number = this.fieldOfViewRight;
            if (number == null) {
                number = this.fieldOfView;
            }
        }
        return (float) Math.tan((((number != null ? number.doubleValue() : 90.0d) / 2.0d) * 3.141592653589793d) / 180.0d);
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        f.c(f.f29582a, this, null, 2, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f.f29582a.j(this);
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        post(new Runnable() { // from class: va.q
            @Override // java.lang.Runnable
            public final void run() {
                g.t(this.f47877q);
            }
        });
    }

    public final void p(String prevFocus, String nextFocus) {
        this.scrollIfPossible = false;
        y(prevFocus, nextFocus);
    }

    public final void q(String prevFocus, String nextFocus) {
        PSMFocusManager pSMFocusManagerA = PSMFocusManager.INSTANCE.a();
        if (pSMFocusManagerA != null && pSMFocusManagerA.getAccessibilityEnabled()) {
            sendAccessibilityEvent(8);
        }
        if (this.scrollView != null) {
            w(this, null, null, 2, null);
        } else {
            this.scrollIfPossible = true;
        }
        x(prevFocus, nextFocus);
    }

    public final void setAutoScrollDisabled$ppr_mobile_ps_mobile_rn_controller_focus_release(boolean z10) {
        this.autoScrollDisabled = z10;
    }

    public final void setAutoScrollInset$ppr_mobile_ps_mobile_rn_controller_focus_release(float f10) {
        this.autoScrollInset = f10;
    }

    public final void setAutoScrollOffset$ppr_mobile_ps_mobile_rn_controller_focus_release(float f10) {
        this.autoScrollOffset = f10;
    }

    public final void setAutoScrollPosition$ppr_mobile_ps_mobile_rn_controller_focus_release(float f10) {
        this.autoScrollPosition = f10;
    }

    public final void setAutoScrollToContainer$ppr_mobile_ps_mobile_rn_controller_focus_release(boolean z10) {
        this.autoScrollToContainer = z10;
    }

    public final void setDefaultChild$ppr_mobile_ps_mobile_rn_controller_focus_release(String str) {
        this.defaultChild = str;
    }

    public final void setFieldOfView$ppr_mobile_ps_mobile_rn_controller_focus_release(Number number) {
        this.fieldOfView = number;
    }

    public final void setFieldOfViewDown$ppr_mobile_ps_mobile_rn_controller_focus_release(Number number) {
        this.fieldOfViewDown = number;
    }

    public final void setFieldOfViewLeft$ppr_mobile_ps_mobile_rn_controller_focus_release(Number number) {
        this.fieldOfViewLeft = number;
    }

    public final void setFieldOfViewRight$ppr_mobile_ps_mobile_rn_controller_focus_release(Number number) {
        this.fieldOfViewRight = number;
    }

    public final void setFieldOfViewUp$ppr_mobile_ps_mobile_rn_controller_focus_release(Number number) {
        this.fieldOfViewUp = number;
    }

    public final void setFocusChild(boolean z10) {
        this.focusChild = z10;
        if (z10) {
            e eVar = e.f29567a;
            if (eVar.v(this)) {
                e.G(eVar, this.defaultChild, this.fullPath, false, 4, null);
                return;
            }
        }
        if (z10) {
            return;
        }
        e eVar2 = e.f29567a;
        if (eVar2.f(this)) {
            e.E(eVar2, this.fullPath, false, 2, null);
        }
    }

    public final void setFocusDisabled$ppr_mobile_ps_mobile_rn_controller_focus_release(boolean z10) {
        this.focusDisabled = z10;
    }

    public final void setFocusHighlightStyle$ppr_mobile_ps_mobile_rn_controller_focus_release(PSMFocusHighlightStyle pSMFocusHighlightStyle) {
        this.focusHighlightStyle = pSMFocusHighlightStyle;
        post(new Runnable() { // from class: va.p
            @Override // java.lang.Runnable
            public final void run() {
                g.k(this.f47876q);
            }
        });
    }

    public final void setFocusId$ppr_mobile_ps_mobile_rn_controller_focus_release(String newFocusId) {
        String str;
        l.g(newFocusId, "newFocusId");
        if (l.c(this.focusId, newFocusId)) {
            return;
        }
        this.focusId = newFocusId;
        if (this.parentPath.length() <= 0 || newFocusId.length() <= 0) {
            str = "";
        } else {
            str = this.parentPath + "/" + newFocusId;
        }
        setFullPath$ppr_mobile_ps_mobile_rn_controller_focus_release(str);
    }

    public final void setFullPath$ppr_mobile_ps_mobile_rn_controller_focus_release(String newFullPath) {
        l.g(newFullPath, "newFullPath");
        if (l.c(this.fullPath, newFullPath)) {
            return;
        }
        if (o()) {
            f.f29582a.k(this, newFullPath);
        }
        this.fullPath = newFullPath;
    }

    public final void setIgnoreIntersectingContainers$ppr_mobile_ps_mobile_rn_controller_focus_release(boolean z10) {
        this.ignoreIntersectingContainers = z10;
    }

    public final void setLockFocus$ppr_mobile_ps_mobile_rn_controller_focus_release(boolean z10) {
        this.lockFocus = z10;
    }

    public final void setNextFocusDown$ppr_mobile_ps_mobile_rn_controller_focus_release(String str) {
        this.nextFocusDown = str;
    }

    public final void setNextFocusLeft$ppr_mobile_ps_mobile_rn_controller_focus_release(String str) {
        this.nextFocusLeft = str;
    }

    public final void setNextFocusRight$ppr_mobile_ps_mobile_rn_controller_focus_release(String str) {
        this.nextFocusRight = str;
    }

    public final void setNextFocusUp$ppr_mobile_ps_mobile_rn_controller_focus_release(String str) {
        this.nextFocusUp = str;
    }

    public final void setOnPressAcceptSound$ppr_mobile_ps_mobile_rn_controller_focus_release(String str) {
        this.onPressAcceptSound = str;
    }

    public final void setOnPressCancelSound$ppr_mobile_ps_mobile_rn_controller_focus_release(String str) {
        this.onPressCancelSound = str;
    }

    public final void setParentPath$ppr_mobile_ps_mobile_rn_controller_focus_release(String newParentPath) {
        String str;
        l.g(newParentPath, "newParentPath");
        if (l.c(this.parentPath, newParentPath)) {
            return;
        }
        this.parentPath = newParentPath;
        if (newParentPath.length() <= 0 || this.focusId.length() <= 0) {
            str = "";
        } else {
            str = newParentPath + "/" + this.focusId;
        }
        setFullPath$ppr_mobile_ps_mobile_rn_controller_focus_release(str);
    }

    public final void setScrollIfPossible$ppr_mobile_ps_mobile_rn_controller_focus_release(boolean z10) {
        this.scrollIfPossible = z10;
    }

    public final void setScrollView$ppr_mobile_ps_mobile_rn_controller_focus_release(View view) {
        this.scrollView = view;
        if (view == null || !this.scrollIfPossible) {
            return;
        }
        post(new Runnable() { // from class: va.r
            @Override // java.lang.Runnable
            public final void run() {
                g.l(this.f47878q);
            }
        });
    }

    public final boolean u(e.a direction) {
        l.g(direction, "direction");
        View view = this.scrollView;
        com.facebook.react.views.scroll.f fVar = view instanceof com.facebook.react.views.scroll.f ? (com.facebook.react.views.scroll.f) view : null;
        Boolean boolValueOf = fVar != null ? Boolean.valueOf(h.f(fVar, this, direction)) : null;
        View view2 = this.scrollView;
        com.facebook.react.views.scroll.e eVar = view2 instanceof com.facebook.react.views.scroll.e ? (com.facebook.react.views.scroll.e) view2 : null;
        Boolean boolValueOf2 = eVar != null ? Boolean.valueOf(h.e(eVar, this, direction)) : null;
        Boolean bool = Boolean.TRUE;
        return l.c(boolValueOf, bool) || l.c(boolValueOf2, bool);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x003a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0047  */
    /* JADX WARN: Code duplicated, block: B:29:0x004a  */
    /* JADX WARN: Code duplicated, block: B:31:0x004d  */
    public final void v(View descendantScrollView, g sourceView) {
        View view;
        com.facebook.react.views.scroll.f fVar;
        View view2;
        com.facebook.react.views.scroll.e eVar;
        if (sourceView == null) {
            sourceView = this;
        }
        g gVarZ = e.f29567a.z(this);
        if (!this.autoScrollDisabled) {
            View view3 = this.scrollView;
            if (view3 != null) {
                if (!this.autoScrollToContainer && !l.c(view3, descendantScrollView)) {
                    view = this.scrollView;
                    if (view instanceof com.facebook.react.views.scroll.f) {
                        fVar = (com.facebook.react.views.scroll.f) view;
                    } else {
                        fVar = null;
                    }
                    if (fVar != null) {
                        h.h(fVar, sourceView, this.autoScrollPosition, this.autoScrollOffset);
                    }
                    view2 = this.scrollView;
                    if (view2 instanceof com.facebook.react.views.scroll.e) {
                        eVar = (com.facebook.react.views.scroll.e) view2;
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        h.g(eVar, sourceView, this.autoScrollPosition, this.autoScrollOffset);
                    }
                } else if (this.autoScrollToContainer) {
                    if (!l.c(this.scrollView, gVarZ != null ? gVarZ.scrollView : null)) {
                        view = this.scrollView;
                        if (view instanceof com.facebook.react.views.scroll.f) {
                            fVar = (com.facebook.react.views.scroll.f) view;
                        } else {
                            fVar = null;
                        }
                        if (fVar != null) {
                            h.h(fVar, sourceView, this.autoScrollPosition, this.autoScrollOffset);
                        }
                        view2 = this.scrollView;
                        if (view2 instanceof com.facebook.react.views.scroll.e) {
                            eVar = (com.facebook.react.views.scroll.e) view2;
                        } else {
                            eVar = null;
                        }
                        if (eVar != null) {
                            h.g(eVar, sourceView, this.autoScrollPosition, this.autoScrollOffset);
                        }
                    }
                }
            }
            if (this.autoScrollToContainer) {
                sourceView = null;
            }
            if (gVarZ != null) {
                gVarZ.v(this.scrollView, sourceView);
            }
        }
        this.scrollIfPossible = false;
    }

    public final void x(String prevFocus, String nextFocus) {
        PSMFocusManager pSMFocusManagerA = PSMFocusManager.INSTANCE.a();
        if (pSMFocusManagerA == null || !pSMFocusManagerA.getFocusEnabled()) {
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("prevFocus", prevFocus == null ? "" : prevFocus);
        if (prevFocus == null) {
            prevFocus = "";
        }
        writableNativeMap.putString("nextFocus", prevFocus);
        Context context = getContext();
        l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ((RCTEventEmitter) ((ReactContext) context).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onFocusIn", writableNativeMap);
    }

    public final void y(String prevFocus, String nextFocus) {
        PSMFocusManager pSMFocusManagerA = PSMFocusManager.INSTANCE.a();
        if (pSMFocusManagerA == null || !pSMFocusManagerA.getFocusEnabled()) {
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (prevFocus == null) {
            prevFocus = "";
        }
        writableNativeMap.putString("prevFocus", prevFocus);
        if (nextFocus == null) {
            nextFocus = "";
        }
        writableNativeMap.putString("nextFocus", nextFocus);
        Context context = getContext();
        l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ((RCTEventEmitter) ((ReactContext) context).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onFocusOut", writableNativeMap);
    }

    public final void z() {
        PSMFocusManager pSMFocusManagerA = PSMFocusManager.INSTANCE.a();
        if (pSMFocusManagerA == null || !pSMFocusManagerA.getFocusEnabled() || getInDisabledSubtree()) {
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        Context context = getContext();
        l.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ((RCTEventEmitter) ((ReactContext) context).getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onPressAccept", writableNativeMap);
        String str = this.onPressAcceptSound;
        if (str != null) {
            j.f47867a.d(str);
        }
    }
}
