package p112gc;

import com.facebook.react.a0;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.zoontek.rnpermissions.RNPermissionsModule;
import java.util.HashMap;
import java.util.Map;
import p286s6.a;

/* JADX INFO: compiled from: RNPermissionsPackage.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends a0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map d() {
        HashMap map = new HashMap();
        map.put("RNPermissions", new ReactModuleInfo("RNPermissions", "RNPermissions", false, false, true, false, false));
        return map;
    }

    @Override // com.facebook.react.AbstractC1894a, com.facebook.react.N
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (str.equals("RNPermissions")) {
            return new RNPermissionsModule(reactApplicationContext);
        }
        return null;
    }

    @Override // com.facebook.react.AbstractC1894a
    public a getReactModuleInfoProvider() {
        return new a() { // from class: gc.b
            @Override // p286s6.a
            public final Map getReactModuleInfos() {
                return c.d();
            }
        };
    }
}
