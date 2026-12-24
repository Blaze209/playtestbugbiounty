package com.a11yorder;

import com.facebook.react.views.view.ReactViewManager;
import p313u3.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class A11yIndexViewManagerSpec<T extends a> extends ReactViewManager {
    public abstract void focus(T t10);

    public abstract void setOrderIndex(T t10, int i10);

    public abstract void setOrderKey(T t10, String str);
}
