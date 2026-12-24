package com.playstation.psmobilerncontrollerfocus;

import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import com.playstation.psmobilerncontrollerfocus.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import p277rc.C3181o;
import p335va.j;

/* JADX INFO: compiled from: PSMFocusTracker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001XB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010 \u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00132\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0013H\u0002¢\u0006\u0004\b+\u0010,J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010\u0003J\r\u0010/\u001a\u00020-¢\u0006\u0004\b/\u0010\u0003J\r\u00100\u001a\u00020-¢\u0006\u0004\b0\u0010\u0003J\u0017\u00102\u001a\u0004\u0018\u00010\u000f2\u0006\u00101\u001a\u00020\u000f¢\u0006\u0004\b2\u00103J!\u00106\u001a\u00020-2\b\u00104\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u00105\u001a\u00020\t¢\u0006\u0004\b6\u00107J!\u00109\u001a\u00020-2\b\u00104\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u00108\u001a\u00020\t¢\u0006\u0004\b9\u00107J)\u0010<\u001a\u00020-2\b\u0010:\u001a\u0004\u0018\u00010\u00042\u0006\u0010;\u001a\u00020\u00042\b\b\u0002\u00105\u001a\u00020\t¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u00020\t2\u0006\u00101\u001a\u00020\u000f¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\t2\u0006\u00101\u001a\u00020\u000f¢\u0006\u0004\b@\u0010?J\u001f\u0010A\u001a\u00020-2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\bA\u0010BJ+\u0010C\u001a\u00020-2\u0006\u00104\u001a\u00020\u00042\b\b\u0002\u00105\u001a\u00020\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bC\u0010DJ!\u0010E\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\bE\u0010FR$\u0010L\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010\u0006\"\u0004\bJ\u0010KR$\u0010P\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010\u0006\"\u0004\bO\u0010KR$\u0010T\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bQ\u0010H\u001a\u0004\bR\u0010\u0006\"\u0004\bS\u0010KR\u0014\u0010W\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010V¨\u0006Y"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/e;", "", "<init>", "()V", "", "m", "()Ljava/lang/String;", "Lcom/playstation/psmobilerncontrollerfocus/e$a;", "direction", "", "stopAtParentBounds", "l", "(Lcom/playstation/psmobilerncontrollerfocus/e$a;Z)Ljava/lang/String;", "startViewId", "", "Lcom/playstation/psmobilerncontrollerfocus/g;", "s", "(Ljava/lang/String;)Ljava/util/List;", "q", "Landroid/graphics/RectF;", "start", "other", "", "u", "(Landroid/graphics/RectF;Landroid/graphics/RectF;Lcom/playstation/psmobilerncontrollerfocus/e$a;)F", "searchAxisDistance", "fovSlope", "w", "(Landroid/graphics/RectF;Landroid/graphics/RectF;FLcom/playstation/psmobilerncontrollerfocus/e$a;F)Z", "initialView", "startView", "focusCandidates", "i", "(Lcom/playstation/psmobilerncontrollerfocus/g;Lcom/playstation/psmobilerncontrollerfocus/g;Ljava/util/List;Lcom/playstation/psmobilerncontrollerfocus/e$a;)Ljava/lang/String;", "thisRect", "thatRect", "y", "(Landroid/graphics/RectF;Landroid/graphics/RectF;)Landroid/graphics/RectF;", "from", "Landroid/graphics/PointF;", "to", "x", "(Landroid/graphics/RectF;Landroid/graphics/PointF;)F", "e", "(Landroid/graphics/RectF;Landroid/graphics/RectF;)F", "Lqc/E;", "A", "B", "g", "view", "z", "(Lcom/playstation/psmobilerncontrollerfocus/g;)Lcom/playstation/psmobilerncontrollerfocus/g;", "nextFocus", "fromTouch", "D", "(Ljava/lang/String;Z)V", "disableAutoScroll", "C", "childId", "parentId", "F", "(Ljava/lang/String;Ljava/lang/String;Z)V", "v", "(Lcom/playstation/psmobilerncontrollerfocus/g;)Z", "f", "n", "(Lcom/playstation/psmobilerncontrollerfocus/e$a;Z)V", "I", "(Ljava/lang/String;ZLcom/playstation/psmobilerncontrollerfocus/e$a;)V", "r", "(Ljava/lang/String;Lcom/playstation/psmobilerncontrollerfocus/e$a;)Ljava/lang/String;", "b", "Ljava/lang/String;", "getActiveContainer$ppr_mobile_ps_mobile_rn_controller_focus_release", "H", "(Ljava/lang/String;)V", "activeContainer", "c", "t", "setPreviousFocus$ppr_mobile_ps_mobile_rn_controller_focus_release", "previousFocus", "d", "p", "setCurrentFocus$ppr_mobile_ps_mobile_rn_controller_focus_release", "currentFocus", "Landroid/os/Handler;", "Landroid/os/Handler;", "mainThreadHandler", "a", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static String activeContainer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static String previousFocus;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static String currentFocus;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f29567a = new e();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final Handler mainThreadHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: PSMFocusTracker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/playstation/psmobilerncontrollerfocus/e$a;", "", "<init>", "(Ljava/lang/String;I)V", "q", "u", "v", "w", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum a {
        up,
        down,
        left,
        right;


        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f29577y = p382yc.a.a(b());
    }

    /* JADX INFO: compiled from: PSMFocusTracker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29578a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.up.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.down.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.left.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.right.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f29578a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.playstation.psmobilerncontrollerfocus.e$c, reason: from toString */
    /* JADX INFO: compiled from: PSMFocusTracker.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0016\u0010\n¨\u0006\u0018"}, d2 = {"com/playstation/psmobilerncontrollerfocus/e$c", "", "", "sqDist", "ctrDist", "", "fullPath", "<init>", "(FFLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "c", "()F", "b", "Ljava/lang/String;", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FrustumCandidate {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final float sqDist;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final float ctrDist;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final String fullPath;

        public FrustumCandidate(float f10, float f11, String fullPath) {
            l.g(fullPath, "fullPath");
            this.sqDist = f10;
            this.ctrDist = f11;
            this.fullPath = fullPath;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final float getCtrDist() {
            return this.ctrDist;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFullPath() {
            return this.fullPath;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final float getSqDist() {
            return this.sqDist;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FrustumCandidate)) {
                return false;
            }
            FrustumCandidate frustumCandidate = (FrustumCandidate) other;
            return Float.compare(this.sqDist, frustumCandidate.sqDist) == 0 && Float.compare(this.ctrDist, frustumCandidate.ctrDist) == 0 && l.c(this.fullPath, frustumCandidate.fullPath);
        }

        public int hashCode() {
            return (((Float.hashCode(this.sqDist) * 31) + Float.hashCode(this.ctrDist)) * 31) + this.fullPath.hashCode();
        }

        public String toString() {
            return "FrustumCandidate(sqDist=" + this.sqDist + ", ctrDist=" + this.ctrDist + ", fullPath=" + this.fullPath + ")";
        }
    }

    private e() {
    }

    public static /* synthetic */ void E(e eVar, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        eVar.D(str, z10);
    }

    public static /* synthetic */ void G(e eVar, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        eVar.F(str, str2, z10);
    }

    public static /* synthetic */ void J(e eVar, String str, boolean z10, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        eVar.I(str, z10, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(boolean z10, g gVar, String str, a aVar) {
        if (!z10) {
            String str2 = previousFocus;
            if (str2 == null) {
                str2 = "";
            }
            gVar.q(str2, str);
        }
        d.f29561a.e(gVar, aVar);
    }

    private final float e(RectF from, RectF to) {
        PointF pointF = new PointF(from.centerX(), from.centerY());
        PointF pointF2 = new PointF(to.centerX(), to.centerY());
        float f10 = pointF.x - pointF2.x;
        float f11 = pointF.y - pointF2.y;
        return (f10 * f10) + (f11 * f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h() {
        d.f29561a.d();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0081  */
    private final String i(g initialView, g startView, List<g> focusCandidates, a direction) {
        FrustumCandidate frustumCandidate;
        g gVar = startView.getIgnoreIntersectingContainers() ? startView : initialView;
        RectF windowFrame = gVar.getWindowFrame();
        RectF windowFrame2 = initialView.getWindowFrame();
        PointF pointF = new PointF();
        ArrayList arrayList = new ArrayList();
        for (g gVar2 : focusCandidates) {
            if (gVar2.getFocusDisabled() || !gVar2.isShown() || gVar2.getAlpha() <= 0.0f || !gVar2.isAttachedToWindow()) {
                frustumCandidate = null;
            } else {
                RectF windowFrame3 = gVar2.getWindowFrame();
                e eVar = f29567a;
                float fU = eVar.u(windowFrame, windowFrame3, direction);
                if (fU < 0.0f || !eVar.w(windowFrame, windowFrame3, fU, direction, gVar.n(direction))) {
                    frustumCandidate = null;
                } else {
                    frustumCandidate = new FrustumCandidate(eVar.x(eVar.y(windowFrame2, windowFrame3), pointF), eVar.e(windowFrame2, windowFrame3), gVar2.getFullPath());
                }
            }
            if (frustumCandidate != null) {
                arrayList.add(frustumCandidate);
            }
        }
        FrustumCandidate frustumCandidate2 = (FrustumCandidate) C3181o.i0(C3181o.J0(arrayList, p322uc.a.b(new Function1() { // from class: va.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e.j((e.FrustumCandidate) obj);
            }
        }, new Function1() { // from class: va.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e.k((e.FrustumCandidate) obj);
            }
        })));
        if (frustumCandidate2 != null) {
            return frustumCandidate2.getFullPath();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable j(FrustumCandidate it) {
        l.g(it, "it");
        return Float.valueOf(it.getSqDist());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable k(FrustumCandidate it) {
        l.g(it, "it");
        return Float.valueOf(it.getCtrDist());
    }

    private final String l(a direction, boolean stopAtParentBounds) {
        g gVarF;
        String strI;
        String defaultChild;
        String str = currentFocus;
        if (str == null) {
            return f.f29582a.g();
        }
        g gVarF2 = f.f29582a.f(str);
        if (gVarF2 == null) {
            return m();
        }
        boolean z10 = gVarF2.getLockFocus();
        String strR = null;
        String str2 = str;
        while (strR == null && !z10) {
            f fVar = f.f29582a;
            g gVarF3 = fVar.f(str);
            if (gVarF3 == null || (gVarF = fVar.f(str2)) == null || (strI = fVar.i(str2)) == null) {
                break;
            }
            strR = r(str2, direction);
            if (strR == null) {
                strR = i(gVarF3, gVarF, s(str2), direction);
            }
            if (strR == null) {
                g gVarF4 = fVar.f(strI);
                if (gVarF4 != null && gVarF4.getLockFocus()) {
                    z10 = true;
                }
                List<String> listE = fVar.e(strI);
                if (listE != null && listE.size() > 1 && stopAtParentBounds) {
                    z10 = true;
                }
                str2 = strI;
            } else {
                g gVarF5 = fVar.f(strR);
                if (gVarF5 != null && gVarF5.getFocusChild() && (defaultChild = gVarF5.getDefaultChild()) != null) {
                    strR = ((Object) strR) + "/" + defaultChild;
                }
            }
        }
        return strR;
    }

    private final String m() {
        Stack stack = new Stack();
        stack.push(activeContainer);
        while (true) {
            if (stack.isEmpty()) {
                return null;
            }
            String str = (String) stack.pop();
            f fVar = f.f29582a;
            g gVarF = fVar.f(str);
            if (gVarF == null || !gVarF.getFocusChild()) {
                if (gVarF != null) {
                    return gVarF.getFullPath();
                }
                return null;
            }
            List<String> listE = fVar.e(gVarF != null ? gVarF.getFullPath() : null);
            if (listE != null) {
                Iterator it = C3181o.B0(listE).iterator();
                while (it.hasNext()) {
                    stack.push((String) it.next());
                }
            }
            String defaultChild = gVarF != null ? gVarF.getDefaultChild() : null;
            if (defaultChild != null) {
                stack.push(gVarF.getFullPath() + "/" + defaultChild);
            }
        }
    }

    public static /* synthetic */ void o(e eVar, a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        eVar.n(aVar, z10);
    }

    private final List<String> q(String startViewId) {
        f fVar = f.f29582a;
        g gVarF = fVar.f(startViewId);
        if (gVarF != null && !gVarF.getFocusDisabled()) {
            if (!gVarF.getFocusChild()) {
                return C3181o.e(startViewId);
            }
            if (gVarF.getDefaultChild() != null) {
                String defaultChild = gVarF.getDefaultChild();
                if (defaultChild != null) {
                    return C3181o.o(startViewId, startViewId + "/" + defaultChild);
                }
            } else {
                List<String> listE = fVar.e(startViewId);
                if (listE != null && !gVarF.getFocusDisabled()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = listE.iterator();
                    while (it.hasNext()) {
                        C3181o.C(arrayList, f29567a.q((String) it.next()));
                    }
                    return arrayList;
                }
            }
        }
        return C3181o.l();
    }

    private final List<g> s(String startViewId) {
        List<String> listE;
        f fVar = f.f29582a;
        String strI = fVar.i(startViewId);
        if (strI == null || (listE = fVar.e(strI)) == null) {
            return C3181o.l();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE) {
            if (!l.c((String) obj, startViewId)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C3181o.C(arrayList2, f29567a.q((String) it.next()));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            g gVarF = f.f29582a.f((String) it2.next());
            if (gVarF != null) {
                arrayList3.add(gVarF);
            }
        }
        return arrayList3;
    }

    private final float u(RectF start, RectF other, a direction) {
        float f10;
        float f11;
        float f12;
        float f13;
        int i10 = b.f29578a[direction.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                f12 = other.top;
                f13 = start.bottom;
            } else if (i10 == 3) {
                f10 = start.left;
                f11 = other.right;
            } else {
                if (i10 != 4) {
                    throw new p262qc.l();
                }
                f12 = other.left;
                f13 = start.right;
            }
            return f12 - f13;
        }
        f10 = start.top;
        f11 = other.bottom;
        return f10 - f11;
    }

    private final boolean w(RectF start, RectF other, float searchAxisDistance, a direction, float fovSlope) {
        Lc.b<Float> bVarB;
        Lc.b<Float> bVarB2;
        float f10 = searchAxisDistance * fovSlope;
        int i10 = b.f29578a[direction.ordinal()];
        if (i10 == 1 || i10 == 2) {
            bVarB = Lc.g.b(start.left - f10, (start.right + f10) - 0.001f);
            bVarB2 = Lc.g.b(other.left, other.right - 0.001f);
        } else {
            if (i10 != 3 && i10 != 4) {
                throw new p262qc.l();
            }
            bVarB = Lc.g.b(start.top - f10, (start.bottom + f10) - 0.001f);
            bVarB2 = Lc.g.b(other.top, other.bottom - 0.001f);
        }
        return !Lc.g.b(Math.max(bVarB.b().floatValue(), bVarB2.b().floatValue()), Math.min(bVarB.c().floatValue(), bVarB2.c().floatValue())).isEmpty();
    }

    private final float x(RectF from, PointF to) {
        float fMax = Math.max(Math.max(from.left - to.x, 0.0f), to.x - from.right);
        float fMax2 = Math.max(Math.max(from.top - to.y, 0.0f), to.y - from.bottom);
        return (fMax * fMax) + (fMax2 * fMax2);
    }

    private final RectF y(RectF thisRect, RectF thatRect) {
        float fWidth = (thisRect.left - thatRect.left) - thatRect.width();
        float fHeight = (thatRect.top - thisRect.top) - thisRect.height();
        return new RectF(fWidth, fHeight, thatRect.width() + thisRect.width() + fWidth, thatRect.height() + thisRect.height() + fHeight);
    }

    public final void A() {
        g gVarF;
        String str = currentFocus;
        if (str == null || (gVarF = f.f29582a.f(str)) == null) {
            return;
        }
        gVarF.z();
    }

    public final void B() {
        g gVarF;
        String str = currentFocus;
        if (str == null || (gVarF = f.f29582a.f(str)) == null) {
            return;
        }
        gVarF.A();
    }

    public final void C(String nextFocus, boolean disableAutoScroll) {
        if (currentFocus == null || f.f29582a.f(currentFocus) == null) {
            D(nextFocus, disableAutoScroll);
        }
    }

    public final void D(String nextFocus, boolean fromTouch) {
        if (l.c(nextFocus, currentFocus) || nextFocus == null || l.c(nextFocus, "")) {
            return;
        }
        g gVarF = f.f29582a.f(nextFocus);
        if (gVarF == null || !gVarF.getFocusChild()) {
            J(this, nextFocus, fromTouch, null, 4, null);
        } else {
            f29567a.F(gVarF.getDefaultChild(), nextFocus, fromTouch);
        }
    }

    public final void F(String childId, String parentId, boolean fromTouch) {
        String str;
        l.g(parentId, "parentId");
        if (childId == null) {
            List<String> listE = f.f29582a.e(parentId);
            str = listE != null ? (String) C3181o.i0(listE) : null;
        } else {
            str = parentId + "/" + childId;
        }
        D(str, fromTouch);
    }

    public final void H(String str) {
        activeContainer = str;
    }

    public final void I(final String nextFocus, final boolean fromTouch, final a direction) {
        g gVarF;
        l.g(nextFocus, "nextFocus");
        if (currentFocus != null && (gVarF = f.f29582a.f(currentFocus)) != null) {
            gVarF.p(currentFocus, nextFocus);
        }
        previousFocus = currentFocus;
        currentFocus = nextFocus;
        PSMFocusManager pSMFocusManagerA = PSMFocusManager.Companion.a();
        if (pSMFocusManagerA != null) {
            pSMFocusManagerA.sendFocusEvent(nextFocus);
        }
        final g gVarF2 = f.f29582a.f(nextFocus);
        if (gVarF2 != null) {
            mainThreadHandler.post(new Runnable() { // from class: va.l
                @Override // java.lang.Runnable
                public final void run() {
                    e.K(fromTouch, gVarF2, nextFocus, direction);
                }
            });
        }
    }

    public final boolean f(g view) {
        String str;
        l.g(view, "view");
        if (l.c(view.getFullPath(), "") || (str = currentFocus) == null) {
            return false;
        }
        return Zd.l.H(str, view.getFullPath() + "/", false, 2, null);
    }

    public final void g() {
        g gVarF;
        String str = currentFocus;
        if (str != null && (gVarF = f.f29582a.f(str)) != null) {
            gVarF.p(currentFocus, "");
        }
        currentFocus = null;
        mainThreadHandler.post(new Runnable() { // from class: va.k
            @Override // java.lang.Runnable
            public final void run() {
                e.h();
            }
        });
    }

    public final void n(a direction, boolean stopAtParentBounds) {
        g gVarF;
        l.g(direction, "direction");
        String str = currentFocus;
        if (str == null || (gVarF = f.f29582a.f(str)) == null || !gVarF.u(direction)) {
            String strL = l(direction, stopAtParentBounds);
            if (l.c(strL, currentFocus) || strL == null) {
                return;
            }
            j.f47867a.c();
            I(strL, false, direction);
        }
    }

    public final String p() {
        return currentFocus;
    }

    public final String r(String startViewId, a direction) {
        String nextFocusUp;
        g gVarF;
        l.g(direction, "direction");
        if (startViewId == null || (gVarF = f.f29582a.f(startViewId)) == null) {
            nextFocusUp = null;
        } else {
            int i10 = b.f29578a[direction.ordinal()];
            if (i10 == 1) {
                nextFocusUp = gVarF.getNextFocusUp();
            } else if (i10 == 2) {
                nextFocusUp = gVarF.getNextFocusDown();
            } else if (i10 == 3) {
                nextFocusUp = gVarF.getNextFocusLeft();
            } else {
                if (i10 != 4) {
                    throw new p262qc.l();
                }
                nextFocusUp = gVarF.getNextFocusRight();
            }
        }
        if (nextFocusUp == null || f.f29582a.f(nextFocusUp) == null) {
            return null;
        }
        return nextFocusUp;
    }

    public final String t() {
        return previousFocus;
    }

    public final boolean v(g view) {
        l.g(view, "view");
        return l.c(view.getFullPath(), currentFocus);
    }

    public final g z(g view) {
        l.g(view, "view");
        f fVar = f.f29582a;
        return fVar.f(fVar.i(view.getFullPath()));
    }
}
