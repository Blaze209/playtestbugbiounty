package com.facebook.yoga;

import app.notifee.core.event.BlockStateEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Y6.a
public abstract class YogaNodeJNIBase extends r implements Cloneable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f26193A;

    @Y6.a
    private float[] arr;

    @Y6.a
    private int mLayoutDirection;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private YogaNodeJNIBase f26194q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f26195u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<YogaNodeJNIBase> f26196v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private o f26197w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private b f26198x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected long f26199y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Object f26200z;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26201a;

        static {
            int[] iArr = new int[j.values().length];
            f26201a = iArr;
            try {
                iArr[j.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26201a[j.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26201a[j.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26201a[j.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26201a[j.START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26201a[j.END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private YogaNodeJNIBase(long j10) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.f26193A = true;
        if (j10 == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.f26199y = j10;
    }

    private void r0(r rVar) {
        Object objS0 = s0();
        if (objS0 instanceof r.a) {
            ((r.a) objS0).a(this, rVar);
        }
    }

    @Y6.a
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i10) {
        List<YogaNodeJNIBase> list = this.f26196v;
        if (list == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i10);
        this.f26196v.add(i10, yogaNodeJNIBase);
        yogaNodeJNIBase.f26194q = this;
        return yogaNodeJNIBase.f26199y;
    }

    private static YogaValue u0(long j10) {
        return new YogaValue(Float.intBitsToFloat((int) j10), (int) (j10 >> 32));
    }

    @Override // com.facebook.yoga.r
    public void B(float f10) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public void C(b bVar) {
        this.f26198x = bVar;
        YogaNative.jni_YGNodeSetHasBaselineFuncJNI(this.f26199y, bVar != null);
    }

    @Override // com.facebook.yoga.r
    public void E(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetBorderJNI(this.f26199y, jVar.e(), f10);
    }

    @Override // com.facebook.yoga.r
    public void F(Object obj) {
        this.f26200z = obj;
    }

    @Override // com.facebook.yoga.r
    public void G(h hVar) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.f26199y, hVar.e());
    }

    @Override // com.facebook.yoga.r
    public void H(i iVar) {
        YogaNative.jni_YGNodeStyleSetDisplayJNI(this.f26199y, iVar.d());
    }

    @Override // com.facebook.yoga.r
    public void I(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public void J(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public void K() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.f26199y);
    }

    @Override // com.facebook.yoga.r
    public void L(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexBasisPercentJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public void M(l lVar) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.f26199y, lVar.d());
    }

    @Override // com.facebook.yoga.r
    public void N(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public void O(float f10) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public void P(m mVar, float f10) {
        YogaNative.jni_YGNodeStyleSetGapJNI(this.f26199y, mVar.d(), f10);
    }

    @Override // com.facebook.yoga.r
    public void Q(m mVar, float f10) {
        YogaNative.jni_YGNodeStyleSetGapPercentJNI(this.f26199y, mVar.d(), f10);
    }

    @Override // com.facebook.yoga.r
    public void R(float f10) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public void S() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.f26199y);
    }

    @Override // com.facebook.yoga.r
    public void T(float f10) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public void U(n nVar) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.f26199y, nVar.d());
    }

    @Override // com.facebook.yoga.r
    public void V(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.f26199y, jVar.e(), f10);
    }

    @Override // com.facebook.yoga.r
    public void W(j jVar) {
        YogaNative.jni_YGNodeStyleSetMarginAutoJNI(this.f26199y, jVar.e());
    }

    @Override // com.facebook.yoga.r
    public void X(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetMarginPercentJNI(this.f26199y, jVar.e(), f10);
    }

    @Override // com.facebook.yoga.r
    public void Y(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public void Z(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxHeightPercentJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public void a(r rVar, int i10) {
        if (rVar instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) rVar;
            if (yogaNodeJNIBase.f26194q != null) {
                throw new IllegalStateException("Child already has a parent, it must be removed first.");
            }
            if (this.f26196v == null) {
                this.f26196v = new ArrayList(4);
            }
            this.f26196v.add(i10, yogaNodeJNIBase);
            yogaNodeJNIBase.f26194q = this;
            YogaNative.jni_YGNodeInsertChildJNI(this.f26199y, yogaNodeJNIBase.f26199y, i10);
        }
    }

    @Override // com.facebook.yoga.r
    public void a0(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public void b0(float f10) {
        YogaNative.jni_YGNodeStyleSetMaxWidthPercentJNI(this.f26199y, f10);
    }

    @Y6.a
    public final float baseline(float f10, float f11) {
        return this.f26198x.a(this, f10, f11);
    }

    @Override // com.facebook.yoga.r
    public void c0(o oVar) {
        this.f26197w = oVar;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.f26199y, oVar != null);
    }

    @Override // com.facebook.yoga.r
    public void d(float f10, float f11) {
        r0(null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.get(i10);
            List<YogaNodeJNIBase> list = yogaNodeJNIBase.f26196v;
            if (list != null) {
                for (YogaNodeJNIBase yogaNodeJNIBase2 : list) {
                    yogaNodeJNIBase2.r0(yogaNodeJNIBase);
                    arrayList.add(yogaNodeJNIBase2);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i11 = 0; i11 < yogaNodeJNIBaseArr.length; i11++) {
            jArr[i11] = yogaNodeJNIBaseArr[i11].f26199y;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.f26199y, f10, f11, jArr, yogaNodeJNIBaseArr);
    }

    @Override // com.facebook.yoga.r
    public void d0(float f10) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public void e() {
        YogaNative.jni_YGNodeMarkDirtyJNI(this.f26199y);
    }

    @Override // com.facebook.yoga.r
    public void e0(float f10) {
        YogaNative.jni_YGNodeStyleSetMinHeightPercentJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public float f() {
        return YogaNative.jni_YGNodeStyleGetFlexJNI(this.f26199y);
    }

    @Override // com.facebook.yoga.r
    public void f0(float f10) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public YogaValue g() {
        return u0(YogaNative.jni_YGNodeStyleGetHeightJNI(this.f26199y));
    }

    @Override // com.facebook.yoga.r
    public void g0(float f10) {
        YogaNative.jni_YGNodeStyleSetMinWidthPercentJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public h h() {
        float[] fArr = this.arr;
        return h.d(fArr != null ? (int) fArr[5] : this.mLayoutDirection);
    }

    @Override // com.facebook.yoga.r
    public void h0(u uVar) {
        YogaNative.jni_YGNodeStyleSetOverflowJNI(this.f26199y, uVar.d());
    }

    @Override // com.facebook.yoga.r
    public float i() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void i0(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.f26199y, jVar.e(), f10);
    }

    @Override // com.facebook.yoga.r
    public float j(j jVar) {
        float[] fArr = this.arr;
        if (fArr == null) {
            return 0.0f;
        }
        float f10 = fArr[0];
        if ((((int) f10) & 2) != 2) {
            return 0.0f;
        }
        int i10 = (((int) f10) & 1) != 1 ? 4 : 0;
        int i11 = 10 - i10;
        switch (a.f26201a[jVar.ordinal()]) {
            case 1:
                return this.arr[i11];
            case 2:
                return this.arr[11 - i10];
            case 3:
                return this.arr[12 - i10];
            case 4:
                return this.arr[13 - i10];
            case BlockStateEvent.TYPE_CHANNEL_BLOCKED /* 5 */:
                return h() == h.RTL ? this.arr[12 - i10] : this.arr[i11];
            case BlockStateEvent.TYPE_CHANNEL_GROUP_BLOCKED /* 6 */:
                return h() == h.RTL ? this.arr[i11] : this.arr[12 - i10];
            default:
                throw new IllegalArgumentException("Cannot get layout paddings of multi-edge shorthands");
        }
    }

    @Override // com.facebook.yoga.r
    public void j0(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetPaddingPercentJNI(this.f26199y, jVar.e(), f10);
    }

    @Override // com.facebook.yoga.r
    public float k() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void k0(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.f26199y, jVar.e(), f10);
    }

    @Override // com.facebook.yoga.r
    public float l() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void l0(j jVar, float f10) {
        YogaNative.jni_YGNodeStyleSetPositionPercentJNI(this.f26199y, jVar.e(), f10);
    }

    @Override // com.facebook.yoga.r
    public float m() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.r
    public void m0(v vVar) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.f26199y, vVar.d());
    }

    @Y6.a
    public final long measure(float f10, int i10, float f11, int i11) {
        if (s()) {
            return this.f26197w.a(this, f10, p.d(i10), f11, p.d(i11));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    @Override // com.facebook.yoga.r
    public YogaValue n(j jVar) {
        return u0(YogaNative.jni_YGNodeStyleGetPaddingJNI(this.f26199y, jVar.e()));
    }

    @Override // com.facebook.yoga.r
    public void n0(float f10) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public YogaValue o() {
        return u0(YogaNative.jni_YGNodeStyleGetWidthJNI(this.f26199y));
    }

    @Override // com.facebook.yoga.r
    public void o0() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.f26199y);
    }

    @Override // com.facebook.yoga.r
    public void p0(float f10) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.f26199y, f10);
    }

    @Override // com.facebook.yoga.r
    public boolean q() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return (((int) fArr[0]) & 16) == 16;
        }
        return this.f26193A;
    }

    @Override // com.facebook.yoga.r
    public void q0(x xVar) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.f26199y, xVar.d());
    }

    @Override // com.facebook.yoga.r
    public boolean r() {
        return YogaNative.jni_YGNodeIsDirtyJNI(this.f26199y);
    }

    @Override // com.facebook.yoga.r
    public boolean s() {
        return this.f26197w != null;
    }

    public Object s0() {
        return this.f26200z;
    }

    @Override // com.facebook.yoga.r
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase v(int i10) {
        List<YogaNodeJNIBase> list = this.f26196v;
        if (list == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase yogaNodeJNIBaseRemove = list.remove(i10);
        yogaNodeJNIBaseRemove.f26194q = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.f26199y, yogaNodeJNIBaseRemove.f26199y);
        return yogaNodeJNIBaseRemove;
    }

    @Override // com.facebook.yoga.r
    public void u() {
        float[] fArr = this.arr;
        if (fArr != null) {
            fArr[0] = ((int) fArr[0]) & (-17);
        }
        this.f26193A = false;
    }

    @Override // com.facebook.yoga.r
    public void w() {
        this.f26197w = null;
        this.f26198x = null;
        this.f26200z = null;
        this.arr = null;
        this.f26193A = true;
        this.mLayoutDirection = 0;
        YogaNative.jni_YGNodeResetJNI(this.f26199y);
    }

    @Override // com.facebook.yoga.r
    public void x(com.facebook.yoga.a aVar) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.f26199y, aVar.d());
    }

    @Override // com.facebook.yoga.r
    public void y(com.facebook.yoga.a aVar) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.f26199y, aVar.d());
    }

    @Override // com.facebook.yoga.r
    public void z(com.facebook.yoga.a aVar) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.f26199y, aVar.d());
    }

    YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    YogaNodeJNIBase(c cVar) {
        this(YogaNative.jni_YGNodeNewWithConfigJNI(((e) cVar).f26219a));
        this.f26195u = cVar;
    }
}
