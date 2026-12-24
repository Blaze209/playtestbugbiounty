package com.facebook.react.uimanager;

import com.facebook.yoga.YogaValue;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.react.uimanager.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactShadowNodeImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1977s0 implements InterfaceC1975r0<C1977s0> {
    private static final com.facebook.yoga.c sYogaConfig = C1983v0.b();
    private ArrayList<C1977s0> mChildren;
    private Integer mHeightMeasureSpec;
    private boolean mIsLayoutOnly;
    private C1977s0 mLayoutParent;
    private ArrayList<C1977s0> mNativeChildren;
    private C1977s0 mNativeParent;
    private final float[] mPadding;
    private C1977s0 mParent;
    private int mReactTag;
    private int mRootTag;
    private int mScreenHeight;
    private int mScreenWidth;
    private int mScreenX;
    private int mScreenY;
    private boolean mShouldNotifyOnLayout;
    private D0 mThemedContext;
    private String mViewClassName;
    private Integer mWidthMeasureSpec;
    private com.facebook.yoga.r mYogaNode;
    private boolean mNodeUpdated = true;
    private int mTotalNativeChildren = 0;
    private final boolean[] mPaddingIsPercent = new boolean[9];
    private final B0 mDefaultPadding = new B0(0.0f);

    public C1977s0() {
        float[] fArr = new float[9];
        this.mPadding = fArr;
        if (isVirtual()) {
            this.mYogaNode = null;
            return;
        }
        com.facebook.yoga.r rVarB = e1.b().b();
        rVarB = rVarB == null ? com.facebook.yoga.s.a(sYogaConfig) : rVarB;
        this.mYogaNode = rVarB;
        rVarB.F(this);
        Arrays.fill(fArr, Float.NaN);
    }

    private void getHierarchyInfoWithIndentation(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
        sb2.append("<");
        sb2.append(getClass().getSimpleName());
        sb2.append(" view='");
        sb2.append(getViewClass());
        sb2.append("' tag=");
        sb2.append(getReactTag());
        if (this.mYogaNode != null) {
            sb2.append(" layout='x:");
            sb2.append(getScreenX());
            sb2.append(" y:");
            sb2.append(getScreenY());
            sb2.append(" w:");
            sb2.append(getLayoutWidth());
            sb2.append(" h:");
            sb2.append(getLayoutHeight());
            sb2.append("'");
        } else {
            sb2.append("(virtual node)");
        }
        sb2.append(">\n");
        if (getChildCount() == 0) {
            return;
        }
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            getChildAt(i12).getHierarchyInfoWithIndentation(sb2, i10 + 1);
        }
    }

    private int getTotalNativeNodeContributionToParent() {
        Z nativeKind = getNativeKind();
        if (nativeKind == Z.NONE) {
            return this.mTotalNativeChildren;
        }
        if (nativeKind == Z.LEAF) {
            return this.mTotalNativeChildren + 1;
        }
        return 1;
    }

    private void updateNativeChildrenCountInParent(int i10) {
        if (getNativeKind() != Z.PARENT) {
            for (C1977s0 parent = getParent(); parent != null; parent = parent.getParent()) {
                parent.mTotalNativeChildren += i10;
                if (parent.getNativeKind() == Z.PARENT) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0091  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    private void updatePadding() {
        for (int i10 = 0; i10 <= 8; i10++) {
            if (i10 == 0 || i10 == 2 || i10 == 4 || i10 == 5) {
                if (com.facebook.yoga.g.a(this.mPadding[i10]) && com.facebook.yoga.g.a(this.mPadding[6]) && com.facebook.yoga.g.a(this.mPadding[8])) {
                    this.mYogaNode.i0(com.facebook.yoga.j.d(i10), this.mDefaultPadding.b(i10));
                } else if (this.mPaddingIsPercent[i10]) {
                    this.mYogaNode.j0(com.facebook.yoga.j.d(i10), this.mPadding[i10]);
                } else {
                    this.mYogaNode.i0(com.facebook.yoga.j.d(i10), this.mPadding[i10]);
                }
            } else if (i10 == 1 || i10 == 3) {
                if (com.facebook.yoga.g.a(this.mPadding[i10]) && com.facebook.yoga.g.a(this.mPadding[7]) && com.facebook.yoga.g.a(this.mPadding[8])) {
                    this.mYogaNode.i0(com.facebook.yoga.j.d(i10), this.mDefaultPadding.b(i10));
                } else if (this.mPaddingIsPercent[i10]) {
                    this.mYogaNode.j0(com.facebook.yoga.j.d(i10), this.mPadding[i10]);
                } else {
                    this.mYogaNode.i0(com.facebook.yoga.j.d(i10), this.mPadding[i10]);
                }
            } else if (com.facebook.yoga.g.a(this.mPadding[i10])) {
                this.mYogaNode.i0(com.facebook.yoga.j.d(i10), this.mDefaultPadding.b(i10));
            } else if (this.mPaddingIsPercent[i10]) {
                this.mYogaNode.j0(com.facebook.yoga.j.d(i10), this.mPadding[i10]);
            } else {
                this.mYogaNode.i0(com.facebook.yoga.j.d(i10), this.mPadding[i10]);
            }
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void calculateLayout() {
        calculateLayout(Float.NaN, Float.NaN);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public Iterable<? extends InterfaceC1975r0> calculateLayoutOnChildren() {
        if (isVirtualAnchor()) {
            return null;
        }
        return this.mChildren;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void dirty() {
        if (!isVirtual()) {
            this.mYogaNode.e();
        } else if (getParent() != null) {
            getParent().dirty();
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void dispatchUpdates(float f10, float f11, P0 p10, C1944b0 c1944b0) {
        if (this.mNodeUpdated) {
            onCollectExtraUpdates(p10);
        }
        if (hasNewLayout()) {
            float layoutX = getLayoutX();
            float layoutY = getLayoutY();
            float f12 = f10 + layoutX;
            int iRound = Math.round(f12);
            float f13 = f11 + layoutY;
            int iRound2 = Math.round(f13);
            int iRound3 = Math.round(f12 + getLayoutWidth());
            int iRound4 = Math.round(f13 + getLayoutHeight());
            int iRound5 = Math.round(layoutX);
            int iRound6 = Math.round(layoutY);
            int i10 = iRound3 - iRound;
            int i11 = iRound4 - iRound2;
            boolean z10 = (iRound5 == this.mScreenX && iRound6 == this.mScreenY && i10 == this.mScreenWidth && i11 == this.mScreenHeight) ? false : true;
            this.mScreenX = iRound5;
            this.mScreenY = iRound6;
            this.mScreenWidth = i10;
            this.mScreenHeight = i11;
            if (z10) {
                if (c1944b0 != null) {
                    c1944b0.l(this);
                } else {
                    p10.P(getParent().getReactTag(), getReactTag(), getScreenX(), getScreenY(), getScreenWidth(), getScreenHeight(), getLayoutDirection());
                }
            }
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public boolean dispatchUpdatesWillChangeLayout(float f10, float f11) {
        if (!hasNewLayout()) {
            return false;
        }
        float layoutX = getLayoutX();
        float layoutY = getLayoutY();
        float f12 = f10 + layoutX;
        int iRound = Math.round(f12);
        float f13 = f11 + layoutY;
        int iRound2 = Math.round(f13);
        return (Math.round(layoutX) == this.mScreenX && Math.round(layoutY) == this.mScreenY && Math.round(f12 + getLayoutWidth()) - iRound == this.mScreenWidth && Math.round(f13 + getLayoutHeight()) - iRound2 == this.mScreenHeight) ? false : true;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void dispose() {
        com.facebook.yoga.r rVar = this.mYogaNode;
        if (rVar != null) {
            rVar.w();
            e1.b().a(this.mYogaNode);
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final int getChildCount() {
        ArrayList<C1977s0> arrayList = this.mChildren;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public float getFlex() {
        return this.mYogaNode.f();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public Integer getHeightMeasureSpec() {
        return this.mHeightMeasureSpec;
    }

    public String getHierarchyInfo() {
        StringBuilder sb2 = new StringBuilder();
        getHierarchyInfoWithIndentation(sb2, 0);
        return sb2.toString();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final com.facebook.yoga.h getLayoutDirection() {
        return this.mYogaNode.h();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final float getLayoutHeight() {
        return this.mYogaNode.i();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final float getLayoutWidth() {
        return this.mYogaNode.k();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final float getLayoutX() {
        return this.mYogaNode.l();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final float getLayoutY() {
        return this.mYogaNode.m();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final int getNativeChildCount() {
        ArrayList<C1977s0> arrayList = this.mNativeChildren;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public Z getNativeKind() {
        if (isVirtual() || isLayoutOnly()) {
            return Z.NONE;
        }
        return hoistNativeChildren() ? Z.LEAF : Z.PARENT;
    }

    public final float getPadding(int i10) {
        return this.mYogaNode.j(com.facebook.yoga.j.d(i10));
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final int getReactTag() {
        return this.mReactTag;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final int getRootTag() {
        p009a6.a.a(this.mRootTag != 0);
        return this.mRootTag;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public int getScreenHeight() {
        return this.mScreenHeight;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public int getScreenWidth() {
        return this.mScreenWidth;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public int getScreenX() {
        return this.mScreenX;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public int getScreenY() {
        return this.mScreenY;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final YogaValue getStyleHeight() {
        return this.mYogaNode.g();
    }

    public final YogaValue getStylePadding(int i10) {
        return this.mYogaNode.n(com.facebook.yoga.j.d(i10));
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final YogaValue getStyleWidth() {
        return this.mYogaNode.o();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final D0 getThemedContext() {
        return (D0) p009a6.a.c(this.mThemedContext);
    }

    public final int getTotalNativeChildren() {
        return this.mTotalNativeChildren;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final String getViewClass() {
        return (String) p009a6.a.c(this.mViewClassName);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public Integer getWidthMeasureSpec() {
        return this.mWidthMeasureSpec;
    }

    public final boolean hasNewLayout() {
        com.facebook.yoga.r rVar = this.mYogaNode;
        return rVar != null && rVar.q();
    }

    public final boolean hasUnseenUpdates() {
        return this.mNodeUpdated;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final boolean hasUpdates() {
        return this.mNodeUpdated || hasNewLayout() || isDirty();
    }

    public boolean hoistNativeChildren() {
        return false;
    }

    public final boolean isDirty() {
        com.facebook.yoga.r rVar = this.mYogaNode;
        return rVar != null && rVar.r();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final boolean isLayoutOnly() {
        return this.mIsLayoutOnly;
    }

    public boolean isMeasureDefined() {
        return this.mYogaNode.s();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public boolean isVirtual() {
        return false;
    }

    public boolean isVirtualAnchor() {
        return false;
    }

    public boolean isYogaLeafNode() {
        return isMeasureDefined();
    }

    public final void markLayoutSeen() {
        com.facebook.yoga.r rVar = this.mYogaNode;
        if (rVar != null) {
            rVar.u();
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final void markUpdateSeen() {
        this.mNodeUpdated = false;
        if (hasNewLayout()) {
            markLayoutSeen();
        }
    }

    public void markUpdated() {
        if (this.mNodeUpdated) {
            return;
        }
        this.mNodeUpdated = true;
        C1977s0 parent = getParent();
        if (parent != null) {
            parent.markUpdated();
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final void removeAllNativeChildren() {
        ArrayList<C1977s0> arrayList = this.mNativeChildren;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                this.mNativeChildren.get(size).mNativeParent = null;
            }
            this.mNativeChildren.clear();
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void removeAndDisposeAllChildren() {
        if (getChildCount() == 0) {
            return;
        }
        int totalNativeNodeContributionToParent = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (this.mYogaNode != null && !isYogaLeafNode()) {
                this.mYogaNode.v(childCount);
            }
            C1977s0 childAt = getChildAt(childCount);
            childAt.mParent = null;
            totalNativeNodeContributionToParent += childAt.getTotalNativeNodeContributionToParent();
            childAt.dispose();
        }
        ((ArrayList) p009a6.a.c(this.mChildren)).clear();
        markUpdated();
        this.mTotalNativeChildren -= totalNativeNodeContributionToParent;
        updateNativeChildrenCountInParent(-totalNativeNodeContributionToParent);
    }

    public void setAlignContent(com.facebook.yoga.a aVar) {
        this.mYogaNode.x(aVar);
    }

    public void setAlignItems(com.facebook.yoga.a aVar) {
        this.mYogaNode.y(aVar);
    }

    public void setAlignSelf(com.facebook.yoga.a aVar) {
        this.mYogaNode.z(aVar);
    }

    public void setBaselineFunction(com.facebook.yoga.b bVar) {
        this.mYogaNode.C(bVar);
    }

    public void setBorder(int i10, float f10) {
        this.mYogaNode.E(com.facebook.yoga.j.d(i10), f10);
    }

    public void setColumnGap(float f10) {
        this.mYogaNode.P(com.facebook.yoga.m.COLUMN, f10);
    }

    public void setColumnGapPercent(float f10) {
        this.mYogaNode.Q(com.facebook.yoga.m.COLUMN, f10);
    }

    public void setDefaultPadding(int i10, float f10) {
        this.mDefaultPadding.c(i10, f10);
        updatePadding();
    }

    public void setDisplay(com.facebook.yoga.i iVar) {
        this.mYogaNode.H(iVar);
    }

    public void setFlex(float f10) {
        this.mYogaNode.I(f10);
    }

    public void setFlexBasis(float f10) {
        this.mYogaNode.J(f10);
    }

    public void setFlexBasisAuto() {
        this.mYogaNode.K();
    }

    public void setFlexBasisPercent(float f10) {
        this.mYogaNode.L(f10);
    }

    public void setFlexDirection(com.facebook.yoga.l lVar) {
        this.mYogaNode.M(lVar);
    }

    public void setFlexGrow(float f10) {
        this.mYogaNode.N(f10);
    }

    public void setFlexShrink(float f10) {
        this.mYogaNode.O(f10);
    }

    public void setFlexWrap(com.facebook.yoga.x xVar) {
        this.mYogaNode.q0(xVar);
    }

    public void setGap(float f10) {
        this.mYogaNode.P(com.facebook.yoga.m.ALL, f10);
    }

    public void setGapPercent(float f10) {
        this.mYogaNode.P(com.facebook.yoga.m.ALL, f10);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final void setIsLayoutOnly(boolean z10) {
        p009a6.a.b(getParent() == null, "Must remove from no opt parent first");
        p009a6.a.b(this.mNativeParent == null, "Must remove from native parent first");
        p009a6.a.b(getNativeChildCount() == 0, "Must remove all native children first");
        this.mIsLayoutOnly = z10;
    }

    public void setJustifyContent(com.facebook.yoga.n nVar) {
        this.mYogaNode.U(nVar);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void setLayoutDirection(com.facebook.yoga.h hVar) {
        this.mYogaNode.G(hVar);
    }

    public void setMargin(int i10, float f10) {
        this.mYogaNode.V(com.facebook.yoga.j.d(i10), f10);
    }

    public void setMarginAuto(int i10) {
        this.mYogaNode.W(com.facebook.yoga.j.d(i10));
    }

    public void setMarginPercent(int i10, float f10) {
        this.mYogaNode.X(com.facebook.yoga.j.d(i10), f10);
    }

    public void setMeasureFunction(com.facebook.yoga.o oVar) {
        this.mYogaNode.c0(oVar);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void setMeasureSpecs(int i10, int i11) {
        this.mWidthMeasureSpec = Integer.valueOf(i10);
        this.mHeightMeasureSpec = Integer.valueOf(i11);
    }

    public void setOverflow(com.facebook.yoga.u uVar) {
        this.mYogaNode.h0(uVar);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void setPadding(int i10, float f10) {
        this.mPadding[i10] = f10;
        this.mPaddingIsPercent[i10] = false;
        updatePadding();
    }

    public void setPaddingPercent(int i10, float f10) {
        this.mPadding[i10] = f10;
        this.mPaddingIsPercent[i10] = !com.facebook.yoga.g.a(f10);
        updatePadding();
    }

    public void setPosition(int i10, float f10) {
        this.mYogaNode.k0(com.facebook.yoga.j.d(i10), f10);
    }

    public void setPositionPercent(int i10, float f10) {
        this.mYogaNode.l0(com.facebook.yoga.j.d(i10), f10);
    }

    public void setPositionType(com.facebook.yoga.v vVar) {
        this.mYogaNode.m0(vVar);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void setReactTag(int i10) {
        this.mReactTag = i10;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final void setRootTag(int i10) {
        this.mRootTag = i10;
    }

    public void setRowGap(float f10) {
        this.mYogaNode.P(com.facebook.yoga.m.ROW, f10);
    }

    public void setRowGapPercent(float f10) {
        this.mYogaNode.Q(com.facebook.yoga.m.ROW, f10);
    }

    public void setShouldNotifyOnLayout(boolean z10) {
        this.mShouldNotifyOnLayout = z10;
    }

    public void setStyleAspectRatio(float f10) {
        this.mYogaNode.B(f10);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void setStyleHeight(float f10) {
        this.mYogaNode.R(f10);
    }

    public void setStyleHeightAuto() {
        this.mYogaNode.S();
    }

    public void setStyleHeightPercent(float f10) {
        this.mYogaNode.T(f10);
    }

    public void setStyleMaxHeight(float f10) {
        this.mYogaNode.Y(f10);
    }

    public void setStyleMaxHeightPercent(float f10) {
        this.mYogaNode.Z(f10);
    }

    public void setStyleMaxWidth(float f10) {
        this.mYogaNode.a0(f10);
    }

    public void setStyleMaxWidthPercent(float f10) {
        this.mYogaNode.b0(f10);
    }

    public void setStyleMinHeight(float f10) {
        this.mYogaNode.d0(f10);
    }

    public void setStyleMinHeightPercent(float f10) {
        this.mYogaNode.e0(f10);
    }

    public void setStyleMinWidth(float f10) {
        this.mYogaNode.f0(f10);
    }

    public void setStyleMinWidthPercent(float f10) {
        this.mYogaNode.g0(f10);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void setStyleWidth(float f10) {
        this.mYogaNode.n0(f10);
    }

    public void setStyleWidthAuto() {
        this.mYogaNode.o0();
    }

    public void setStyleWidthPercent(float f10) {
        this.mYogaNode.p0(f10);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void setThemedContext(D0 d10) {
        this.mThemedContext = d10;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final void setViewClassName(String str) {
        this.mViewClassName = str;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final boolean shouldNotifyOnLayout() {
        return this.mShouldNotifyOnLayout;
    }

    public String toString() {
        return "[" + this.mViewClassName + " " + getReactTag() + "]";
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final void updateProperties(C1979t0 c1979t0) {
        U0.f(this, c1979t0);
        onAfterUpdateTransaction();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void addChildAt(C1977s0 c1977s0, int i10) {
        if (this.mChildren == null) {
            this.mChildren = new ArrayList<>(4);
        }
        this.mChildren.add(i10, c1977s0);
        c1977s0.mParent = this;
        if (this.mYogaNode != null && !isYogaLeafNode()) {
            com.facebook.yoga.r rVar = c1977s0.mYogaNode;
            if (rVar == null) {
                throw new RuntimeException("Cannot add a child that doesn't have a YogaNode to a parent without a measure function! (Trying to add a '" + c1977s0.toString() + "' to a '" + toString() + "')");
            }
            this.mYogaNode.a(rVar, i10);
        }
        markUpdated();
        int totalNativeNodeContributionToParent = c1977s0.getTotalNativeNodeContributionToParent();
        this.mTotalNativeChildren += totalNativeNodeContributionToParent;
        updateNativeChildrenCountInParent(totalNativeNodeContributionToParent);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final void addNativeChildAt(C1977s0 c1977s0, int i10) {
        p009a6.a.a(getNativeKind() == Z.PARENT);
        p009a6.a.a(c1977s0.getNativeKind() != Z.NONE);
        if (this.mNativeChildren == null) {
            this.mNativeChildren = new ArrayList<>(4);
        }
        this.mNativeChildren.add(i10, c1977s0);
        c1977s0.mNativeParent = this;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void calculateLayout(float f10, float f11) {
        this.mYogaNode.d(f10, f11);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final C1977s0 getChildAt(int i10) {
        ArrayList<C1977s0> arrayList = this.mChildren;
        if (arrayList != null) {
            return arrayList.get(i10);
        }
        throw new ArrayIndexOutOfBoundsException("Index " + i10 + " out of bounds: node has no children");
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final C1977s0 getLayoutParent() {
        C1977s0 c1977s0 = this.mLayoutParent;
        return c1977s0 != null ? c1977s0 : getNativeParent();
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final int getNativeOffsetForChild(C1977s0 c1977s0) {
        int totalNativeNodeContributionToParent = 0;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            C1977s0 childAt = getChildAt(i10);
            if (c1977s0 == childAt) {
                return totalNativeNodeContributionToParent;
            }
            totalNativeNodeContributionToParent += childAt.getTotalNativeNodeContributionToParent();
        }
        throw new RuntimeException("Child " + c1977s0.getReactTag() + " was not a child of " + this.mReactTag);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final C1977s0 getNativeParent() {
        return this.mNativeParent;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final C1977s0 getParent() {
        return this.mParent;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final int indexOf(C1977s0 c1977s0) {
        ArrayList<C1977s0> arrayList = this.mChildren;
        if (arrayList == null) {
            return -1;
        }
        return arrayList.indexOf(c1977s0);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final int indexOfNativeChild(C1977s0 c1977s0) {
        p009a6.a.c(this.mNativeChildren);
        return this.mNativeChildren.indexOf(c1977s0);
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public boolean isDescendantOf(C1977s0 c1977s0) {
        for (C1977s0 parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent == c1977s0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public C1977s0 removeChildAt(int i10) {
        ArrayList<C1977s0> arrayList = this.mChildren;
        if (arrayList == null) {
            throw new ArrayIndexOutOfBoundsException("Index " + i10 + " out of bounds: node has no children");
        }
        C1977s0 c1977s0Remove = arrayList.remove(i10);
        c1977s0Remove.mParent = null;
        if (this.mYogaNode != null && !isYogaLeafNode()) {
            this.mYogaNode.v(i10);
        }
        markUpdated();
        int totalNativeNodeContributionToParent = c1977s0Remove.getTotalNativeNodeContributionToParent();
        this.mTotalNativeChildren -= totalNativeNodeContributionToParent;
        updateNativeChildrenCountInParent(-totalNativeNodeContributionToParent);
        return c1977s0Remove;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final C1977s0 removeNativeChildAt(int i10) {
        p009a6.a.c(this.mNativeChildren);
        C1977s0 c1977s0Remove = this.mNativeChildren.remove(i10);
        c1977s0Remove.mNativeParent = null;
        return c1977s0Remove;
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public final void setLayoutParent(C1977s0 c1977s0) {
        this.mLayoutParent = c1977s0;
    }

    public void onAfterUpdateTransaction() {
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void onBeforeLayout(C1944b0 c1944b0) {
    }

    public void onCollectExtraUpdates(P0 p10) {
    }

    @Override // com.facebook.react.uimanager.InterfaceC1975r0
    public void setLocalData(Object obj) {
    }
}
