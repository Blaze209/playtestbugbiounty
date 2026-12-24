package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.event.NotificationEvent;
import com.bugsnag.android.SessionFilenameInfo;
import com.bugsnag.android.internal.ImmutableConfigKt;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected boolean f15251A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f15252B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private e f15253C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    protected d f15254D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f15255E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private HashMap<String, Integer> f15256F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f15257G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f15258H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    int f15259I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    int f15260J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    int f15261K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    int f15262L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private SparseArray<p220o0.e> f15263M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    c f15264N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f15265O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f15266P;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    SparseArray<View> f15267q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<androidx.constraintlayout.widget.c> f15268u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected p220o0.f f15269v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f15270w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f15271x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f15272y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f15273z;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15274a;

        static {
            int[] iArr = new int[o0.e.b.values().length];
            f15274a = iArr;
            try {
                iArr[o0.e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15274a[o0.e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15274a[o0.e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15274a[o0.e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class c implements p235p0.b.InterfaceC0480b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ConstraintLayout f15343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15344b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15345c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f15346d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f15347e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f15348f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f15349g;

        public c(ConstraintLayout constraintLayout) {
            this.f15343a = constraintLayout;
        }

        @Override // p235p0.b.InterfaceC0480b
        public final void a() {
            int childCount = this.f15343a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = this.f15343a.getChildAt(i10);
                if (childAt instanceof i) {
                    ((i) childAt).a(this.f15343a);
                }
            }
            int size = this.f15343a.f15268u.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((androidx.constraintlayout.widget.c) this.f15343a.f15268u.get(i11)).j(this.f15343a);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0166  */
        /* JADX WARN: Code duplicated, block: B:104:0x0171 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:112:0x0186  */
        /* JADX WARN: Code duplicated, block: B:114:0x018a  */
        /* JADX WARN: Code duplicated, block: B:117:0x0198  */
        /* JADX WARN: Code duplicated, block: B:120:0x01a9  */
        /* JADX WARN: Code duplicated, block: B:121:0x01b4  */
        /* JADX WARN: Code duplicated, block: B:123:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:124:0x01ca  */
        /* JADX WARN: Code duplicated, block: B:127:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:128:0x01dc  */
        /* JADX WARN: Code duplicated, block: B:131:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:134:0x01e9  */
        /* JADX WARN: Code duplicated, block: B:135:0x01ee  */
        /* JADX WARN: Code duplicated, block: B:138:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:141:0x01fb A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:143:0x0205 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:144:0x0207 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:147:0x0212 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:151:0x021a  */
        /* JADX WARN: Code duplicated, block: B:153:0x021e  */
        /* JADX WARN: Code duplicated, block: B:155:0x0224  */
        /* JADX WARN: Code duplicated, block: B:158:0x023a  */
        /* JADX WARN: Code duplicated, block: B:159:0x023c  */
        /* JADX WARN: Code duplicated, block: B:162:0x0242  */
        /* JADX WARN: Code duplicated, block: B:166:0x024a  */
        /* JADX WARN: Code duplicated, block: B:169:0x0251  */
        /* JADX WARN: Code duplicated, block: B:170:0x0253  */
        /* JADX WARN: Code duplicated, block: B:172:0x0256  */
        /* JADX WARN: Code duplicated, block: B:42:0x00bb A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:43:0x00bd A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:44:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:49:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:54:0x00df  */
        /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:63:0x00f4 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:68:0x0106  */
        /* JADX WARN: Code duplicated, block: B:69:0x0117  */
        /* JADX WARN: Code duplicated, block: B:70:0x0123  */
        /* JADX WARN: Code duplicated, block: B:73:0x0132  */
        /* JADX WARN: Code duplicated, block: B:74:0x0134  */
        /* JADX WARN: Code duplicated, block: B:76:0x0137  */
        /* JADX WARN: Code duplicated, block: B:77:0x0139  */
        /* JADX WARN: Code duplicated, block: B:80:0x013e  */
        /* JADX WARN: Code duplicated, block: B:84:0x0145  */
        /* JADX WARN: Code duplicated, block: B:86:0x0148  */
        /* JADX WARN: Code duplicated, block: B:90:0x014f  */
        /* JADX WARN: Code duplicated, block: B:93:0x0153  */
        /* JADX WARN: Code duplicated, block: B:96:0x015b  */
        /* JADX WARN: Code duplicated, block: B:98:0x015e  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p235p0.b.InterfaceC0480b
        @SuppressLint({"WrongCall"})
        public final void b(p220o0.e eVar, p0.b.a aVar) {
            int iMakeMeasureSpec;
            boolean z10;
            int i10;
            int iMakeMeasureSpec2;
            boolean z11;
            o0.e.b bVar;
            boolean z12;
            boolean z13;
            o0.e.b bVar2;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            b bVar3;
            int measuredWidth;
            int measuredHeight;
            int i11;
            int i12;
            int iMin;
            int i13;
            int i14;
            int iMin2;
            int i15;
            int measuredWidth2;
            int measuredHeight2;
            int baseline;
            int i16;
            int i17;
            boolean z18;
            boolean z19;
            int childMeasureSpec;
            int childMeasureSpec2;
            boolean z20;
            int[] iArr;
            if (eVar == null) {
                return;
            }
            if (eVar.O() == 8 && !eVar.W()) {
                aVar.f42179e = 0;
                aVar.f42180f = 0;
                aVar.f42181g = 0;
                return;
            }
            o0.e.b bVar4 = aVar.f42175a;
            o0.e.b bVar5 = aVar.f42176b;
            int i18 = aVar.f42177c;
            int i19 = aVar.f42178d;
            int i20 = this.f15344b + this.f15345c;
            int i21 = this.f15346d;
            View view = (View) eVar.q();
            int[] iArr2 = a.f15274a;
            int i22 = iArr2[bVar4.ordinal()];
            if (i22 != 1) {
                if (i22 == 2) {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f15348f, i21, -2);
                    eVar.f41377h[2] = -2;
                } else if (i22 == 3) {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f15348f, i21 + eVar.z(), -1);
                    eVar.f41377h[2] = -1;
                } else if (i22 != 4) {
                    iMakeMeasureSpec = 0;
                } else {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f15348f, i21, -2);
                    boolean z21 = eVar.f41385l == 1;
                    int[] iArr3 = eVar.f41377h;
                    iArr3[2] = 0;
                    if (aVar.f42184j) {
                        boolean z22 = !(!z21 || iArr3[3] == 0 || iArr3[0] == eVar.P()) || (view instanceof i);
                        if (!z21 || z22) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.P(), 1073741824);
                        }
                        i10 = iArr2[bVar5.ordinal()];
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 != 3) {
                                    if (i10 != 4) {
                                        z11 = false;
                                        iMakeMeasureSpec2 = 0;
                                    } else {
                                        childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f15349g, i20, -2);
                                        if (eVar.f41387m == 1) {
                                            z20 = true;
                                        } else {
                                            z20 = false;
                                        }
                                        iArr = eVar.f41377h;
                                        iArr[3] = 0;
                                        if (aVar.f42184j) {
                                            boolean z23 = !(z20 || iArr[2] == 0 || iArr[1] == eVar.v()) || (view instanceof i);
                                            if (z20 || z23) {
                                                childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.v(), 1073741824);
                                            }
                                        }
                                    }
                                    bVar = o0.e.b.MATCH_CONSTRAINT;
                                    if (bVar4 == bVar) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (bVar5 == bVar) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    bVar2 = o0.e.b.MATCH_PARENT;
                                    if (bVar5 != bVar2 || bVar5 == o0.e.b.FIXED) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (bVar4 != bVar2 || bVar4 == o0.e.b.FIXED) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                    if (z12 || eVar.f41353Q <= 0.0f) {
                                        z16 = false;
                                    } else {
                                        z16 = true;
                                    }
                                    if (z13 || eVar.f41353Q <= 0.0f) {
                                        z17 = false;
                                    } else {
                                        z17 = true;
                                    }
                                    bVar3 = (b) view.getLayoutParams();
                                    if (aVar.f42184j && z12 && eVar.f41385l == 0 && z13 && eVar.f41387m == 0) {
                                        measuredWidth2 = 0;
                                        measuredHeight2 = 0;
                                        baseline = 0;
                                        i16 = -1;
                                        i11 = 0;
                                    } else {
                                        if ((view instanceof l) || !(eVar instanceof p220o0.l)) {
                                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                        } else {
                                            ((l) view).n((p220o0.l) eVar, iMakeMeasureSpec, iMakeMeasureSpec2);
                                        }
                                        measuredWidth = view.getMeasuredWidth();
                                        measuredHeight = view.getMeasuredHeight();
                                        int baseline2 = view.getBaseline();
                                        if (z10) {
                                            int[] iArr4 = eVar.f41377h;
                                            i11 = 0;
                                            iArr4[0] = measuredWidth;
                                            iArr4[2] = measuredHeight;
                                        } else {
                                            i11 = 0;
                                            int[] iArr5 = eVar.f41377h;
                                            iArr5[0] = 0;
                                            iArr5[2] = 0;
                                        }
                                        if (z11) {
                                            int[] iArr6 = eVar.f41377h;
                                            iArr6[1] = measuredHeight;
                                            iArr6[3] = measuredWidth;
                                        } else {
                                            int[] iArr7 = eVar.f41377h;
                                            iArr7[1] = i11;
                                            iArr7[3] = i11;
                                        }
                                        i12 = eVar.f41391o;
                                        if (i12 > 0) {
                                            iMin = Math.max(i12, measuredWidth);
                                        } else {
                                            iMin = measuredWidth;
                                        }
                                        i13 = eVar.f41393p;
                                        if (i13 > 0) {
                                            iMin = Math.min(i13, iMin);
                                        }
                                        i14 = eVar.f41397r;
                                        if (i14 > 0) {
                                            iMin2 = Math.max(i14, measuredHeight);
                                        } else {
                                            iMin2 = measuredHeight;
                                        }
                                        i15 = eVar.f41399s;
                                        if (i15 > 0) {
                                            iMin2 = Math.min(i15, iMin2);
                                        }
                                        if (!z16 && z14) {
                                            iMin = (int) ((iMin2 * eVar.f41353Q) + 0.5f);
                                        } else if (z17 && z15) {
                                            iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                                        }
                                        if (measuredWidth == iMin || measuredHeight != iMin2) {
                                            if (measuredWidth != iMin) {
                                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                            }
                                            if (measuredHeight != iMin2) {
                                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                            }
                                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                            measuredWidth2 = view.getMeasuredWidth();
                                            measuredHeight2 = view.getMeasuredHeight();
                                            baseline = view.getBaseline();
                                        } else {
                                            measuredWidth2 = iMin;
                                            measuredHeight2 = iMin2;
                                            baseline = baseline2;
                                        }
                                        i16 = -1;
                                    }
                                    if (baseline != i16) {
                                        i17 = 1;
                                    } else {
                                        i17 = i11;
                                    }
                                    if (measuredWidth2 == aVar.f42177c || measuredHeight2 != aVar.f42178d) {
                                        z18 = 1;
                                    } else {
                                        z18 = i11;
                                    }
                                    aVar.f42183i = z18;
                                    if (bVar3.f15299Y) {
                                        z19 = 1;
                                    } else {
                                        z19 = i17;
                                    }
                                    if (z19 != 0 && baseline != -1 && eVar.n() != baseline) {
                                        aVar.f42183i = true;
                                    }
                                    aVar.f42179e = measuredWidth2;
                                    aVar.f42180f = measuredHeight2;
                                    aVar.f42182h = z19;
                                    aVar.f42181g = baseline;
                                }
                                childMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f15349g, i20 + eVar.N(), -1);
                                eVar.f41377h[3] = -1;
                                iMakeMeasureSpec2 = childMeasureSpec2;
                            } else {
                                childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f15349g, i20, -2);
                                eVar.f41377h[3] = -2;
                            }
                            iMakeMeasureSpec2 = childMeasureSpec;
                            z11 = true;
                            bVar = o0.e.b.MATCH_CONSTRAINT;
                            if (bVar4 == bVar) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (bVar5 == bVar) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            bVar2 = o0.e.b.MATCH_PARENT;
                            if (bVar5 != bVar2) {
                                z14 = true;
                            } else {
                                z14 = true;
                            }
                            if (bVar4 != bVar2) {
                                z15 = true;
                            } else {
                                z15 = true;
                            }
                            if (z12) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (z13) {
                                z17 = false;
                            } else {
                                z17 = false;
                            }
                            bVar3 = (b) view.getLayoutParams();
                            if (aVar.f42184j) {
                                if (view instanceof l) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                int baseline3 = view.getBaseline();
                                if (z10) {
                                    int[] iArr8 = eVar.f41377h;
                                    i11 = 0;
                                    iArr8[0] = measuredWidth;
                                    iArr8[2] = measuredHeight;
                                } else {
                                    i11 = 0;
                                    int[] iArr9 = eVar.f41377h;
                                    iArr9[0] = 0;
                                    iArr9[2] = 0;
                                }
                                if (z11) {
                                    int[] iArr10 = eVar.f41377h;
                                    iArr10[1] = measuredHeight;
                                    iArr10[3] = measuredWidth;
                                } else {
                                    int[] iArr11 = eVar.f41377h;
                                    iArr11[1] = i11;
                                    iArr11[3] = i11;
                                }
                                i12 = eVar.f41391o;
                                if (i12 > 0) {
                                    iMin = Math.max(i12, measuredWidth);
                                } else {
                                    iMin = measuredWidth;
                                }
                                i13 = eVar.f41393p;
                                if (i13 > 0) {
                                    iMin = Math.min(i13, iMin);
                                }
                                i14 = eVar.f41397r;
                                if (i14 > 0) {
                                    iMin2 = Math.max(i14, measuredHeight);
                                } else {
                                    iMin2 = measuredHeight;
                                }
                                i15 = eVar.f41399s;
                                if (i15 > 0) {
                                    iMin2 = Math.min(i15, iMin2);
                                }
                                if (!z16) {
                                    if (z17) {
                                        iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                                    }
                                } else if (z17) {
                                    iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                                }
                                if (measuredWidth == iMin) {
                                    if (measuredWidth != iMin) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                    }
                                    if (measuredHeight != iMin2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                } else {
                                    if (measuredWidth != iMin) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                    }
                                    if (measuredHeight != iMin2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                }
                                i16 = -1;
                            } else {
                                if (view instanceof l) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                int baseline4 = view.getBaseline();
                                if (z10) {
                                    int[] iArr12 = eVar.f41377h;
                                    i11 = 0;
                                    iArr12[0] = measuredWidth;
                                    iArr12[2] = measuredHeight;
                                } else {
                                    i11 = 0;
                                    int[] iArr13 = eVar.f41377h;
                                    iArr13[0] = 0;
                                    iArr13[2] = 0;
                                }
                                if (z11) {
                                    int[] iArr14 = eVar.f41377h;
                                    iArr14[1] = measuredHeight;
                                    iArr14[3] = measuredWidth;
                                } else {
                                    int[] iArr15 = eVar.f41377h;
                                    iArr15[1] = i11;
                                    iArr15[3] = i11;
                                }
                                i12 = eVar.f41391o;
                                if (i12 > 0) {
                                    iMin = Math.max(i12, measuredWidth);
                                } else {
                                    iMin = measuredWidth;
                                }
                                i13 = eVar.f41393p;
                                if (i13 > 0) {
                                    iMin = Math.min(i13, iMin);
                                }
                                i14 = eVar.f41397r;
                                if (i14 > 0) {
                                    iMin2 = Math.max(i14, measuredHeight);
                                } else {
                                    iMin2 = measuredHeight;
                                }
                                i15 = eVar.f41399s;
                                if (i15 > 0) {
                                    iMin2 = Math.min(i15, iMin2);
                                }
                                if (!z16) {
                                    if (z17) {
                                        iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                                    }
                                } else if (z17) {
                                    iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                                }
                                if (measuredWidth == iMin) {
                                    if (measuredWidth != iMin) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                    }
                                    if (measuredHeight != iMin2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                } else {
                                    if (measuredWidth != iMin) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                    }
                                    if (measuredHeight != iMin2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                }
                                i16 = -1;
                            }
                            if (baseline != i16) {
                                i17 = 1;
                            } else {
                                i17 = i11;
                            }
                            if (measuredWidth2 == aVar.f42177c) {
                                z18 = 1;
                            } else {
                                z18 = 1;
                            }
                            aVar.f42183i = z18;
                            if (bVar3.f15299Y) {
                                z19 = 1;
                            } else {
                                z19 = i17;
                            }
                            if (z19 != 0) {
                                aVar.f42183i = true;
                            }
                            aVar.f42179e = measuredWidth2;
                            aVar.f42180f = measuredHeight2;
                            aVar.f42182h = z19;
                            aVar.f42181g = baseline;
                        }
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i19, 1073741824);
                        eVar.f41377h[3] = i19;
                        z11 = false;
                        bVar = o0.e.b.MATCH_CONSTRAINT;
                        if (bVar4 == bVar) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (bVar5 == bVar) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        bVar2 = o0.e.b.MATCH_PARENT;
                        if (bVar5 != bVar2) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        if (bVar4 != bVar2) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (z12) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (z13) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        bVar3 = (b) view.getLayoutParams();
                        if (aVar.f42184j) {
                            if (view instanceof l) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            int baseline5 = view.getBaseline();
                            if (z10) {
                                int[] iArr16 = eVar.f41377h;
                                i11 = 0;
                                iArr16[0] = measuredWidth;
                                iArr16[2] = measuredHeight;
                            } else {
                                i11 = 0;
                                int[] iArr17 = eVar.f41377h;
                                iArr17[0] = 0;
                                iArr17[2] = 0;
                            }
                            if (z11) {
                                int[] iArr18 = eVar.f41377h;
                                iArr18[1] = measuredHeight;
                                iArr18[3] = measuredWidth;
                            } else {
                                int[] iArr19 = eVar.f41377h;
                                iArr19[1] = i11;
                                iArr19[3] = i11;
                            }
                            i12 = eVar.f41391o;
                            if (i12 > 0) {
                                iMin = Math.max(i12, measuredWidth);
                            } else {
                                iMin = measuredWidth;
                            }
                            i13 = eVar.f41393p;
                            if (i13 > 0) {
                                iMin = Math.min(i13, iMin);
                            }
                            i14 = eVar.f41397r;
                            if (i14 > 0) {
                                iMin2 = Math.max(i14, measuredHeight);
                            } else {
                                iMin2 = measuredHeight;
                            }
                            i15 = eVar.f41399s;
                            if (i15 > 0) {
                                iMin2 = Math.min(i15, iMin2);
                            }
                            if (!z16) {
                                if (z17) {
                                    iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                                }
                            } else if (z17) {
                                iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                            }
                            if (measuredWidth == iMin) {
                                if (measuredWidth != iMin) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                }
                                if (measuredHeight != iMin2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != iMin) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                }
                                if (measuredHeight != iMin2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                            i16 = -1;
                        } else {
                            if (view instanceof l) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            int baseline6 = view.getBaseline();
                            if (z10) {
                                int[] iArr110 = eVar.f41377h;
                                i11 = 0;
                                iArr110[0] = measuredWidth;
                                iArr110[2] = measuredHeight;
                            } else {
                                i11 = 0;
                                int[] iArr111 = eVar.f41377h;
                                iArr111[0] = 0;
                                iArr111[2] = 0;
                            }
                            if (z11) {
                                int[] iArr112 = eVar.f41377h;
                                iArr112[1] = measuredHeight;
                                iArr112[3] = measuredWidth;
                            } else {
                                int[] iArr113 = eVar.f41377h;
                                iArr113[1] = i11;
                                iArr113[3] = i11;
                            }
                            i12 = eVar.f41391o;
                            if (i12 > 0) {
                                iMin = Math.max(i12, measuredWidth);
                            } else {
                                iMin = measuredWidth;
                            }
                            i13 = eVar.f41393p;
                            if (i13 > 0) {
                                iMin = Math.min(i13, iMin);
                            }
                            i14 = eVar.f41397r;
                            if (i14 > 0) {
                                iMin2 = Math.max(i14, measuredHeight);
                            } else {
                                iMin2 = measuredHeight;
                            }
                            i15 = eVar.f41399s;
                            if (i15 > 0) {
                                iMin2 = Math.min(i15, iMin2);
                            }
                            if (!z16) {
                                if (z17) {
                                    iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                                }
                            } else if (z17) {
                                iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                            }
                            if (measuredWidth == iMin) {
                                if (measuredWidth != iMin) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                }
                                if (measuredHeight != iMin2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != iMin) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                }
                                if (measuredHeight != iMin2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                            i16 = -1;
                        }
                        if (baseline != i16) {
                            i17 = 1;
                        } else {
                            i17 = i11;
                        }
                        if (measuredWidth2 == aVar.f42177c) {
                            z18 = 1;
                        } else {
                            z18 = 1;
                        }
                        aVar.f42183i = z18;
                        if (bVar3.f15299Y) {
                            z19 = 1;
                        } else {
                            z19 = i17;
                        }
                        if (z19 != 0) {
                            aVar.f42183i = true;
                        }
                        aVar.f42179e = measuredWidth2;
                        aVar.f42180f = measuredHeight2;
                        aVar.f42182h = z19;
                        aVar.f42181g = baseline;
                    }
                }
                z10 = true;
                i10 = iArr2[bVar5.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 4) {
                                z11 = false;
                                iMakeMeasureSpec2 = 0;
                            } else {
                                childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f15349g, i20, -2);
                                if (eVar.f41387m == 1) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                iArr = eVar.f41377h;
                                iArr[3] = 0;
                                if (aVar.f42184j) {
                                    if (z20) {
                                    }
                                    if (z20) {
                                    }
                                    childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.v(), 1073741824);
                                }
                            }
                            bVar = o0.e.b.MATCH_CONSTRAINT;
                            if (bVar4 == bVar) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (bVar5 == bVar) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            bVar2 = o0.e.b.MATCH_PARENT;
                            if (bVar5 != bVar2) {
                                z14 = true;
                            } else {
                                z14 = true;
                            }
                            if (bVar4 != bVar2) {
                                z15 = true;
                            } else {
                                z15 = true;
                            }
                            if (z12) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            if (z13) {
                                z17 = false;
                            } else {
                                z17 = false;
                            }
                            bVar3 = (b) view.getLayoutParams();
                            if (aVar.f42184j) {
                                if (view instanceof l) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                int baseline7 = view.getBaseline();
                                if (z10) {
                                    int[] iArr114 = eVar.f41377h;
                                    i11 = 0;
                                    iArr114[0] = measuredWidth;
                                    iArr114[2] = measuredHeight;
                                } else {
                                    i11 = 0;
                                    int[] iArr115 = eVar.f41377h;
                                    iArr115[0] = 0;
                                    iArr115[2] = 0;
                                }
                                if (z11) {
                                    int[] iArr116 = eVar.f41377h;
                                    iArr116[1] = measuredHeight;
                                    iArr116[3] = measuredWidth;
                                } else {
                                    int[] iArr117 = eVar.f41377h;
                                    iArr117[1] = i11;
                                    iArr117[3] = i11;
                                }
                                i12 = eVar.f41391o;
                                if (i12 > 0) {
                                    iMin = Math.max(i12, measuredWidth);
                                } else {
                                    iMin = measuredWidth;
                                }
                                i13 = eVar.f41393p;
                                if (i13 > 0) {
                                    iMin = Math.min(i13, iMin);
                                }
                                i14 = eVar.f41397r;
                                if (i14 > 0) {
                                    iMin2 = Math.max(i14, measuredHeight);
                                } else {
                                    iMin2 = measuredHeight;
                                }
                                i15 = eVar.f41399s;
                                if (i15 > 0) {
                                    iMin2 = Math.min(i15, iMin2);
                                }
                                if (!z16) {
                                    if (z17) {
                                        iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                                    }
                                } else if (z17) {
                                    iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                                }
                                if (measuredWidth == iMin) {
                                    if (measuredWidth != iMin) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                    }
                                    if (measuredHeight != iMin2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                } else {
                                    if (measuredWidth != iMin) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                    }
                                    if (measuredHeight != iMin2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                }
                                i16 = -1;
                            } else {
                                if (view instanceof l) {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                } else {
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                int baseline8 = view.getBaseline();
                                if (z10) {
                                    int[] iArr118 = eVar.f41377h;
                                    i11 = 0;
                                    iArr118[0] = measuredWidth;
                                    iArr118[2] = measuredHeight;
                                } else {
                                    i11 = 0;
                                    int[] iArr119 = eVar.f41377h;
                                    iArr119[0] = 0;
                                    iArr119[2] = 0;
                                }
                                if (z11) {
                                    int[] iArr1110 = eVar.f41377h;
                                    iArr1110[1] = measuredHeight;
                                    iArr1110[3] = measuredWidth;
                                } else {
                                    int[] iArr1111 = eVar.f41377h;
                                    iArr1111[1] = i11;
                                    iArr1111[3] = i11;
                                }
                                i12 = eVar.f41391o;
                                if (i12 > 0) {
                                    iMin = Math.max(i12, measuredWidth);
                                } else {
                                    iMin = measuredWidth;
                                }
                                i13 = eVar.f41393p;
                                if (i13 > 0) {
                                    iMin = Math.min(i13, iMin);
                                }
                                i14 = eVar.f41397r;
                                if (i14 > 0) {
                                    iMin2 = Math.max(i14, measuredHeight);
                                } else {
                                    iMin2 = measuredHeight;
                                }
                                i15 = eVar.f41399s;
                                if (i15 > 0) {
                                    iMin2 = Math.min(i15, iMin2);
                                }
                                if (!z16) {
                                    if (z17) {
                                        iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                                    }
                                } else if (z17) {
                                    iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                                }
                                if (measuredWidth == iMin) {
                                    if (measuredWidth != iMin) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                    }
                                    if (measuredHeight != iMin2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                } else {
                                    if (measuredWidth != iMin) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                    }
                                    if (measuredHeight != iMin2) {
                                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                    }
                                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                }
                                i16 = -1;
                            }
                            if (baseline != i16) {
                                i17 = 1;
                            } else {
                                i17 = i11;
                            }
                            if (measuredWidth2 == aVar.f42177c) {
                                z18 = 1;
                            } else {
                                z18 = 1;
                            }
                            aVar.f42183i = z18;
                            if (bVar3.f15299Y) {
                                z19 = 1;
                            } else {
                                z19 = i17;
                            }
                            if (z19 != 0) {
                                aVar.f42183i = true;
                            }
                            aVar.f42179e = measuredWidth2;
                            aVar.f42180f = measuredHeight2;
                            aVar.f42182h = z19;
                            aVar.f42181g = baseline;
                        }
                        childMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f15349g, i20 + eVar.N(), -1);
                        eVar.f41377h[3] = -1;
                        iMakeMeasureSpec2 = childMeasureSpec2;
                    } else {
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f15349g, i20, -2);
                        eVar.f41377h[3] = -2;
                    }
                    iMakeMeasureSpec2 = childMeasureSpec;
                    z11 = true;
                    bVar = o0.e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (bVar5 == bVar) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    bVar2 = o0.e.b.MATCH_PARENT;
                    if (bVar5 != bVar2) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (bVar4 != bVar2) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    if (z12) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    if (z13) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    bVar3 = (b) view.getLayoutParams();
                    if (aVar.f42184j) {
                        if (view instanceof l) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        int baseline9 = view.getBaseline();
                        if (z10) {
                            int[] iArr1112 = eVar.f41377h;
                            i11 = 0;
                            iArr1112[0] = measuredWidth;
                            iArr1112[2] = measuredHeight;
                        } else {
                            i11 = 0;
                            int[] iArr1113 = eVar.f41377h;
                            iArr1113[0] = 0;
                            iArr1113[2] = 0;
                        }
                        if (z11) {
                            int[] iArr1114 = eVar.f41377h;
                            iArr1114[1] = measuredHeight;
                            iArr1114[3] = measuredWidth;
                        } else {
                            int[] iArr1115 = eVar.f41377h;
                            iArr1115[1] = i11;
                            iArr1115[3] = i11;
                        }
                        i12 = eVar.f41391o;
                        if (i12 > 0) {
                            iMin = Math.max(i12, measuredWidth);
                        } else {
                            iMin = measuredWidth;
                        }
                        i13 = eVar.f41393p;
                        if (i13 > 0) {
                            iMin = Math.min(i13, iMin);
                        }
                        i14 = eVar.f41397r;
                        if (i14 > 0) {
                            iMin2 = Math.max(i14, measuredHeight);
                        } else {
                            iMin2 = measuredHeight;
                        }
                        i15 = eVar.f41399s;
                        if (i15 > 0) {
                            iMin2 = Math.min(i15, iMin2);
                        }
                        if (!z16) {
                            if (z17) {
                                iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                            }
                        } else if (z17) {
                            iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                        }
                        if (measuredWidth == iMin) {
                            if (measuredWidth != iMin) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                            }
                            if (measuredHeight != iMin2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != iMin) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                            }
                            if (measuredHeight != iMin2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                        i16 = -1;
                    } else {
                        if (view instanceof l) {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        }
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        int baseline10 = view.getBaseline();
                        if (z10) {
                            int[] iArr1116 = eVar.f41377h;
                            i11 = 0;
                            iArr1116[0] = measuredWidth;
                            iArr1116[2] = measuredHeight;
                        } else {
                            i11 = 0;
                            int[] iArr1117 = eVar.f41377h;
                            iArr1117[0] = 0;
                            iArr1117[2] = 0;
                        }
                        if (z11) {
                            int[] iArr1118 = eVar.f41377h;
                            iArr1118[1] = measuredHeight;
                            iArr1118[3] = measuredWidth;
                        } else {
                            int[] iArr1119 = eVar.f41377h;
                            iArr1119[1] = i11;
                            iArr1119[3] = i11;
                        }
                        i12 = eVar.f41391o;
                        if (i12 > 0) {
                            iMin = Math.max(i12, measuredWidth);
                        } else {
                            iMin = measuredWidth;
                        }
                        i13 = eVar.f41393p;
                        if (i13 > 0) {
                            iMin = Math.min(i13, iMin);
                        }
                        i14 = eVar.f41397r;
                        if (i14 > 0) {
                            iMin2 = Math.max(i14, measuredHeight);
                        } else {
                            iMin2 = measuredHeight;
                        }
                        i15 = eVar.f41399s;
                        if (i15 > 0) {
                            iMin2 = Math.min(i15, iMin2);
                        }
                        if (!z16) {
                            if (z17) {
                                iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                            }
                        } else if (z17) {
                            iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                        }
                        if (measuredWidth == iMin) {
                            if (measuredWidth != iMin) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                            }
                            if (measuredHeight != iMin2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        } else {
                            if (measuredWidth != iMin) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                            }
                            if (measuredHeight != iMin2) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                        i16 = -1;
                    }
                    if (baseline != i16) {
                        i17 = 1;
                    } else {
                        i17 = i11;
                    }
                    if (measuredWidth2 == aVar.f42177c) {
                        z18 = 1;
                    } else {
                        z18 = 1;
                    }
                    aVar.f42183i = z18;
                    if (bVar3.f15299Y) {
                        z19 = 1;
                    } else {
                        z19 = i17;
                    }
                    if (z19 != 0) {
                        aVar.f42183i = true;
                    }
                    aVar.f42179e = measuredWidth2;
                    aVar.f42180f = measuredHeight2;
                    aVar.f42182h = z19;
                    aVar.f42181g = baseline;
                }
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i19, 1073741824);
                eVar.f41377h[3] = i19;
                z11 = false;
                bVar = o0.e.b.MATCH_CONSTRAINT;
                if (bVar4 == bVar) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (bVar5 == bVar) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                bVar2 = o0.e.b.MATCH_PARENT;
                if (bVar5 != bVar2) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (bVar4 != bVar2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z13) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                bVar3 = (b) view.getLayoutParams();
                if (aVar.f42184j) {
                    if (view instanceof l) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline11 = view.getBaseline();
                    if (z10) {
                        int[] iArr11110 = eVar.f41377h;
                        i11 = 0;
                        iArr11110[0] = measuredWidth;
                        iArr11110[2] = measuredHeight;
                    } else {
                        i11 = 0;
                        int[] iArr11111 = eVar.f41377h;
                        iArr11111[0] = 0;
                        iArr11111[2] = 0;
                    }
                    if (z11) {
                        int[] iArr11112 = eVar.f41377h;
                        iArr11112[1] = measuredHeight;
                        iArr11112[3] = measuredWidth;
                    } else {
                        int[] iArr11113 = eVar.f41377h;
                        iArr11113[1] = i11;
                        iArr11113[3] = i11;
                    }
                    i12 = eVar.f41391o;
                    if (i12 > 0) {
                        iMin = Math.max(i12, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i13 = eVar.f41393p;
                    if (i13 > 0) {
                        iMin = Math.min(i13, iMin);
                    }
                    i14 = eVar.f41397r;
                    if (i14 > 0) {
                        iMin2 = Math.max(i14, measuredHeight);
                    } else {
                        iMin2 = measuredHeight;
                    }
                    i15 = eVar.f41399s;
                    if (i15 > 0) {
                        iMin2 = Math.min(i15, iMin2);
                    }
                    if (!z16) {
                        if (z17) {
                            iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                        }
                    } else if (z17) {
                        iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                    }
                    if (measuredWidth == iMin) {
                        if (measuredWidth != iMin) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                        }
                        if (measuredHeight != iMin2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != iMin) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                        }
                        if (measuredHeight != iMin2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                    i16 = -1;
                } else {
                    if (view instanceof l) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline12 = view.getBaseline();
                    if (z10) {
                        int[] iArr11114 = eVar.f41377h;
                        i11 = 0;
                        iArr11114[0] = measuredWidth;
                        iArr11114[2] = measuredHeight;
                    } else {
                        i11 = 0;
                        int[] iArr11115 = eVar.f41377h;
                        iArr11115[0] = 0;
                        iArr11115[2] = 0;
                    }
                    if (z11) {
                        int[] iArr11116 = eVar.f41377h;
                        iArr11116[1] = measuredHeight;
                        iArr11116[3] = measuredWidth;
                    } else {
                        int[] iArr11117 = eVar.f41377h;
                        iArr11117[1] = i11;
                        iArr11117[3] = i11;
                    }
                    i12 = eVar.f41391o;
                    if (i12 > 0) {
                        iMin = Math.max(i12, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i13 = eVar.f41393p;
                    if (i13 > 0) {
                        iMin = Math.min(i13, iMin);
                    }
                    i14 = eVar.f41397r;
                    if (i14 > 0) {
                        iMin2 = Math.max(i14, measuredHeight);
                    } else {
                        iMin2 = measuredHeight;
                    }
                    i15 = eVar.f41399s;
                    if (i15 > 0) {
                        iMin2 = Math.min(i15, iMin2);
                    }
                    if (!z16) {
                        if (z17) {
                            iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                        }
                    } else if (z17) {
                        iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                    }
                    if (measuredWidth == iMin) {
                        if (measuredWidth != iMin) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                        }
                        if (measuredHeight != iMin2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != iMin) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                        }
                        if (measuredHeight != iMin2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                    i16 = -1;
                }
                if (baseline != i16) {
                    i17 = 1;
                } else {
                    i17 = i11;
                }
                if (measuredWidth2 == aVar.f42177c) {
                    z18 = 1;
                } else {
                    z18 = 1;
                }
                aVar.f42183i = z18;
                if (bVar3.f15299Y) {
                    z19 = 1;
                } else {
                    z19 = i17;
                }
                if (z19 != 0) {
                    aVar.f42183i = true;
                }
                aVar.f42179e = measuredWidth2;
                aVar.f42180f = measuredHeight2;
                aVar.f42182h = z19;
                aVar.f42181g = baseline;
            }
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
            eVar.f41377h[2] = i18;
            iMakeMeasureSpec = iMakeMeasureSpec3;
            z10 = false;
            i10 = iArr2[bVar5.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            z11 = false;
                            iMakeMeasureSpec2 = 0;
                        } else {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f15349g, i20, -2);
                            if (eVar.f41387m == 1) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            iArr = eVar.f41377h;
                            iArr[3] = 0;
                            if (aVar.f42184j) {
                                if (z20) {
                                }
                                if (z20) {
                                }
                                childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.v(), 1073741824);
                            }
                        }
                        bVar = o0.e.b.MATCH_CONSTRAINT;
                        if (bVar4 == bVar) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (bVar5 == bVar) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        bVar2 = o0.e.b.MATCH_PARENT;
                        if (bVar5 != bVar2) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        if (bVar4 != bVar2) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (z12) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        if (z13) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        bVar3 = (b) view.getLayoutParams();
                        if (aVar.f42184j) {
                            if (view instanceof l) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            int baseline13 = view.getBaseline();
                            if (z10) {
                                int[] iArr11118 = eVar.f41377h;
                                i11 = 0;
                                iArr11118[0] = measuredWidth;
                                iArr11118[2] = measuredHeight;
                            } else {
                                i11 = 0;
                                int[] iArr11119 = eVar.f41377h;
                                iArr11119[0] = 0;
                                iArr11119[2] = 0;
                            }
                            if (z11) {
                                int[] iArr111110 = eVar.f41377h;
                                iArr111110[1] = measuredHeight;
                                iArr111110[3] = measuredWidth;
                            } else {
                                int[] iArr111111 = eVar.f41377h;
                                iArr111111[1] = i11;
                                iArr111111[3] = i11;
                            }
                            i12 = eVar.f41391o;
                            if (i12 > 0) {
                                iMin = Math.max(i12, measuredWidth);
                            } else {
                                iMin = measuredWidth;
                            }
                            i13 = eVar.f41393p;
                            if (i13 > 0) {
                                iMin = Math.min(i13, iMin);
                            }
                            i14 = eVar.f41397r;
                            if (i14 > 0) {
                                iMin2 = Math.max(i14, measuredHeight);
                            } else {
                                iMin2 = measuredHeight;
                            }
                            i15 = eVar.f41399s;
                            if (i15 > 0) {
                                iMin2 = Math.min(i15, iMin2);
                            }
                            if (!z16) {
                                if (z17) {
                                    iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                                }
                            } else if (z17) {
                                iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                            }
                            if (measuredWidth == iMin) {
                                if (measuredWidth != iMin) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                }
                                if (measuredHeight != iMin2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != iMin) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                }
                                if (measuredHeight != iMin2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                            i16 = -1;
                        } else {
                            if (view instanceof l) {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            } else {
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                            }
                            measuredWidth = view.getMeasuredWidth();
                            measuredHeight = view.getMeasuredHeight();
                            int baseline14 = view.getBaseline();
                            if (z10) {
                                int[] iArr111112 = eVar.f41377h;
                                i11 = 0;
                                iArr111112[0] = measuredWidth;
                                iArr111112[2] = measuredHeight;
                            } else {
                                i11 = 0;
                                int[] iArr111113 = eVar.f41377h;
                                iArr111113[0] = 0;
                                iArr111113[2] = 0;
                            }
                            if (z11) {
                                int[] iArr111114 = eVar.f41377h;
                                iArr111114[1] = measuredHeight;
                                iArr111114[3] = measuredWidth;
                            } else {
                                int[] iArr111115 = eVar.f41377h;
                                iArr111115[1] = i11;
                                iArr111115[3] = i11;
                            }
                            i12 = eVar.f41391o;
                            if (i12 > 0) {
                                iMin = Math.max(i12, measuredWidth);
                            } else {
                                iMin = measuredWidth;
                            }
                            i13 = eVar.f41393p;
                            if (i13 > 0) {
                                iMin = Math.min(i13, iMin);
                            }
                            i14 = eVar.f41397r;
                            if (i14 > 0) {
                                iMin2 = Math.max(i14, measuredHeight);
                            } else {
                                iMin2 = measuredHeight;
                            }
                            i15 = eVar.f41399s;
                            if (i15 > 0) {
                                iMin2 = Math.min(i15, iMin2);
                            }
                            if (!z16) {
                                if (z17) {
                                    iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                                }
                            } else if (z17) {
                                iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                            }
                            if (measuredWidth == iMin) {
                                if (measuredWidth != iMin) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                }
                                if (measuredHeight != iMin2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            } else {
                                if (measuredWidth != iMin) {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                                }
                                if (measuredHeight != iMin2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                                }
                                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                                measuredWidth2 = view.getMeasuredWidth();
                                measuredHeight2 = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                            }
                            i16 = -1;
                        }
                        if (baseline != i16) {
                            i17 = 1;
                        } else {
                            i17 = i11;
                        }
                        if (measuredWidth2 == aVar.f42177c) {
                            z18 = 1;
                        } else {
                            z18 = 1;
                        }
                        aVar.f42183i = z18;
                        if (bVar3.f15299Y) {
                            z19 = 1;
                        } else {
                            z19 = i17;
                        }
                        if (z19 != 0) {
                            aVar.f42183i = true;
                        }
                        aVar.f42179e = measuredWidth2;
                        aVar.f42180f = measuredHeight2;
                        aVar.f42182h = z19;
                        aVar.f42181g = baseline;
                    }
                    childMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f15349g, i20 + eVar.N(), -1);
                    eVar.f41377h[3] = -1;
                    iMakeMeasureSpec2 = childMeasureSpec2;
                } else {
                    childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f15349g, i20, -2);
                    eVar.f41377h[3] = -2;
                }
                iMakeMeasureSpec2 = childMeasureSpec;
                z11 = true;
                bVar = o0.e.b.MATCH_CONSTRAINT;
                if (bVar4 == bVar) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (bVar5 == bVar) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                bVar2 = o0.e.b.MATCH_PARENT;
                if (bVar5 != bVar2) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (bVar4 != bVar2) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z13) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                bVar3 = (b) view.getLayoutParams();
                if (aVar.f42184j) {
                    if (view instanceof l) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline15 = view.getBaseline();
                    if (z10) {
                        int[] iArr111116 = eVar.f41377h;
                        i11 = 0;
                        iArr111116[0] = measuredWidth;
                        iArr111116[2] = measuredHeight;
                    } else {
                        i11 = 0;
                        int[] iArr111117 = eVar.f41377h;
                        iArr111117[0] = 0;
                        iArr111117[2] = 0;
                    }
                    if (z11) {
                        int[] iArr111118 = eVar.f41377h;
                        iArr111118[1] = measuredHeight;
                        iArr111118[3] = measuredWidth;
                    } else {
                        int[] iArr111119 = eVar.f41377h;
                        iArr111119[1] = i11;
                        iArr111119[3] = i11;
                    }
                    i12 = eVar.f41391o;
                    if (i12 > 0) {
                        iMin = Math.max(i12, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i13 = eVar.f41393p;
                    if (i13 > 0) {
                        iMin = Math.min(i13, iMin);
                    }
                    i14 = eVar.f41397r;
                    if (i14 > 0) {
                        iMin2 = Math.max(i14, measuredHeight);
                    } else {
                        iMin2 = measuredHeight;
                    }
                    i15 = eVar.f41399s;
                    if (i15 > 0) {
                        iMin2 = Math.min(i15, iMin2);
                    }
                    if (!z16) {
                        if (z17) {
                            iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                        }
                    } else if (z17) {
                        iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                    }
                    if (measuredWidth == iMin) {
                        if (measuredWidth != iMin) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                        }
                        if (measuredHeight != iMin2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != iMin) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                        }
                        if (measuredHeight != iMin2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                    i16 = -1;
                } else {
                    if (view instanceof l) {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    } else {
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    }
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline16 = view.getBaseline();
                    if (z10) {
                        int[] iArr1111110 = eVar.f41377h;
                        i11 = 0;
                        iArr1111110[0] = measuredWidth;
                        iArr1111110[2] = measuredHeight;
                    } else {
                        i11 = 0;
                        int[] iArr1111111 = eVar.f41377h;
                        iArr1111111[0] = 0;
                        iArr1111111[2] = 0;
                    }
                    if (z11) {
                        int[] iArr1111112 = eVar.f41377h;
                        iArr1111112[1] = measuredHeight;
                        iArr1111112[3] = measuredWidth;
                    } else {
                        int[] iArr1111113 = eVar.f41377h;
                        iArr1111113[1] = i11;
                        iArr1111113[3] = i11;
                    }
                    i12 = eVar.f41391o;
                    if (i12 > 0) {
                        iMin = Math.max(i12, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i13 = eVar.f41393p;
                    if (i13 > 0) {
                        iMin = Math.min(i13, iMin);
                    }
                    i14 = eVar.f41397r;
                    if (i14 > 0) {
                        iMin2 = Math.max(i14, measuredHeight);
                    } else {
                        iMin2 = measuredHeight;
                    }
                    i15 = eVar.f41399s;
                    if (i15 > 0) {
                        iMin2 = Math.min(i15, iMin2);
                    }
                    if (!z16) {
                        if (z17) {
                            iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                        }
                    } else if (z17) {
                        iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                    }
                    if (measuredWidth == iMin) {
                        if (measuredWidth != iMin) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                        }
                        if (measuredHeight != iMin2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    } else {
                        if (measuredWidth != iMin) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                        }
                        if (measuredHeight != iMin2) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                        }
                        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                    }
                    i16 = -1;
                }
                if (baseline != i16) {
                    i17 = 1;
                } else {
                    i17 = i11;
                }
                if (measuredWidth2 == aVar.f42177c) {
                    z18 = 1;
                } else {
                    z18 = 1;
                }
                aVar.f42183i = z18;
                if (bVar3.f15299Y) {
                    z19 = 1;
                } else {
                    z19 = i17;
                }
                if (z19 != 0) {
                    aVar.f42183i = true;
                }
                aVar.f42179e = measuredWidth2;
                aVar.f42180f = measuredHeight2;
                aVar.f42182h = z19;
                aVar.f42181g = baseline;
            }
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i19, 1073741824);
            eVar.f41377h[3] = i19;
            z11 = false;
            bVar = o0.e.b.MATCH_CONSTRAINT;
            if (bVar4 == bVar) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (bVar5 == bVar) {
                z13 = true;
            } else {
                z13 = false;
            }
            bVar2 = o0.e.b.MATCH_PARENT;
            if (bVar5 != bVar2) {
                z14 = true;
            } else {
                z14 = true;
            }
            if (bVar4 != bVar2) {
                z15 = true;
            } else {
                z15 = true;
            }
            if (z12) {
                z16 = false;
            } else {
                z16 = false;
            }
            if (z13) {
                z17 = false;
            } else {
                z17 = false;
            }
            bVar3 = (b) view.getLayoutParams();
            if (aVar.f42184j) {
                if (view instanceof l) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline17 = view.getBaseline();
                if (z10) {
                    int[] iArr1111114 = eVar.f41377h;
                    i11 = 0;
                    iArr1111114[0] = measuredWidth;
                    iArr1111114[2] = measuredHeight;
                } else {
                    i11 = 0;
                    int[] iArr1111115 = eVar.f41377h;
                    iArr1111115[0] = 0;
                    iArr1111115[2] = 0;
                }
                if (z11) {
                    int[] iArr1111116 = eVar.f41377h;
                    iArr1111116[1] = measuredHeight;
                    iArr1111116[3] = measuredWidth;
                } else {
                    int[] iArr1111117 = eVar.f41377h;
                    iArr1111117[1] = i11;
                    iArr1111117[3] = i11;
                }
                i12 = eVar.f41391o;
                if (i12 > 0) {
                    iMin = Math.max(i12, measuredWidth);
                } else {
                    iMin = measuredWidth;
                }
                i13 = eVar.f41393p;
                if (i13 > 0) {
                    iMin = Math.min(i13, iMin);
                }
                i14 = eVar.f41397r;
                if (i14 > 0) {
                    iMin2 = Math.max(i14, measuredHeight);
                } else {
                    iMin2 = measuredHeight;
                }
                i15 = eVar.f41399s;
                if (i15 > 0) {
                    iMin2 = Math.min(i15, iMin2);
                }
                if (!z16) {
                    if (z17) {
                        iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                    }
                } else if (z17) {
                    iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                }
                if (measuredWidth == iMin) {
                    if (measuredWidth != iMin) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                    }
                    if (measuredHeight != iMin2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != iMin) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                    }
                    if (measuredHeight != iMin2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i16 = -1;
            } else {
                if (view instanceof l) {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline18 = view.getBaseline();
                if (z10) {
                    int[] iArr1111118 = eVar.f41377h;
                    i11 = 0;
                    iArr1111118[0] = measuredWidth;
                    iArr1111118[2] = measuredHeight;
                } else {
                    i11 = 0;
                    int[] iArr1111119 = eVar.f41377h;
                    iArr1111119[0] = 0;
                    iArr1111119[2] = 0;
                }
                if (z11) {
                    int[] iArr11111110 = eVar.f41377h;
                    iArr11111110[1] = measuredHeight;
                    iArr11111110[3] = measuredWidth;
                } else {
                    int[] iArr11111111 = eVar.f41377h;
                    iArr11111111[1] = i11;
                    iArr11111111[3] = i11;
                }
                i12 = eVar.f41391o;
                if (i12 > 0) {
                    iMin = Math.max(i12, measuredWidth);
                } else {
                    iMin = measuredWidth;
                }
                i13 = eVar.f41393p;
                if (i13 > 0) {
                    iMin = Math.min(i13, iMin);
                }
                i14 = eVar.f41397r;
                if (i14 > 0) {
                    iMin2 = Math.max(i14, measuredHeight);
                } else {
                    iMin2 = measuredHeight;
                }
                i15 = eVar.f41399s;
                if (i15 > 0) {
                    iMin2 = Math.min(i15, iMin2);
                }
                if (!z16) {
                    if (z17) {
                        iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                    }
                } else if (z17) {
                    iMin2 = (int) ((iMin / eVar.f41353Q) + 0.5f);
                }
                if (measuredWidth == iMin) {
                    if (measuredWidth != iMin) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                    }
                    if (measuredHeight != iMin2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != iMin) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                    }
                    if (measuredHeight != iMin2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i16 = -1;
            }
            if (baseline != i16) {
                i17 = 1;
            } else {
                i17 = i11;
            }
            if (measuredWidth2 == aVar.f42177c) {
                z18 = 1;
            } else {
                z18 = 1;
            }
            aVar.f42183i = z18;
            if (bVar3.f15299Y) {
                z19 = 1;
            } else {
                z19 = i17;
            }
            if (z19 != 0) {
                aVar.f42183i = true;
            }
            aVar.f42179e = measuredWidth2;
            aVar.f42180f = measuredHeight2;
            aVar.f42182h = z19;
            aVar.f42181g = baseline;
        }

        public void c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f15344b = i12;
            this.f15345c = i13;
            this.f15346d = i14;
            this.f15347e = i15;
            this.f15348f = i10;
            this.f15349g = i11;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15267q = new SparseArray<>();
        this.f15268u = new ArrayList<>(4);
        this.f15269v = new p220o0.f();
        this.f15270w = 0;
        this.f15271x = 0;
        this.f15272y = Integer.MAX_VALUE;
        this.f15273z = Integer.MAX_VALUE;
        this.f15251A = true;
        this.f15252B = 263;
        this.f15253C = null;
        this.f15254D = null;
        this.f15255E = -1;
        this.f15256F = new HashMap<>();
        this.f15257G = -1;
        this.f15258H = -1;
        this.f15259I = -1;
        this.f15260J = -1;
        this.f15261K = 0;
        this.f15262L = 0;
        this.f15263M = new SparseArray<>();
        this.f15264N = new c(this);
        this.f15265O = 0;
        this.f15266P = 0;
        j(attributeSet, 0, 0);
    }

    private final p220o0.e g(int i10) {
        if (i10 == 0) {
            return this.f15269v;
        }
        View viewFindViewById = this.f15267q.get(i10);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i10)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f15269v;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((b) viewFindViewById.getLayoutParams()).f15328n0;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    private void j(AttributeSet attributeSet, int i10, int i11) {
        this.f15269v.c0(this);
        this.f15269v.f1(this.f15264N);
        this.f15267q.put(getId(), this);
        this.f15253C = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, k.f15677a1, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == k.f15747k1) {
                    this.f15270w = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f15270w);
                } else if (index == k.f15754l1) {
                    this.f15271x = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f15271x);
                } else if (index == k.f15733i1) {
                    this.f15272y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f15272y);
                } else if (index == k.f15740j1) {
                    this.f15273z = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f15273z);
                } else if (index == k.f15588L2) {
                    this.f15252B = typedArrayObtainStyledAttributes.getInt(index, this.f15252B);
                } else if (index == k.f15593M1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            m(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f15254D = null;
                        }
                    }
                } else if (index == k.f15803s1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        e eVar = new e();
                        this.f15253C = eVar;
                        eVar.l(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f15253C = null;
                    }
                    this.f15255E = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f15269v.g1(this.f15252B);
    }

    private void l() {
        this.f15251A = true;
        this.f15257G = -1;
        this.f15258H = -1;
        this.f15259I = -1;
        this.f15260J = -1;
        this.f15261K = 0;
        this.f15262L = 0;
    }

    private void p() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            p220o0.e eVarI = i(getChildAt(i10));
            if (eVarI != null) {
                eVarI.Y();
            }
        }
        if (zIsInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    q(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    g(childAt.getId()).d0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f15255E != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt2 = getChildAt(i12);
                if (childAt2.getId() == this.f15255E && (childAt2 instanceof f)) {
                    this.f15253C = ((f) childAt2).getConstraintSet();
                }
            }
        }
        e eVar = this.f15253C;
        if (eVar != null) {
            eVar.d(this, true);
        }
        this.f15269v.M0();
        int size = this.f15268u.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                this.f15268u.get(i13).l(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt3 = getChildAt(i14);
            if (childAt3 instanceof i) {
                ((i) childAt3).b(this);
            }
        }
        this.f15263M.clear();
        this.f15263M.put(0, this.f15269v);
        this.f15263M.put(getId(), this.f15269v);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt4 = getChildAt(i15);
            this.f15263M.put(childAt4.getId(), i(childAt4));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt5 = getChildAt(i16);
            p220o0.e eVarI2 = i(childAt5);
            if (eVarI2 != null) {
                b bVar = (b) childAt5.getLayoutParams();
                this.f15269v.b(eVarI2);
                c(zIsInEditMode, childAt5, eVarI2, bVar, this.f15263M);
            }
        }
    }

    private boolean s() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (getChildAt(i10).isLayoutRequested()) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            p();
        }
        return z10;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
    }

    protected void c(boolean z10, View view, p220o0.e eVar, b bVar, SparseArray<p220o0.e> sparseArray) {
        float f10;
        p220o0.e eVar2;
        p220o0.e eVar3;
        p220o0.e eVar4;
        p220o0.e eVar5;
        int i10;
        bVar.a();
        bVar.f15330o0 = false;
        eVar.D0(view.getVisibility());
        if (bVar.f15304b0) {
            eVar.p0(true);
            eVar.D0(8);
        }
        eVar.c0(view);
        if (view instanceof androidx.constraintlayout.widget.c) {
            ((androidx.constraintlayout.widget.c) view).h(eVar, this.f15269v.a1());
        }
        if (bVar.f15300Z) {
            p220o0.h hVar = (p220o0.h) eVar;
            int i11 = bVar.f15322k0;
            int i12 = bVar.f15324l0;
            float f11 = bVar.f15326m0;
            if (f11 != -1.0f) {
                hVar.Q0(f11);
                return;
            } else if (i11 != -1) {
                hVar.O0(i11);
                return;
            } else {
                if (i12 != -1) {
                    hVar.P0(i12);
                    return;
                }
                return;
            }
        }
        int i13 = bVar.f15308d0;
        int i14 = bVar.f15310e0;
        int i15 = bVar.f15312f0;
        int i16 = bVar.f15314g0;
        int i17 = bVar.f15316h0;
        int i18 = bVar.f15318i0;
        float f12 = bVar.f15320j0;
        int i19 = bVar.f15325m;
        if (i19 != -1) {
            p220o0.e eVar6 = sparseArray.get(i19);
            if (eVar6 != null) {
                eVar.k(eVar6, bVar.f15329o, bVar.f15327n);
            }
        } else {
            if (i13 != -1) {
                p220o0.e eVar7 = sparseArray.get(i13);
                if (eVar7 != null) {
                    o0.d.b bVar2 = o0.d.b.LEFT;
                    f10 = f12;
                    eVar.T(bVar2, eVar7, bVar2, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
                } else {
                    f10 = f12;
                }
            } else {
                f10 = f12;
                if (i14 != -1 && (eVar2 = sparseArray.get(i14)) != null) {
                    eVar.T(o0.d.b.LEFT, eVar2, o0.d.b.RIGHT, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
                }
            }
            if (i15 != -1) {
                p220o0.e eVar8 = sparseArray.get(i15);
                if (eVar8 != null) {
                    eVar.T(o0.d.b.RIGHT, eVar8, o0.d.b.LEFT, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i18);
                }
            } else if (i16 != -1 && (eVar3 = sparseArray.get(i16)) != null) {
                o0.d.b bVar3 = o0.d.b.RIGHT;
                eVar.T(bVar3, eVar3, bVar3, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i18);
            }
            int i20 = bVar.f15315h;
            if (i20 != -1) {
                p220o0.e eVar9 = sparseArray.get(i20);
                if (eVar9 != null) {
                    o0.d.b bVar4 = o0.d.b.TOP;
                    eVar.T(bVar4, eVar9, bVar4, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f15336u);
                }
            } else {
                int i21 = bVar.f15317i;
                if (i21 != -1 && (eVar4 = sparseArray.get(i21)) != null) {
                    eVar.T(o0.d.b.TOP, eVar4, o0.d.b.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f15336u);
                }
            }
            int i22 = bVar.f15319j;
            if (i22 != -1) {
                p220o0.e eVar10 = sparseArray.get(i22);
                if (eVar10 != null) {
                    eVar.T(o0.d.b.BOTTOM, eVar10, o0.d.b.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f15338w);
                }
            } else {
                int i23 = bVar.f15321k;
                if (i23 != -1 && (eVar5 = sparseArray.get(i23)) != null) {
                    o0.d.b bVar5 = o0.d.b.BOTTOM;
                    eVar.T(bVar5, eVar5, bVar5, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f15338w);
                }
            }
            int i24 = bVar.f15323l;
            if (i24 != -1) {
                View view2 = this.f15267q.get(i24);
                p220o0.e eVar11 = sparseArray.get(bVar.f15323l);
                if (eVar11 != null && view2 != null && (view2.getLayoutParams() instanceof b)) {
                    b bVar6 = (b) view2.getLayoutParams();
                    bVar.f15299Y = true;
                    bVar6.f15299Y = true;
                    o0.d.b bVar7 = o0.d.b.BASELINE;
                    eVar.m(bVar7).b(eVar11.m(bVar7), 0, -1, true);
                    eVar.g0(true);
                    bVar6.f15328n0.g0(true);
                    eVar.m(o0.d.b.TOP).l();
                    eVar.m(o0.d.b.BOTTOM).l();
                }
            }
            float f13 = f10;
            if (f13 >= 0.0f) {
                eVar.i0(f13);
            }
            float f14 = bVar.f15275A;
            if (f14 >= 0.0f) {
                eVar.x0(f14);
            }
        }
        if (z10 && ((i10 = bVar.f15291Q) != -1 || bVar.f15292R != -1)) {
            eVar.v0(i10, bVar.f15292R);
        }
        if (bVar.f15297W) {
            eVar.l0(o0.e.b.FIXED);
            eVar.E0(((ViewGroup.MarginLayoutParams) bVar).width);
            if (((ViewGroup.MarginLayoutParams) bVar).width == -2) {
                eVar.l0(o0.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).width == -1) {
            if (bVar.f15294T) {
                eVar.l0(o0.e.b.MATCH_CONSTRAINT);
            } else {
                eVar.l0(o0.e.b.MATCH_PARENT);
            }
            eVar.m(o0.d.b.LEFT).f41322e = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            eVar.m(o0.d.b.RIGHT).f41322e = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        } else {
            eVar.l0(o0.e.b.MATCH_CONSTRAINT);
            eVar.E0(0);
        }
        if (bVar.f15298X) {
            eVar.A0(o0.e.b.FIXED);
            eVar.h0(((ViewGroup.MarginLayoutParams) bVar).height);
            if (((ViewGroup.MarginLayoutParams) bVar).height == -2) {
                eVar.A0(o0.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).height == -1) {
            if (bVar.f15295U) {
                eVar.A0(o0.e.b.MATCH_CONSTRAINT);
            } else {
                eVar.A0(o0.e.b.MATCH_PARENT);
            }
            eVar.m(o0.d.b.TOP).f41322e = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            eVar.m(o0.d.b.BOTTOM).f41322e = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        } else {
            eVar.A0(o0.e.b.MATCH_CONSTRAINT);
            eVar.h0(0);
        }
        eVar.e0(bVar.f15276B);
        eVar.n0(bVar.f15279E);
        eVar.C0(bVar.f15280F);
        eVar.j0(bVar.f15281G);
        eVar.y0(bVar.f15282H);
        eVar.m0(bVar.f15283I, bVar.f15285K, bVar.f15287M, bVar.f15289O);
        eVar.B0(bVar.f15284J, bVar.f15286L, bVar.f15288N, bVar.f15290P);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.c> arrayList = this.f15268u;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.f15268u.get(i10).k(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public Object f(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.f15256F;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f15256F.get(str);
    }

    @Override // android.view.View
    public void forceLayout() {
        l();
        super.forceLayout();
    }

    public int getMaxHeight() {
        return this.f15273z;
    }

    public int getMaxWidth() {
        return this.f15272y;
    }

    public int getMinHeight() {
        return this.f15271x;
    }

    public int getMinWidth() {
        return this.f15270w;
    }

    public int getOptimizationLevel() {
        return this.f15269v.V0();
    }

    public View h(int i10) {
        return this.f15267q.get(i10);
    }

    public final p220o0.e i(View view) {
        if (view == this) {
            return this.f15269v;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f15328n0;
    }

    protected boolean k() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    protected void m(int i10) {
        this.f15254D = new d(getContext(), this, i10);
    }

    protected void n(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        c cVar = this.f15264N;
        int i14 = cVar.f15347e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + cVar.f15346d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int iMin = Math.min(this.f15272y, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f15273z, iResolveSizeAndState2);
        if (z10) {
            iMin |= 16777216;
        }
        if (z11) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.f15257G = iMin;
        this.f15258H = iMin2;
    }

    protected void o(p220o0.f fVar, int i10, int i11, int i12) {
        int iMax;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iMax2 = Math.max(0, getPaddingTop());
        int iMax3 = Math.max(0, getPaddingBottom());
        int i13 = iMax2 + iMax3;
        int paddingWidth = getPaddingWidth();
        this.f15264N.c(i11, i12, iMax2, iMax3, paddingWidth, i13);
        int iMax4 = Math.max(0, getPaddingStart());
        int iMax5 = Math.max(0, getPaddingEnd());
        if (iMax4 > 0 || iMax5 > 0) {
            iMax = k() ? iMax5 : iMax4;
        } else {
            iMax = Math.max(0, getPaddingLeft());
        }
        int i14 = size - paddingWidth;
        int i15 = size2 - i13;
        r(fVar, mode, i14, mode2, i15);
        fVar.c1(i10, mode, i14, mode2, i15, this.f15257G, this.f15258H, iMax, iMax2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            p220o0.e eVar = bVar.f15328n0;
            if ((childAt.getVisibility() != 8 || bVar.f15300Z || bVar.f15302a0 || bVar.f15306c0 || zIsInEditMode) && !bVar.f15304b0) {
                int iQ = eVar.Q();
                int iR = eVar.R();
                int iP = eVar.P() + iQ;
                int iV = eVar.v() + iR;
                childAt.layout(iQ, iR, iP, iV);
                if ((childAt instanceof i) && (content = ((i) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iQ, iR, iP, iV);
                }
            }
        }
        int size = this.f15268u.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                this.f15268u.get(i15).i(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        this.f15265O = i10;
        this.f15266P = i11;
        this.f15269v.h1(k());
        if (this.f15251A) {
            this.f15251A = false;
            if (s()) {
                this.f15269v.j1();
            }
        }
        o(this.f15269v, this.f15252B, i10, i11);
        n(i10, i11, this.f15269v.P(), this.f15269v.v(), this.f15269v.b1(), this.f15269v.Z0());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        p220o0.e eVarI = i(view);
        if ((view instanceof h) && !(eVarI instanceof p220o0.h)) {
            b bVar = (b) view.getLayoutParams();
            p220o0.h hVar = new p220o0.h();
            bVar.f15328n0 = hVar;
            bVar.f15300Z = true;
            hVar.R0(bVar.f15293S);
        }
        if (view instanceof androidx.constraintlayout.widget.c) {
            androidx.constraintlayout.widget.c cVar = (androidx.constraintlayout.widget.c) view;
            cVar.m();
            ((b) view.getLayoutParams()).f15302a0 = true;
            if (!this.f15268u.contains(cVar)) {
                this.f15268u.add(cVar);
            }
        }
        this.f15267q.put(view.getId(), view);
        this.f15251A = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f15267q.remove(view.getId());
        this.f15269v.L0(i(view));
        this.f15268u.remove(view);
        this.f15251A = true;
    }

    public void q(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f15256F == null) {
                this.f15256F = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.f15256F.put(strSubstring, num);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 o0.e$b) = (r2v3 o0.e$b), (r2v0 o0.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    protected void r(p220o0.f fVar, int i10, int i11, int i12, int i13) {
        o0.e.b bVar;
        c cVar = this.f15264N;
        int i14 = cVar.f15347e;
        int i15 = cVar.f15346d;
        o0.e.b bVar2 = o0.e.b.FIXED;
        int childCount = getChildCount();
        if (i10 == Integer.MIN_VALUE) {
            bVar = o0.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.f15270w);
            }
        } else if (i10 == 0) {
            bVar = o0.e.b.WRAP_CONTENT;
            i11 = childCount == 0 ? Math.max(0, this.f15270w) : 0;
        } else if (i10 != 1073741824) {
            bVar = bVar2;
        } else {
            i11 = Math.min(this.f15272y - i15, i11);
            bVar = bVar2;
        }
        if (i12 == Integer.MIN_VALUE) {
            bVar2 = o0.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f15271x);
            }
        } else if (i12 == 0) {
            bVar2 = o0.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f15271x);
            } else {
                i13 = 0;
            }
        } else if (i12 != 1073741824) {
            i13 = 0;
        } else {
            i13 = Math.min(this.f15273z - i14, i13);
        }
        if (i11 != fVar.P() || i13 != fVar.v()) {
            fVar.Y0();
        }
        fVar.F0(0);
        fVar.G0(0);
        fVar.s0(this.f15272y - i15);
        fVar.r0(this.f15273z - i14);
        fVar.u0(0);
        fVar.t0(0);
        fVar.l0(bVar);
        fVar.E0(i11);
        fVar.A0(bVar2);
        fVar.h0(i13);
        fVar.u0(this.f15270w - i15);
        fVar.t0(this.f15271x - i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        l();
        super.requestLayout();
    }

    public void setConstraintSet(e eVar) {
        this.f15253C = eVar;
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.f15267q.remove(getId());
        super.setId(i10);
        this.f15267q.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f15273z) {
            return;
        }
        this.f15273z = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f15272y) {
            return;
        }
        this.f15272y = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f15271x) {
            return;
        }
        this.f15271x = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f15270w) {
            return;
        }
        this.f15270w = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(g gVar) {
        d dVar = this.f15254D;
        if (dVar != null) {
            dVar.c(gVar);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f15252B = i10;
        this.f15269v.g1(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f15267q = new SparseArray<>();
        this.f15268u = new ArrayList<>(4);
        this.f15269v = new p220o0.f();
        this.f15270w = 0;
        this.f15271x = 0;
        this.f15272y = Integer.MAX_VALUE;
        this.f15273z = Integer.MAX_VALUE;
        this.f15251A = true;
        this.f15252B = 263;
        this.f15253C = null;
        this.f15254D = null;
        this.f15255E = -1;
        this.f15256F = new HashMap<>();
        this.f15257G = -1;
        this.f15258H = -1;
        this.f15259I = -1;
        this.f15260J = -1;
        this.f15261K = 0;
        this.f15262L = 0;
        this.f15263M = new SparseArray<>();
        this.f15264N = new c(this);
        this.f15265O = 0;
        this.f15266P = 0;
        j(attributeSet, i10, 0);
    }

    public static class b extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public float f15275A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public String f15276B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        float f15277C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        int f15278D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public float f15279E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public float f15280F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public int f15281G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f15282H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f15283I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f15284J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f15285K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f15286L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f15287M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f15288N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public float f15289O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public float f15290P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f15291Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f15292R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f15293S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public boolean f15294T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public boolean f15295U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public String f15296V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        boolean f15297W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        boolean f15298X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        boolean f15299Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        boolean f15300Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15301a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        boolean f15302a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15303b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        boolean f15304b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f15305c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        boolean f15306c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15307d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        int f15308d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15309e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        int f15310e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f15311f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        int f15312f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f15313g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        int f15314g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f15315h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        int f15316h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f15317i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        int f15318i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f15319j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        float f15320j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f15321k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        int f15322k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f15323l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        int f15324l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f15325m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        float f15326m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f15327n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        p220o0.e f15328n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f15329o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public boolean f15330o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f15331p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f15332q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f15333r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f15334s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f15335t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f15336u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f15337v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f15338w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f15339x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f15340y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f15341z;

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f15342a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f15342a = sparseIntArray;
                sparseIntArray.append(k.f15755l2, 8);
                sparseIntArray.append(k.f15762m2, 9);
                sparseIntArray.append(k.f15776o2, 10);
                sparseIntArray.append(k.f15783p2, 11);
                sparseIntArray.append(k.f15825v2, 12);
                sparseIntArray.append(k.f15818u2, 13);
                sparseIntArray.append(k.f15635T1, 14);
                sparseIntArray.append(k.f15629S1, 15);
                sparseIntArray.append(k.f15617Q1, 16);
                sparseIntArray.append(k.f15641U1, 2);
                sparseIntArray.append(k.f15653W1, 3);
                sparseIntArray.append(k.f15647V1, 4);
                sparseIntArray.append(k.f15535D2, 49);
                sparseIntArray.append(k.f15542E2, 50);
                sparseIntArray.append(k.f15678a2, 5);
                sparseIntArray.append(k.f15685b2, 6);
                sparseIntArray.append(k.f15692c2, 7);
                sparseIntArray.append(k.f15684b1, 1);
                sparseIntArray.append(k.f15790q2, 17);
                sparseIntArray.append(k.f15797r2, 18);
                sparseIntArray.append(k.f15671Z1, 19);
                sparseIntArray.append(k.f15665Y1, 20);
                sparseIntArray.append(k.f15563H2, 21);
                sparseIntArray.append(k.f15582K2, 22);
                sparseIntArray.append(k.f15570I2, 23);
                sparseIntArray.append(k.f15549F2, 24);
                sparseIntArray.append(k.f15576J2, 25);
                sparseIntArray.append(k.f15556G2, 26);
                sparseIntArray.append(k.f15727h2, 29);
                sparseIntArray.append(k.f15832w2, 30);
                sparseIntArray.append(k.f15659X1, 44);
                sparseIntArray.append(k.f15741j2, 45);
                sparseIntArray.append(k.f15846y2, 46);
                sparseIntArray.append(k.f15734i2, 47);
                sparseIntArray.append(k.f15839x2, 48);
                sparseIntArray.append(k.f15605O1, 27);
                sparseIntArray.append(k.f15599N1, 28);
                sparseIntArray.append(k.f15853z2, 31);
                sparseIntArray.append(k.f15699d2, 32);
                sparseIntArray.append(k.f15521B2, 33);
                sparseIntArray.append(k.f15514A2, 34);
                sparseIntArray.append(k.f15528C2, 35);
                sparseIntArray.append(k.f15713f2, 36);
                sparseIntArray.append(k.f15706e2, 37);
                sparseIntArray.append(k.f15720g2, 38);
                sparseIntArray.append(k.f15748k2, 39);
                sparseIntArray.append(k.f15811t2, 40);
                sparseIntArray.append(k.f15769n2, 41);
                sparseIntArray.append(k.f15623R1, 42);
                sparseIntArray.append(k.f15611P1, 43);
                sparseIntArray.append(k.f15804s2, 51);
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            int i10;
            super(context, attributeSet);
            this.f15301a = -1;
            this.f15303b = -1;
            this.f15305c = -1.0f;
            this.f15307d = -1;
            this.f15309e = -1;
            this.f15311f = -1;
            this.f15313g = -1;
            this.f15315h = -1;
            this.f15317i = -1;
            this.f15319j = -1;
            this.f15321k = -1;
            this.f15323l = -1;
            this.f15325m = -1;
            this.f15327n = 0;
            this.f15329o = 0.0f;
            this.f15331p = -1;
            this.f15332q = -1;
            this.f15333r = -1;
            this.f15334s = -1;
            this.f15335t = -1;
            this.f15336u = -1;
            this.f15337v = -1;
            this.f15338w = -1;
            this.f15339x = -1;
            this.f15340y = -1;
            this.f15341z = 0.5f;
            this.f15275A = 0.5f;
            this.f15276B = null;
            this.f15277C = 0.0f;
            this.f15278D = 1;
            this.f15279E = -1.0f;
            this.f15280F = -1.0f;
            this.f15281G = 0;
            this.f15282H = 0;
            this.f15283I = 0;
            this.f15284J = 0;
            this.f15285K = 0;
            this.f15286L = 0;
            this.f15287M = 0;
            this.f15288N = 0;
            this.f15289O = 1.0f;
            this.f15290P = 1.0f;
            this.f15291Q = -1;
            this.f15292R = -1;
            this.f15293S = -1;
            this.f15294T = false;
            this.f15295U = false;
            this.f15296V = null;
            this.f15297W = true;
            this.f15298X = true;
            this.f15299Y = false;
            this.f15300Z = false;
            this.f15302a0 = false;
            this.f15304b0 = false;
            this.f15306c0 = false;
            this.f15308d0 = -1;
            this.f15310e0 = -1;
            this.f15312f0 = -1;
            this.f15314g0 = -1;
            this.f15316h0 = -1;
            this.f15318i0 = -1;
            this.f15320j0 = 0.5f;
            this.f15328n0 = new p220o0.e();
            this.f15330o0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f15677a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                int i12 = a.f15342a.get(index);
                switch (i12) {
                    case 1:
                        this.f15293S = typedArrayObtainStyledAttributes.getInt(index, this.f15293S);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f15325m);
                        this.f15325m = resourceId;
                        if (resourceId == -1) {
                            this.f15325m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f15327n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15327n);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f15329o) % 360.0f;
                        this.f15329o = f10;
                        if (f10 < 0.0f) {
                            this.f15329o = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                        this.f15301a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f15301a);
                        break;
                    case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                        this.f15303b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f15303b);
                        break;
                    case NotificationEvent.TYPE_TRIGGER_NOTIFICATION_CREATED /* 7 */:
                        this.f15305c = typedArrayObtainStyledAttributes.getFloat(index, this.f15305c);
                        break;
                    case NotificationEvent.TYPE_FG_ALREADY_EXIST /* 8 */:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f15307d);
                        this.f15307d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f15307d = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f15309e);
                        this.f15309e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f15309e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case PsMobileRnDragAndDropViewManager.COMMAND_START_DRAG /* 10 */:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f15311f);
                        this.f15311f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f15311f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case PsMobileRnDragAndDropViewManager.COMMAND_SHOW_DRAG_READY /* 11 */:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f15313g);
                        this.f15313g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f15313g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case PsMobileRnDragAndDropViewManager.COMMAND_CANCEL_DRAG_READY /* 12 */:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f15315h);
                        this.f15315h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f15315h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f15317i);
                        this.f15317i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f15317i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f15319j);
                        this.f15319j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f15319j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f15321k);
                        this.f15321k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f15321k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f15323l);
                        this.f15323l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f15323l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f15331p);
                        this.f15331p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f15331p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f15332q);
                        this.f15332q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f15332q = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f15333r);
                        this.f15333r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f15333r = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f15334s);
                        this.f15334s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f15334s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f15335t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15335t);
                        break;
                    case 22:
                        this.f15336u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15336u);
                        break;
                    case 23:
                        this.f15337v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15337v);
                        break;
                    case 24:
                        this.f15338w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15338w);
                        break;
                    case 25:
                        this.f15339x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15339x);
                        break;
                    case 26:
                        this.f15340y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15340y);
                        break;
                    case 27:
                        this.f15294T = typedArrayObtainStyledAttributes.getBoolean(index, this.f15294T);
                        break;
                    case 28:
                        this.f15295U = typedArrayObtainStyledAttributes.getBoolean(index, this.f15295U);
                        break;
                    case 29:
                        this.f15341z = typedArrayObtainStyledAttributes.getFloat(index, this.f15341z);
                        break;
                    case 30:
                        this.f15275A = typedArrayObtainStyledAttributes.getFloat(index, this.f15275A);
                        break;
                    case 31:
                        int i13 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f15283I = i13;
                        if (i13 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case ImmutableConfigKt.VALID_API_KEY_LEN /* 32 */:
                        int i14 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f15284J = i14;
                        if (i14 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.f15285K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15285K);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f15285K) == -2) {
                                this.f15285K = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.f15287M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15287M);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f15287M) == -2) {
                                this.f15287M = -2;
                            }
                        }
                        break;
                    case 35:
                        this.f15289O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f15289O));
                        this.f15283I = 2;
                        break;
                    case SessionFilenameInfo.uuidLength /* 36 */:
                        try {
                            this.f15286L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15286L);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f15286L) == -2) {
                                this.f15286L = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f15288N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f15288N);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f15288N) == -2) {
                                this.f15288N = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f15290P = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f15290P));
                        this.f15284J = 2;
                        break;
                    default:
                        switch (i12) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.f15276B = string;
                                this.f15277C = Float.NaN;
                                this.f15278D = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.f15276B.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i10 = 0;
                                    } else {
                                        String strSubstring = this.f15276B.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.f15278D = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.f15278D = 1;
                                        }
                                        i10 = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.f15276B.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.f15276B.substring(i10);
                                        if (strSubstring2.length() > 0) {
                                            this.f15277C = Float.parseFloat(strSubstring2);
                                        }
                                    } else {
                                        String strSubstring3 = this.f15276B.substring(i10, iIndexOf2);
                                        String strSubstring4 = this.f15276B.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                            try {
                                                float f11 = Float.parseFloat(strSubstring3);
                                                float f12 = Float.parseFloat(strSubstring4);
                                                if (f11 > 0.0f && f12 > 0.0f) {
                                                    if (this.f15278D == 1) {
                                                        this.f15277C = Math.abs(f12 / f11);
                                                    } else {
                                                        this.f15277C = Math.abs(f11 / f12);
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                            }
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.f15279E = typedArrayObtainStyledAttributes.getFloat(index, this.f15279E);
                                break;
                            case 46:
                                this.f15280F = typedArrayObtainStyledAttributes.getFloat(index, this.f15280F);
                                break;
                            case 47:
                                this.f15281G = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f15282H = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f15291Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f15291Q);
                                break;
                            case 50:
                                this.f15292R = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f15292R);
                                break;
                            case 51:
                                this.f15296V = typedArrayObtainStyledAttributes.getString(index);
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public void a() {
            this.f15300Z = false;
            this.f15297W = true;
            this.f15298X = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f15294T) {
                this.f15297W = false;
                if (this.f15283I == 0) {
                    this.f15283I = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f15295U) {
                this.f15298X = false;
                if (this.f15284J == 0) {
                    this.f15284J = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f15297W = false;
                if (i10 == 0 && this.f15283I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f15294T = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f15298X = false;
                if (i11 == 0 && this.f15284J == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f15295U = true;
                }
            }
            if (this.f15305c == -1.0f && this.f15301a == -1 && this.f15303b == -1) {
                return;
            }
            this.f15300Z = true;
            this.f15297W = true;
            this.f15298X = true;
            if (!(this.f15328n0 instanceof p220o0.h)) {
                this.f15328n0 = new p220o0.h();
            }
            ((p220o0.h) this.f15328n0).R0(this.f15293S);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0048  */
        /* JADX WARN: Code duplicated, block: B:20:0x004f  */
        /* JADX WARN: Code duplicated, block: B:23:0x0056  */
        /* JADX WARN: Code duplicated, block: B:26:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x0062  */
        /* JADX WARN: Code duplicated, block: B:36:0x0074  */
        /* JADX WARN: Code duplicated, block: B:37:0x007c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:38:0x007e  */
        /* JADX WARN: Code duplicated, block: B:39:0x0085 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0087  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f15312f0 = -1;
            this.f15314g0 = -1;
            this.f15308d0 = -1;
            this.f15310e0 = -1;
            this.f15316h0 = this.f15335t;
            this.f15318i0 = this.f15337v;
            float f10 = this.f15341z;
            this.f15320j0 = f10;
            int i17 = this.f15301a;
            this.f15322k0 = i17;
            int i18 = this.f15303b;
            this.f15324l0 = i18;
            float f11 = this.f15305c;
            this.f15326m0 = f11;
            if (z11) {
                int i19 = this.f15331p;
                if (i19 != -1) {
                    this.f15312f0 = i19;
                } else {
                    int i20 = this.f15332q;
                    if (i20 != -1) {
                        this.f15314g0 = i20;
                    } else {
                        i11 = this.f15333r;
                        if (i11 != -1) {
                            this.f15310e0 = i11;
                            z10 = true;
                        }
                        i12 = this.f15334s;
                        if (i12 != -1) {
                            this.f15308d0 = i12;
                            z10 = true;
                        }
                        i13 = this.f15339x;
                        if (i13 != -1) {
                            this.f15318i0 = i13;
                        }
                        i14 = this.f15340y;
                        if (i14 != -1) {
                            this.f15316h0 = i14;
                        }
                        if (z10) {
                            this.f15320j0 = 1.0f - f10;
                        }
                        if (this.f15300Z && this.f15293S == 1) {
                            if (f11 != -1.0f) {
                                this.f15326m0 = 1.0f - f11;
                                this.f15322k0 = -1;
                                this.f15324l0 = -1;
                            } else if (i17 != -1) {
                                this.f15324l0 = i17;
                                this.f15322k0 = -1;
                                this.f15326m0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f15322k0 = i18;
                                this.f15324l0 = -1;
                                this.f15326m0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f15333r;
                if (i11 != -1) {
                    this.f15310e0 = i11;
                    z10 = true;
                }
                i12 = this.f15334s;
                if (i12 != -1) {
                    this.f15308d0 = i12;
                    z10 = true;
                }
                i13 = this.f15339x;
                if (i13 != -1) {
                    this.f15318i0 = i13;
                }
                i14 = this.f15340y;
                if (i14 != -1) {
                    this.f15316h0 = i14;
                }
                if (z10) {
                    this.f15320j0 = 1.0f - f10;
                }
                if (this.f15300Z) {
                    if (f11 != -1.0f) {
                        this.f15326m0 = 1.0f - f11;
                        this.f15322k0 = -1;
                        this.f15324l0 = -1;
                    } else if (i17 != -1) {
                        this.f15324l0 = i17;
                        this.f15322k0 = -1;
                        this.f15326m0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f15322k0 = i18;
                        this.f15324l0 = -1;
                        this.f15326m0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f15331p;
                if (i21 != -1) {
                    this.f15310e0 = i21;
                }
                int i22 = this.f15332q;
                if (i22 != -1) {
                    this.f15308d0 = i22;
                }
                int i23 = this.f15333r;
                if (i23 != -1) {
                    this.f15312f0 = i23;
                }
                int i24 = this.f15334s;
                if (i24 != -1) {
                    this.f15314g0 = i24;
                }
                int i25 = this.f15339x;
                if (i25 != -1) {
                    this.f15316h0 = i25;
                }
                int i26 = this.f15340y;
                if (i26 != -1) {
                    this.f15318i0 = i26;
                }
            }
            if (this.f15333r == -1 && this.f15334s == -1 && this.f15332q == -1 && this.f15331p == -1) {
                int i27 = this.f15311f;
                if (i27 != -1) {
                    this.f15312f0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f15313g;
                    if (i28 != -1) {
                        this.f15314g0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f15307d;
                if (i29 != -1) {
                    this.f15308d0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f15309e;
                if (i30 != -1) {
                    this.f15310e0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f15301a = -1;
            this.f15303b = -1;
            this.f15305c = -1.0f;
            this.f15307d = -1;
            this.f15309e = -1;
            this.f15311f = -1;
            this.f15313g = -1;
            this.f15315h = -1;
            this.f15317i = -1;
            this.f15319j = -1;
            this.f15321k = -1;
            this.f15323l = -1;
            this.f15325m = -1;
            this.f15327n = 0;
            this.f15329o = 0.0f;
            this.f15331p = -1;
            this.f15332q = -1;
            this.f15333r = -1;
            this.f15334s = -1;
            this.f15335t = -1;
            this.f15336u = -1;
            this.f15337v = -1;
            this.f15338w = -1;
            this.f15339x = -1;
            this.f15340y = -1;
            this.f15341z = 0.5f;
            this.f15275A = 0.5f;
            this.f15276B = null;
            this.f15277C = 0.0f;
            this.f15278D = 1;
            this.f15279E = -1.0f;
            this.f15280F = -1.0f;
            this.f15281G = 0;
            this.f15282H = 0;
            this.f15283I = 0;
            this.f15284J = 0;
            this.f15285K = 0;
            this.f15286L = 0;
            this.f15287M = 0;
            this.f15288N = 0;
            this.f15289O = 1.0f;
            this.f15290P = 1.0f;
            this.f15291Q = -1;
            this.f15292R = -1;
            this.f15293S = -1;
            this.f15294T = false;
            this.f15295U = false;
            this.f15296V = null;
            this.f15297W = true;
            this.f15298X = true;
            this.f15299Y = false;
            this.f15300Z = false;
            this.f15302a0 = false;
            this.f15304b0 = false;
            this.f15306c0 = false;
            this.f15308d0 = -1;
            this.f15310e0 = -1;
            this.f15312f0 = -1;
            this.f15314g0 = -1;
            this.f15316h0 = -1;
            this.f15318i0 = -1;
            this.f15320j0 = 0.5f;
            this.f15328n0 = new p220o0.e();
            this.f15330o0 = false;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f15301a = -1;
            this.f15303b = -1;
            this.f15305c = -1.0f;
            this.f15307d = -1;
            this.f15309e = -1;
            this.f15311f = -1;
            this.f15313g = -1;
            this.f15315h = -1;
            this.f15317i = -1;
            this.f15319j = -1;
            this.f15321k = -1;
            this.f15323l = -1;
            this.f15325m = -1;
            this.f15327n = 0;
            this.f15329o = 0.0f;
            this.f15331p = -1;
            this.f15332q = -1;
            this.f15333r = -1;
            this.f15334s = -1;
            this.f15335t = -1;
            this.f15336u = -1;
            this.f15337v = -1;
            this.f15338w = -1;
            this.f15339x = -1;
            this.f15340y = -1;
            this.f15341z = 0.5f;
            this.f15275A = 0.5f;
            this.f15276B = null;
            this.f15277C = 0.0f;
            this.f15278D = 1;
            this.f15279E = -1.0f;
            this.f15280F = -1.0f;
            this.f15281G = 0;
            this.f15282H = 0;
            this.f15283I = 0;
            this.f15284J = 0;
            this.f15285K = 0;
            this.f15286L = 0;
            this.f15287M = 0;
            this.f15288N = 0;
            this.f15289O = 1.0f;
            this.f15290P = 1.0f;
            this.f15291Q = -1;
            this.f15292R = -1;
            this.f15293S = -1;
            this.f15294T = false;
            this.f15295U = false;
            this.f15296V = null;
            this.f15297W = true;
            this.f15298X = true;
            this.f15299Y = false;
            this.f15300Z = false;
            this.f15302a0 = false;
            this.f15304b0 = false;
            this.f15306c0 = false;
            this.f15308d0 = -1;
            this.f15310e0 = -1;
            this.f15312f0 = -1;
            this.f15314g0 = -1;
            this.f15316h0 = -1;
            this.f15318i0 = -1;
            this.f15320j0 = 0.5f;
            this.f15328n0 = new p220o0.e();
            this.f15330o0 = false;
        }
    }
}
