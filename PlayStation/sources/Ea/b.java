package Ea;

import com.facebook.react.N;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.psmobilerndraganddrop.PsMobileRnDragAndDropViewManager;
import com.psmobilerndraganddrop.PsMobileRnDropZoneDetectorManager;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: PsMobileRnDragAndDropPackage.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements N {
    @Override // com.facebook.react.N
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        return Collections.emptyList();
    }

    @Override // com.facebook.react.N
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        return Arrays.asList(new PsMobileRnDragAndDropViewManager(), new PsMobileRnDropZoneDetectorManager());
    }
}
