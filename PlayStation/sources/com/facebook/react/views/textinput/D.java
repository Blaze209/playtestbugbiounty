package com.facebook.react.views.textinput;

import android.view.ViewGroup;
import android.widget.EditText;
import androidx.core.view.C1382f0;
import com.facebook.react.uimanager.D0;
import com.facebook.react.uimanager.P0;

/* JADX INFO: compiled from: ReactTextInputShadowNode.java */
/* JADX INFO: loaded from: classes2.dex */
public class D extends com.facebook.react.views.text.c implements com.facebook.yoga.o {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f25989B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private EditText f25990C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private r f25991D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private String f25992E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private String f25993F;

    public D(com.facebook.react.views.text.j jVar) {
        super(jVar);
        this.f25989B = -1;
        this.f25992E = null;
        this.f25993F = null;
        this.f25857j = 1;
        g();
    }

    private void g() {
        setMeasureFunction(this);
    }

    @Override // com.facebook.yoga.o
    public long a(com.facebook.yoga.r rVar, float f10, com.facebook.yoga.p pVar, float f11, com.facebook.yoga.p pVar2) {
        EditText editText = (EditText) p009a6.a.c(this.f25990C);
        r rVar2 = this.f25991D;
        if (rVar2 != null) {
            rVar2.a(editText);
        } else {
            editText.setTextSize(0, this.f25848a.c());
            int i10 = this.f25855h;
            if (i10 != -1) {
                editText.setLines(i10);
            }
            int breakStrategy = editText.getBreakStrategy();
            int i11 = this.f25857j;
            if (breakStrategy != i11) {
                editText.setBreakStrategy(i11);
            }
        }
        editText.setHint(e());
        editText.measure(com.facebook.react.views.view.e.a(f10, pVar), com.facebook.react.views.view.e.a(f11, pVar2));
        return com.facebook.yoga.q.b(editText.getMeasuredWidth(), editText.getMeasuredHeight());
    }

    protected EditText d() {
        return new EditText(new androidx.appcompat.view.d(getThemedContext(), com.facebook.react.r.f25023f));
    }

    public String e() {
        return this.f25993F;
    }

    public String f() {
        return this.f25992E;
    }

    @Override // com.facebook.react.uimanager.C1977s0
    public boolean isVirtualAnchor() {
        return true;
    }

    @Override // com.facebook.react.uimanager.C1977s0
    public boolean isYogaLeafNode() {
        return true;
    }

    @Override // com.facebook.react.uimanager.C1977s0
    public void onCollectExtraUpdates(P0 p10) {
        super.onCollectExtraUpdates(p10);
        if (this.f25989B != -1) {
            p10.O(getReactTag(), new com.facebook.react.views.text.h(c(this, f(), false, null), this.f25989B, this.f25873z, getPadding(0), getPadding(1), getPadding(2), getPadding(3), this.f25856i, this.f25857j, this.f25859l));
        }
    }

    @Override // com.facebook.react.uimanager.C1977s0, com.facebook.react.uimanager.InterfaceC1975r0
    public void setLocalData(Object obj) {
        p009a6.a.a(obj instanceof r);
        this.f25991D = (r) obj;
        dirty();
    }

    @F6.a(name = "mostRecentEventCount")
    public void setMostRecentEventCount(int i10) {
        this.f25989B = i10;
    }

    @Override // com.facebook.react.uimanager.C1977s0, com.facebook.react.uimanager.InterfaceC1975r0
    public void setPadding(int i10, float f10) {
        super.setPadding(i10, f10);
        markUpdated();
    }

    @F6.a(name = "placeholder")
    public void setPlaceholder(String str) {
        this.f25993F = str;
        markUpdated();
    }

    @F6.a(name = "text")
    public void setText(String str) {
        this.f25992E = str;
        markUpdated();
    }

    @Override // com.facebook.react.views.text.c
    public void setTextBreakStrategy(String str) {
        if (str == null || "simple".equals(str)) {
            this.f25857j = 0;
            return;
        }
        if ("highQuality".equals(str)) {
            this.f25857j = 1;
            return;
        }
        if ("balanced".equals(str)) {
            this.f25857j = 2;
            return;
        }
        M4.a.J("ReactNative", "Invalid textBreakStrategy: " + str);
        this.f25857j = 0;
    }

    @Override // com.facebook.react.uimanager.C1977s0, com.facebook.react.uimanager.InterfaceC1975r0
    public void setThemedContext(D0 d10) {
        super.setThemedContext(d10);
        EditText editTextD = d();
        setDefaultPadding(4, C1382f0.E(editTextD));
        setDefaultPadding(1, editTextD.getPaddingTop());
        setDefaultPadding(5, C1382f0.D(editTextD));
        setDefaultPadding(3, editTextD.getPaddingBottom());
        this.f25990C = editTextD;
        editTextD.setPadding(0, 0, 0, 0);
        this.f25990C.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    }

    public D() {
        this(null);
    }
}
