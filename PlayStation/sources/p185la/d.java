package p185la;

import com.facebook.react.N;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.playstation.nativeperformance.NativePerformanceModule;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: NativePerformancePackage.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NativePerformanceModule f39088a = null;

    @Override // com.facebook.react.N
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList();
        NativePerformanceModule nativePerformanceModule = new NativePerformanceModule(reactApplicationContext);
        this.f39088a = nativePerformanceModule;
        arrayList.add(nativePerformanceModule);
        return arrayList;
    }

    @Override // com.facebook.react.N
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        return Collections.emptyList();
    }
}
