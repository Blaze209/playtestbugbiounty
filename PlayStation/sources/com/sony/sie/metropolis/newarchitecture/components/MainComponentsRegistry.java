package com.sony.sie.metropolis.newarchitecture.components;

import com.facebook.jni.HybridData;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.soloader.SoLoader;
import p042c6.a;

/* JADX INFO: loaded from: classes2.dex */
@a
public class MainComponentsRegistry {

    @a
    private final HybridData mHybridData;

    static {
        SoLoader.t("fabricjni");
    }

    @a
    private MainComponentsRegistry(ComponentFactory componentFactory) {
        this.mHybridData = initHybrid(componentFactory);
    }

    @a
    private native HybridData initHybrid(ComponentFactory componentFactory);

    @a
    public static MainComponentsRegistry register(ComponentFactory componentFactory) {
        return new MainComponentsRegistry(componentFactory);
    }
}
