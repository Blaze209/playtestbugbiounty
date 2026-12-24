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
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = ReactHorizontalScrollViewManager.REACT_CLASS)
public class ReactHorizontalScrollViewManager extends ViewGroupManager<e> implements h.b<e> {
    public static final String REACT_CLASS = "AndroidHorizontalScrollView";
    private static final int[] SPACING_TYPES = {8, 0, 2, 1, 3};
    private a mFpsListener;

    public ReactHorizontalScrollViewManager() {
        this(null);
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
    public void setBorderColor(e eVar, int i10, Integer num) {
        C1941a.q(eVar, m.ALL, num);
    }

    @F6.b(defaultFloat = Float.NaN, names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS})
    public void setBorderRadius(e eVar, int i10, float f10) {
        C1941a.r(eVar, K6.d.values()[i10], Float.isNaN(f10) ? null : new LengthPercentage(f10, W.POINT));
    }

    @F6.a(name = "borderStyle")
    public void setBorderStyle(e eVar, String str) {
        C1941a.s(eVar, str == null ? null : K6.f.d(str));
    }

    @F6.b(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public void setBorderWidth(e eVar, int i10, float f10) {
        C1941a.t(eVar, m.values()[i10], Float.valueOf(f10));
    }

    @F6.a(customType = "Color", defaultInt = 0, name = "endFillColor")
    public void setBottomFillColor(e eVar, int i10) {
        eVar.setEndFillColor(i10);
    }

    @F6.a(name = "contentOffset")
    public void setContentOffset(e eVar, ReadableMap readableMap) {
        if (readableMap != null) {
            eVar.scrollTo((int) C1950e0.g(readableMap.hasKey("x") ? readableMap.getDouble("x") : 0.0d), (int) C1950e0.g(readableMap.hasKey("y") ? readableMap.getDouble("y") : 0.0d));
        } else {
            eVar.scrollTo(0, 0);
        }
    }

    @F6.a(name = "decelerationRate")
    public void setDecelerationRate(e eVar, float f10) {
        eVar.setDecelerationRate(f10);
    }

    @F6.a(name = "disableIntervalMomentum")
    public void setDisableIntervalMomentum(e eVar, boolean z10) {
        eVar.setDisableIntervalMomentum(z10);
    }

    @F6.a(name = "fadingEdgeLength")
    public void setFadingEdgeLength(e eVar, int i10) {
        if (i10 > 0) {
            eVar.setHorizontalFadingEdgeEnabled(true);
            eVar.setFadingEdgeLength(i10);
        } else {
            eVar.setHorizontalFadingEdgeEnabled(false);
            eVar.setFadingEdgeLength(0);
        }
    }

    @F6.a(name = "maintainVisibleContentPosition")
    public void setMaintainVisibleContentPosition(e eVar, ReadableMap readableMap) {
        if (readableMap != null) {
            eVar.setMaintainVisibleContentPosition(b.C0319b.a(readableMap));
        } else {
            eVar.setMaintainVisibleContentPosition(null);
        }
    }

    @F6.a(name = "nestedScrollEnabled")
    public void setNestedScrollEnabled(e eVar, boolean z10) {
        C1382f0.A0(eVar, z10);
    }

    @F6.a(name = "overScrollMode")
    public void setOverScrollMode(e eVar, String str) {
        eVar.setOverScrollMode(i.n(str));
    }

    @F6.a(name = "overflow")
    public void setOverflow(e eVar, String str) {
        eVar.setOverflow(str);
    }

    @F6.a(name = "pagingEnabled")
    public void setPagingEnabled(e eVar, boolean z10) {
        eVar.setPagingEnabled(z10);
    }

    @F6.a(name = "persistentScrollbar")
    public void setPersistentScrollbar(e eVar, boolean z10) {
        eVar.setScrollbarFadingEnabled(!z10);
    }

    @F6.a(name = "pointerEvents")
    public void setPointerEvents(e eVar, String str) {
        eVar.setPointerEvents(EnumC1952f0.f(str));
    }

    @F6.a(name = "removeClippedSubviews")
    public void setRemoveClippedSubviews(e eVar, boolean z10) {
        eVar.setRemoveClippedSubviews(z10);
    }

    @F6.a(defaultBoolean = true, name = "scrollEnabled")
    public void setScrollEnabled(e eVar, boolean z10) {
        eVar.setScrollEnabled(z10);
    }

    @F6.a(name = "scrollEventThrottle")
    public void setScrollEventThrottle(e eVar, int i10) {
        eVar.setScrollEventThrottle(i10);
    }

    @F6.a(name = "scrollPerfTag")
    public void setScrollPerfTag(e eVar, String str) {
        eVar.setScrollPerfTag(str);
    }

    @F6.a(name = "sendMomentumEvents")
    public void setSendMomentumEvents(e eVar, boolean z10) {
        eVar.setSendMomentumEvents(z10);
    }

    @F6.a(defaultBoolean = true, name = "showsHorizontalScrollIndicator")
    public void setShowsHorizontalScrollIndicator(e eVar, boolean z10) {
        eVar.setHorizontalScrollBarEnabled(z10);
    }

    @F6.a(name = "snapToAlignment")
    public void setSnapToAlignment(e eVar, String str) {
        eVar.setSnapToAlignment(i.o(str));
    }

    @F6.a(name = "snapToEnd")
    public void setSnapToEnd(e eVar, boolean z10) {
        eVar.setSnapToEnd(z10);
    }

    @F6.a(name = "snapToInterval")
    public void setSnapToInterval(e eVar, float f10) {
        eVar.setSnapInterval((int) (f10 * C1950e0.c()));
    }

    @F6.a(name = "snapToOffsets")
    public void setSnapToOffsets(e eVar, ReadableArray readableArray) {
        if (readableArray == null || readableArray.size() == 0) {
            eVar.setSnapOffsets(null);
            return;
        }
        float fC = C1950e0.c();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            arrayList.add(Integer.valueOf((int) (readableArray.getDouble(i10) * ((double) fC))));
        }
        eVar.setSnapOffsets(arrayList);
    }

    @F6.a(name = "snapToStart")
    public void setSnapToStart(e eVar, boolean z10) {
        eVar.setSnapToStart(z10);
    }

    public ReactHorizontalScrollViewManager(a aVar) {
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public e createViewInstance(D0 d10) {
        return new e(d10, null);
    }

    @Override // com.facebook.react.views.scroll.h.b
    public void flashScrollIndicators(e eVar) {
        eVar.r();
    }

    @Override // com.facebook.react.views.scroll.h.b
    public void scrollTo(e eVar, h.c cVar) {
        eVar.k();
        if (cVar.mAnimated) {
            eVar.c(cVar.mDestX, cVar.mDestY);
        } else {
            eVar.scrollTo(cVar.mDestX, cVar.mDestY);
        }
    }

    @Override // com.facebook.react.views.scroll.h.b
    public void scrollToEnd(e eVar, h.d dVar) {
        View childAt = eVar.getChildAt(0);
        if (childAt == null) {
            throw new RetryableMountingLayerException("scrollToEnd called on HorizontalScrollView without child");
        }
        int width = childAt.getWidth() + eVar.getPaddingRight();
        eVar.k();
        if (dVar.mAnimated) {
            eVar.c(width, eVar.getScrollY());
        } else {
            eVar.scrollTo(width, eVar.getScrollY());
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(e eVar, C1979t0 c1979t0, C0 c10) {
        eVar.setStateWrapper(c10);
        return null;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(e eVar, int i10, ReadableArray readableArray) {
        h.b(this, eVar, i10, readableArray);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(e eVar, String str, ReadableArray readableArray) {
        h.c(this, eVar, str, readableArray);
    }

    @F6.a(name = "horizontal")
    public void setHorizontal(e eVar, boolean z10) {
    }
}
