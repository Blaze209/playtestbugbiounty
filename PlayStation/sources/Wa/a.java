package Wa;

import com.facebook.react.N;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.sony.sie.mps.rn.account.ls.module.LandspeederModule;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: LandspeederReactPackage.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Xa.a f10329a;

    public a(Xa.a aVar) {
        this.f10329a = aVar;
    }

    @Override // com.facebook.react.N
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        return Arrays.asList(new LandspeederModule(reactApplicationContext, this.f10329a));
    }

    @Override // com.facebook.react.N
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        return Collections.emptyList();
    }
}
