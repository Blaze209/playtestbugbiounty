package S9;

import com.facebook.react.N;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.mfrachet.rn.viewManagers.PortalDestinationManager;
import com.mfrachet.rn.viewManagers.PortalOriginManager;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: RNNativePortalsPackage.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements N {
    @Override // com.facebook.react.N
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        return Collections.emptyList();
    }

    @Override // com.facebook.react.N
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        T9.a aVar = new T9.a(new HashMap(), new HashMap());
        return Arrays.asList(new PortalDestinationManager(aVar), new PortalOriginManager(aVar));
    }
}
