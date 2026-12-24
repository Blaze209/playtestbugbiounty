package p335va;

import com.facebook.react.N;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.playstation.psmobilerncontrollerfocus.PSMControllerInterceptorViewManager;
import com.playstation.psmobilerncontrollerfocus.PSMFocusManager;
import com.playstation.psmobilerncontrollerfocus.PSMFocusableViewManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p277rc.C3181o;

/* JADX INFO: compiled from: PsMobileRnControllerFocusPackage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\n0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lva/u;", "Lcom/facebook/react/N;", "<init>", "()V", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "Lcom/facebook/react/bridge/NativeModule;", "createNativeModules", "(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;", "Lcom/facebook/react/uimanager/ViewManager;", "createViewManagers", "ppr-mobile_ps-mobile-rn-controller-focus_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u implements N {
    @Override // com.facebook.react.N
    public List<NativeModule> createNativeModules(ReactApplicationContext reactContext) {
        l.g(reactContext, "reactContext");
        return C3181o.e(new PSMFocusManager(reactContext));
    }

    @Override // com.facebook.react.N
    public List<ViewManager<?, ?>> createViewManagers(ReactApplicationContext reactContext) {
        l.g(reactContext, "reactContext");
        return C3181o.o(new PSMFocusableViewManager(), new PSMControllerInterceptorViewManager());
    }
}
