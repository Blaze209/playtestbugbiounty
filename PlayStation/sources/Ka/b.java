package Ka;

import com.facebook.react.a0;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.sayem.keepawake.KCKeepAwake;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: KCKeepAwakePackage.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends a0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map d() {
        HashMap map = new HashMap();
        map.put("ReactNativeKCKeepAwake", new ReactModuleInfo("ReactNativeKCKeepAwake", "ReactNativeKCKeepAwake", false, false, false, false, false));
        return map;
    }

    @Override // com.facebook.react.AbstractC1894a, com.facebook.react.N
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (str.equals("ReactNativeKCKeepAwake")) {
            return new KCKeepAwake(reactApplicationContext);
        }
        return null;
    }

    @Override // com.facebook.react.AbstractC1894a
    public p286s6.a getReactModuleInfoProvider() {
        return new p286s6.a() { // from class: Ka.a
            @Override // p286s6.a
            public final Map getReactModuleInfos() {
                return b.d();
            }
        };
    }
}
