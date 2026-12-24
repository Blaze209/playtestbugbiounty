package com.facebook.react.views.switchview;

import N6.C0924g;
import N6.InterfaceC0926h;
import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C1950e0;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.J0;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.T;
import com.facebook.react.uimanager.T0;
import com.facebook.yoga.o;
import com.facebook.yoga.p;
import com.facebook.yoga.q;
import com.facebook.yoga.r;

/* JADX INFO: loaded from: classes2.dex */
public class ReactSwitchManager extends SimpleViewManager<com.facebook.react.views.switchview.a> implements InterfaceC0926h<com.facebook.react.views.switchview.a> {
    private static final CompoundButton.OnCheckedChangeListener ON_CHECKED_CHANGE_LISTENER = new a();
    public static final String REACT_CLASS = "AndroidSwitch";
    private final T0<com.facebook.react.views.switchview.a> mDelegate = new C0924g(this);

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            ReactContext reactContext = (ReactContext) compoundButton.getContext();
            int id2 = compoundButton.getId();
            J0.c(reactContext, id2).c(new com.facebook.react.views.switchview.b(J0.e(reactContext), id2, z10));
        }
    }

    static class b extends T implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f25837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f25838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f25839c;

        private void b() {
            setMeasureFunction(this);
        }

        @Override // com.facebook.yoga.o
        public long a(r rVar, float f10, p pVar, float f11, p pVar2) {
            if (!this.f25839c) {
                com.facebook.react.views.switchview.a aVar = new com.facebook.react.views.switchview.a(getThemedContext());
                aVar.setShowText(false);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                aVar.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                this.f25837a = aVar.getMeasuredWidth();
                this.f25838b = aVar.getMeasuredHeight();
                this.f25839c = true;
            }
            return q.b(this.f25837a, this.f25838b);
        }

        private b() {
            b();
        }
    }

    private static void setValueInternal(com.facebook.react.views.switchview.a aVar, boolean z10) {
        aVar.setOnCheckedChangeListener(null);
        aVar.setOn(z10);
        aVar.setOnCheckedChangeListener(ON_CHECKED_CHANGE_LISTENER);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected T0<com.facebook.react.views.switchview.a> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.SimpleViewManager, com.facebook.react.uimanager.ViewManager
    public Class getShadowNodeClass() {
        return b.class;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public long measure(Context context, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f10, p pVar, float f11, p pVar2, float[] fArr) {
        com.facebook.react.views.switchview.a aVar = new com.facebook.react.views.switchview.a(context);
        aVar.setShowText(false);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        aVar.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        return q.a(C1950e0.f(aVar.getMeasuredWidth()), C1950e0.f(aVar.getMeasuredHeight()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(D0 d10, com.facebook.react.views.switchview.a aVar) {
        aVar.setOnCheckedChangeListener(ON_CHECKED_CHANGE_LISTENER);
    }

    @Override // com.facebook.react.uimanager.SimpleViewManager, com.facebook.react.uimanager.ViewManager
    public T createShadowNodeInstance() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public com.facebook.react.views.switchview.a createViewInstance(D0 d10) {
        com.facebook.react.views.switchview.a aVar = new com.facebook.react.views.switchview.a(d10);
        aVar.setShowText(false);
        return aVar;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(com.facebook.react.views.switchview.a aVar, String str, ReadableArray readableArray) {
        str.hashCode();
        if (str.equals("setNativeValue")) {
            boolean z10 = false;
            if (readableArray != null && readableArray.getBoolean(0)) {
                z10 = true;
            }
            setValueInternal(aVar, z10);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setBackgroundColor(com.facebook.react.views.switchview.a aVar, int i10) {
        aVar.setBackgroundColor(i10);
    }

    @Override // N6.InterfaceC0926h
    @F6.a(defaultBoolean = false, name = "disabled")
    public void setDisabled(com.facebook.react.views.switchview.a aVar, boolean z10) {
        aVar.setEnabled(!z10);
    }

    @Override // N6.InterfaceC0926h
    @F6.a(defaultBoolean = true, name = "enabled")
    public void setEnabled(com.facebook.react.views.switchview.a aVar, boolean z10) {
        aVar.setEnabled(z10);
    }

    @Override // N6.InterfaceC0926h
    public void setNativeValue(com.facebook.react.views.switchview.a aVar, boolean z10) {
        setValueInternal(aVar, z10);
    }

    @Override // N6.InterfaceC0926h
    @F6.a(name = "on")
    public void setOn(com.facebook.react.views.switchview.a aVar, boolean z10) {
        setValueInternal(aVar, z10);
    }

    @Override // N6.InterfaceC0926h
    @F6.a(customType = "Color", name = "thumbColor")
    public void setThumbColor(com.facebook.react.views.switchview.a aVar, Integer num) {
        aVar.setThumbColor(num);
    }

    @Override // N6.InterfaceC0926h
    @F6.a(customType = "Color", name = "thumbTintColor")
    public void setThumbTintColor(com.facebook.react.views.switchview.a aVar, Integer num) {
        setThumbColor(aVar, num);
    }

    @Override // N6.InterfaceC0926h
    @F6.a(customType = "Color", name = "trackColorForFalse")
    public void setTrackColorForFalse(com.facebook.react.views.switchview.a aVar, Integer num) {
        aVar.setTrackColorForFalse(num);
    }

    @Override // N6.InterfaceC0926h
    @F6.a(customType = "Color", name = "trackColorForTrue")
    public void setTrackColorForTrue(com.facebook.react.views.switchview.a aVar, Integer num) {
        aVar.setTrackColorForTrue(num);
    }

    @Override // N6.InterfaceC0926h
    @F6.a(customType = "Color", name = "trackTintColor")
    public void setTrackTintColor(com.facebook.react.views.switchview.a aVar, Integer num) {
        aVar.setTrackColor(num);
    }

    @Override // N6.InterfaceC0926h
    @F6.a(name = "value")
    public void setValue(com.facebook.react.views.switchview.a aVar, boolean z10) {
        setValueInternal(aVar, z10);
    }
}
