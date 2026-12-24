package com.facebook.react.views.scroll;

import K6.m;
import android.view.View;
import androidx.core.view.C1382f0;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.uimanager.C0;
import com.facebook.react.uimanager.C1941a;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.C1979t0;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.EnumC1952f0;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.W;
import com.playstation.ssowebview.SsoWebViewManager;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = ReactScrollViewManager.REACT_CLASS)
public class ReactScrollViewManager extends ViewGroupManager<f> implements h.b<f> {
    public static final String REACT_CLASS = "RCTScrollView";
    private static final int[] SPACING_TYPES = {8, 0, 2, 1, 3};
    private a mFpsListener;

    public ReactScrollViewManager() {
        this(null);
    }

    public static Map<String, Object> createExportedCustomDirectEventTypeConstants() {
        return p058d6.d.a().b(k.d(k.SCROLL), p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, SsoWebViewManager.PROP_SCROLL)).b(k.d(k.BEGIN_DRAG), p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onScrollBeginDrag")).b(k.d(k.END_DRAG), p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onScrollEndDrag")).b(k.d(k.MOMENTUM_BEGIN), p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onMomentumScrollBegin")).b(k.d(k.MOMENTUM_END), p058d6.d.d(SsoWebViewManager.WEB_VIEW_EVENT_REGISTRATION_NAME, "onMomentumScrollEnd")).a();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return h.a();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(createExportedCustomDirectEventTypeConstants());
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.M
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @F6.b(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public void setBorderColor(f fVar, int i10, Integer num) {
        C1941a.q(fVar, m.ALL, num);
    }

    @F6.b(defaultFloat = Float.NaN, names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS})
    public void setBorderRadius(f fVar, int i10, float f10) {
        C1941a.r(fVar, K6.d.values()[i10], Float.isNaN(f10) ? null : new LengthPercentage(f10, W.POINT));
    }

    @F6.a(name = "borderStyle")
    public void setBorderStyle(f fVar, String str) {
        C1941a.s(fVar, str == null ? null : K6.f.d(str));
    }

    @F6.b(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public void setBorderWidth(f fVar, int i10, float f10) {
        C1941a.t(fVar, m.values()[i10], Float.valueOf(f10));
    }

    @F6.a(customType = "Color", defaultInt = 0, name = "endFillColor")
    public void setBottomFillColor(f fVar, int i10) {
        fVar.setEndFillColor(i10);
    }

    @F6.a(customType = "Point", name = "contentOffset")
    public void setContentOffset(f fVar, ReadableMap readableMap) {
        fVar.setContentOffset(readableMap);
    }

    @F6.a(name = "decelerationRate")
    public void setDecelerationRate(f fVar, float f10) {
        fVar.setDecelerationRate(f10);
    }

    @F6.a(name = "disableIntervalMomentum")
    public void setDisableIntervalMomentum(f fVar, boolean z10) {
        fVar.setDisableIntervalMomentum(z10);
    }

    @F6.a(name = "fadingEdgeLength")
    public void setFadingEdgeLength(f fVar, int i10) {
        if (i10 > 0) {
            fVar.setVerticalFadingEdgeEnabled(true);
            fVar.setFadingEdgeLength(i10);
        } else {
            fVar.setVerticalFadingEdgeEnabled(false);
            fVar.setFadingEdgeLength(0);
        }
    }

    @F6.a(name = "isInvertedVirtualizedList")
    public void setIsInvertedVirtualizedList(f fVar, boolean z10) {
        if (z10) {
            fVar.setVerticalScrollbarPosition(1);
        } else {
            fVar.setVerticalScrollbarPosition(0);
        }
    }

    @F6.a(name = "maintainVisibleContentPosition")
    public void setMaintainVisibleContentPosition(f fVar, ReadableMap readableMap) {
        if (readableMap != null) {
            fVar.setMaintainVisibleContentPosition(b.C0319b.a(readableMap));
        } else {
            fVar.setMaintainVisibleContentPosition(null);
        }
    }

    @F6.a(name = "nestedScrollEnabled")
    public void setNestedScrollEnabled(f fVar, boolean z10) {
        C1382f0.A0(fVar, z10);
    }

    @F6.a(name = "overScrollMode")
    public void setOverScrollMode(f fVar, String str) {
        fVar.setOverScrollMode(i.n(str));
    }

    @F6.a(name = "overflow")
    public void setOverflow(f fVar, String str) {
        fVar.setOverflow(str);
    }

    @F6.a(name = "pagingEnabled")
    public void setPagingEnabled(f fVar, boolean z10) {
        fVar.setPagingEnabled(z10);
    }

    @F6.a(name = "persistentScrollbar")
    public void setPersistentScrollbar(f fVar, boolean z10) {
        fVar.setScrollbarFadingEnabled(!z10);
    }

    @F6.a(name = "pointerEvents")
    public void setPointerEvents(f fVar, String str) {
        fVar.setPointerEvents(EnumC1952f0.f(str));
    }

    @F6.a(name = "removeClippedSubviews")
    public void setRemoveClippedSubviews(f fVar, boolean z10) {
        fVar.setRemoveClippedSubviews(z10);
    }

    @F6.a(defaultBoolean = true, name = "scrollEnabled")
    public void setScrollEnabled(f fVar, boolean z10) {
        fVar.setScrollEnabled(z10);
        fVar.setFocusable(z10);
    }

    @F6.a(name = "scrollEventThrottle")
    public void setScrollEventThrottle(f fVar, int i10) {
        fVar.setScrollEventThrottle(i10);
    }

    @F6.a(name = "scrollPerfTag")
    public void setScrollPerfTag(f fVar, String str) {
        fVar.setScrollPerfTag(str);
    }

    @F6.a(name = "sendMomentumEvents")
    public void setSendMomentumEvents(f fVar, boolean z10) {
        fVar.setSendMomentumEvents(z10);
    }

    @F6.a(defaultBoolean = true, name = "showsVerticalScrollIndicator")
    public void setShowsVerticalScrollIndicator(f fVar, boolean z10) {
        fVar.setVerticalScrollBarEnabled(z10);
    }

    @F6.a(name = "snapToAlignment")
    public void setSnapToAlignment(f fVar, String str) {
        fVar.setSnapToAlignment(i.o(str));
    }

    @F6.a(name = "snapToEnd")
    public void setSnapToEnd(f fVar, boolean z10) {
        fVar.setSnapToEnd(z10);
    }

    @F6.a(name = "snapToInterval")
    public void setSnapToInterval(f fVar, float f10) {
        fVar.setSnapInterval((int) (f10 * C1950e0.c()));
    }

    @F6.a(name = "snapToOffsets")
    public void setSnapToOffsets(f fVar, ReadableArray readableArray) {
        if (readableArray == null || readableArray.size() == 0) {
            fVar.setSnapOffsets(null);
            return;
        }
        float fC = C1950e0.c();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            arrayList.add(Integer.valueOf((int) (readableArray.getDouble(i10) * ((double) fC))));
        }
        fVar.setSnapOffsets(arrayList);
    }

    @F6.a(name = "snapToStart")
    public void setSnapToStart(f fVar, boolean z10) {
        fVar.setSnapToStart(z10);
    }

    public ReactScrollViewManager(a aVar) {
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public f createViewInstance(D0 d10) {
        return new f(d10, null);
    }

    @Override // com.facebook.react.views.scroll.h.b
    public void flashScrollIndicators(f fVar) {
        fVar.p();
    }

    @Override // com.facebook.react.views.scroll.h.b
    public void scrollTo(f fVar, h.c cVar) {
        fVar.k();
        if (cVar.mAnimated) {
            fVar.c(cVar.mDestX, cVar.mDestY);
        } else {
            fVar.scrollTo(cVar.mDestX, cVar.mDestY);
        }
    }

    @Override // com.facebook.react.views.scroll.h.b
    public void scrollToEnd(f fVar, h.d dVar) {
        View childAt = fVar.getChildAt(0);
        if (childAt == null) {
            throw new RetryableMountingLayerException("scrollToEnd called on ScrollView without child");
        }
        int height = childAt.getHeight() + fVar.getPaddingBottom();
        fVar.k();
        if (dVar.mAnimated) {
            fVar.c(fVar.getScrollX(), height);
        } else {
            fVar.scrollTo(fVar.getScrollX(), height);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(f fVar, C1979t0 c1979t0, C0 c10) {
        fVar.setStateWrapper(c10);
        return null;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(f fVar, int i10, ReadableArray readableArray) {
        h.b(this, fVar, i10, readableArray);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(f fVar, String str, ReadableArray readableArray) {
        h.c(this, fVar, str, readableArray);
    }

    @F6.a(name = "horizontal")
    public void setHorizontal(f fVar, boolean z10) {
    }
}
