package com.facebook.react.views.scroll;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.C1371a;
import com.facebook.react.C1934n;
import com.facebook.react.bridge.AssertionException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C1954g0;
import p355x0.v;

/* JADX INFO: compiled from: ReactScrollViewAccessibilityDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
class g extends C1371a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f25780d = g.class.getSimpleName();

    g() {
    }

    private void n(View view, AccessibilityEvent accessibilityEvent) {
        boolean zA;
        View childAt;
        ReadableMap readableMap;
        ReadableMap readableMap2 = (ReadableMap) view.getTag(C1934n.f24951b);
        if (readableMap2 == null) {
            return;
        }
        accessibilityEvent.setItemCount(readableMap2.getInt("itemCount"));
        if (!(view instanceof ViewGroup)) {
            return;
        }
        View childAt2 = ((ViewGroup) view).getChildAt(0);
        if (!(childAt2 instanceof ViewGroup)) {
            return;
        }
        Integer numValueOf = null;
        int i10 = 0;
        Integer numValueOf2 = null;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) childAt2;
            if (i10 >= viewGroup.getChildCount()) {
                return;
            }
            View childAt3 = viewGroup.getChildAt(i10);
            if (view instanceof f) {
                zA = ((f) view).x(childAt3);
            } else if (!(view instanceof e)) {
                return;
            } else {
                zA = ((e) view).A(childAt3);
            }
            ReadableMap readableMap3 = (ReadableMap) childAt3.getTag(C1934n.f24952c);
            if (!(childAt3 instanceof ViewGroup)) {
                return;
            }
            ViewGroup viewGroup2 = (ViewGroup) childAt3;
            if (viewGroup2.getChildCount() > 0 && readableMap3 == null && (childAt = viewGroup2.getChildAt(0)) != null && (readableMap = (ReadableMap) childAt.getTag(C1934n.f24952c)) != null) {
                readableMap3 = readableMap;
            }
            if (zA && readableMap3 != null) {
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(readableMap3.getInt("itemIndex"));
                }
                numValueOf2 = Integer.valueOf(readableMap3.getInt("itemIndex"));
            }
            if (numValueOf != null && numValueOf2 != null) {
                accessibilityEvent.setFromIndex(numValueOf.intValue());
                accessibilityEvent.setToIndex(numValueOf2.intValue());
            }
            i10++;
        }
    }

    private void o(View view, v vVar) {
        C1954g0.e eVarF = C1954g0.e.f(view);
        if (eVarF != null) {
            C1954g0.l0(vVar, eVarF, view.getContext());
        }
        ReadableMap readableMap = (ReadableMap) view.getTag(C1934n.f24951b);
        if (readableMap != null) {
            vVar.m0(v.e.a(readableMap.getInt("rowCount"), readableMap.getInt("columnCount"), readableMap.getBoolean("hierarchical")));
        }
        if (view instanceof f) {
            vVar.F0(((f) view).getScrollEnabled());
        } else if (view instanceof e) {
            vVar.F0(((e) view).getScrollEnabled());
        }
    }

    @Override // androidx.core.view.C1371a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if ((view instanceof f) || (view instanceof e)) {
            n(view, accessibilityEvent);
            return;
        }
        ReactSoftExceptionLogger.logSoftException(this.f25780d, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactScrollView or ReactHorizontalScrollView, not with class: " + view.getClass().getSimpleName()));
    }

    @Override // androidx.core.view.C1371a
    public void g(View view, v vVar) {
        super.g(view, vVar);
        if ((view instanceof f) || (view instanceof e)) {
            o(view, vVar);
            return;
        }
        ReactSoftExceptionLogger.logSoftException(this.f25780d, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactScrollView or ReactHorizontalScrollView, not with class: " + view.getClass().getSimpleName()));
    }
}
