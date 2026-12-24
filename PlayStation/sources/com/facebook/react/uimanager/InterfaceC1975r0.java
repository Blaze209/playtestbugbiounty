package com.facebook.react.uimanager;

import com.facebook.react.uimanager.InterfaceC1975r0;
import com.facebook.yoga.YogaValue;

/* JADX INFO: renamed from: com.facebook.react.uimanager.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReactShadowNode.java */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1975r0<T extends InterfaceC1975r0> {
    void addChildAt(T t10, int i10);

    void addNativeChildAt(T t10, int i10);

    void calculateLayout();

    void calculateLayout(float f10, float f11);

    Iterable<? extends InterfaceC1975r0> calculateLayoutOnChildren();

    void dirty();

    void dispatchUpdates(float f10, float f11, P0 p10, C1944b0 c1944b0);

    boolean dispatchUpdatesWillChangeLayout(float f10, float f11);

    void dispose();

    T getChildAt(int i10);

    int getChildCount();

    Integer getHeightMeasureSpec();

    com.facebook.yoga.h getLayoutDirection();

    float getLayoutHeight();

    T getLayoutParent();

    float getLayoutWidth();

    float getLayoutX();

    float getLayoutY();

    int getNativeChildCount();

    Z getNativeKind();

    int getNativeOffsetForChild(T t10);

    T getNativeParent();

    T getParent();

    int getReactTag();

    int getRootTag();

    int getScreenHeight();

    int getScreenWidth();

    int getScreenX();

    int getScreenY();

    YogaValue getStyleHeight();

    YogaValue getStyleWidth();

    D0 getThemedContext();

    String getViewClass();

    Integer getWidthMeasureSpec();

    boolean hasUpdates();

    int indexOf(T t10);

    int indexOfNativeChild(T t10);

    boolean isDescendantOf(T t10);

    boolean isLayoutOnly();

    boolean isVirtual();

    void markUpdateSeen();

    void onBeforeLayout(C1944b0 c1944b0);

    void removeAllNativeChildren();

    void removeAndDisposeAllChildren();

    T removeChildAt(int i10);

    T removeNativeChildAt(int i10);

    void setIsLayoutOnly(boolean z10);

    void setLayoutDirection(com.facebook.yoga.h hVar);

    void setLayoutParent(T t10);

    void setLocalData(Object obj);

    void setMeasureSpecs(int i10, int i11);

    void setPadding(int i10, float f10);

    void setReactTag(int i10);

    void setRootTag(int i10);

    void setStyleHeight(float f10);

    void setStyleWidth(float f10);

    void setThemedContext(D0 d10);

    void setViewClassName(String str);

    boolean shouldNotifyOnLayout();

    void updateProperties(C1979t0 c1979t0);
}
