package T2;

import cl.json.RNShare;
import com.facebook.react.a0;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: RNSharePackage.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends a0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map d() {
        HashMap map = new HashMap();
        map.put("RNShare", new ReactModuleInfo("RNShare", "RNShare", false, false, true, false, false));
        return map;
    }

    @Override // com.facebook.react.AbstractC1894a, com.facebook.react.N
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (str.equals("RNShare")) {
            return new RNShare(reactApplicationContext);
        }
        return null;
    }

    @Override // com.facebook.react.AbstractC1894a
    public p286s6.a getReactModuleInfoProvider() {
        return new p286s6.a() { // from class: T2.b
            @Override // p286s6.a
            public final Map getReactModuleInfos() {
                return c.d();
            }
        };
    }
}
