package Ca;

import com.facebook.react.N;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.playstation.systeminfo.AccessibilityInfoModule;
import com.playstation.systeminfo.AppInfoModule;
import com.playstation.systeminfo.DeviceInfoModule;
import com.playstation.systeminfo.ScreenInfoModule;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: SystemInfoPackage.java */
/* JADX INFO: loaded from: classes2.dex */
public class p implements N {
    @Override // com.facebook.react.N
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceInfoModule(reactApplicationContext));
        arrayList.add(new AppInfoModule(reactApplicationContext));
        arrayList.add(new ScreenInfoModule(reactApplicationContext));
        arrayList.add(new AccessibilityInfoModule(reactApplicationContext));
        return arrayList;
    }

    @Override // com.facebook.react.N
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        return Collections.emptyList();
    }
}
