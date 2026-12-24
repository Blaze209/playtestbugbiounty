package com.reactnativecommunity.picker;

import N6.C0947s;
import N6.InterfaceC0949t;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.T0;

/* JADX INFO: loaded from: classes2.dex */
@p271r6.a(name = ReactDropdownPickerManager.REACT_CLASS)
public class ReactDropdownPickerManager extends ReactPickerManager implements InterfaceC0949t<j> {
    public static final String REACT_CLASS = "RNCAndroidDropdownPicker";
    private final T0<j> mDelegate = new C0947s(this);

    @Override // N6.InterfaceC0949t
    public /* bridge */ /* synthetic */ void blur(View view) {
        super.blur((j) view);
    }

    @Override // N6.InterfaceC0949t
    public /* bridge */ /* synthetic */ void focus(View view) {
        super.focus((j) view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected T0<j> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // N6.InterfaceC0949t
    @F6.a(customType = "Color", name = "color")
    public /* bridge */ /* synthetic */ void setColor(View view, Integer num) {
        super.setColor((j) view, num);
    }

    @Override // N6.InterfaceC0949t
    @F6.a(name = "dropdownIconColor")
    public /* bridge */ /* synthetic */ void setDropdownIconColor(View view, int i10) {
        super.setDropdownIconColor((j) view, i10);
    }

    @Override // N6.InterfaceC0949t
    @F6.a(name = "dropdownIconRippleColor")
    public /* bridge */ /* synthetic */ void setDropdownIconRippleColor(View view, int i10) {
        super.setDropdownIconRippleColor((j) view, i10);
    }

    @Override // N6.InterfaceC0949t
    @F6.a(defaultBoolean = true, name = "enabled")
    public /* bridge */ /* synthetic */ void setEnabled(View view, boolean z10) {
        super.setEnabled((j) view, z10);
    }

    @Override // N6.InterfaceC0949t
    @F6.a(name = "items")
    public /* bridge */ /* synthetic */ void setItems(View view, ReadableArray readableArray) {
        super.setItems((j) view, readableArray);
    }

    @Override // N6.InterfaceC0949t
    public /* bridge */ /* synthetic */ void setNativeSelected(View view, int i10) {
        super.setNativeSelected((j) view, i10);
    }

    @Override // N6.InterfaceC0949t
    @F6.a(defaultInt = 1, name = "numberOfLines")
    public /* bridge */ /* synthetic */ void setNumberOfLines(View view, int i10) {
        super.setNumberOfLines((j) view, i10);
    }

    @Override // N6.InterfaceC0949t
    @F6.a(name = "prompt")
    public /* bridge */ /* synthetic */ void setPrompt(View view, String str) {
        super.setPrompt((j) view, str);
    }

    @Override // N6.InterfaceC0949t
    @F6.a(name = "selected")
    public /* bridge */ /* synthetic */ void setSelected(View view, int i10) {
        super.setSelected((j) view, i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public j createViewInstance(D0 d10) {
        return new j(d10, 1);
    }
}
