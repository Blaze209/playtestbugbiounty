package com.facebook.react.views.text;

import com.facebook.react.uimanager.C1977s0;

/* JADX INFO: compiled from: ReactRawTextShadowNode.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends C1977s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25877a = null;

    public String b() {
        return this.f25877a;
    }

    @Override // com.facebook.react.uimanager.C1977s0, com.facebook.react.uimanager.InterfaceC1975r0
    public boolean isVirtual() {
        return true;
    }

    @F6.a(name = "text")
    public void setText(String str) {
        this.f25877a = str;
        markUpdated();
    }

    @Override // com.facebook.react.uimanager.C1977s0
    public String toString() {
        return getViewClass() + " [text: " + this.f25877a + "]";
    }
}
