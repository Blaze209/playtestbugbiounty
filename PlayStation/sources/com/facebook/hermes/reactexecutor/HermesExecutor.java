package com.facebook.hermes.reactexecutor;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.JavaScriptExecutor;
import com.facebook.soloader.SoLoader;

/* JADX INFO: loaded from: classes.dex */
public class HermesExecutor extends JavaScriptExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f23729a;

    static {
        a();
    }

    HermesExecutor(A5.a aVar, boolean z10, String str) {
        super(initHybridDefaultConfig(z10, str));
    }

    public static void a() {
        if (f23729a == null) {
            SoLoader.t("hermes");
            SoLoader.t("hermes_executor");
            f23729a = p090f6.a.DEBUG ? "Debug" : "Release";
        }
    }

    private static native HybridData initHybrid(boolean z10, String str, long j10);

    private static native HybridData initHybridDefaultConfig(boolean z10, String str);

    @Override // com.facebook.react.bridge.JavaScriptExecutor
    public String getName() {
        return "HermesExecutor" + f23729a;
    }
}
