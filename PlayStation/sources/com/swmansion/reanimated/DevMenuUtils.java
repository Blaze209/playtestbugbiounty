package com.swmansion.reanimated;

import com.facebook.react.InterfaceC2001x;
import com.facebook.react.bridge.ReactApplicationContext;

/* JADX INFO: loaded from: classes2.dex */
public class DevMenuUtils {
    public static void addDevMenuOption(ReactApplicationContext reactApplicationContext, p151j6.c cVar) {
        if (reactApplicationContext.getApplicationContext() instanceof InterfaceC2001x) {
            p151j6.d dVarQ = reactApplicationContext.isBridgeless() ? ((InterfaceC2001x) reactApplicationContext.getApplicationContext()).b().q() : ((InterfaceC2001x) reactApplicationContext.getApplicationContext()).a().p().E();
            if (dVarQ == null) {
                throw new RuntimeException("[Reanimated] DevSupportManager is not available");
            }
            dVarQ.p("Toggle slow animations (Reanimated)", cVar);
        }
    }
}
