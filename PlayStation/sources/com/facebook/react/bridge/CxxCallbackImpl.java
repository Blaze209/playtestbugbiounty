package com.facebook.react.bridge;

import com.facebook.jni.HybridClassBase;

/* JADX INFO: loaded from: classes2.dex */
@p042c6.a
public class CxxCallbackImpl extends HybridClassBase implements Callback {
    @p042c6.a
    private CxxCallbackImpl() {
    }

    private native void nativeInvoke(NativeArray nativeArray);

    @Override // com.facebook.react.bridge.Callback
    public void invoke(Object... objArr) {
        nativeInvoke(Arguments.fromJavaArgs(objArr));
    }
}
