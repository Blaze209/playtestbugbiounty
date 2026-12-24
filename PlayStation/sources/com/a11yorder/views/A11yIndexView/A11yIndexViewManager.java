package com.a11yorder.views.A11yIndexView;

import android.view.View;
import android.view.ViewGroup;
import com.a11yorder.A11yIndexViewManagerSpec;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.D0;
import com.facebook.react.views.view.g;

/* JADX INFO: loaded from: classes.dex */
@p271r6.a(name = A11yIndexViewManager.NAME)
public class A11yIndexViewManager extends A11yIndexViewManagerSpec<p313u3.a> {
    public static final String NAME = "A11yIndexView";

    class a implements ViewGroup.OnHierarchyChangeListener {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p313u3.a f22962q;

        a(p313u3.a aVar) {
            this.f22962q = aVar;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            this.f22962q.f(view2);
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            this.f22962q.h(view2);
        }
    }

    @Override // com.a11yorder.A11yIndexViewManagerSpec
    public void focus(p313u3.a aVar) {
        focus(aVar);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.a11yorder.A11yIndexViewManagerSpec
    @F6.a(name = "orderIndex")
    public void setOrderIndex(p313u3.a aVar, int i10) {
        aVar.setIndex(i10);
    }

    @Override // com.a11yorder.A11yIndexViewManagerSpec
    @F6.a(name = "orderKey")
    public void setOrderKey(p313u3.a aVar, String str) {
        aVar.setOrderKey(str);
    }

    private <T extends g> void focus(T t10) {
        p298t3.a.a(t10);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public void receiveCommand(g gVar, String str, ReadableArray readableArray) {
        if (str.equals("focus")) {
            focus(gVar);
        } else {
            super.receiveCommand(gVar, str, readableArray);
        }
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public p313u3.a createViewInstance(D0 d10) {
        p313u3.a aVar = new p313u3.a(d10);
        aVar.setOnHierarchyChangeListener(new a(aVar));
        return aVar;
    }
}
