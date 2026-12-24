package com.facebook.react.uimanager;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.layoutReanimation.ReanimatedNativeHierarchyManager;

/* JADX INFO: renamed from: com.facebook.react.uimanager.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReanimatedUIImplementation.java */
/* JADX INFO: loaded from: classes2.dex */
public class C1987x0 extends I0 {
    public C1987x0(ReactApplicationContext reactApplicationContext, Y0 y10, EventDispatcher eventDispatcher, int i10) {
        super(reactApplicationContext, y10, new P0(reactApplicationContext, new ReanimatedNativeHierarchyManager(y10, reactApplicationContext), i10), eventDispatcher);
    }

    @Override // com.facebook.react.uimanager.I0
    public void u(int i10, ReadableArray readableArray, ReadableArray readableArray2, ReadableArray readableArray3, ReadableArray readableArray4, ReadableArray readableArray5) throws Throwable {
        super.u(i10, readableArray, readableArray2, readableArray3, readableArray4, readableArray5);
    }
}
